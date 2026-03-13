class Helmet {

    int size;

    Helmet(){
        System.out.println("Default constructor called");
    }

    Helmet(int size){
        this.size = size;
        System.out.println("Parameterized constructor called");
    }
}