package ua.nure.st.cpp.example.demo.dao.mysqldao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ua.nure.st.cpp.example.demo.dao.ConnectionManager;
import ua.nure.st.cpp.example.demo.dao.MobilePhoneDAO;
import ua.nure.st.cpp.example.demo.dao.exception.DataAccessException;
import ua.nure.st.cpp.example.demo.entity.Brand;
import ua.nure.st.cpp.example.demo.entity.BudgetSmartphone;
import ua.nure.st.cpp.example.demo.entity.FeaturePhone;
import ua.nure.st.cpp.example.demo.entity.FlagshipSmartphone;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;
import ua.nure.st.cpp.example.demo.entity.Smartphone;

public class MySqlMobilePhoneDAO implements MobilePhoneDAO {

    private final ConnectionManager connectionManager;

    public MySqlMobilePhoneDAO(ConnectionManager connectionManager) {
        this.connectionManager = connectionManager;
    }

    // SQL query: retrieve all phones, joining the brand name, country, and phone type from related tables
    private static final String SELECT_ALL_SQL =
            "SELECT p.*, b.name AS brand_name, b.country AS brand_country, pt.type_name " +
                    "FROM phones p " +
                    "JOIN brands b ON p.brand_id = b.id " +
                    "JOIN phone_types pt ON p.type_id = pt.id " +
                    "ORDER BY p.id";

    // SQL query: searching for phones by partial brand name, model, and maximum price
    private static final String SEARCH_SQL =
            "SELECT p.*, b.name AS brand_name, b.country AS brand_country, pt.type_name " +
                    "FROM phones p " +
                    "JOIN brands b ON p.brand_id = b.id " +
                    "JOIN phone_types pt ON p.type_id = pt.id " +
                    "WHERE b.name LIKE ? AND p.model LIKE ? AND p.price <= ? " +
                    "ORDER BY p.price ASC";

    // SQL query: add a new phone record to the phones table
    private static final String INSERT_PHONE_SQL =
            "INSERT INTO phones (brand_id, type_id, model, price, release_year, " +
                    "os, ram_gb, storage_gb, battery_mah, has_flashlight, camera_mp, has_5g) " +
                    "VALUES (?, (SELECT id FROM phone_types WHERE type_name = ?), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    // SQL query: update a phone's model, price, and year of manufacture using its ID
    private static final String UPDATE_PHONE_SQL =
            "UPDATE phones SET model = ?, price = ?, release_year = ? WHERE id = ?";

    // SQL query: delete a phone by its ID
    private static final String DELETE_PHONE_SQL =
            "DELETE FROM phones WHERE id = ?";

    // UC-5: Returns a list of all phones from the database
    @Override
    public List<MobilePhone> findAll() {
        try (Connection con = connectionManager.getConnection();
             PreparedStatement st = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = st.executeQuery()) {
            List<MobilePhone> phones = new ArrayList<>();
            while (rs.next()) {
                phones.add(mapPhone(rs));
            }
            return phones;
        } catch (SQLException e) {
            throw new DataAccessException("Failed to retrieve all phones", e);
        }
    }

