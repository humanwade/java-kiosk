import javax.swing.JFrame;

import view.BurgerView;

public class TestImage {
    public static void main(String[] args) {
        JFrame f = new JFrame("버거 테스트");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(600, 600);

        // 임시 KioskProject 객체 없이 null로 테스트
        BurgerView burgerView = new BurgerView(null); 
        f.add(burgerView);

        f.setVisible(true);
    }
}
