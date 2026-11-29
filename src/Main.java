public class Main {
   public static void main(String[] args) {
      CompteCourant courantPaul = new CompteCourant("Paul", 11, 200);
      CompteEpargne epargnePaul = new CompteEpargne("Paul", 12, 0.02);
      CompteCourant courantJacques = new CompteCourant("Jacques", 13, 100);
      CompteEpargne epargneJacques = new CompteEpargne("Jacques", 14, 0.04);

      CompteBancaire[] comptes = {courantPaul, epargnePaul, courantJacques, epargneJacques};

      for (CompteBancaire compte : comptes) {
         compte.deposer(200);
      }

      System.out.println("Retrait de 350 euros sur le compte courant de Paul");
      courantPaul.retirer(350);
      System.out.println("Retrait de 100 euros sur le compte courant de Paul");
      courantPaul.retirer(100);
      System.out.println();

      epargnePaul.appliquerInterets();
      epargneJacques.appliquerInterets();

      double totalSoldes = 0;
      double totalFrais = 0;
      for (CompteBancaire compte : comptes) {
         compte.afficher();
         compte.genererReleve();
         totalSoldes += compte.getSolde();
         totalFrais += compte.calculerFraisMensuels();
      }

      System.out.println("Total des soldes de la banque " + totalSoldes + " euros");
      System.out.println("Total des frais mensuels encaissés " + totalFrais + " euros");
   }
}