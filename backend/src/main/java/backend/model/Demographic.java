package backend.model;

import java.io.Serializable;

public record Demographic(
        int demographicId,
        String name
)  implements Serializable {
}
