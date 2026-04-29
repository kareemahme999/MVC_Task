public class Main {
    public static void main(String[] args) {
        Post myPost = new Post("Kareem", "Hero!");

        View myView = new View();

        Controller myController = new Controller(myPost, myView);

        myController.update();

        System.out.println("\n#--After adding a comment--#\n");

        myController.addComment("Omar", "my hero :D");

        myController.update();
    }
}