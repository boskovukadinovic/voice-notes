package app.voicenotes.recording;

public class RecordingNotFoundException extends RuntimeException {

    public RecordingNotFoundException(Long id) {
        super("Recording not found: " + id);
    }
}