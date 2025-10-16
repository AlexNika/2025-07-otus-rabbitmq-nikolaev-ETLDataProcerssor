package ru.pricat.etldataprocessor.model.dto.company;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import ru.pricat.etldataprocessor.model.entity.Company;

/**
 * DTO for {@link Company}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record CompanyDto(String companyNameRU, String companyNameEN, Boolean isActive) {
}