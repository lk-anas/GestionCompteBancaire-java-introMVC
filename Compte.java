public class Compte{
	
	String nom;
	int val;
	
	public Compte(String n, int v){
		nom = n;
		val = v;
	}
	
	public void debiter(int x){
		val -= x;
	}
	
	public void crediter(int x){
		val += x;
	}
	
}