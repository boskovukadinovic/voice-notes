package app.voicenotes.recording;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recordings")
public class RecordingController {

    private final RecordingService recordingService;

    public RecordingController(RecordingService recordingService) {
        this.recordingService = recordingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecordingResponse create(@Valid @RequestBody CreateRecordingRequest request) {
        return recordingService.create(request);
    }

    @GetMapping
    public List<RecordingResponse> list() {
        return recordingService.list();
    }

    @GetMapping("/{id}")
    public RecordingResponse get(@PathVariable Long id) {
        return recordingService.get(id);
    }
}