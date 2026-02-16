public class TestDriver {

    public static void main(String[] args){

        //Practice Objects
        TestObjects a = new TestObjects(18,"Jon Snow ", " the Nights Watch");
        TestObjects b = new TestObjects(30,"Jamie Lannaster ", " the Kingsguard");
        TestObjects c = new TestObjects(28,"Brienne ", " Tarth ");
        TestObjects d = new TestObjects(11,"Arya ", " house Stark ");

        System.out.println("ArrayBoundedStack Test: \n\n");

        //Make Stack
        ArrayBoundedStack objStack = new ArrayBoundedStack<TestObjects>(5);

        //Add elements to Stack
        objStack.push(a);
        if(objStack.top() == a){
            System.out.println("Object: "+ a+ " has been added to the stack");
        }

        objStack.push(b);
        if(objStack.top() == b){
            System.out.println("Object: "+ b+ " has been added to the stack");
        }
        objStack.push(c);
        if(objStack.top() == c){
            System.out.println("Object: "+ c+ " has been added to the stack");
        }
        objStack.push(d);
        if(objStack.top() == d){
            System.out.println("Object: "+ d+ " has been added to the stack");
        }


//Show Number of elements in Stack
        System.out.println("\nCurrently in stack: "+ objStack.size());    //Should be 4


//Test To string call
        System.out.println("\nTo String call: "+ objStack.toString());


//Test popTop()
        System.out.println("\nTesting popTop(): ");

        TestObjects topObj;

        while(objStack.size() >= 1){
            topObj = (TestObjects) objStack.popTop();
            System.out.println(topObj.getName());
        }

        System.out.println(objStack.toString()); //show updated stack info

        System.out.println("\nReloading Stack...\n");
        objStack.push(a);
        objStack.push(b);
        objStack.push(c);
        objStack.push(d);

        System.out.println("Reloaded Stack: "+objStack.toString());

        System.out.println("Removing 2 Objects:");
        objStack.popSome(2);
        System.out.println("Updated Count: "+objStack.size());

        System.out.println("Test Swap Start\nCurrent Order: ");
        System.out.println(objStack.toString());
        if(objStack.swapStart()) {
            System.out.println("\nUpdated Order: ");
            System.out.println(objStack.toString());
        }else{System.out.println("Order Not Switched");}





    }
}
