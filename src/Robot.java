import java.awt.Color;
public class Robot extends buttonListeners{
    BattleGrid grid;
    buttonListeners listener;
    int hitCounter;
    //these are the main variables for the robot including grid reference, listener, and hit tracking
    
    public Robot(BattleGrid grid) {
        this.grid = grid;
        listener = new buttonListeners();
    }
    //this initializes the robot with a reference to the battle grid and creates a new button listener
    
    public boolean shipSunkCheck() {
        boolean sunkShip;
        sunkShip = false;
        for (int a = 0; a < 5; a++) {
            if (listener.shipLength[a] == hitCounter) {
                sunkShip = true;
            }
        }
        return sunkShip;
    }
    //this checks if any ship has been sunk by comparing the hit counter to each ship's length
    
    public void hitCounter(int roboHits){
        hitCounter = roboHits;
    }
    //this updates the robot's hit counter with the current number of hits
    
    public void attackConvertor(int x, int y, Color e) {
            grid.placementButtons[x+1][y+1].setBackground(e);
            System.out.println(x + " " + y + " Convertor");
    }
    //this converts the robot's attack coordinates to the placement grid and sets the button color to show hit or miss
    

    //this converts coordinates to the fire grid and sets the button color to display the robot's ship placements
}