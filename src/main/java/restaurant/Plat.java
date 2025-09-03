package restaurant;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@AllArgsConstructor
@Getter
public class Plat {
    private final int id;
    private final String nom;
    private final List<Prix> prix;

    public double getPrix(Instant t) {
        return prix.stream()
                .filter(prix -> prix.getDateDeDebut().isBefore(t))
                .max(Comparator.comparing(Prix::getDateDeDebut))
                .map(Prix::getMontant)
                .get();
    }
}
