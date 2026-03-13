class Racket {

    int weight;

    Racket(){
        System.out.println("Default constructor called");
    }

    Racket(int weight){
        this.weight = weight;
        System.out.println("Parameterized constructor called");
    }
}