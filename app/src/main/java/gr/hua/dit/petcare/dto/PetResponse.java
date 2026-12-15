package gr.hua.dit.petcare.dto;

import gr.hua.dit.petcare.domain.Species;
import java.time.LocalDate;

public record PetResponse(Long id, String name, Species species, LocalDate birthDate) {
}
