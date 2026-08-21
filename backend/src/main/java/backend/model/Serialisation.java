package backend.model;

import java.io.Serializable;

public record Serialisation(
        int serialisationId,
        String name
)  implements Serializable {
}
