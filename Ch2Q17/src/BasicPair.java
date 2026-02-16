public class BasicPair<T> implements PairInterface<T>{
    private T first;
    private T second;

    public BasicPair (T first, T second){
        this.first = first;
        this.second = second;
    }

    public T getFirst(){
        return this.first;
    }

    public T getSecond(){
        return this.second;
    }

    public void setPair(T first, T second) {
        this.first = first;
        this.second = second;
    }
}
