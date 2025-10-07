import java.util.LinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList<String> myLL = new LinkedList<>();
        ArrayQueue<Integer> arrayQueue = new ArrayQueue<>(Integer.class);



        for(int i = 0; i < 2; i++) {
            System.out.println(arrayQueue.front());
        }


      //  System.out.println(arrayQueue.front());

    }
}