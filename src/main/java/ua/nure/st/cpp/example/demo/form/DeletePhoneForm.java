package ua.nure.st.cpp.example.demo.form;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class DeletePhoneForm {

    @NotNull(message = "Phone ID is required")
    @Min(value = 1, message = "ID must be a positive number")
    private Long id;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}