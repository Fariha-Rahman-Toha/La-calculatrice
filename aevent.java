package networking;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class aevent  implements ActionListener {
	Frame f=new Frame();
	Label l1=new Label("First Number");
	Label l2=new Label("Next Number");
	Label l3= new Label("Result");
	
	Button b1=new Button("Add");
	Button b2=new Button("Subtract");
	Button b3=new Button("Multiply");
	Button b4=new Button("Divide");
	Button b5=new Button("Square");
	Button b6=new Button("Cube");
	Button b7=new Button("%");
	Button b8=new Button("Exit");
	
	TextField tf=new TextField();
	TextField ft=new TextField();
	TextField t=new TextField();
	
	aevent(){
		l1.setBounds(50,100,100,20);
		l2.setBounds(50,150,100,20);
		l3.setBounds(50,200,100,20);
		
		b1.setBounds(50,250,50,20);
		b2.setBounds(110,250,50,20);
		b3.setBounds(170,250,50,20);
		b4.setBounds(230,250,50,20);
		b5.setBounds(50,300,50,20);
		b6.setBounds(110,300,50,20);
		b7.setBounds(170,300,50,20);
		b8.setBounds(230,300,50,20);
		
		
		tf.setBounds(200,100,100,20);
		ft.setBounds(200,150,100,20);
		t.setBounds(200,190,100,20);
		
		tf.setBackground(Color.decode("#FFDFD3"));
		ft.setBackground(Color.decode("#FFDFD3"));
		t.setBackground(Color.decode("#DCFFFB"));
		
		b1.setBackground(Color.decode("#C2D5A7"));
		b2.setBackground(Color.decode("#FFE5D8"));
		b3.setBackground(Color.decode("#FBF4B5"));
		b4.setBackground(Color.decode("#DABFDE"));
		b5.setBackground(Color.decode("#FFDAC1"));
		b6.setBackground(Color.decode("#ECBE7A"));
		b7.setBackground(Color.decode("#98E690"));
		b8.setBackground(Color.decode("#E6B9A1"));
		
		f.setBackground(Color.decode("#C1BBDD"));
		
		f.add(l1);
		f.add(l2);
		f.add(l3);
		f.add(b1);
		f.add(b2);
		f.add(b3);
		f.add(b4);
		f.add(b5);
		f.add(b6);
		f.add(b7);
		f.add(b8);
		f.add(tf);
		f.add(ft);
		f.add(t);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
		b4.addActionListener(this);
		b5.addActionListener(this);
		b6.addActionListener(this);
		b7.addActionListener(this);
		b8.addActionListener(this);
		
		f.setLayout(null);
		f.setTitle("La calculatrice");
		f.setSize(580,450);
		f.setLocation(500,200);
		f.setVisible(true);
	}
	public void actionPerformed(ActionEvent e) {
		
		Long num1=Long.parseLong(tf.getText());
		Long num2=Long.parseLong(ft.getText());
		if(e.getSource()==b1) {
			t.setText(String.valueOf(num1+num2));
		}
		if(e.getSource()==b2) {
			t.setText(String.valueOf(num1-num2));
		}
		if(e.getSource()==b3) {
			t.setText(String.valueOf(num1*num2));
		}
		if(e.getSource()==b4) {
			t.setText(String.valueOf(num1/num2));
		}
		if(e.getSource()==b5) {
			t.setText(String.valueOf(num1*num1));
		}
		if(e.getSource()==b6) {
			t.setText(String.valueOf(num1*num1*num1));
		}
		if(e.getSource()==b7) {
			t.setText(String.valueOf((num1*100)/num2));
		}
		if(e.getSource()==b8) {
			System.exit(0);
		}
		
	}
		
 public static void main(String args[]) {
	 new aevent();
 }
}
