package ua.nure.st.cpp.example.demo.dao.collectiondao;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ua.nure.st.cpp.example.demo.dao.MobilePhoneDAO;
import ua.nure.st.cpp.example.demo.entity.Brand;
import ua.nure.st.cpp.example.demo.entity.BudgetSmartphone;
import ua.nure.st.cpp.example.demo.entity.FeaturePhone;
import ua.nure.st.cpp.example.demo.entity.FlagshipSmartphone;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;

public class CollectionLDAO implements MobilePhoneDAO {

    private static final Logger log = LoggerFactory.getLogger(CollectionLDAO.class);

    private static List<MobilePhone> phones = new ArrayList<>();
    private static final IdGeneratorService idGenerator = new IdGeneratorService();

    static {
        Brand samsung = new Brand(1, "Samsung", "South Korea");
        Brand xiaomi = new Brand(2, "Xiaomi", "China");
        Brand nokia = new Brand(3, "Nokia", "Finland");

        phones.add(new FlagshipSmartphone(
                idGenerator.nextId(), samsung, "Galaxy S24 Ultra", 1199.0, 2024,
                "Android", 12, 512, 200, true
        ));
        phones.add(new BudgetSmartphone(
                idGenerator.nextId(), xiaomi, "Redmi Note 13", 220.0, 2024,
                "Android", 8, 256, 108, true
        ));
        phones.add(new FeaturePhone(
                idGenerator.nextId(), nokia, "Nokia 3310", 60.0, 2017,
                1200, true
        ));
    }

    @Override
    public synchronized long insert(MobilePhone phone) {
        long newId = idGenerator.nextId();
        phone.setId(newId);
        phones.add(phone);
        log.debug("Phone added: {}", phone);
        return newId;
    }

    @Override
    public synchronized List<MobilePhone> findByParameters(String brandName, String modelPattern, Double maxPrice) {
        return phones.stream()
                .filter(p -> brandName == null || brandName.isBlank()
                        || (p.getBrand() != null && p.getBrand().getName().equalsIgnoreCase(brandName.trim())))
                .filter(p -> modelPattern == null || modelPattern.isBlank()
                        || (p.getModel() != null && p.getModel().toLowerCase().contains(modelPattern.trim().toLowerCase())))
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    @Override
    public synchronized boolean update(MobilePhone updatedPhone) {
        for (int i = 0; i < phones.size(); i++) {
            if (phones.get(i).getId() == updatedPhone.getId()) {
                phones.set(i, updatedPhone);
                log.debug("Phone updated: {}", updatedPhone);
                return true;
            }
        }
        return false;
    }

    @Override
    public synchronized boolean delete(long id) {
        boolean removed = phones.removeIf(p -> p.getId() == id);
        log.debug("Phone with id {} deleted: {}", id, removed);
        return removed;
    }

    @Override
    public synchronized List<MobilePhone> findAll() {
        log.debug("Found phones: {}", phones.size());
        return new ArrayList<>(phones);
    }
}