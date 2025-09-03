package restaurant;

import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
public class CommandeEnLigne extends Commande {
    public enum TypePaiement {
        CARTE, MOBILE_MONEY
    }
    private final TypePaiement typePaiement;
    private final String adresseDeLivraison;

    public CommandeEnLigne(int id, Instant dateDeCreation, List<Plat> plats,
                           TypePaiement typePaiement, String adresseDeLivraison) {
        super(id, dateDeCreation, plats);
        this.typePaiement = typePaiement;
        this.adresseDeLivraison = adresseDeLivraison;
    }
}
