public class Sample {

    public static void main(String[] args){

        PairInterface<String> myPair = new BasicPair<String> ("Apple","Peach");
        System.out.println(myPair.getFirst()+" "+ myPair.getSecond());

        PairInterface<String> secondPair = new ArrayPair<String> ("Pot", "Pan");
        System.out.println(secondPair.getFirst()+" "+secondPair.getSecond());

    }

}
