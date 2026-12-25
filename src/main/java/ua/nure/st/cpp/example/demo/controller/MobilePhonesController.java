package ua.nure.st.cpp.example.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import ua.nure.st.cpp.example.demo.entity.MobilePhone;
import ua.nure.st.cpp.example.demo.form.AddPhoneForm;
import ua.nure.st.cpp.example.demo.form.DeletePhoneForm;
import ua.nure.st.cpp.example.demo.form.SearchPhoneForm;
import ua.nure.st.cpp.example.demo.service.MobilePhoneService;

@Controller
public class MobilePhonesController {

    private static final Logger log = LoggerFactory.getLogger(MobilePhonesController.class);

    private final MobilePhoneService phoneService;

    @Autowired
    public MobilePhonesController(MobilePhoneService phoneService) {
        this.phoneService = phoneService;
    }

    // 1. Главная страница: вывод всех телефонов (UC-5)
    @RequestMapping(value = {"/", "/phones"}, method = {RequestMethod.GET, RequestMethod.POST})
    public String showAllPhones(Model model) {
        List<MobilePhone> list = phoneService.findAll();
        model.addAttribute("allPhones", list);
        return "phonesPage"; // бывший phonesPage.html
    }

    // 2. Открытие формы добавления телефона (UC-1)
    @GetMapping("/addPhone")
    public String showAddPhoneView(Model model) {
        model.addAttribute("addPhoneForm", new AddPhoneForm());
        // Если передаёшь справочники для <select>, раскомментируй:
        // model.addAttribute("brands", phoneService.findAllBrands());
        // model.addAttribute("roles", phoneService.findAllRoles());
        return "addPhonePage"; // бывший addPhonePage.html
    }

    // 3. Обработка добавления телефона (UC-1)
    @PostMapping("/addPhone")
    public String addPhone(Model model,
                           @Valid @ModelAttribute("addPhoneForm") AddPhoneForm addPhoneForm,
                           BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // Если передаёшь справочники, при ошибке валидации их нужно добавить снова
            // model.addAttribute("brands", phoneService.findAllBrands());
            // model.addAttribute("roles", phoneService.findAllRoles());
            return "addPhonePage";
        }
        // Форма сама собирает нужный подкласс (FlagshipSmartphone / BudgetSmartphone / FeaturePhone)
        MobilePhone phone = addPhoneForm.toEntity();
        phoneService.insert(phone);
        return "redirect:/phones";
    }

    // 4. Открытие формы удаления по ID (UC-4)
    @GetMapping("/deletePhone")
    public String showDeletePhoneView(Model model) {
        model.addAttribute("deletePhoneForm", new DeletePhoneForm());
        return "deletePhonePage"; // бывший deletePhonePage.html
    }

    // 5. Обработка удаления (UC-4)
    @PostMapping("/deletePhone")
    public String deletePhone(@Valid @ModelAttribute("deletePhoneForm") DeletePhoneForm deletePhoneForm,
                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "deletePhonePage";
        }
        phoneService.delete(deletePhoneForm.getId());
        return "redirect:/phones";
    }

    // 6. Открытие формы поиска по параметрам (UC-2)
    @GetMapping("/searchPhones")
    public String showSearchPhonesView(Model model) {
        model.addAttribute("searchPhoneForm", new SearchPhoneForm());
        return "searchPhonesPage"; // бывший searchPhonesPage.html
    }

    // 7. Обработка поиска и вывод отфильтрованного списка (UC-2)
    @PostMapping("/searchPhones")
    public String searchPhones(Model model,
                               @ModelAttribute("searchPhoneForm") SearchPhoneForm searchForm) {
        List<MobilePhone> list = phoneService.findByParameters(
                searchForm.getBrandName(),
                searchForm.getModelPattern(),
                searchForm.getMaxPrice()
        );
        model.addAttribute("allPhones", list);
        return "phonesPage";
    }
}