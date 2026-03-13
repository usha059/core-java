class Cricket {

    int runs;

    Cricket(){
        System.out.println("Default constructor called");
    }

    Cricket(int runs){
        this.runs = runs;
        System.out.println("Parameterized constructor called");
    }
}