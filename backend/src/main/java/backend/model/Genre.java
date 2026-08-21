package backend.model;

import java.io.Serializable;

public record Genre(
        int genreId,
        String name
) implements Serializable {
}
