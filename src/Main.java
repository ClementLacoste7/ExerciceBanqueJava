public class Main {
   public static void main(String[] args) {
      CompteBancaire[] comptes = new CompteBancaire[4];
      comptes[0] = new CompteCourant("Paul", 11, -200);
      comptes[1] = new CompteEpargne("Paul", 12, 0.02);
      comptes[2] = new CompteCourant("Jacques", 13, -100);
      comptes[3] = new CompteEpargne("Jacques", 14, 0.04);
      comptes[0].deposer(200);
      comptes[1].deposer(200);
      comptes[2].deposer(200);
      comptes[3].deposer(200);
      for (int i = 0; i < 4; i++){
         comptes[i].afficher();
         comptes[i].genererReleve();
      }
      double sommeSolde = 0;
      for (int i = 0; i < 4; i ++){
         sommeSolde += comptes[i].getSolde();
      }
      double sommeFrais = 0;
      for (int i = 0; i < 4; i ++){
         sommeFrais += comptes[i].calculerFraisMensuels();
      }

      System.out.println("La somme totale de la banque est de " + sommeSolde);
      System.out.println("La somme totale des frais enregistrés par la banque est de " + sommeFrais);


   }
}