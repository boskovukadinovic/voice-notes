package app.voicenotes.recording;

import java.time.Instant;

public record RecordingResponse(
        Long id,
        String title,
        Instant createdAt
) {
    static RecordingResponse from(Recording recording) {
        return new RecordingResponse(
                recording.getId(),
                recording.getTitle(),
                recording.getCreatedAt()
        );
    }
}