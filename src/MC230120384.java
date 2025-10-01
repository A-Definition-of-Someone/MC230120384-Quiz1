import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
public class MC230120384 {
    public static void main(String[] args) throws Exception {
        Dimension ScreenSize = Toolkit.getDefaultToolkit().getScreenSize();
        ScreenSize.width = (int)(ScreenSize.getWidth() / 2);
        ScreenSize.height = (int)(ScreenSize.getHeight() / 2);
    
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Kedai Tangkap Muat");
            frame.setPreferredSize(ScreenSize);
            frame.setLayout(new BorderLayout());
            frame.pack();

            //Set up Data
            SharedData.itemDatas.add(
                new ItemData("🍨",
                "Ice Cream Special" , 
                20.40, 
                3, 
                "Delicious Ice Cream imported from Europe!"));
            SharedData.itemDatas.add(
                new ItemData(
                    "🍱",
                    "Japan Bento", 
                    200.20, 
                    10, 
                    "100% guaranteed fresh from Japan!"));
            SharedData.itemDatas.add(
                new ItemData(
                    "🍜",
                    "Japan Ramen", 
                    10.40, 
                    2, 
                    "Imported from Norway with ingredients from Japan!"));
            SharedData.itemDatas.add(
                new ItemData(
                    "🍝",
                    "Italiano Spagehtto", 
                    30.10, 
                    2, 
                    "Italian Spaghetti with 20 imported herbs and spices"));

            //Define JTabbedPane
            jtabbedpane tabbedpane = new jtabbedpane();
            tabbedpane.addTab("Customer", new Customer(frame.getSize()));
            tabbedpane.addTab("Salesperson", new Salesperson(frame.getSize()));

            frame.add(tabbedpane, BorderLayout.CENTER);

            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setVisible(true);
            
        });
    }
}

class jtabbedpane extends JTabbedPane{
    public void addTab(String title, Customer cust) {
        super.addTab(title, cust);
        cust.After_Init();
    }
    public void addTab(String title, Salesperson sp){
        super.addTab(title, sp);
    }
}

