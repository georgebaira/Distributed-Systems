package gr.hua.dit.petcare.service;

import gr.hua.dit.petcare.domain.Pet;
import gr.hua.dit.petcare.dto.PetRequest;
import gr.hua.dit.petcare.dto.PetResponse;
import gr.hua.dit.petcare.exception.ResourceNotFoundException;
import gr.hua.dit.petcare.mapper.PetMapper;
import gr.hua.dit.petcare.repository.PetRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;
    private final PetMapper petMapper;

    @Transactional(readOnly = true)
    public List<PetResponse> findAll() {
        return petRepository.findAll().stream().map(petMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PetResponse findById(Long id) {
        return petRepository.findById(id)
                .map(petMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Pet " + id + " not found"));
    }

    @Transactional
    public PetResponse create(PetRequest request) {
        Pet saved = petRepository.save(petMapper.toEntity(request));
        return petMapper.toResponse(saved);
    }
}
