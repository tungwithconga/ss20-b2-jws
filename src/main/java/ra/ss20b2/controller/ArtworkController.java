package ra.ss20b2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import ra.ss20b2.dto.ArtworkDTO;
import ra.ss20b2.entity.Account;
import ra.ss20b2.repository.AccountRepository;
import ra.ss20b2.service.ArtworkService;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
public class ArtworkController {
    @Autowired private ArtworkService artworkService;
    @Autowired private AccountRepository accountRepo;

    @GetMapping
    public ResponseEntity<List<ArtworkDTO>> getArtworks() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Account acc = accountRepo.findByUsername(username).orElseThrow();
        return ResponseEntity.ok(artworkService.getArtworks(acc));
    }
}
