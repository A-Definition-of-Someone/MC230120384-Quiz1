import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;


interface genericFunc {
    void After_Init();
}

public class Customer extends JPanel implements genericFunc {
    Customer(Dimension Size){
        setSize(Size);
        setLayout(new BorderLayout());
    }

    @Override
    public void After_Init() {
        System.out.println("Customer Height: " + getHeight());
        Navbar navbar = new Navbar(new Dimension(getWidth(), (int)(getHeight() * 6 / 100)));
        add(navbar, BorderLayout.PAGE_START);
        
        Item_Container items = new Item_Container(new Dimension((int)(getWidth() * 95 / 100), (int)(getHeight() * 85 / 100)));
        
        JScrollPane SP = new JScrollPane(items);
        //SP.setPreferredSize(new Dimension(50, getHeight()));
        SP.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        SP.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(SP, BorderLayout.CENTER);
        
    }
    
    
}

class Navbar extends JPanel{
    private JLabel StoreName = new JLabel("Paid Shipping!");
    private JLabel SearchEmoji = new JLabel("🔍");
    private JTextField SearchBar = new JTextField();
    private Basket Cart;
    Navbar(Dimension Size){
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        setSize(Size);
        setBackground(new Color(100, 149, 237)); //CornflowerBlue
        StoreName.setForeground(Color.WHITE);

        Dimension ScreenSize = Toolkit.getDefaultToolkit().getScreenSize();
        ScreenSize.width = (int)(ScreenSize.getWidth() / 2);
        ScreenSize.height = (int)(ScreenSize.getHeight() / 2);
        Cart = new Basket(ScreenSize, "🛒");

        System.out.println("Navbar Height: " + getHeight());
        SearchBar.setPreferredSize(new Dimension(getWidth() * 75 / 100, getHeight()));

        //Set Font Weight
        Font font = StoreName.getFont();
        Font newFont = new Font(font.getName(), Font.BOLD, (int)(font.getSize() * 1.3));
        StoreName.setFont(newFont);
        SearchEmoji.setFont(newFont);

        //Add Event Listeners
        SearchBar.getDocument().addDocumentListener(new TypingListener(SearchBar));
        
        //Navbar add items
        add(StoreName);
        add(SearchEmoji);
        add(SearchBar);
        add(Cart);
    }
    
}

class Item_Container extends JPanel{
    Item_Container(Dimension Size){
        Dimension Size2 = new Dimension(Size.width, (int)(Size.height * 1.7));
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        setPreferredSize(Size2);
        setSize(Size);
        setBackground(new Color(199,213, 233));

        System.out.println("Item Container Height: " + getHeight());
        Size = new Dimension((int)(getWidth() * 30 / 100), (int)(getHeight() * 80 / 100));
        Iterator<ItemData> loop = SharedData.itemDatas.iterator();
        while (loop.hasNext()) {
            ItemData itemData = loop.next();
            Item item = new Item(Size, itemData.get_itemEmoji(), itemData.get_itemName(), itemData.get_itemPrice(), itemData.get_itemStock(), itemData.get_itemDesc());
            itemData.setItem(item);
            add(item);
        }

        
    }

}

class Item extends JPanel{
    private JLabel itemPicture = new JLabel();
    private JLabel itemName = new JLabel();
    private JLabel itemPrice = new JLabel();
    private itemStockLabel itemStock;
    private JLabel itemDesc = new JLabel();
    private AddtoCart addtoCart = new AddtoCart("Add to Cart");
    private String name;

