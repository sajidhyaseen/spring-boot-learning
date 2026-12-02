package com.sajidh.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DepartmentRequestDTO {

    @NotBlank(message = "Department name cannot be empty")
    private String name;
}
