import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.util.Random;
//THIS CLASS IS MOSTLY FOR BUTTONLISTENERS, THE BUTTON LISTENERS ARE ALL PUT IN THIS CLASS FOR ORGINIZATION PURPOSES
public class buttonListeners implements ActionListener {

    private BattleGrid grid;
    private Difficulties Diff;
    Robot robo;
    //these lines make instances of other classes so they can be utilized here
    
    int shipLength[] = new int[5];
    boolean canPlace = true;
    Random random = new Random();
    int r = 0;
    int c = 0;
    int A;
    int shipsPlaced = 0;
    int winCounter = 0;
    int loseCounter = 0;
    int diffReader;
    //these are a bunch of variables(booleans,ints,randoms) made to be used later in this class
    
    public buttonListeners(BattleGrid grid) {
        this.grid = grid;
        this.robo = new Robot(grid);
        this.Diff = new Difficulties(robo);
    }
    //this buttonListeners constructor gets called when an instance of buttonsListeners is created, it wires up code with other classes so everything is connected

    public buttonListeners() {

    }

    public void mains(JPanel x, int a, int b, int c, int d, int e) {
        x.setBorder(grid.border);
        x.setBounds(a, b, c, d);
        x.setLayout(new GridLayout());
        if (e == 1) {
            x.setLayout(null);
        }
    }
    //this makes setting the values for the main jpanels easyer, it does things like set a border, and bounds. it also checks for an e value
    //as some panels have a null layout and some arn't so the e value helps this piece of code work with both types of jpanels
    
    public void restart(){
        canPlace = true;
        for(int i = 1; i < 11;i++){
            for(int j = 1; j < 11;j++){
                Random random = new Random();
                    int randomNum = random.nextInt((255 - 100) + 1) + 100;
                    grid.placementButtons[i][j].setEnabled(true);
            grid.placementButtons[i][j].setBackground(new Color(0,0,randomNum));
            grid.fireButtons[i][j].setBackground(new Color(0,0,randomNum));
            grid.placementButtonsBol[i][j] = false;
            grid.fireButtonsBol[i][j] = false;
            grid.fireButtons[i][j].setText("");
            Diff.userGuessGrid[i-1][j-1] = 0;
            Diff.roboGuessGrid[i-1][j-1] = 0;
            }
        }
        shipsPlaced = 0;
        for(int i = 0; i < 5;i++){
            grid.ships[i].setEnabled(true);
            grid.shipsBol[i] = false;
        }
        winCounter = 0;
        loseCounter = 0;
        Diff.roboPlacing();
        grid.endMessage.setText("");
        r=0;
        c=0;
        A=0;
        
        
        
    }
    //this is code that runs when the restart button is clicked, resets all the ships, the two grids, and generates a new enemy ship pattern
    
    public void started(JPanel x) {
        x.setVisible(false);

        mains(grid.mainPlacePanel, 500, 50, 500, 500, 0);
        mains(grid.mainAttackPanel, 1050, 50, 500, 500, 0);
        mains(grid.mainRotatePanel, 100, 500, 300, 300, 1);
        mains(grid.mainShipPanel, 0, 50, 475, 400, 1);
        mains(grid.mainActionButtons, 600, 600, 412, 100, 1);
        
        

        grid.labels();
        grid.placeGrid();
        grid.attackGrid();
        grid.orientationGrid();
        grid.ships();
        grid.actionButtons();
        Diff.roboPlacing();
    }
//this is what happens when the start button is clicked on the title page, different jpanels are setup using the mains method and other methods are called to make the grids, ships, etc...
    
    public void easy() {
        diffReader = 0;
    }
//this sets a value for diffReader which helps up know what difficulty the player wants, in this case easy
    public void medium() {
        diffReader = 1;
    }
//this sets a value for diffReader which helps up know what difficulty the player wants, in this case medium
    public void hard() {
        diffReader = 2;
    }
//this sets a value for diffReader which helps up know what difficulty the player wants, in this case hard
    public void impossible() {
        diffReader = 3;
    }
//this sets a value for diffReader which helps up know what difficulty the player wants, in this case impossible
    public void diffSorter() {
        if (diffReader == 0) {
            Diff.roboEasyGuess();
        } else if (diffReader == 1) {
            Diff.roboMediumGuess();
        } else if (diffReader == 2) {
            Diff.roboHardGuess();
        } else if (diffReader == 3) {
            Diff.roboImpossibleGuess();
        }
    }
//this classes different logic code depending on the players preferred difficulty
    
