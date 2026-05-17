import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ControlCred implements ActionListener {
	JLabel aff;
	JTextField  somme;
	Compte cpt;
	
	public ControlCred(JLabel jl, JTextField jf, Compte c) {
		aff = jl;
		somme = jf;
		cpt = c;
	}
	
	public void actionPerformed(ActionEvent e) {
		int s = Integer.parseInt(somme.getText());
		cpt.crediter(s);
		aff.setText(cpt.val + "");
	}

}
