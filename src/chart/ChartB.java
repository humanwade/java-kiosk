package chart;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.CategoryItemLabelGenerator;
import org.jfree.chart.labels.ItemLabelAnchor;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.DatasetRenderingOrder;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.title.TextTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.chart.ui.TextAnchor; // JFreeChart 1.5.x에도 있음 (단, 일부 버전에서는 ui 패키지가 fastutil 등으로 대체됨)

public class ChartB {
    public JFreeChart getChart() {
        
        // 데이터 생성
        DefaultCategoryDataset dataset = new DefaultCategoryDataset(); 
 
        //------------------------------------------------------------------
        // 데이터 입력 ( 값, 범례, 카테고리 )
        Database db = new Database();
        ArrayList<ArrayList> data = db.getData();
        for (ArrayList temp : data) {
            int value = (Integer) temp.get(0);
            String cate = (String) temp.get(1);
            dataset.addValue(value, "메뉴별", cate);
        }
        System.out.println(data);
        //------------------------------------------------------------------
        
        // 렌더링 생성 및 세팅
        final BarRenderer renderer = new BarRenderer();
     
        // 공통 옵션 정의
        final CategoryItemLabelGenerator generator = new StandardCategoryItemLabelGenerator();
        
        // ✅ 최신 버전 호환: ItemLabelPosition 생성자 단순화
        final ItemLabelPosition p_center = new ItemLabelPosition(
        	    ItemLabelAnchor.CENTER, TextAnchor.CENTER
        	);

        	final ItemLabelPosition p_below = new ItemLabelPosition(
        	    ItemLabelAnchor.OUTSIDE6, TextAnchor.TOP_LEFT
        	);
        
        Font f = new Font("Gulim", Font.BOLD, 14);
        Font axisF = new Font("Gulim", Font.PLAIN, 14);
       
        // 렌더링 세팅
        renderer.setDefaultItemLabelGenerator(generator);
        renderer.setDefaultItemLabelsVisible(true);
        renderer.setDefaultPositiveItemLabelPosition(p_center);
        renderer.setDefaultItemLabelFont(f);
        renderer.setSeriesPaint(0, new Color(0, 162, 255));
 
        // plot 생성
        final CategoryPlot plot = new CategoryPlot();
       
        // plot 에 데이터 적재
        plot.setDataset(dataset);
        plot.setRenderer(renderer);
 
        // plot 기본 설정
        plot.setOrientation(PlotOrientation.VERTICAL);  // 그래프 표시 방향
        plot.setRangeGridlinesVisible(true);            // X축 가이드 라인
        plot.setDomainGridlinesVisible(true);           // Y축 가이드 라인
 
        // 렌더링 순서 정의
        plot.setDatasetRenderingOrder(DatasetRenderingOrder.FORWARD);
       
        // X축 세팅
        CategoryAxis domainAxis = new CategoryAxis();
        domainAxis.setTickLabelFont(axisF);
        domainAxis.setCategoryLabelPositions(CategoryLabelPositions.STANDARD);
        plot.setDomainAxis(domainAxis);
 
        // Y축 세팅
        NumberAxis rangeAxis = new NumberAxis();
        rangeAxis.setTickLabelFont(axisF);
        plot.setRangeAxis(rangeAxis);
       
        // 최종 차트 생성
        final JFreeChart chart = new JFreeChart(plot);
        chart.setTitle("버거 차트");
        
        TextTitle subtitle = new TextTitle("메뉴별 판매 현황", new Font("SansSerif", Font.PLAIN, 9));
        subtitle.setHorizontalAlignment(TextTitle.DEFAULT_HORIZONTAL_ALIGNMENT); // 최신 버전 호환
        chart.addSubtitle(subtitle);  

        return chart;
    }
}
