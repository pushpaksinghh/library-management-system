package library_managment.controller.rest;
import library_managment.dto.requestDTO.IssueRecordRequestDTO;
import library_managment.dto.responseDTO.IssueRecordResponseDTO;
import library_managment.service.IssueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor
public class IssueRestController {

    private final IssueService issueService;

    @GetMapping
    public ResponseEntity<List<IssueRecordResponseDTO>> getAll() {
        return ResponseEntity.ok(issueService.getAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<IssueRecordResponseDTO>> getActive() {
        return ResponseEntity.ok(issueService.getActiveIssues());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<IssueRecordResponseDTO>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(issueService.getByUser(userId));
    }

    @PostMapping("/issue")
    public ResponseEntity<IssueRecordResponseDTO> issueBook(@Valid @RequestBody IssueRecordRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(issueService.issueBook(dto));
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<IssueRecordResponseDTO> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(issueService.returnBook(id));
    }

}
