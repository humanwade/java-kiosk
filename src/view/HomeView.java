package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import okiosk.KioskProject;

public class HomeView extends JPanel {

	ImageIcon home1 = new ImageIcon(getClass().getResource("/okiosk/images/home/home1.jpg"));
	ImageIcon home2 = new ImageIcon(getClass().getResource("/okiosk/images/home/home2.png"));

	Image home11 = home1.getImage();
	Image home22 = home2.getImage();

	Image scalehome1 = home11.getScaledInstance(500, 205, Image.SCALE_SMOOTH);
	Image scalehome2 = home22.getScaledInstance(500, 205, Image.SCALE_SMOOTH);

	ImageIcon resizedhome1 = new ImageIcon(scalehome1);
	ImageIcon resizedhome2 = new ImageIcon(scalehome2);

	JButton bottom;
	JLabel top1, top2;

	KioskProject kp;

	public HomeView(KioskProject kp) {
		this.kp = kp;
		addLayout();
		// connectDB();
		
	}

	public void addLayout() {
		JLabel top1 = new JLabel(resizedhome1);
		JLabel top2 = new JLabel(resizedhome2);

		setLayout(new BorderLayout());

		JPanel order = new JPanel();

		order.setLayout(new GridLayout(2, 1));
		order.add(top1);
		order.add(top2);
		add(order);

	}


}
