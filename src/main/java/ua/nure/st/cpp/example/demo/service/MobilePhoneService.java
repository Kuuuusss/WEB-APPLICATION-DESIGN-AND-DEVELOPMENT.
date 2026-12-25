package ua.nure.st.cpp.example.demo.service;

import java.util.List;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;

public interface MobilePhoneService {
	long insert(MobilePhone phone);

	List<MobilePhone> findByParameters(String brandName, String modelPattern, Double maxPrice);

	boolean update(MobilePhone phone);

	boolean delete(long id);

	List<MobilePhone> findAll();
}