import java.lang.reflect.Array;

public class ArrrayStack<T> implements StackInterface<T>{
    T[] myArr;
    int top = -1;
    int bottom = -1;
    Class<T> componentType;

    public ArrrayStack(Class<T> componentType){
        this.componentType = componentType;
        myArr = (T[])Array.newInstance(componentType,10);
    }

    public void doubleArray(){
        T[]myArr2 = (T[]) Array.newInstance(componentType, myArr.length*2);
    }

    public Boolean isFull(){
        if((top +1) % myArr.length == bottom){
            return true;
        }
        return false;
    }

    @Override
    public void push(T item) {
        if(top == -1 && bottom ==-1){
            bottom++;
            top++;
            myArr[top] = item;
        }
        else{
            if(isFull() == false){
                top = top +1 % myArr.length;
                myArr[top] = item;
            }
            else{
                System.out.println("no im full");
            }
        }
    }

    @Override
    public T pop() {
        if(bottom == -1)throw new EmptyQueueException("cant remove nothing bro");
        T popped = myArr[top];
        top = top-1;
        return popped;
    }

    @Override
    public T peek() {
        if(bottom == -1)throw new EmptyQueueException("cant peek nothing");
        T peeked = myArr[top];
        return peeked;
    }

    @Override
    public boolean isEmpty() {
        if(bottom == -1) return true;
        return false;
    }

    @Override
    public int size() {
        if (bottom ==-1)return 0;
        int count = 0;
        for(int i = 0; i< myArr.length; i++){
            if(myArr[i] != null){
                count++;
            }
        }
        return count;
    }

    @Override
    public void clear() {
        for(int i = 0; i<size(); i++){
            myArr[i] = null;
        }
        top = -1;
        bottom = -1;
    }


}

