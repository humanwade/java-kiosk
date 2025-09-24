package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.ordermodel;
import okiosk.KioskProject;

public class SetView extends JPanel {

    ImageIcon a = new ImageIcon(getClass().getResource("/okiosk/images/set/a.png"));
    ImageIcon b = new ImageIcon(getClass().getResource("/okiosk/images/set/b.png"));
    ImageIcon c = new ImageIcon(getClass().getResource("/okiosk/images/set/c.png"));
    ImageIcon d = new ImageIcon(getClass().getResource("/okiosk/images/set/d.png"));
    ImageIcon e = new ImageIcon(getClass().getResource("/okiosk/images/set/e.png"));
    ImageIcon f = new ImageIcon(getClass().getResource("/okiosk/images/set/f.png"));
    ImageIcon g = new ImageIcon(getClass().getResource("/okiosk/images/set/g.png"));
    ImageIcon h = new ImageIcon(getClass().getResource("/okiosk/images/set/h.png"));
    ImageIcon i = new ImageIcon(getClass().getResource("/okiosk/images/set/i.png"));

    Image a1 = a.getImage();
    Image b1 = b.getImage();
    Image c1 = c.getImage();
    Image d1 = d.getImage();
    Image e1 = e.getImage();
    Image f1 = f.getImage();
    Image g1 = g.getImage();
    Image h1 = h.getImage();
    Image i1 = i.getImage();

    Image scalea1 = a1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scaleb1 = b1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scalec1 = c1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scaled1 = e1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scalee1 = f1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scalef1 = f1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scaleg1 = g1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scaleh1 = h1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
    Image scalei1 = i1.getScaledInstance(150, 150, Image.SCALE_SMOOTH);

    ImageIcon resizedIcona = new ImageIcon(scalea1);
    ImageIcon resizedIconb = new ImageIcon(scaleb1);
    ImageIcon resizedIconc = new ImageIcon(scalec1);
    ImageIcon resizedIcond = new ImageIcon(scaled1);
    ImageIcon resizedIcone = new ImageIcon(scalee1);
    ImageIcon resizedIconf = new ImageIcon(scalef1);
    ImageIcon resizedIcong = new ImageIcon(scaleg1);
    ImageIcon resizedIconh = new ImageIcon(scaleh1);
    ImageIcon resizedIconi = new ImageIcon(scalei1);

    JLabel[] lblMenu = new JLabel[9];

    JButton[] btMenu = new JButton[9];
    ordermodel model;

    ArrayList menu = new ArrayList();
    ArrayList price = new ArrayList();
    ArrayList list;

    int[] su = { 0, 0, 0, 0, 0, 0, 0, 0, 0 };

    KioskProject kp;

    public SetView(KioskProject kp) {
        this.kp = kp;
        connectDB();
        addLayout();
        eventProc();
    }

    public void connectDB() { // DB연결
        try {
            model = new ordermodel();
            list = model.selectSet();

            for (int i = 0; i < list.size(); i++) { // 행 row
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
        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new GridLayout(0, 3));

        // 이미지를 가진 JButton을 생성하여 중간 패널에 추가
        for (int i = 0; i < list.size(); i++) {
            btMenu[i] = new JButton();
            switch (i) {
                case 0:
                    btMenu[i].setIcon(resizedIcona);
                    break;
                case 1:
                    btMenu[i].setIcon(resizedIconb);
                    break;
                case 2:
                    btMenu[i].setIcon(resizedIconc);
                    break;
                case 3:
                    btMenu[i].setIcon(resizedIcond);
                    break;
                case 4:
                    btMenu[i].setIcon(resizedIcone);
                    break;
                case 5:
                    btMenu[i].setIcon(resizedIconf);
                    break;
                case 6:
                    btMenu[i].setIcon(resizedIcong);
                    break;
                case 7:
                    btMenu[i].setIcon(resizedIconh);
                    break;
                case 8:
                    btMenu[i].setIcon(resizedIconi);
                    break;
            }
            middlePanel.add(btMenu[i]);
        }

        add(middlePanel);
    }

    void eventProc() {
        try {
            for (int i = 0; i < btMenu.length; i++) {
                if (btMenu[i] == null) continue; // ✅ null 방지
                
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
            System.out.println("이벤트 연결 실패 : " + e.getMessage());
            e.printStackTrace();
        }
    } // end eventProc()

}
