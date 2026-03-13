class Shoelace {

    int length;

    Shoelace(){
        System.out.println("Default constructor called");
    }

    Shoelace(int length){
        this.length = length;
        System.out.println("Parameterized constructor called");
    }
}