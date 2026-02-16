public class TestObjects {
    int age;
    String name;
    String house;

    public TestObjects(int age, String name, String house){
        this.age = age;
        this.name = name;
        this.house = house;
    }

    public String toString(){
        return name + " of " + house + " has seen " + age + " winters.";
    }

    public String getName(){return name;}
}
