import java.lang.reflect.Array;

public class ArrayQueue<T> implements QueueInterface<T> {
    T[] myArr;
    int front = -1;
    int back = -1;
    Class<T> componentType;

    public ArrayQueue(Class<T> componentType){
        this.componentType = componentType;
        myArr = (T[]) Array.newInstance(componentType,10);
    }

    public ArrayQueue(){
        this.myArr = myArr;
    }
    public Boolean isFull(){
        if((back +1) % myArr.length == front){
            return true;
        }
        return false;
    }

    @Override
    public void enqueue(T item) {
        if (front == -1){
            front++;
            back++;
            myArr[back] = item;
        }
        else{
            if(isFull() == false){
                back = back +1 % myArr.length;
                System.out.println("adding " + item);
                myArr[back] = item; //is this line not working?
                System.out.println("array is not full");
            }
            else{
                System.out.println("array is full");
                T[] newArr;
                newArr = (T[]) Array.newInstance(componentType,myArr.length*2);
                for(int i=0; i<myArr.length;i++){
                    newArr[i]=myArr[i];
                }
                back = back +1 % newArr.length;
                newArr[back] = item;
                myArr = newArr;
            }

        }
    }

    @Override
    public T dequeue() {
        if(front == -1)throw new EmptyQueueException("bud its already empty");
        T dairyqueen = myArr[front];
        front = front+1 % myArr.length;
        return dairyqueen;
    }

    @Override
    public T front() {
        //what does this want?
        if (front == -1) throw new EmptyQueueException("front of what 🫵🤣");
        T lineLeader = myArr[front];
        return lineLeader;
    }

    @Override
    public boolean isEmpty() {
        if (front == -1) return true;
        return false;
    }

    @Override
    public int size() {
        if (front ==-1)return 0;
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
        front = -1;
        back = -1;
    }
}
