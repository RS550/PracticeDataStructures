import java.lang.reflect.Array;

public class ArrayPair<T> implements PairInterface<T> {

    public ArrayPair (T first, T second){
        pairA[0] = first;
        pairA[1] = second;
    }

    //@SuppressWarnings("unchecked")
    private T[] pairA = (T[]) new Object[2];

    public T getFirst(){
        return pairA[0];
    }

    public T getSecond(){
        return pairA[1];
    }


    public void setPair(T first, T second) {
        pairA[0] = first;
        pairA[1] = second;
    }

    public void setFirst(T first){
        pairA[0] = first;
    }

    public void setSecond(T second){
        pairA[1] = second;
    }
}
