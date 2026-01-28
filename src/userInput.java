public class userInput {
    public int[][] userGrid = new int[11][11];
    public int[] shipSizes = {5, 4, 3, 3, 2};
    public int selectedShip = -1;
    buttonListeners listener;
    //these are the variables for tracking the user's grid, ship sizes, currently selected ship, and the button listener
    
    public userInput(buttonListeners listener) {
        this.listener = listener;
    }
    //this initializes the user input class with a button listener reference
}