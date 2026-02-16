public class LinkedStack<T> implements StackInterface<T>{
    protected LLNode<T> top;    // refrences to the top of this stack

    public LinkedStack(){top=null;}

    public void push(T element){
        //Places new element at the start of the stack
        LLNode<T> newNode = new LLNode<T>(element);
        newNode.setLink(top);
        top = newNode;
    }

    public void pop(){
        //Throws stack underflow exception when empty
        //Else removes top element from the stack
        if(isEmpty()){throw new StackUnderflowException("Pop attempted on an empty stack");}
        else{
            top = top.getLink();
        }
    }

    public T top(){
        //throws stack underflow exception when stack empty
        // else returns the top element on stack
        if(isEmpty()){throw new StackUnderflowException("Top attempted on an empty stack");}
        else{
            return top.getInfo();
        }
    }

    public boolean isEmpty(){
        //return true when stack empty, else return false
        return (top==null);
    }

    public boolean isFull(){
        // returns false a linked list is never empty
        return false;
    }

}
