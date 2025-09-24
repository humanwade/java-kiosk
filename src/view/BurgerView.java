// 수정된 BurgerView.java - 이미지 로딩 방식 통일 및 안정화

package view;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import model.ordermodel;
import okiosk.KioskProject;

public class BurgerView extends JPanel {

    JButton[] btMenu = new JButton[9];
	ordermodel model;
	ArrayList menu = new ArrayList();
	ArrayList price = new ArrayList();
	ArrayList list;
	int[] su = { 0, 0, 0, 0, 0, 0, 0, 0, 0 };
	KioskProject kp;

    public BurgerView(KioskProject kp) {
        this.kp = kp;
		connectDB();
		addLayout();
		eventProc();
    }

	public void connectDB() {
		try {
			model = new ordermodel();
			list = model.selectBurger();
			for (int i = 0; i < list.size(); i++) {
				ArrayList temp = (ArrayList) list.get(i);
				menu.add(temp.get(0));
				price.add(temp.get(1));
			}
		} catch (Exception e) {
			System.out.println("버거관리 : " + e.getMessage());
			e.printStackTrace();
		}
	}

    void addLayout() {
        setLayout(new BorderLayout());
        JPanel middlePanel = new JPanel(new GridLayout(0, 3));

        String[] imagePaths = {
            "/okiosk/images/burgur/a.png",
            "/okiosk/images/burgur/b.png",
            "/okiosk/images/burgur/c.png",
            "/okiosk/images/burgur/d.png",
            "/okiosk/images/burgur/e.png",
            "/okiosk/images/burgur/f.png",
            "/okiosk/images/burgur/g.png",
            "/okiosk/images/burgur/h.png",
            "/okiosk/images/burgur/i.png"
        };

        for (int i = 0; i < list.size(); i++) {
            btMenu[i] = new JButton();
            ImageIcon rawIcon = new ImageIcon(BurgerView.class.getResource(imagePaths[i]));
            Image scaled = rawIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            btMenu[i].setIcon(new ImageIcon(scaled));
            middlePanel.add(btMenu[i]);
        }
        add(middlePanel);
    }

    void eventProc() {
        try {
            for (int i = 0; i < btMenu.length; i++) {
                if (btMenu[i] == null) continue;
                int st = i;
                btMenu[i].addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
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
        } catch (Exception e) {
            System.out.println("검색 실패 : " + e.getMessage());
            e.printStackTrace();
        }
    }
} // end of BurgerView