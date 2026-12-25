package ua.nure.st.cpp.example.demo.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ua.nure.st.cpp.example.demo.dao.MobilePhoneDAO;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;

@Service
public class MobilePhoneServiceImpl implements MobilePhoneService {

	private static final Logger log = LoggerFactory.getLogger(MobilePhoneServiceImpl.class);

	private final MobilePhoneDAO phoneDao;

	@Autowired
	public MobilePhoneServiceImpl(MobilePhoneDAO phoneDao) {
		this.phoneDao = phoneDao;
	}

	@Override
	public long insert(MobilePhone phone) {
		log.debug("Inserting phone: {}", phone);
		return phoneDao.insert(phone);
	}

	@Override
	public List<MobilePhone> findByParameters(String brandName, String modelPattern, Double maxPrice) {
		log.debug("Searching phones by brand='{}', model='{}', maxPrice={}", brandName, modelPattern, maxPrice);
		return phoneDao.findByParameters(brandName, modelPattern, maxPrice);
	}

	@Override
	public boolean update(MobilePhone phone) {
		log.debug("Updating phone: {}", phone);
		return phoneDao.update(phone);
	}

	@Override
	public boolean delete(long id) {
		log.debug("Deleting phone with id={}", id);
		return phoneDao.delete(id);
	}

	@Override
	public List<MobilePhone> findAll() {
		log.debug("Fetching all phones");
		return phoneDao.findAll();
	}
}