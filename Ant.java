class Ant {

    int number;

    Ant(){
        System.out.println("Default constructor called");
    }

    Ant(int number){
        this.number = number;
        System.out.println("Parameterized constructor called");
    }
}