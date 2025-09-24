package okiosk;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

import chart.MyFrame;
import model.ordermodel;
import model.VO.BurgerVO;
import view.BurgerView;
import view.DrinkView;
import view.EventView;
import view.HomeView;
import view.SetView;
import view.SideView;

public class KioskProject extends JFrame {

	// 메뉴 변수들
	HomeView homeView;
	EventView eventView;
	SetView setView;
	BurgerView burgerView;
	SideView sideView;
	DrinkView drinkView;
	JPanel contentpane;
	JTable tableBurger;
	JScrollPane scrollPane;

	ordermodel model;

	Font font = new Font("Malgun Gothic", Font.BOLD, 12); // Arial 폰트, 볼드체, 크기 16으로 설정

	// logo
	ImageIcon burgurking = new ImageIcon(getClass().getResource("/okiosk/burgurking.png"));
	Image burgurking1 = burgurking.getImage();
	Image scaleburgurking = burgurking1.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
	ImageIcon resizedIconburgurking = new ImageIcon(scaleburgurking);
	JLabel logo = new JLabel(resizedIconburgurking);

	// 이미지 가져오기
	ImageIcon special1 = new ImageIcon(getClass().getResource("/okiosk/special1.png"));
	ImageIcon set1 = new ImageIcon(getClass().getResource("/okiosk/set1.png"));
	ImageIcon burgur1 = new ImageIcon(getClass().getResource("/okiosk/burgur1.png"));
	ImageIcon side1 = new ImageIcon(getClass().getResource("/okiosk/side1.png"));
	ImageIcon beverage1 = new ImageIcon(getClass().getResource("/okiosk/beverage1.png"));
	ImageIcon special2 = new ImageIcon(getClass().getResource("/okiosk/special2.png"));
	ImageIcon set2 = new ImageIcon(getClass().getResource("/okiosk/set2.png"));
	ImageIcon burgur2 = new ImageIcon(getClass().getResource("/okiosk/burgur2.png"));
	ImageIcon side2 = new ImageIcon(getClass().getResource("/okiosk/side2.png"));
	ImageIcon beverage2 = new ImageIcon(getClass().getResource("/okiosk/beverage2.png"));
	ImageIcon home1 = new ImageIcon(getClass().getResource("/okiosk/homebtn.png"));
	ImageIcon tong1 = new ImageIcon(getClass().getResource("/okiosk/tong.png"));

	// 이미지 가공
	Image special11 = special1.getImage();
	Image set11 = set1.getImage();
	Image burgur11 = burgur1.getImage();
	Image side11 = side1.getImage();
	Image beverage11 = beverage1.getImage();
	Image special22 = special2.getImage();
	Image set22 = set2.getImage();
	Image burgur22 = burgur2.getImage();
	Image side22 = side2.getImage();
	Image beverage22 = beverage2.getImage();
	Image home11 = home1.getImage();
	Image tong11 = tong1.getImage();

	// 크기 조절
	Image scalespecial1 = special11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scaleset1 = set11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scaleburgur11 = burgur11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scaleside11 = side11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scalebeverage11 = beverage11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scalespecial22 = special22.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scaleset22 = set22.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scaleburgur22 = burgur22.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scaleside22 = side22.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image scalebeverage22 = beverage22.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image home111 = home11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
	Image tong111 = tong11.getScaledInstance(30, 30, Image.SCALE_SMOOTH);

	// 생성
	ImageIcon resizedIconspecial1 = new ImageIcon(scalespecial1);
	ImageIcon resizedIconset1 = new ImageIcon(scaleset1);
	ImageIcon resizedIconburgur1 = new ImageIcon(scaleburgur11);
	ImageIcon resizedIconside1 = new ImageIcon(scaleside11);
	ImageIcon resizedIconbeverage1 = new ImageIcon(scalebeverage11);
	ImageIcon resizedIconspecial2 = new ImageIcon(scalespecial22);
	ImageIcon resizedIconset2 = new ImageIcon(scaleset22);
	ImageIcon resizedIconburgur2 = new ImageIcon(scaleburgur22);
	ImageIcon resizedIconside2 = new ImageIcon(scaleside22);
	ImageIcon resizedIconbeverage2 = new ImageIcon(scalebeverage22);
	ImageIcon resizedIconhome = new ImageIcon(home111);
	ImageIcon resizedIcontong = new ImageIcon(tong111);

