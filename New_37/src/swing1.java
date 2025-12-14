import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class swing1 {

	public static void main(String[] args) {

		JFrame jFrame = new JFrame("Merhaba bir tanem :):):)");
		
		jFrame.setSize(1000,600);
		jFrame.setLocation(250,100);
		
		// text ve button islemleri icin bu fonksiyonu cagirmamiz gerekiyor
		jFrame.getContentPane().setLayout(new FlowLayout());
		
		// textfield kullanabilmek icin gerekli fonksiyon
		JTextField text1 = new JTextField(10);
		// button kullanabilmek icin gerekli fonksiyon
		JButton button1 = new JButton("Let's see what will happen :):):)");
		// label kullanabilmek icin gerekli fonksiyon
		JLabel label1 = new JLabel();
		label1.setText("Write the magical 3 words : ");
		JLabel label2 = new JLabel();
		
		// frameleri cagiriyoruz
		jFrame.getContentPane().add(label1);
		jFrame.getContentPane().add(text1);
		jFrame.getContentPane().add(button1);
		System.out.println("\n");
		jFrame.getContentPane().add(label2);
		
		button1.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				
				label2.setText("Hmm let me check Ouwhh yeahhhh that is trueee!!! And I LOVE YOU SO MUCH MOREEEEEE :):):)");
				
			}
		});
		
		// acilan pencerenin carpi islemine tikladiginda programin sonlanmasini saglar
		jFrame.setDefaultCloseOperation(jFrame.EXIT_ON_CLOSE);
		// acilan pencereyi buyutme veya kucultme gibi islemler yapilmasina engel olur
		jFrame.setResizable(false);
		// frame in ekranda görünmesini saglar
		jFrame.setVisible(true);
	}

}
