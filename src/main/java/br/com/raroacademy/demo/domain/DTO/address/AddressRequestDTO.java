package br.com.raroacademy.demo.domain.DTO.address;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AddressRequestDTO(

        @NotBlank
        @Size(max = 9)
        @Pattern(regexp = "^\\d{5}-?\\d{3}$")
        @Schema(example = "30110-003", description = "Zip code")
        String zipCode,

        @NotBlank
        @Size(max = 255)
        @Schema(example = "Rua dos Guajajaras", description = "Street name")
        String street,

        @NotBlank
        @Size(max = 10)
        @Schema(example = "123", description = "Address number")
        String number,

        @Size(max = 255)
        @Schema(example = "Apt 101", description = "Address complement (optional)")
        String complement,

        @NotBlank
        @Size(max = 100)
        @Schema(example = "Centro", description = "Neighborhood")
        String neighborhood,

        @NotBlank
        @Size(max = 100)
        @Schema(example = "Belo Horizonte", description = "City")
        String city,

        @NotBlank
        @Size(max = 2)
        @Schema(example = "MG", description = "State (UF)")
        String state
) {
}