	private JButton event;
	private JButton set;
	private JButton burgur;
	private JButton side;
	private JButton drink;
	private JButton home;

	public ArrayList<ArrayList<Object>> result = new ArrayList<>();
	BurgerTableModel tbModelBurger;

	public void addResult() {
		// PanelA에 있는 화면 JTable(View) / 테이블 모델에 지정
		tbModelBurger.data = result;
		tbModelBurger.fireTableDataChanged();
	}

	public void connectDB() { // DB연결
		try {
			model = new ordermodel();
		} catch (Exception e) {
			System.out.println("DB연결 실패 : " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void order() {
		contentpane.remove(setView);
		contentpane.remove(burgerView);
		contentpane.remove(sideView);
		contentpane.remove(drinkView);
		contentpane.remove(homeView);
		contentpane.add(eventView, BorderLayout.CENTER);

		// 새로운 구성으로 패널 다시 그리기
		contentpane.revalidate();
		contentpane.repaint();

	}

	public KioskProject() {

		// 화면 관리하는 객체 생성
		eventView = new EventView(this);
		setView = new SetView(this);
		burgerView = new BurgerView(this);
		sideView = new SideView(this);
		drinkView = new DrinkView(this);

		connectDB();
		createTable();
		addHomeView();
		addMenuButtons();
		addBottomPanel();

		// 프레임 설정
		setContentPane(contentpane);
		setBounds(500, 200, 500, 750);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setResizable(false);

		addResult();

	}

	// 홈 화면 추가 메소드
	void addHomeView() {
		homeView = new HomeView(this);
		// 메인 패널 생성
		contentpane = new JPanel(new BorderLayout());
		contentpane.add(homeView, BorderLayout.CENTER);
		// 초기화면 설정

	}

	// 상단 메뉴버튼 추가 메소드
	void addMenuButtons() {

		event = new JButton("행사상품", resizedIconspecial2);
		event.setLayout(new BorderLayout());
		event.setVerticalTextPosition(JButton.BOTTOM);
		event.setHorizontalTextPosition(JButton.CENTER);
		event.setBackground(Color.WHITE);
		event.setBorderPainted(false);
		event.setFocusPainted(false);
		event.setContentAreaFilled(false);

		set = new JButton("세트메뉴", resizedIconset2);
		set.setLayout(new BorderLayout());
		set.setVerticalTextPosition(JButton.BOTTOM);
		set.setHorizontalTextPosition(JButton.CENTER);
		set.setBackground(Color.WHITE);
		set.setBorderPainted(false);
		set.setFocusPainted(false);
		set.setContentAreaFilled(false);

		burgur = new JButton("버거메뉴", resizedIconburgur2);
		burgur.setLayout(new BorderLayout());
		burgur.setVerticalTextPosition(JButton.BOTTOM);
		burgur.setHorizontalTextPosition(JButton.CENTER);
		burgur.setBackground(Color.WHITE);
		burgur.setBorderPainted(false);
		burgur.setFocusPainted(false);
		burgur.setContentAreaFilled(false);

		side = new JButton("사이드메뉴", resizedIconside2);
		side.setLayout(new BorderLayout());
		side.setVerticalTextPosition(JButton.BOTTOM);
		side.setHorizontalTextPosition(JButton.CENTER);
		side.setBackground(Color.WHITE);
		side.setBorderPainted(false);
		side.setFocusPainted(false);
		side.setContentAreaFilled(false);

		drink = new JButton("음료메뉴", resizedIconbeverage2);
		drink.setLayout(new BorderLayout());
		drink.setVerticalTextPosition(JButton.BOTTOM);
		drink.setHorizontalTextPosition(JButton.CENTER);
		drink.setBackground(Color.WHITE);
		drink.setBorderPainted(false);
		drink.setFocusPainted(false);
		drink.setContentAreaFilled(false);

		home = new JButton(resizedIconhome);
		home.setLayout(new BorderLayout());
		home.setVerticalTextPosition(JButton.BOTTOM);
		home.setHorizontalTextPosition(JButton.CENTER);
		home.setBackground(Color.WHITE);
		home.setBorderPainted(false);
		home.setFocusPainted(false);
		home.setContentAreaFilled(false);
		home.setActionCommand("home");
		home.setPreferredSize(new Dimension(50, 50));

		JButton stats = new JButton(resizedIcontong);
		stats.setLayout(new BorderLayout());
		stats.setVerticalTextPosition(JButton.BOTTOM);
		stats.setHorizontalTextPosition(JButton.CENTER);
		stats.setBackground(Color.WHITE);
		stats.setBorderPainted(false);
		stats.setFocusPainted(false);
		stats.setContentAreaFilled(false);
		stats.setPreferredSize(new Dimension(50, 50));
		stats.setActionCommand("stats");

		// 메뉴의 버튼에 액션리스너 추가
		ActionListener menu = new MenuActionListener();

		event.addActionListener(menu);
		set.addActionListener(menu);
		burgur.addActionListener(menu);
		side.addActionListener(menu);
		drink.addActionListener(menu);
		home.addActionListener(menu);
		stats.addActionListener(menu);

		// 상단 메뉴버튼 상하로 구분 >> 상단 : 홈/통계 , 하단: 메뉴탭
		JPanel menuTap = new JPanel();
		menuTap.setLayout(new BorderLayout());

		// 상단 메뉴 부분
		JPanel bPanel2 = new JPanel();
		bPanel2.setLayout(new GridLayout(1, 2));
		bPanel2.setBorder(BorderFactory.createEmptyBorder(0, 0, 1, 0));

		// 홈/통계 메뉴 >> 오른쪽 정렬
		JPanel bPanel2_right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
		bPanel2_right.add(home);
		bPanel2_right.add(stats);

		// 로고 부분 >> 왼쪽 정렬
		JPanel bPanel2_left = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
		bPanel2_left.add(logo);

		// 상단 로고 + 통계 붙이기
		bPanel2.add(bPanel2_left);
		bPanel2.add(bPanel2_right);

		// 하단 메뉴 버튼
		JPanel bPanel = new JPanel();
		bPanel.setLayout(new GridLayout(0, 5));
		bPanel.add(event);
		bPanel.add(set);
		bPanel.add(burgur);
		bPanel.add(side);
		bPanel.add(drink);
		bPanel2.setBorder(BorderFactory.createEmptyBorder(0, 0, 1, 0));

		// 메뉴버튼에 상단/하단 붙이기
		menuTap.add(bPanel2, BorderLayout.NORTH); // bPanel2를 BorderLayout.NORTH에 추가하여 상단에 배치
		menuTap.add(bPanel, BorderLayout.CENTER); // bPanel을

		menuTap.setBackground(Color.white);
		bPanel.setBackground(Color.white);
		bPanel2_right.setBackground(Color.white);
		bPanel2_left.setBackground(Color.white);

		contentpane.add(menuTap, BorderLayout.NORTH); // 합쳐진 menuTap을 contetpane의 north 방향에 붙인다
	}

	// ActionListner class
	class MenuActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {

			// 버튼에 따라 화면 변경
			if (e.getActionCommand().equals("행사상품")) {
				contentpane.remove(setView);
				contentpane.remove(burgerView);
				contentpane.remove(sideView);
				contentpane.remove(drinkView);
				contentpane.remove(homeView);
				event.setIcon(resizedIconspecial1);
				set.setIcon(resizedIconset2);
				burgur.setIcon(resizedIconburgur2);
				side.setIcon(resizedIconside2);
				drink.setIcon(resizedIconbeverage2);
				contentpane.add(eventView, BorderLayout.CENTER);
			} else if (e.getActionCommand().equals("세트메뉴")) {
				contentpane.remove(eventView);
				contentpane.remove(burgerView);
				contentpane.remove(sideView);
				contentpane.remove(drinkView);
				contentpane.remove(homeView);
				set.setIcon(resizedIconset1);
				event.setIcon(resizedIconspecial2);
				burgur.setIcon(resizedIconburgur2);
				side.setIcon(resizedIconside2);
				drink.setIcon(resizedIconbeverage2);
				contentpane.add(setView, BorderLayout.CENTER);
			} else if (e.getActionCommand().equals("버거메뉴")) {
				contentpane.remove(setView);
				contentpane.remove(eventView);
				contentpane.remove(sideView);
				contentpane.remove(drinkView);
				contentpane.remove(homeView);
				burgur.setIcon(resizedIconburgur1);
				set.setIcon(resizedIconset2);
				event.setIcon(resizedIconspecial2);
				side.setIcon(resizedIconside2);
				drink.setIcon(resizedIconbeverage2);
				contentpane.add(burgerView, BorderLayout.CENTER);
			} else if (e.getActionCommand().equals("사이드메뉴")) {
				contentpane.remove(setView);
				contentpane.remove(eventView);
				contentpane.remove(burgerView);
				contentpane.remove(drinkView);
				contentpane.remove(homeView);
				side.setIcon(resizedIconside1);
				burgur.setIcon(resizedIconburgur2);
				set.setIcon(resizedIconset2);
				event.setIcon(resizedIconspecial2);
				drink.setIcon(resizedIconbeverage2);
				contentpane.add(sideView, BorderLayout.CENTER);
			} else if (e.getActionCommand().equals("음료메뉴")) {
				contentpane.remove(setView);
				contentpane.remove(eventView);
				contentpane.remove(burgerView);
				contentpane.remove(sideView);
				contentpane.remove(homeView);
				drink.setIcon(resizedIconbeverage1);
				side.setIcon(resizedIconside2);
				burgur.setIcon(resizedIconburgur2);
				set.setIcon(resizedIconset2);
				event.setIcon(resizedIconspecial2);
				contentpane.add(drinkView, BorderLayout.CENTER);
			} else if (e.getActionCommand().equals("home")) {
				contentpane.remove(setView);
				contentpane.remove(eventView);
				contentpane.remove(burgerView);
				contentpane.remove(sideView);
				contentpane.remove(drinkView);
				drink.setIcon(resizedIconbeverage2);
				side.setIcon(resizedIconside2);
				burgur.setIcon(resizedIconburgur2);
				set.setIcon(resizedIconset2);
				event.setIcon(resizedIconspecial2);
				contentpane.add(homeView, BorderLayout.CENTER);

			} else if (e.getActionCommand().equals("stats")) {
				new MyFrame();
			}

			// 새로운 구성으로 패널 다시 그리기
			contentpane.revalidate();
			contentpane.repaint();

		}

	}

	// 하단 버튼 패널 메소드
	void addBottomPanel() {
		// 하단 버튼 생성
		JButton b4 = new JButton("전체취소");
		JButton b2 = new JButton("(미구현)");
		JButton b3 = new JButton("결제하기");

		// 각 버튼의 크기를 개별적으로 설정
		b4.setPreferredSize(new Dimension(100, 20));
		b2.setPreferredSize(new Dimension(100, 60));
		b3.setPreferredSize(new Dimension(100, 60));

		b4.setBackground(new Color(184, 175, 166));
		b2.setBackground(new Color(232, 207, 127));
		b3.setBackground(new Color(232, 207, 127));

		// 하단 패널 설정
		JPanel bSouth = new JPanel(new BorderLayout());

		// 좌하단 테이블 패널 설정 >> center 출력
		JPanel bSouth_left = new JPanel();
		bSouth.add(scrollPane, BorderLayout.CENTER);

		// 우하단 버튼 패널 설정 >> 오른쪽 세로방향 출력
		JPanel bSouth_right = new JPanel(new BorderLayout());

		// 전체 취소 버튼을 상단에 배치하고 주변에 색상 지정
		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		topPanel.setBackground(new Color(46, 41, 37)); // 전체 취소 버튼 주변 패널 색상을 파란색으로 설정
		topPanel.setBorder(BorderFactory.createEmptyBorder(1, 10, 1, 10)); // 주변 여백 지정
		topPanel.add(b4);
		bSouth_right.add(topPanel, BorderLayout.NORTH);

		// 쿠폰사용, 결제하기 버튼을 중앙에 배치
		JPanel centerPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.insets = new Insets(10, 0, 0, 0); // 버튼 위쪽 간격 조절
		centerPanel.setBackground(new Color(46, 41, 37)); // 쿠폰사용과 결제하기 버튼 패널 색상을 파란색으로 설정
		centerPanel.add(b2, gbc);

		gbc.gridy = 1;
		gbc.insets = new Insets(10, 0, 10, 0); // 쿠폰사용과 결제하기 버튼 사이의 간격 조절
		centerPanel.add(b3, gbc);

		bSouth_right.add(centerPanel, BorderLayout.CENTER);

		bSouth.add(bSouth_right, BorderLayout.EAST);

		// contentpane에 하단 패널 추가
		contentpane.add(bSouth, BorderLayout.SOUTH);

		b4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int rowCount = tbModelBurger.getRowCount();
				if (rowCount > 0) {
					tbModelBurger.data.clear();
					tbModelBurger.fireTableDataChanged();
				} else {
					JOptionPane.showMessageDialog(null, "삭제할 메뉴가 없습니다.");
				}
			}
		});

