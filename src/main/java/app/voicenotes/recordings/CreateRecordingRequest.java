package app.voicenotes.recording;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateRecordingRequest(
        @NotBlank @Size(max = 200) String title
) {
}