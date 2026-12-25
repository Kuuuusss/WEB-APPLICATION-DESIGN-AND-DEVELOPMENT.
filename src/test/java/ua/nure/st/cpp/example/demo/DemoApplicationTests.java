package ua.nure.st.cpp.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ua.nure.st.cpp.example.demo.entity.Brand;
import ua.nure.st.cpp.example.demo.entity.BudgetSmartphone;
import ua.nure.st.cpp.example.demo.entity.MobilePhone;
import ua.nure.st.cpp.example.demo.service.MobilePhoneService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private MobilePhoneService mobilePhoneService;

	@Test
	void contextLoads() {
		assertNotNull(mobilePhoneService, "MobilePhoneService має бути ініціалізований");
	}

	@Test
	void testCrudOperations() {
		int initialSize = mobilePhoneService.findAll().size();

		// 1. Створення та додавання тестового телефону (insert повертає згенерований id)
		Brand samsung = new Brand(1, "Samsung", "South Korea");
		BudgetSmartphone testPhone = new BudgetSmartphone(
				0L, samsung, "Galaxy Test A99", 7999.0, 2025,
				"Android 14", 6, 128, 50, true
		);

		long createdId = mobilePhoneService.insert(testPhone);
		assertTrue(createdId > 0, "ID створеного телефону має бути більшим за 0");
		assertEquals(initialSize + 1, mobilePhoneService.findAll().size(), "Кількість записів має збільшитись на 1");

		// 2. Пошук за параметрами
		List<MobilePhone> found = mobilePhoneService.findByParameters("Samsung", "Galaxy Test A99", 10000.0);
		assertFalse(found.isEmpty(), "Доданий телефон має знаходитись при пошуку");

		// 3. Оновлення запису
		testPhone.setId(createdId);
		testPhone.setPrice(7499.0);
		boolean updated = mobilePhoneService.update(testPhone);
		assertTrue(updated, "Оновлення існуючого запису має повертати true");

		// 4. Видалення тестового телефону
		boolean deleted = mobilePhoneService.delete(createdId);
		assertTrue(deleted, "Видалення існуючого запису має повертати true");
		assertEquals(initialSize, mobilePhoneService.findAll().size(), "Кількість записів має повернутися до початкової");
	}
}