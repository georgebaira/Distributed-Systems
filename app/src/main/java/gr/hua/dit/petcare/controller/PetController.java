package gr.hua.dit.petcare.controller;

import gr.hua.dit.petcare.dto.PetRequest;
import gr.hua.dit.petcare.dto.PetResponse;
import gr.hua.dit.petcare.service.PetService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    @GetMapping
    public List<PetResponse> findAll() {
        return petService.findAll();
    }

    @GetMapping("/{id}")
    public PetResponse findById(@PathVariable Long id) {
        return petService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PetResponse> create(@Valid @RequestBody PetRequest request) {
        PetResponse created = petService.create(request);
        return ResponseEntity.created(URI.create("/api/pets/" + created.id())).body(created);
    }
}