    // UC-2: Searches for phones based on a filter
    @Override
    public List<MobilePhone> findByParameters(String brandName, String modelPattern, Double maxPrice) {
        String brandFilter = (brandName == null || brandName.isBlank()) ? "%" : "%" + brandName + "%";
        String modelFilter = (modelPattern == null || modelPattern.isBlank()) ? "%" : "%" + modelPattern + "%";
        double priceLimit = (maxPrice == null) ? Double.MAX_VALUE : maxPrice;

        try (Connection con = connectionManager.getConnection();
             PreparedStatement st = con.prepareStatement(SEARCH_SQL)) {
            st.setString(1, brandFilter);
            st.setString(2, modelFilter);
            st.setDouble(3, priceLimit);

            try (ResultSet rs = st.executeQuery()) {
                List<MobilePhone> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapPhone(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to search phones by parameters", e);
        }
    }

    // UC-1: Adds a new phone to the database within a transaction and returns the ID assigned by the database
    @Override
    public long insert(MobilePhone phone) {
        try (Connection con = connectionManager.getConnection()) {
            con.setAutoCommit(false);
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            try {
                int brandId = getOrCreateBrandId(con, phone.getBrand());
                try (PreparedStatement st = con.prepareStatement(INSERT_PHONE_SQL, Statement.RETURN_GENERATED_KEYS)) {
                    st.setInt(1, brandId);
                    st.setString(2, phone.getPhoneTypeName());
                    st.setString(3, phone.getModel());
                    st.setDouble(4, phone.getPrice());
                    st.setInt(5, phone.getReleaseYear());

                    if (phone instanceof Smartphone sp) {
                        st.setString(6, sp.getOs());
                        st.setInt(7, sp.getRamGb());
                        st.setInt(8, sp.getStorageGb());
                        st.setObject(9, null);
                        st.setObject(10, null);
                    } else if (phone instanceof FeaturePhone fp) {
                        st.setObject(6, null);
                        st.setObject(7, null);
                        st.setObject(8, null);
                        st.setInt(9, fp.getBatteryMah());
                        st.setBoolean(10, fp.isHasFlashlight());
                    }

                    if (phone instanceof FlagshipSmartphone fs) {
                        st.setInt(11, fs.getCameraMp());
                        st.setBoolean(12, fs.isHas5G());
                    } else if (phone instanceof BudgetSmartphone bs) {
                        st.setInt(11, bs.getCameraMp());
                        st.setBoolean(12, bs.isHas5G());
                    } else {
                        st.setObject(11, null);
                        st.setBoolean(12, false);
                    }

                    st.executeUpdate();
                    try (ResultSet keys = st.getGeneratedKeys()) {
                        if (keys.next()) {
                            long generatedId = keys.getLong(1);
                            phone.setId(generatedId);
                            con.commit();
                            return generatedId;
                        }
                    }
                }
                throw new SQLException("Failed to retrieve generated ID for phone");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to insert phone", e);
        }
    }

    // UC-3: Updates the data for an existing phone in the database
    @Override
    public boolean update(MobilePhone phone) {
        try (Connection con = connectionManager.getConnection();
             PreparedStatement st = con.prepareStatement(UPDATE_PHONE_SQL)) {
            st.setString(1, phone.getModel());
            st.setDouble(2, phone.getPrice());
            st.setInt(3, phone.getReleaseYear());
            st.setLong(4, phone.getId());
            return st.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAccessException("Failed to update phone", e);
        }
    }

    // UC-4: Removes a phone from the database using its ID
    @Override
    public boolean delete(long id) {
        try (Connection con = connectionManager.getConnection();
             PreparedStatement st = con.prepareStatement(DELETE_PHONE_SQL)) {
            st.setLong(1, id);
            return st.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAccessException("Failed to delete phone with id=" + id, e);
        }
    }

    // Searches for the brand ID in the brands table, and if the brand does not yet exist, adds it
    private int getOrCreateBrandId(Connection con, Brand brand) throws SQLException {
        if (brand == null || brand.getName() == null || brand.getName().isBlank()) {
            throw new SQLException("Brand name cannot be empty");
        }
        try (PreparedStatement select = con.prepareStatement("SELECT id FROM brands WHERE name = ?")) {
            select.setString(1, brand.getName());
            try (ResultSet rs = select.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    brand.setId(id);
                    return id;
                }
            }
        }
        try (PreparedStatement insert = con.prepareStatement(
                "INSERT INTO brands (name, country) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            insert.setString(1, brand.getName());
            insert.setString(2, brand.getCountry() == null ? "Unknown" : brand.getCountry());
            insert.executeUpdate();
            try (ResultSet keys = insert.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    brand.setId(id);
                    return id;
                }
            }
        }
        throw new SQLException("Unable to get or create brand: " + brand.getName());
    }

    // Converts a single row from a database ResultSet into the appropriate Java object within the hierarchy
    private MobilePhone mapPhone(ResultSet rs) throws SQLException {
        long id = rs.getLong("id");
        Brand brand = new Brand(
                rs.getInt("brand_id"),
                rs.getString("brand_name"),
                rs.getString("brand_country")
        );
        String model = rs.getString("model");
        double price = rs.getDouble("price");
        int releaseYear = rs.getInt("release_year");
        String typeName = rs.getString("type_name");

        return switch (typeName) {
            case "FlagshipSmartphone" -> new FlagshipSmartphone(
                    id, brand, model, price, releaseYear,
                    rs.getString("os"),
                    rs.getInt("ram_gb"),
                    rs.getInt("storage_gb"),
                    rs.getInt("camera_mp"),
                    rs.getBoolean("has_5g")
            );
            case "BudgetSmartphone" -> new BudgetSmartphone(
                    id, brand, model, price, releaseYear,
                    rs.getString("os"),
                    rs.getInt("ram_gb"),
                    rs.getInt("storage_gb"),
                    rs.getInt("camera_mp"),
                    rs.getBoolean("has_5g")
            );
            case "FeaturePhone" -> new FeaturePhone(
                    id, brand, model, price, releaseYear,
                    rs.getInt("battery_mah"),
                    rs.getBoolean("has_flashlight")
            );
            default -> throw new SQLException("Unsupported phone type: " + typeName);
        };
    }
}