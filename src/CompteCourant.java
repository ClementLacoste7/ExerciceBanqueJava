public class CompteCourant extends CompteBancaire {
    @Override
    public void genererReleve(){
        System.out.println("Bonjour " + nomCompte + " au numéro de compte : " + numeroCompte + " vos frais de compte mensuels sont de " + calculerFraisMensuels() + " euros" + " et un solde total de : " + solde);
    }
    private double decouvert;
    public CompteCourant (String nomCompte, int numeroCompte, double decouvert){
        super(nomCompte, numeroCompte);
        this.decouvert = decouvert;
    }
    @Override
    public void retirer(double montantRetrait) {
        double soldeApres = getSolde() - montantRetrait;
        if (montantRetrait <= 0){
            System.out.println("Veuillez saisir un montant supérieur à 0");
        } else if (soldeApres < decouvert) {
            System.out.println("Retrait refusé, montant de découvert autorisé atteint");
        } else {
            solde -= montantRetrait;
        }
    }
    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Votre découvert autorisé est de " + decouvert);
    }

    @Override
    public double calculerFraisMensuels() {
        return 2;
    }
}