
public class Main1 {

	public static void main(String[] args) {
		Compte cpt1 = new Compte("fabrice",300);
		Compte cpt2 = new Compte("Geraldine", 500);
		
		VueCompte vu1 = new VueCompte(cpt1);
		VueCompte vu2 = new VueCompte(cpt2);
		
		vu1.show();vu1.pack();
		vu2.show();vu2.pack();
	}

}





