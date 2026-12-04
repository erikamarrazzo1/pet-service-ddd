package io.github.erikamarrazzo1.pet.application.dto;

import lombok.*;

@Setter
@Getter
@ToString
public class PetResponseDto {
    private Long id;
    private String name;
    private String species;
    private Integer age;
    private String ownerName;
}
