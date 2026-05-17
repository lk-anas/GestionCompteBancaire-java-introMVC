import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ControlDeb implements ActionListener {
	JLabel aff;
	JTextField  somme;
	Compte cpt;
	
	public ControlDeb(JLabel jl, JTextField jf, Compte c) {
		aff = jl;
		somme = jf;
		cpt = c;
	}
	
	public void actionPerformed(ActionEvent e) {
		int s = Integer.parseInt(somme.getText());
		cpt.debiter(s);
		aff.setText(cpt.val + "");
	}

}
