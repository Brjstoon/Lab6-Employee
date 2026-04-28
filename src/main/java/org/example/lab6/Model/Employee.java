package org.example.lab6.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;


import java.time.LocalDate;


@Data
@AllArgsConstructor
public class Employee {


    @NotEmpty(message = "ID mustn't be empty")
    @Size(min = 3, message = "ID length should be more than 2")
    private String ID;

    @NotEmpty(message = "name mustn't be empty")
    @Size(min = 5, message = "name length should be more than 4")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Name must contain only alphabetic characters")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    @Pattern(regexp = "^05\\d{8}$", message = "Phone Number Must start with 05 consists of exactly 10 digits.")
    private String  phoneNUmber;

    @NotNull(message = "Age can't be empty")
    @Min(value = 26,message = "Must be older than 25")
    private int age;

    @NotEmpty(message = "position mustn't be empty")
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "position must be supervisor or coordinator only.")
    private String position;

    @AssertFalse(message = "on Leave must be set to false")
    private boolean onLeave;

    @PastOrPresent(message = "Should be a date in the present or the past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    @NotNull(message = "annualLeave can't be empty")
    @Positive(message = "Must be a positive number")
    private int annualLeave;


}
