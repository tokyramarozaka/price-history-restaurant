package restaurant;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class Prix {
    private final double montant;
    private final String description;
    private final Instant dateDeDebut;
}
