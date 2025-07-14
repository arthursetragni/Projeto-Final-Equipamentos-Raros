package br.com.raroacademy.demo.domain.DTO.address;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record AddressResponseDTO(

        @Schema(example = "1", description = "Address ID")
        Long id,

        @Schema(example = "30110-003", description = "Zip code")
        String zipCode,

        @Schema(example = "Rua dos Guajajaras", description = "Street name")
        String street,

        @Schema(example = "123", description = "Address number")
        String number,

        @Schema(example = "Apt 101", description = "Address complement (optional)")
        String complement,

        @Schema(example = "Centro", description = "Neighborhood")
        String neighborhood,

        @Schema(example = "Belo Horizonte", description = "City")
        String city,

        @Schema(example = "MG", description = "State (UF)")
        String state
) {
}