    public void flip() {
        if (!grid.isHorizontal) {
            for (int i = 0; i < 3; i++) {
                grid.rotateButtons[1][i].setVisible(true);
                grid.rotateButtons[1][1].setVisible(true);
                grid.rotateButtons[i][1].setVisible(false);

            }
        } else if (grid.isHorizontal) {
            for (int i = 0; i < 3; i++) {
                grid.rotateButtons[i][1].setVisible(true);
                grid.rotateButtons[1][1].setVisible(true);
                grid.rotateButtons[1][i].setVisible(false);

            }
        }

        if (grid.isHorizontal) {
            grid.isHorizontal = false;
        } else if (!grid.isHorizontal) {
            grid.isHorizontal = true;
        }
    }
//this flips the rotation of the boats if the player clicks rotate
    
    public void grids(JButton a, int b, int c) {
        grid.fireButtons[b][c] = a;
        //System.out.println("Clicked: Row " + row + ", Col " + col);
        if (Diff.userGuessGrid[b-1][c-1] == 0) {
            grid.fireButtons[b][c].setEnabled(false);
            grid.fireButtons[b][c].setBackground(Color.gray);
            grid.fireButtons[b][c].setText("X");
            Diff.userGuessGrid[b-1][c-1] = 2;
        }else if (Diff.userGuessGrid[b-1][c-1] == 1) {
            grid.fireButtons[b][c].setBackground(Color.red);
            grid.fireButtons[b][c].setEnabled(false);
            Diff.userGuessGrid[b-1][c-1] = 3;
            grid.fireButtons[b][c].setText("X");
        }
        diffSorter();
        winLose();
    }
//this is called when a player locks in a guess on the enemy grid
    
    public void winLose(){
    winCounter = 0;
    loseCounter = 0;
        for(int i = 0; i<10;i++){
            for(int j = 0; j<10;j++){
            if(Diff.roboGuessGrid[i][j] == 3){
                loseCounter += 1;
            }
        }
        }
        for(int i = 0; i<10;i++){
            for(int j = 0; j<10;j++){
            if(Diff.userGuessGrid[i][j] == 3){
                winCounter += 1;
            }
        }
        }
        if(winCounter == 17){
            grid.endMessage.setText("YOU WINNN :) Press 'RESTART' to replay");
            freeze();
        }else if(loseCounter == 17){
            grid.endMessage.setText("YOU LOSSS :( Press 'RESTART' to replay");
            freeze();
        }
    }
//this is the win/lose logic to check if someone has won the game can end
    
    public void freeze(){
        
        for(int r = 1; r < 11;r++){
                for(int c = 1; c < 11;c++){
            grid.placementButtons[r][c].setEnabled(false);
            grid.fireButtons[r][c].setEnabled(false);
        }
        }
    
    }
//the freeze method is used when I want the grid frozen, for example when someone wins
    
    public void unFreeze(){
            for(int r = 1; r < 11;r++){
                for(int c = 1; c < 11;c++){
            grid.placementButtons[r][c].setEnabled(true);
            grid.fireButtons[r][c].setEnabled(true);
        
        }
    }
    }
//the unFreeze method is used when I want the grid unfrozen, for example when someone restarts a game and presses start
    
    public void shipListener(int a, int b) {
        for (int i = 0; i < 5; i++) {
            if (i != a) {
                grid.shipsBol[i] = false;
                grid.ships[i].setBackground(new Color(240, 240, 240));
            }
        }
        grid.shipsBol[a] = true;
        grid.ships[a].setBackground(new Color(210, 210, 210));
        shipLength[a] = b;
        A = a;
    }
//this is called when a ship is selected, it updates things like the ship length and the shipsBol boolean array

    public void shipsPlaced() {
        int counter = 0;

        for (int i = 0; i < 5; i++) {
            if (!grid.shipsBol[i]) {
                counter += 1;
            }
        }
        if (counter == 5) {
            shipLength[A] = 0;
            shipsPlaced += 1;

        }

    }
//this changes the shipLength and ships shipPlaced values, it's mainly for ship selection and control over the green hover of a ship

