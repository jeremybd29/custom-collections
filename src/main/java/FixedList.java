import java.util.ArrayList;

public class FixedList <T>{

    //storage
    private ArrayList<T> items;

    //max
    private int maxSize;

    //constructor
    public FixedList(int maxSize){
        this.maxSize = maxSize;

        items = new ArrayList<>();
    }
    public void add (T item){

        //prevent list from growing too big
        if (items.size() >= maxSize){

            System.out.println("cannot add item. list is at max");

            return;
        }
        items.add(item);
    }
    //return items
    public ArrayList<T> getItems(){
        return items;
    }
}
