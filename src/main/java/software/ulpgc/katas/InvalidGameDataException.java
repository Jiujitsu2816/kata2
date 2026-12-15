package software.ulpgc.katas;

import java.io.IOException;

public class InvalidGameDataException extends IOException {
    private final int lineNumber;

    public InvalidGameDataException(String message, int lineNumber) {
        super(message);
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}