    public void placeShip(int row, int col) {
        checkCanPlace();
        if (canPlace) {
            int randomNum = random.nextInt((255 - 120) + 1) + 120;
            for (int i = 0; i < 5; i++) {

                if (grid.isHorizontal && grid.shipsBol[i] && col < 11 - shipLength[A] + 1) {
                    for (int j = 0; j < shipLength[A]; j++) {
                        grid.placementButtons[row][col + j].setBackground(new Color(0, randomNum, 0));
                        grid.placementButtonsBol[row][col + j] = true;
                        Diff.roboGuessGrid[row-1][col + j-1] = 1;
                    }
                    resetSelectedShip(i);
                } else if (!grid.isHorizontal && grid.shipsBol[i] && row < 11 - shipLength[A] + 1) {
                    for (int x = 0; x < shipLength[A]; x++) {
                        grid.placementButtons[row + x][col].setBackground(new Color(0, randomNum, 0));
                        grid.placementButtonsBol[row + x][col] = true;
                        Diff.roboGuessGrid[row + x-1][col-1] = 1;
                    }
                    resetSelectedShip(i);
                }
            }
        }
        shipsPlaced();
    }
//this is called when a ship is placed, it updates all 2d arrays that have to do with the ships, it sets the bounds for the ship placing and it calls a few methods
    
    public void resetSelectedShip(int i) {
        grid.shipsBol[i] = false;
        grid.ships[i].setEnabled(false);
        grid.ships[i].setBackground(new Color(240, 240, 240));
    }
//this resets a ship aka making it not not be able to get clicked and changing its color
    
    public void checkCanPlace() {
        int counter = 0;
        for (int i = 0; i < shipLength[A]; i++) {
            if (r < 11 - shipLength[A] + 1 && !grid.isHorizontal) {
                if (grid.placementButtonsBol[r][c] || grid.placementButtonsBol[r + i][c]) {
                    counter += 1;
                    
                }
            }
            if (c < 11 - shipLength[A] + 1 && grid.isHorizontal) {
                if (grid.placementButtonsBol[r][c] || grid.placementButtonsBol[r][c + i]) {
                    counter += 1;

                }
            }
        }
        if (counter != 0) {
            canPlace = false;
        } else {
            canPlace = true;
        }

    }
//this checks if a ship can be placed in a certain spot, it makes sure ships can't be place on top of each other
    
    public void mouseEnt(MouseEvent e, int row, int col) {
        if (grid.isHorizontal && !grid.placementButtonsBol[row][col] && col < 11 - shipLength[A] + 1) {
            for (int i = 0; i < shipLength[A]; i++) {
                if (!grid.placementButtonsBol[row][col + i]) {
                    grid.placementButtons[row][col + i].setBackground(Color.green);
                }
            }
        } else if (!grid.isHorizontal && !grid.placementButtonsBol[row][col] && row < 11 - shipLength[A] + 1) {
            for (int j = 0; j < shipLength[A]; j++) {
                if (!grid.placementButtonsBol[row + j][col]) {
                    grid.placementButtons[row + j][col].setBackground(Color.green);
                }
            }
        }
          r = row;
          c = col;
        
    }
//this is a mouse event, I learned about these from this video: https://youtu.be/jptf1Wd_omw
//there are 5 different mouse events but this is called when a mouse enters/hovers over a button that is given this listener
//this then displays a temporary green streak of what a ship would look like if the player clicked on the button
    
    public void mouseExt(MouseEvent e, int row, int col) {
        if (grid.isHorizontal && !grid.placementButtonsBol[row][col] && col < 11 - shipLength[A] + 1) {
            for (int i = 0; i < shipLength[A]; i++) {
                if (!grid.placementButtonsBol[row][col] && !grid.placementButtonsBol[row][col + i]) {

                    int randomNum = random.nextInt((255 - 100) + 1) + 100;
                    grid.placementButtons[row][col + i].setBackground(new Color(0, 0, randomNum));
                }
            }
        } else if (!grid.isHorizontal && !grid.placementButtonsBol[row][col] && row < 11 - shipLength[A] + 1) {
            for (int j = 0; j < shipLength[A]; j++) {
                if (!grid.placementButtonsBol[row][col] && !grid.placementButtonsBol[row + j][col]) {
                    int randomNum = random.nextInt((255 - 100) + 1) + 100;
                    grid.placementButtons[row + j][col].setBackground(new Color(0, 0, randomNum));
                }
            }
        }

    }
//this gets called when someone stops hovering/leaves a button, aka the opposite of the mouseEnt
//this changes the temporary green streak back into normal blue buttons
    
    public void unlockAttack() {
        if (shipsPlaced == 5) {
        shipsPlaced += 1;
        unFreeze();
        }

    }
//this lets the player press start only if they have placed all the ships, it makes the game fair so the player cant play without ships down
    
        @Override
    public void actionPerformed(ActionEvent e) {

    }
}
