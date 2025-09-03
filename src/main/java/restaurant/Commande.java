package restaurant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
public class Commande {
    private final int id;
    private final Instant dateDeCreation;
    private final List<Plat> plats;

    public double getPrixTotal() {
        var total = 0.0;
        for (Plat plat : plats) {
            total += plat.getPrix(this.getDateDeCreation());
        }
        return total;
    }
}