    Item(Dimension Size, String itemEmoji, String itemName, Double itemPrice, Integer itemStock, String itemDesc){
        setOpaque(false);
        setPreferredSize(Size);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.itemStock = new itemStockLabel("Stock: " + itemStock, itemName);
        this.itemPicture.setAlignmentX(CENTER_ALIGNMENT);
        this.itemName.setAlignmentX(CENTER_ALIGNMENT);
        this.itemPrice.setAlignmentX(CENTER_ALIGNMENT);
        this.itemStock.setAlignmentX(CENTER_ALIGNMENT);
        this.itemDesc.setAlignmentX(CENTER_ALIGNMENT);
        addtoCart.setAlignmentX(CENTER_ALIGNMENT);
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
        this.addtoCart.setName(itemName);

        this.itemDesc.setPreferredSize(new Dimension(this.itemDesc.getWidth(), 50));

        add(this.itemPicture);
        add(this.itemName);
        add(this.itemPrice);
        add(this.itemStock);
        add(this.itemDesc);
        add(Box.createVerticalGlue());
        add(this.addtoCart);
        add(Box.createVerticalGlue());
        
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D betterG = (Graphics2D)g;
        betterG.setColor(new Color(245,245,220));
        betterG.fillRoundRect(0, 0, getWidth(), getHeight(), 50, 50);
    }

    public String getName(){return name;}
    
}
/**
 * Listen for typing on JTextField
 */
class TypingListener implements DocumentListener{
    ListenableArrayList itemDatas = SharedData.itemDatas;
    JTextField field;
    TypingListener(JTextField field){
        this.field = field;
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        SwingUtilities.invokeLater(run());
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        SwingUtilities.invokeLater(run());
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        
    }

    Runnable run(){
        return new Runnable(){

            @Override
            public void run() {
                Iterator<ItemData> it = itemDatas.iterator();
                while (it.hasNext()) {
                    ItemData ID = it.next();
                    if(ID.get_itemName().toLowerCase().contains(field.getText().toLowerCase())){
                        ID.get_item().setVisible(true);
                    }else{
                        ID.get_item().setVisible(false);
                    }
                }
            }};
    }
}

class Basket extends JButton implements ActionListener{
    Dimension Size;
    BasketDialog BD = null;
    Basket(Dimension Size, String text){
        super(text);
        this.Size = Size;
        addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(BD == null){
            BD = new BasketDialog(Size);
        }
        BD.setVisible(true);
    }
    
}
/**
 * Note to self, cant modify ArrayList while it is being iterated
 */
class AddtoCart extends JButton implements ActionListener{
    ListenableArrayList itemDatas = SharedData.itemDatas;
    ListenableArrayList cartDatas = SharedData.cartDatas;
    private String name;
    private ItemData CD2 = null;
    private ItemData ID2 = null;

    AddtoCart(String text){
        super(text);
        addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if(itemDatas.isEmpty()){ //If item's list not empty, proceed
        
        }else if(CD2 == null){
            for (int i = 0; i < itemDatas.size(); i++) {
                ItemData ID = itemDatas.get(i);
                if (ID.get_itemName().equals(name)) {
                    ID2 = ID;
                    break;
                }
            }
            if(ID2.get_itemStock() != 0){
                CD2 = new ItemData(ID2.get_itemEmoji(), ID2.get_itemName(), ID2.get_itemPrice(), 0, "");
                cartDatas.add(CD2);
                CD2.increment_itemStock();
                ID2.decrement_itemStock();
            }
            
        }else if(CD2 != null){
            if(ID2.get_itemStock() != 0){
                
                if(CD2.get_itemStock() == 0){
                    System.out.println("CD2 Stock: " + CD2.get_itemStock());
                    CD2.increment_itemStock();
                    ID2.decrement_itemStock();
                    cartDatas.add(CD2);
                }else{
                    CD2.increment_itemStock();
                    ID2.decrement_itemStock();
                }
            }
        }
        
        if(CD2 != null){
            System.out.println("CD2 Stock: " + CD2.get_itemStock());
        }

        
            
    }
    public void setName(String name){
        this.name = name;
    }
    
    
}
class BasketDialog extends JDialog implements valueWatch{
    BtnCheckout Checkout = new BtnCheckout("Checkout");
    Dimension Size;
    ListenableArrayList CD = SharedData.cartDatas;
    BasketDialog(Dimension Size){
        System.out.println("Basket Dialog Height: " + Size.height);
        setSize(Size);
        setTitle("Basket");
        setLayout(new BorderLayout(0,10));
        this.Size = Size;
        add(new CartListPanel(), BorderLayout.CENTER);
        add(Checkout, BorderLayout.PAGE_END);
        pack();
        CD.addListener(this);
        for (int i = 0; i < CD.size(); i++) {
            CD.get(i).addListener(this);
        }
        
    }
    @Override
    public void valueChanged() {
    }
    @Override
    public void valueAdded(ItemData ID) {
        pack();
    }
    @Override
    public void valueRemoved(ItemData ID) {
        pack();
    }
    
}


