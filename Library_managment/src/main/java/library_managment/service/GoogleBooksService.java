package library_managment.service;

import library_managment.dto.GoogleBooksResponse;
import library_managment.exception.notFoundException.BookNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GoogleBooksService {

    private final RestClient googleBooksRestClient;

    @Value("${google.books.api-key}")
    private String apiKey;

    public Map<String, String> fetchByIsbn(String isbn) {
        // Step 1: isbn: prefix ke saath + API key
        GoogleBooksResponse response = googleBooksRestClient.get()
                .uri("/books/v1/volumes?q=isbn:{isbn}&key={key}", isbn, apiKey)
                .retrieve()
                .body(GoogleBooksResponse.class);

        // Step 2: Fallback (agar pehla empty aaye)
        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            response = googleBooksRestClient.get()
                    .uri("/books/v1/volumes?q={isbn}&key={key}", isbn, apiKey)
                    .retrieve()
                    .body(GoogleBooksResponse.class);
        }

        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            throw new BookNotFoundException("No book found on Google Books for ISBN: " + isbn);
        }

        // Step 3: Exact ISBN match
        GoogleBooksResponse.VolumeInfo info = null;
        for (GoogleBooksResponse.Item item : response.getItems()) {
            GoogleBooksResponse.VolumeInfo vi = item.getVolumeInfo();
            if (vi != null && vi.getIndustryIdentifiers() != null) {
                for (GoogleBooksResponse.IndustryIdentifier id : vi.getIndustryIdentifiers()) {
                    if (id.getIdentifier() != null && id.getIdentifier().equals(isbn)) {
                        info = vi;
                        break;
                    }
                }
            }
            if (info != null) break;
        }

        if (info == null) {
            info = response.getItems().get(0).getVolumeInfo();
        }

        String title = info.getTitle() != null ? info.getTitle() : "";
        String author = (info.getAuthors() != null && !info.getAuthors().isEmpty())
                ? info.getAuthors().get(0) : "";
        String cover = (info.getImageLinks() != null && info.getImageLinks().getThumbnail() != null)
                ? info.getImageLinks().getThumbnail() : "";

        return Map.of(
                "title", title,
                "author", author,
                "coverImageUrl", cover
        );
    }
}