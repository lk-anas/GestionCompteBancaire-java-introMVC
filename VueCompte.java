import java.awt.*;
import javax.swing.*;

public class VueCompte extends JFrame {
	
	JLabel affval;
	JTextField valdc;
	JButton deb = new JButton("debiter");
	JButton cred = new JButton("crediter");
	Compte cpt;
	
	public VueCompte(Compte c) {	
		cpt = c;
		this.setTitle("gestion du compte de : " + cpt.nom);
		affval = new JLabel(cpt.val+"");
		valdc = new JTextField();
		
		JPanel aff = new JPanel();
		aff.setLayout(new GridLayout(2,1));
		JPanel act = new JPanel();
		
		aff.add(affval);
		aff.add(valdc);
		
		act.add(deb);
		act.add(cred);
		
		ControlDeb ctrD = new ControlDeb(affval,valdc,cpt);
		ControlCred ctrC = new ControlCred(affval,valdc,cpt);
		
		deb.addActionListener(ctrD);
		cred.addActionListener(ctrC);
		
		this.getContentPane().setLayout(new BorderLayout());
		this.getContentPane().add(act,BorderLayout.SOUTH);
		this.getContentPane().add(aff,BorderLayout.CENTER);
		
	
		//this.getContentPane().add(valdc);
		//this.getContentPane().add(deb);
		//this.getContentPane().add(cred);
		//this.getContentPane().add(affval);
		
	} 
	
}