class CartListPanel extends JPanel implements valueWatch{
    private JPanel itemRow;
    private JLabel itemDetails;
    private JPanel qtyRow;
    private JLabel qty;
    private QTYEdit qtyEdit;
    private BtnIncrement qtyUp;
    private BtnDecrement qtyDown;
    private Dimension RowSize;
    private BtnDelete del;
    ListenableArrayList BasketData = SharedData.cartDatas;
    Dimension Size = new Dimension();
    ArrayList<panel_ItemData> panels = new ArrayList<panel_ItemData>();
    CartListPanel(){
        System.out.println("CarListPanel Test");
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        Iterator<ItemData> it = BasketData.iterator();
        while (it.hasNext()) {
            System.out.println("CarListPanel Loop");
            ItemData BD = it.next();
            BD.addListener(this); //Detect set value to 0
            addRow(BD);
        }
        //setSize(Size);
        setSize(Size);
        setVisible(true);

        BasketData.addListener(this);
    }
    void addRow(ItemData ID){

        RowSize = Toolkit.getDefaultToolkit().getScreenSize();
        RowSize.width = (int)(RowSize.getWidth() / 2);
        RowSize.height = (int)(RowSize.getHeight() / 30);

        itemRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        itemDetails = new JLabel(ID.toString());
        qtyRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        qty = new JLabel("QTY");
        qtyEdit = new QTYEdit(ID);
        qtyUp = new BtnIncrement("➕", ID);
        qtyDown = new BtnDecrement("➖", ID);
        qtyEdit.setText(Integer.toString(ID.get_itemStock()));
        del = new BtnDelete("🗑️ Delete", ID);

        qtyEdit.setEditable(true);

        itemRow.setSize(RowSize);
        itemDetails.setPreferredSize(new Dimension(RowSize.width / 2, itemRow.getHeight()));
        qtyRow.setSize(RowSize);
        qtyEdit.setPreferredSize(new Dimension(RowSize.width / 15, qtyRow.getHeight()));
        qtyEdit.setHorizontalAlignment(JTextField.CENTER);

        //Set Font
        Font old = this.itemDetails.getFont();
        Font type2 = new Font(old.getName(), Font.BOLD, (int)(old.getSize() * 2));
        itemDetails.setFont(type2);
        qty.setFont(type2);
        qtyEdit.setFont(type2);
        del.setFont(type2);


        itemRow.add(itemDetails);
        qtyRow.add(qty);
        qtyRow.add(qtyEdit);
        qtyRow.add(qtyUp);
        qtyRow.add(qtyDown);
        itemRow.add(qtyRow);
        itemRow.add(del);

        panels.add(new panel_ItemData(itemRow, ID));
        add(itemRow);

        Size.height += itemRow.getSize().height;
        Size.width += itemRow.getSize().width;

        System.out.println("Dialogue Panel Height: " + Size.height);
    }
    @Override
    public void valueChanged() { }
    @Override
    public void valueAdded(ItemData ID) {
        System.out.println("Dialogue JPanel changed!");
        addRow(ID);
        setSize(Size);
    }
    @Override
    public void valueRemoved(ItemData ID) { // Remove row after knowing item no longer should be in basket
        for (int index = 0; index < panels.size(); index++) {
            panel_ItemData temp = panels.get(index);
            if (temp.ID == ID) {
                remove(temp.panel);
                panels.remove(index);
                System.out.println("CartListPanel: valueRemoved");
            }
        }
    }
    /**
     * Map JPanel and ItemData (Should've done this earlier but it is what it is)
     */
    class panel_ItemData{
        private JPanel panel;
        private ItemData ID;
        panel_ItemData(JPanel panel, ItemData ID){
            this.panel = panel;
            this.ID = ID;
        }
    }
}

