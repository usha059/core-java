class Jacket {

    int size;

    Jacket(){
        System.out.println("Default constructor called");
    }

    Jacket(int size){
        this.size = size;
        System.out.println("Parameterized constructor called");
    }
}