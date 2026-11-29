public class CompteEpargne extends CompteBancaire implements Releve {
    @Override
    public void genererReleve(){
        System.out.println("Bonjour " + nomCompte + " au numéro de compte : " + numeroCompte + " vos frais de compte mensuels sont de " + calculerFraisMensuels() + " euros" + " et un solde total de : " + solde);
    }
    private double taux;
    public CompteEpargne (String nomCompte, int numeroCompte,double taux){
        super(nomCompte, numeroCompte);
        this.taux = taux;
    }
    public void appliquerInterets(){
       double interets = getSolde() * taux;
       deposer(interets);
    }
    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Votre taux d'épargne est de " + taux);
    }
    @Override
    public double calculerFraisMensuels() {
        return 0;
    }

}