package gr.hua.dit.petcare.repository;

import gr.hua.dit.petcare.domain.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {
}
