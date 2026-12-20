package app.voicenotes.recording;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class RecordingService {

    private final RecordingRepository recordingRepository;

    public RecordingService(RecordingRepository recordingRepository) {
        this.recordingRepository = recordingRepository;
    }

    @Transactional
    public RecordingResponse create(CreateRecordingRequest request) {
        Recording recording = new Recording(request.title().trim(), "system", Instant.now());
        Recording saved = recordingRepository.save(recording);
        return RecordingResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<RecordingResponse> list() {
        return recordingRepository.findAll()
                .stream()
                .map(RecordingResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public RecordingResponse get(Long id) {
        Recording recording = recordingRepository.findById(id)
                .orElseThrow(() -> new RecordingNotFoundException(id));
        return RecordingResponse.from(recording);
    }
}