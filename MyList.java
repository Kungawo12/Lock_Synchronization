import java.util.ArrayList;

public class MyList <T> {
    private ArrayList<T> list;

    public MyList(){
        list = new ArrayList<>();
    }

    public void add(T item){
        list.add(item);
    }

    public T get(int index){
        return list.get(index);
    }

    public String toString(){
        return list.toString();
    }
    
}