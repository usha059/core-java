class Coffee {

    int quantity;

    Coffee(){
        System.out.println("Default constructor called");
    }

    Coffee(int quantity){
        this.quantity = quantity;
        System.out.println("Parameterized constructor called");
    }
}