package ra.ss20b2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.ss20b2.dto.ArtworkDTO;
import ra.ss20b2.entity.Account;
import ra.ss20b2.entity.Artwork;
import ra.ss20b2.repository.ArtworkRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArtworkService {
    @Autowired private ArtworkRepository artworkRepo;

    public List<ArtworkDTO> getArtworks(Account currentUser) {
        List<Artwork> artworks = artworkRepo.findAll();

        boolean isAdmin = currentUser.getRoles().stream()
                .anyMatch(r -> r.getRoleName().equals("ROLE_ADMIN"));

        return artworks.stream()
                .filter(a -> {
                    if (isAdmin) return true;
                    boolean isArtist = currentUser.getRoles().stream()
                            .anyMatch(r -> r.getRoleName().equals("ROLE_ARTIST"));
                    if (isArtist) {
                        return a.isPublished() || a.getOwner().getId().equals(currentUser.getId());
                    }
                    return false;
                })
                .map(a -> new ArtworkDTO(a.getTitle(), a.getDescription(), a.isPublished()))
                .collect(Collectors.toList());
    }
}
