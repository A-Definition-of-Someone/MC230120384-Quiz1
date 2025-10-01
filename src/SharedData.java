import java.util.ArrayList;

public class SharedData {
    public static ListenableArrayList itemDatas = new ListenableArrayList();
    public static ListenableArrayList cartDatas = new ListenableArrayList();
}

class ListenableArrayList extends ArrayList<ItemData>{
    private ArrayList<valueWatch> Listeners = new ArrayList<valueWatch>();

    @Override
    public boolean add(ItemData ID) {
        Boolean result = super.add(ID);

        for (int index = 0; index < Listeners.size(); index++) {
            Listeners.get(index).valueAdded(ID);
        }

        return result;
    }

    @Override
    public boolean remove(Object o) {
        Boolean result = super.remove(o);
        if (o instanceof ItemData) 
        for (int index = 0; index < Listeners.size(); index++) {
            Listeners.get(index).valueRemoved((ItemData)o);
        }

        return result;
    }

    public void addListener(valueWatch listener){
        Listeners.add(listener);
    }
}

class ItemData{
    private String itemEmoji;
    private String itemName;
    private Double itemPrice;
    private Integer itemStock = 0;
    private String itemDesc;
    private Item item;
    private ArrayList<valueWatch> Listeners = new ArrayList<valueWatch>();
    ItemData(String itemEmoji, String itemName, Double itemPrice, Integer itemStock, String itemDesc){
        this.itemEmoji = itemEmoji;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.itemStock = itemStock;
        this.itemDesc = itemDesc;
    }

    public void setItem(Item item){
        this.item = item;
    }

    public String get_itemEmoji(){return itemEmoji;}
    public String get_itemName(){return itemName;}
    public Double get_itemPrice(){return itemPrice;}
    public Integer get_itemStock(){return itemStock;}
    public String get_itemDesc(){return itemDesc;}
    public Item get_item(){return item;}

    public void set_itemStock(int qty){
        itemStock = qty;
        if(itemStock == 0){
            for (int index = 0; index < Listeners.size(); index++) {
                System.out.println("Is it reflected here, the 0?");
                Listeners.get(index).valueRemoved(this);
        }
        }else{
            for (int index = 0; index < Listeners.size(); index++) {
            Listeners.get(index).valueChanged();
        }
        }
        
    }
    public void increment_itemStock(){
        itemStock++;
        for (int index = 0; index < Listeners.size(); index++) { //Everytime this fucntion is called, the listeners will be triggered
            Listeners.get(index).valueChanged();
        }
    }

    public void decrement_itemStock(){
        if(itemStock > 0){
            itemStock--;
            for (int index = 0; index < Listeners.size(); index++) { //Everytime this function is called, the listeners will be triggered
            Listeners.get(index).valueChanged();
        }
    }
    }

    @Override
    public String toString() {
        return itemEmoji + " " + itemName + " MYR " + String.format("%.2f", itemPrice);
    }

    public void addListener(valueWatch listener){
        Listeners.add(listener);
    }
}
