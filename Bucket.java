class Bucket {

    int capacity;

    Bucket(){
        System.out.println("Default constructor called");
    }

    Bucket(int capacity){
        this.capacity = capacity;
        System.out.println("Parameterized constructor called");
    }
}
