package backend.model;

import java.io.Serializable;

public record Author (
        int authorId,
        String firstName,
        String lastName
) implements Serializable {
}