		b3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int option = JOptionPane.showConfirmDialog(null, "결제하시겠습니까?", "결제 확인", JOptionPane.YES_NO_OPTION);

				if (option == JOptionPane.YES_OPTION) {
					JOptionPane.showMessageDialog(null, "결제 완료");
					try {
						for (ArrayList<Object> rowData : tbModelBurger.data) {
							BurgerVO vo = new BurgerVO();
							vo.setpName((String) rowData.get(0));
							vo.settAmount((int) rowData.get(1));
							vo.setPrice((int) rowData.get(2));

							model.insertorder(vo);

						}
					} catch (Exception ex) {
						ex.printStackTrace();
					}
					tbModelBurger.data.clear();
					tbModelBurger.fireTableDataChanged();
				} else {
					JOptionPane.showMessageDialog(null, "결제 취소");
				}
			}
		});

		b2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			}
		});

	}

	// 테이블 생성
	void createTable() {

		tbModelBurger = new BurgerTableModel();
		tableBurger = new JTable(tbModelBurger);
		scrollPane = new JScrollPane(tableBurger);

		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		scrollPane.setPreferredSize(new Dimension(500, 150));
		tableBurger.setRowHeight(30);
		tableBurger.setGridColor(new Color(46, 41, 37));
		tableBurger.setBackground(new Color(46, 41, 37));
		tableBurger.setForeground(new Color(232, 207, 127));
		tableBurger.getColumnModel().getColumn(1).setCellRenderer(new RightAlignRenderer()); // "수량(개)" 열 우측 정렬
		tableBurger.getColumnModel().getColumn(2).setCellRenderer(new RightAlignRenderer()); // "금액(원)" 열 우측 정렬

		// 컬럼 색 변경을 위한 TableCellRenderer 설정
		JTableHeader header = tableBurger.getTableHeader();
		Dimension dim = header.getPreferredSize();
		dim.height = 30; // 헤더의 높이를 조절합니다.
		header.setPreferredSize(dim);
		header.setResizingAllowed(false);
		header.setReorderingAllowed(false);

		TableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				JLabel headerLabel = new JLabel();
				headerLabel.setOpaque(true);
				headerLabel.setBackground(Color.BLACK);
				headerLabel.setForeground(Color.WHITE);
				headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
				headerLabel.setFont(new Font("Malgun Gothic", Font.BOLD, 12));

				if (column == 1) { // 수량(개) 열에 대한 합계 출력
					int sum = tbModelBurger.getColumnSum(1); // 열의 합계 계산
					headerLabel.setText("수량(개)" + "            " + sum); // 합계를 표시
				} else if (column == 2) { // 금액(원) 열에 대한 합계 출력
					int sum = tbModelBurger.getColumnSum(2); // 열의 합계 계산
					headerLabel.setText("금액(원)" + "  " + sum); // 합계를 표시
				} else {
					headerLabel.setText(value != null ? value.toString() : "");
				}
				return headerLabel;
			}
		};

		tbModelBurger.addTableModelListener(new TableModelListener() {
			@Override
			public void tableChanged(TableModelEvent e) {
				// 테이블 모델이 변경될 때마다 헤더를 다시 그림
				tableBurger.getTableHeader().repaint();
			}
		});
		tableBurger.getTableHeader().setDefaultRenderer(headerRenderer);
		getContentPane().add(scrollPane, BorderLayout.CENTER);
	}

	class RightAlignRenderer extends DefaultTableCellRenderer {
		public RightAlignRenderer() {
			super();
			setHorizontalAlignment(SwingConstants.RIGHT); // 셀을 우측 정렬
		}
	}

	// 화면에 테이블 붙이는 메소드
	class BurgerTableModel extends AbstractTableModel {

		ArrayList<ArrayList<Object>> data = new ArrayList<>();
		String[] columnNames = { "주문내역", "수량", "금액" };

		public int getColumnCount() {
			return columnNames.length;
		}

		public int getRowCount() {
			return data.size();
		}

		public int getColumnSum(int col) {
			int sum = 0;
			for (ArrayList<Object> row : data) {
				sum += Integer.parseInt(row.get(col).toString());
			}
			return sum;
		}

		public Object getValueAt(int row, int col) {

			ArrayList<Object> rowData = data.get(row);
			return rowData.get(col);

		}

		public String getColumnName(int col) {
			return columnNames[col];
		}

		public void clearData() {
			data.clear();
		}

	}

	public static void main(String[] args) {

		new KioskProject();

	}

}
