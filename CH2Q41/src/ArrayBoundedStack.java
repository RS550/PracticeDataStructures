public class ArrayBoundedStack<T> implements StackInterface<T> {

    protected final int DEFCAP = 100; // default capacity
    protected T[] elements;           // holds stack elements
    protected int topIndex = -1;      // index of top element in stack

    public ArrayBoundedStack()
    {
        elements = (T[]) new Object[DEFCAP];
    }

    public ArrayBoundedStack(int maxSize)
    {
        elements = (T[]) new Object[maxSize];
    }

    public void push(T element)
    // Throws StackOverflowException if this stack is full,
    // otherwise places element at the top of this stack.
    {
        if (isFull())
            throw new StackOverflowException("Push attempted on a full stack.");
        else
        {
            topIndex++;
            elements[topIndex] = element;
        }
    }

    public void pop()
    // Throws StackUnderflowException if this stack is empty,
    // otherwise removes top element from this stack.
    {
        if (isEmpty())
            throw new StackUnderflowException("Pop attempted on an empty stack.");
        else
        {
            elements[topIndex] = null;
            topIndex--;
        }
    }

    public T top()
    // Throws StackUnderflowException if this stack is empty,
    // otherwise returns top element of this stack.
    {
        T topOfStack = null;
        if (isEmpty())
            throw new StackUnderflowException("Top attempted on an empty stack.");
        else
            topOfStack = elements[topIndex];
        return topOfStack;
    }

    public boolean isEmpty()
    // Returns true if this stack is empty, otherwise returns false.
    {
        return (topIndex == -1);
    }

    public boolean isFull()
    // Returns true if this stack is full, otherwise returns false.
    {
        return (topIndex == (elements.length - 1));
    }

    public String toString(){
        //if array has elements
        //  Returns Bounded Array size and number of elements
        //  With the toString of the Objects in the array
        //else says size of array and that it is empty

        String text;
        if(!isEmpty()){
            int numElements = 0;
            StringBuilder toStringContents = new StringBuilder("Bounded Stack Array Elements: \n");

            for (int i = 0; i < elements.length; i++) {
                if(elements[i] != null){
                    numElements++;
                    toStringContents.append(elements[i].toString()).append("\n");
                }
            }

            text = "Array Size: " + DEFCAP +
                    "\nCurrent Object Count: "+ numElements +
                    "\n" + toStringContents;

            return text;
        }
        else{
            return "The Array Bounded Stack is currently Empty.";
        }
    }

    public int size(){
        //Assumes the top of the index is not at the inital [0] space
        if(!isEmpty()){
            return topIndex + 1;
        }
        else return 0;
    }

    public void popSome(int count){
        //Checks there is count number of elements to remove
        // if count > topIndex cannot remove, throw exception
        // else loop pop top element until count == 0

        if(count > topIndex){
            throw new StackUnderflowException("Cannot remove "+ count +
                    " elements from stack of " + topIndex +" elements");
        }
        else {
            while(count > 0){
                elements[topIndex] = null;
                topIndex --;
                count --;
            }
        }
    }

    public boolean swapStart(){
        //When there are enough elements to swap the first two return true and swap first two elements
        //  save topIndex element, override topIndex with topIndex+1, replace topIndex+1 with saved element
        //When there are not enough elements return false

        if(topIndex < 1){return false;}

        else{
            T exchangeA = elements[topIndex];
            elements[topIndex] = null;
            topIndex--;
            T exchangeB = elements[topIndex];
            elements[topIndex] = exchangeA;
            topIndex++;
            elements[topIndex] = exchangeB;

            return true;
        }
    }

    public T popTop(){
        //If no elements throw stack underflow execption
        //else grab top element, pop element, decrement topIndex and return grabbed element
        if(isEmpty()){
            throw new StackUnderflowException("There are no elements to remove.");
        }else{
            T topElement = elements[topIndex];
            elements[topIndex] = null;
            topIndex--;
            return topElement;
        }
    }
}

