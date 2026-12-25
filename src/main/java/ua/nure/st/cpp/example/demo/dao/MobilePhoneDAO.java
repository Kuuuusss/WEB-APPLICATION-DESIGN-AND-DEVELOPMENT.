package ua.nure.st.cpp.example.demo.dao;

import java.util.List;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;
// Если нужны справочники для выпадающих списков в форме, раскомментируй:
// import ua.nure.st.cpp.example.demo.entity.Brand;
// import ua.nure.st.cpp.example.demo.entity.Role;

public interface MobilePhoneDAO {
    // UC-1: Add a new phone
    long insert(MobilePhone phone);

    // UC-2: Find phones based on criteria
    List<MobilePhone> findByParameters(String brandName, String modelPattern, Double maxPrice);

    // UC-3: Edit phone entry
    boolean update(MobilePhone phone);

    // UC-4: Delete phone entry
    boolean delete(long id);

    // UC-5: View the full list of phones
    List<MobilePhone> findAll();

    // Опционально: для заполнения <select> на странице добавления/поиска
    // List<Brand> findAllBrands();
    // List<Role> findAllRoles();
}