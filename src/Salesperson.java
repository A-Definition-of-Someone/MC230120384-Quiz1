import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Iterator;

class SharedSize{
    public static Dimension ReferenceSize = new Dimension();
}

public class Salesperson extends JPanel{
    
    JScrollPane SP;

    Salesperson(Dimension Size){
        setLayout(new BorderLayout());
        SharedSize.ReferenceSize.height = Size.height;
        SharedSize.ReferenceSize.width = Size.width;
        ItemsContainer IC = new ItemsContainer();
        setSize(SharedSize.ReferenceSize);
        setPreferredSize(SharedSize.ReferenceSize);
        SP = new JScrollPane(IC);
        add(SP, BorderLayout.CENTER);
        setVisible(true);
    }
}

class ItemsContainer extends JPanel{
   private ListenableArrayList itemList = SharedData.itemDatas;
   private Dimension ContainerSize = new Dimension();
    ItemsContainer(){
        ContainerSize.height =(int)(SharedSize.ReferenceSize.height * 1.6);
        System.out.println("Salesperson height 2 : " + SharedSize.ReferenceSize.height);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setBackground(new Color(199,213, 233));
        setSize(ContainerSize);
        setPreferredSize(ContainerSize);
        SwingUtilities.invokeLater(run());
    }

    Runnable run(){
        return new Runnable() {

            @Override
            public void run() {
                Iterator<ItemData> loop = itemList.iterator();
                Dimension Size = SharedSize.ReferenceSize;
                Size.width = (int)(Size.getWidth() * 30 / 100);
                Size.height = (int)(Size.getHeight() * 80 / 100);
                while (loop.hasNext()) {
                    ItemData itemData = loop.next();
                    SalesItem item = new SalesItem(Size, itemData.get_itemEmoji(), itemData.get_itemName(), itemData.get_itemPrice(), itemData.get_itemStock(), itemData.get_itemDesc());
                    add(item);
                
                }
            }
            
        };
    }
}

class SalesItem extends JPanel{
    private JLabel itemPicture = new JLabel();
    private JLabel itemName = new JLabel();
    private JLabel itemPrice = new JLabel();
    private itemStockLabel itemStock;
    private JLabel itemDesc = new JLabel();
    private UpDownContainer upDownContainer;
    private String name;

    SalesItem(Dimension Size, String itemEmoji, String itemName, Double itemPrice, Integer itemStock, String itemDesc){
        setOpaque(false);
        setPreferredSize(Size);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.itemStock = new itemStockLabel("Stock: " + itemStock, itemName);
        this.upDownContainer = new UpDownContainer(itemName);
        this.itemPicture.setAlignmentX(CENTER_ALIGNMENT);
        this.itemName.setAlignmentX(CENTER_ALIGNMENT);
        this.itemPrice.setAlignmentX(CENTER_ALIGNMENT);
        this.itemStock.setAlignmentX(CENTER_ALIGNMENT);
        this.itemDesc.setAlignmentX(CENTER_ALIGNMENT);
        upDownContainer.setAlignmentX(CENTER_ALIGNMENT);
        this.itemDesc.setHorizontalAlignment(SwingConstants.CENTER);

        //Set Font
        Font old = this.itemPicture.getFont();
        Font type1 = new Font(old.getName(), Font.BOLD, (int)(old.getSize() * 10));
        Font type2 = new Font(old.getName(), Font.BOLD, (int)(old.getSize() * 2));
        this.itemPicture.setFont(type1);
        this.itemName.setFont(type2);
        this.itemPrice.setFont(type2);
        this.itemStock.setFont(type2);

        //Use Data provided
        this.itemPicture.setText(itemEmoji);
        this.itemName.setText(itemName);
        this.itemPrice.setText("MYR " + String.format("%.2f", itemPrice));
        this.itemDesc.setText("<html>" + "<div style = \" text-align: center; \">" + itemDesc + "</div>" + "</html>");
        this.name = itemName;

        this.itemDesc.setPreferredSize(new Dimension(this.itemDesc.getWidth(), 100));
        

        add(this.itemPicture);
        add(this.itemName);
        add(this.itemPrice);
        add(this.itemStock);
        add(this.itemDesc);
        add(Box.createVerticalGlue());
        add(this.upDownContainer);
        add(Box.createVerticalGlue());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D betterG = (Graphics2D)g;
        betterG.setColor(new Color(245,245,220));
        betterG.fillRoundRect(0, 0, getWidth(), getHeight(), 50, 50);
    }
}

class UpDownContainer extends JPanel{
    private ListenableArrayList itemList = SharedData.itemDatas;
    ItemData ID;
    BtnStockIncrmement IncrementStock;
    BtnStockDecrement DecrementStock;
    Dimension Size = new Dimension();
    UpDownContainer(String itemName){
        setLayout(new GridLayout());
        
        for (int index = 0; index < itemList.size(); index++) {
            ItemData temp = itemList.get(index);
            if(temp.get_itemName().equals(itemName)){
                ID = temp;
                break;
            }
        }
        IncrementStock  = new BtnStockIncrmement("➕", ID);
        DecrementStock = new BtnStockDecrement("➖", ID);

        //Size.width = (int)(SharedSize.ReferenceSize.getWidth() * 5 / 100);
        //Size.height = IncrementStock.getSize().height;
        
        //setSize(Size);
        //setPreferredSize(Size);
        

        add(IncrementStock);
        add(DecrementStock);
    }
}

class BtnStockIncrmement extends JButton implements ActionListener{
    
    ItemData ID;
    BtnStockIncrmement(String text,ItemData ID){
        super(text);
        this.ID = ID;
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ID.increment_itemStock();
    }
    
}
class BtnStockDecrement extends JButton implements ActionListener{

    ItemData ID;
    BtnStockDecrement(String text, ItemData ID){
        super(text);
        this.ID = ID;
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ID.decrement_itemStock();
    }
    
}
