import java.util.HashMap;

public class Banque {
    private HashMap<Integer, CompteBancaire> comptes = new HashMap<>();
    public void ajouterCompte(CompteBancaire compte){
        if (comptes.containsKey(compte.getNumeroCompte())) {
            throw new IllegalArgumentException("Numéro de compte déjà existant");
        }
            comptes.put(compte.getNumeroCompte(),compte);
    }
}
