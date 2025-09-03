package restaurant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Client {
    private final int id;
    private final String nom;
    private final String prenom;
    private final String telephone;
    private final String email;
}