class QTYEdit extends JTextField implements valueWatch{
    private ItemData ID;
    QTYEdit(ItemData ID){
        this.ID = ID;
        this.ID.addListener(this);
    }
    @Override
    public void valueChanged() {
        System.out.println("QTY EDIT" + Integer.toString(ID.get_itemStock()));
        setText(Integer.toString(ID.get_itemStock()));
    }
    
    @Override
    public void valueAdded(ItemData ID) {}
    @Override
    public void valueRemoved(ItemData ID) {}
}

class itemStockLabel extends JLabel implements valueWatch{
    private ItemData ID;
    ListenableArrayList ListData = SharedData.itemDatas;
    itemStockLabel(String text, String itemName){
        super(text);
        Iterator<ItemData> it = ListData.iterator();
        while (it.hasNext()) {
            ItemData temp = it.next();
            if (temp.get_itemName().equals(itemName)) {
                ID = temp;
                break;
            }
        }
        if (ID != null) {
            ID.addListener(this);
        }
    }
    @Override
    public void valueChanged() {
        setText("Stock: " + ID.get_itemStock());
    }

    @Override
    public void valueAdded(ItemData ID) {
        
    }
    @Override
    public void valueRemoved(ItemData ID) {
        
    }
    
}

class BtnIncrement extends JButton implements ActionListener{
    private ItemData ID;
    private ItemData List_ID;
    ListenableArrayList itemDatas = SharedData.itemDatas;
    BtnIncrement(String text, ItemData ID){
        super(text);
        this.ID = ID;
        this.addActionListener(this);
        if (List_ID == null){
            for (int i = 0; i < itemDatas.size(); i++) {
                ItemData ID2 = itemDatas.get(i);
                if (ID2.get_itemName().equals(ID.get_itemName())) {
                    List_ID = ID2;
                    break;
                }
            }
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(List_ID.get_itemStock() != 0){
            ID.increment_itemStock();
            List_ID.decrement_itemStock();
        }
    }

}

class BtnDecrement extends JButton implements ActionListener{
    private ItemData ID;
    private ItemData List_ID;
    ListenableArrayList itemDatas = SharedData.itemDatas;
    BtnDecrement(String text, ItemData ID){
        super(text);
        this.ID = ID;
        this.addActionListener(this);
        if (List_ID == null){
            for (int i = 0; i < itemDatas.size(); i++) {
                ItemData ID2 = itemDatas.get(i);
                if (ID2.get_itemName().equals(ID.get_itemName())) {
                    List_ID = ID2;
                    break;
                }
            }
        }
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        ID.decrement_itemStock();
        if(ID.get_itemStock() == 0){
            List_ID.increment_itemStock();
            SharedData.cartDatas.remove(ID);
        }else{
            List_ID.increment_itemStock();
        }
    }

}

class BtnCheckout extends JButton implements ActionListener{
    ListenableArrayList BasketData = SharedData.cartDatas;
    BtnCheckout(String text){
        super(text);
        addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        for (int index = 0; index < BasketData.size(); index++) {
            System.out.println("Set to 0");
            BasketData.get(index).set_itemStock(0);
        }
    }
    
}

class BtnDelete extends JButton implements ActionListener{
    ItemData ID;
    BtnDelete(String text, ItemData ID){
        super(text);
        this.ID = ID;
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ID.set_itemStock(0);
    }
    
}