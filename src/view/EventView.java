package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import model.ordermodel;
import okiosk.KioskProject;

public class EventView extends JPanel {
	JButton b1, b2, b3, b4;

	ImageIcon b11 = new ImageIcon(getClass().getResource("/okiosk/images/event/event1.png"));
	ImageIcon b22 = new ImageIcon(getClass().getResource("/okiosk/images/event/event2.jpg"));
	ImageIcon b33 = new ImageIcon(getClass().getResource("/okiosk/images/event/event3.png"));
	ImageIcon b44 = new ImageIcon(getClass().getResource("/okiosk/images/event/event4.png"));

	Image b111 = b11.getImage();
	Image b222 = b22.getImage();
	Image b333 = b33.getImage();
	Image b444 = b44.getImage();

	Image scaleb111 = b111.getScaledInstance(500, 100, Image.SCALE_SMOOTH);
	Image scaleb222 = b222.getScaledInstance(500, 100, Image.SCALE_SMOOTH);
	Image scaleb333 = b333.getScaledInstance(500, 100, Image.SCALE_SMOOTH);
	Image scaleb444 = b444.getScaledInstance(500, 100, Image.SCALE_SMOOTH);

	ImageIcon resizedIconb1 = new ImageIcon(scaleb111);
	ImageIcon resizedIconb2 = new ImageIcon(scaleb222);
	ImageIcon resizedIconb3 = new ImageIcon(scaleb333);
	ImageIcon resizedIconb4 = new ImageIcon(scaleb444);

	JButton[] btMenu = new JButton[4];

	ordermodel model;

	ArrayList menu = new ArrayList();
	ArrayList price = new ArrayList();
	ArrayList list;
	
	int[] su = { 0, 0, 0, 0, 0, 0, 0, 0, 0 };
	
	KioskProject kp;

	public EventView(KioskProject kp) {
		this.kp = kp;
		connectDB();
		addLayout();
		eventProc();
	}
	
	public void connectDB() { // DB연결
		try {
			model = new ordermodel();
			list = model.selectEvent();
			
			for(int i = 0; i < list.size(); i++) {  // 행 row
				ArrayList temp = (ArrayList)list.get(i);
				menu.add(temp.get(0));
				price.add(temp.get(1));
			}
		} catch (Exception e) {
			System.out.println("행사관리 : " + e.getMessage());
			e.printStackTrace();
		}
	}

	void addLayout() {
        setLayout(new BorderLayout());
        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new GridLayout(4, 1));
    
        // 이미지를 가진 JButton을 생성하여 중간 패널에 추가
        for (int i = 0; i < list.size(); i++) {
            btMenu[i] = new JButton();
            switch (i) {
                case 0:
                    btMenu[i].setIcon(resizedIconb1);
                    break;
                case 1:
                    btMenu[i].setIcon(resizedIconb2);
                    break;
                case 2:
                    btMenu[i].setIcon(resizedIconb3);
                    break;
                case 3:
                    btMenu[i].setIcon(resizedIconb4);
                    break;

            }
            middlePanel.add(btMenu[i]);
        }
    
        add(middlePanel);
    }

	void eventProc() {
		for (int i = 0; i < btMenu.length; i++) {
			if (btMenu[i] == null) continue; // null이면 건너뜀!
			
			int st = i;
			btMenu[i].addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					// 기존에 추가된 상품인지 확인
					boolean found = false;
					for (ArrayList item : kp.result) {
						if (item.get(0).equals(menu.get(st))) {
							int quantity = (int) item.get(1);
							item.set(1, quantity + 1);
							found = true;
							break;
						}
					}
					if (!found) {
						su[st]++;
						ArrayList temp = new ArrayList();
						temp.add(menu.get(st));
						temp.add(su[st]);
						temp.add(price.get(st));
						kp.result.add(temp);
					}
					kp.addResult();
				}
			});
		}
	} // end eventProc()

}
