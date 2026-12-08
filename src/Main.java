public class Main {
   public static void main(String[] args) {
      CompteCourant courantPaul = new CompteCourant("Paul", 1, 200);
      CompteCourant courantIlyas = new CompteCourant("Ilyas", 2, 200);
      CompteCourant courantLois = new CompteCourant("Lois", 3, 200);
      CompteCourant courantEdgar = new CompteCourant("Edgar", 4, 200);
      courantPaul.deposer(600);
      courantIlyas.deposer(600);
      courantLois.deposer(600);
      courantEdgar.deposer(600);
      Banque banque = new Banque();
      banque.ajouterCompte(courantPaul);
      banque.ajouterCompte(courantEdgar);
      banque.ajouterCompte(courantIlyas);
      banque.ajouterCompte(courantLois);
      try {
         banque.virement(2, 3, 2);
      } catch (SoldeInsuffisantException e) {
         System.out.println(e.getMessage());
      } catch (CompteIntrouvableException e) {
         System.out.println(e.getMessage());
      }

      try {
         banque.virement(3, 8, 2);
      } catch (SoldeInsuffisantException e) {
         System.out.println(e.getMessage());
      } catch (CompteIntrouvableException e) {
         System.out.println(e.getMessage());
      }

      try {
         banque.virement(2, 3, 20000);
      } catch (SoldeInsuffisantException e) {
         System.out.println(e.getMessage());
      } catch (CompteIntrouvableException e) {
         System.out.println(e.getMessage());
      }
      courantEdgar.afficher();
      courantPaul.afficher();
      courantLois.afficher();
      courantIlyas.afficher();
   }
}