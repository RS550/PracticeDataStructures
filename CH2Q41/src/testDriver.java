public class testDriver {
    // Use LLNode to make a LinkedList<Integer> to print the following
    //  a   Sum of all numbers
    //  b   Count of elements on list
    //  c   Count of all positive elements on the list
    //  d   Enumerate and print the contents of the list
    //      format: [listIndex+1] ) location value
    //  e   Print the reverse order of d

    //Number Sequence: 0, 1, 7, -1, 3, 10, -20, 5

    //Part A method
    public static int getSum(LLNode curNode){
        int sum = 0;
        while(curNode!= null){
//            System.out.println("Current Node value: " +curNode);
//            System.out.println("Current Sum value: " +sum);
            sum = sum + (int) curNode.getInfo();
            curNode = curNode.getLink();
        }
        return sum;
    }

    //Part B method
    public static int getCount(LLNode curNode){
        int count = 0;
        while(curNode!= null){
            count++;
            //System.out.println("List Count at: "+count);
            curNode = curNode.getLink();
        }
        return count;
    }

    //Part C method
    public static int getPositives(LLNode<Integer> curNode){
        int count =0;

        while(curNode!= null){
            if(curNode.getInfo() >= 0){count++;}
            System.out.println("List Count at: "+count);
            curNode = curNode.getLink();
        }
        return count;
    }

    //Part D method
    public static void getEnumerated(LLNode curNode){
        int place = 1;
        int count = 0;
        System.out.println("\nCurrent Linked List Values: ");
        while(curNode!=null){
            System.out.println(place+") " +curNode);
            place++;
            curNode=curNode.getLink();
        }
    }

    //Part E method
    public static void getReverse(LLNode curNode){
        System.out.println("\nReverse Order: ");
        int count = 0;
        ArrayBoundedStack<Integer> s = new ArrayBoundedStack<Integer>(10);
        while(curNode != null) {
            s.push((Integer)curNode.getInfo());
            curNode = curNode.getLink();
        }
        while(!s.isEmpty()){
            count++;
            System.out.println(count + ") "+ s.top());
            s.pop();
        }
    }


    public static void main(String[] args) {
        LLNode<Integer> nodeA = new LLNode<>(10);
        LLNode<Integer> nodeB = new LLNode<>(5);
        LLNode<Integer> nodeC = new LLNode<>(-6);

        nodeA.setLink(nodeB);
        nodeB.setLink(nodeC);

        //System.out.println(nodeA);
        //System.out.println(nodeB);
        //System.out.println(nodeC);

        LLNode curNode = nodeA;

//Part a get summation of nodes
        int sum = getSum(curNode);
        System.out.println("Current summation of nodes: "+sum);

//Part B Count of list
        int count = getCount(curNode);
        System.out.println("\nCount of all elements in the linked list: "+ count);


//Part C count of elements on list that are positive
        count = getPositives(curNode);
        System.out.println("\nPositive Elements in the linked list: "+ count);

//Part D Place on list printout
        getEnumerated(curNode);

//Part E Reverse Enumeration list
        getReverse(curNode);
    }
}
