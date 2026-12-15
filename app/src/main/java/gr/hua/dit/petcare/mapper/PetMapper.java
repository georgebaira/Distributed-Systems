package gr.hua.dit.petcare.mapper;

import gr.hua.dit.petcare.domain.Pet;
import gr.hua.dit.petcare.dto.PetRequest;
import gr.hua.dit.petcare.dto.PetResponse;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {

    public Pet toEntity(PetRequest request) {
        Pet pet = new Pet();
        pet.setName(request.name().trim());
        pet.setSpecies(request.species());
        pet.setBirthDate(request.birthDate());
        return pet;
    }

    public PetResponse toResponse(Pet pet) {
        return new PetResponse(pet.getId(), pet.getName(), pet.getSpecies(), pet.getBirthDate());
    }
}
