import java.awt.*;
import javax.swing.*; 

public class Main{

	public static void main(String[] args){
		JFrame maFen = new JFrame("hello");
		maFen.setPreferredSize(new Dimension(300,300));
		
		JMenuBar menu = new JMenuBar(); 
		
		maFen.setJMenuBar(menu);
		
		JMenu f = new JMenu("File");
		JMenu e = new JMenu("edit");
		JMenu c = new JMenu("client");
		
		f.add(new JMenuItem("open"));
		f.add(new JMenuItem("close"));
		
		e.add(new JMenuItem("copy"));
		e.add(new JMenuItem("past"));
		
		c.add(new JMenuItem("ajout"));
		c.add(new JMenuItem("supp"));
		c.add(new JMenuItem("editer"));
		
		menu.add(f);
		menu.add(e);
		menu.add(c);
		
		maFen.setJMenuBar(menu);

		JLabel monLabel = new JLabel("Mon Premier label ");
		maFen.getContentPane().add(monLabel);
		
		JTextField monText  = new JTextField("Vincent");
		maFen.getContentPane().add(monText);
		
		JButton deb = new JButton("debiter");		
		JButton cred = new JButton("crediter");
		
		maFen.getContentPane().add(cred);
		maFen.getContentPane().add(deb);

		maFen.show();
		maFen.pack();
		
	}

}