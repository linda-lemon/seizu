package backend.model;

import java.io.Serializable;

public record Theme(
        int themeId,
        String name
)  implements Serializable {
}
