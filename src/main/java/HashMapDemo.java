import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        HashMap<String,Integer> fruitBasket = new HashMap<>();
        fruitBasket.put("Apple",1);
        fruitBasket.put("Orange",14);
        fruitBasket.put("Mango",9);
        //initial fruitBasket
        System.out.println(fruitBasket);

        fruitBasket.entrySet().stream()
                .filter(i->i.getKey().startsWith("O"))
                .forEach(i->System.out.println(i.getKey()+"-"+i.getValue()));


    }
}
//A HashMap in Java is a class used to store data in key–value pairs.
//
//👉 Think of it like a dictionary:
//
//Key → unique (like a word)
//
//Value → meaning of that word