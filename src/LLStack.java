import java.util.LinkedList;

public class LLStack<T> implements StackInterface<T>{
    LinkedList<T>  myLL = new LinkedList<>();


    @Override
    public void push(T item) {
        //Adds an item to the top of the stack
        myLL.addFirst(item);
    }

    @Override
    public T pop() {
        //Removes and returns the top item from the stack
        return myLL.removeFirst();
    }

    @Override
    public T peek() {
        //Returns the top item without removing it
        return myLL.getFirst();
    }

    @Override
    public boolean isEmpty() {
        //Checks if the stack is empty
        return myLL.isEmpty();
    }

    @Override
    public int size() {
        //Returns the number of items in the stack
        return myLL.size();
    }

    @Override
    public void clear() {
        //Removes all items from the stack
        myLL.clear();
    }
}