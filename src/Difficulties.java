import java.awt.Color;
import java.util.Random;

public class Difficulties {

    Robot robo;
    int shipLengthCheck[] = new int[5];
    int userGuessGrid[][] = new int[10][10];
    int hitCounter = 0;
    int roboGuessGrid[][] = new int[10][10];
    Color color;
    boolean[][] placementButtonsBol;
    boolean validInput = false;
    int hitPattern = 1;
    int a = 0;
    int b = 0;
    int xHard = 0;
    int yHard = 0;
    int xHardLastGuess = 0;
    int yHardLastGuess = 0;
    int patternChangeCounter;
    //these are all the variables used to track the robot's guessing patterns, hit tracking, and grid states

    public Difficulties(Robot r) {
        robo = r;
        for (int i = 0; i < 10; i++) {
            for (int m = 0; m < 10; m++) {
                userGuessGrid[i][m] = 0;
            }
        }
    }
    //this initializes the difficulties class with a robot object and sets up the user guess grid with all zeros

    public void roboHardGuess() {
        //up = 1, right = 2, down = 3, left = 4
        Random rand = new Random();
        int randomNum = rand.nextInt((12 - 0) + 1) + 0;
        if(randomNum % 4 == 0){
            roboImpossibleGuess();
        }else{
            validHardSearcher();
        if (roboGuessGrid[xHard][yHard] == 1) {
            color = Color.RED;
            hitCounter = hitCounter + 1;
            if (hitCounter == 1) {
                a = xHard;
                b = yHard;
            }
        } else if (roboGuessGrid[xHard][yHard] == 0) {
            color = Color.WHITE;
        }
        xHardLastGuess = xHard;
        yHardLastGuess = yHard;
        robo.hitCounter(hitCounter);
        if (robo.shipSunkCheck() == true) {
            hitCounter = 0;
            hitPattern = 1;
            patternChangeCounter = 0;
        }
        System.out.println(xHard + " " + yHard + " Base " + roboGuessGrid[xHard][yHard] + " Current");
        robo.attackConvertor(xHard, yHard, color);
        gridUpdater(xHard, yHard);
        }
        
    }
    //this handles the robot's hard difficulty guessing by sometimes using impossible mode or using a smart pattern searcher to find and sink ships

    public void roboImpossibleGuess() {
        int x = (int) (10 * Math.random());
        int y = (int) (10 * Math.random());
        validInput = false;
        do {
            outerLoop:
            for (x = 0; x < 10; x++) {
                for (y = 0; y < 10; y++) {
                    if (roboGuessGrid[x][y] == 1 || (y == 9 && x == 9)) {
                        validInput = true;
                        break outerLoop;
                    }
                }
            }
        } while (validInput == false);
        color = Color.red;
        gridUpdater(x, y);
        robo.attackConvertor(x, y, color);
    }
    //this is the impossible difficulty where the robot searches through the grid systematically to always find ship locations

    public void roboMediumGuess() {
        int x = (int) (10 * Math.random());
        int y = (int) (10 * Math.random());
        validInput = false;
        do {
            validInput = true;
            if (roboGuessGrid[x][y] == 2) {
                validInput = true;
                x = (int) (10 * Math.random());
                y = (int) (10 * Math.random());
            } else {
                validInput = true;
                hitPattern = (int) (4 * Math.random() + 1);
                if (hitPattern == 1 && y != 9) {
                    y++;
                } else if (hitPattern == 2 && x != 9) {
                    x++;
                } else if (hitPattern == 3 && y != 0) {
                    y--;
                } else if (hitPattern == 4 && x != 0) {
                    x--;
                }
            }
            if (gridChecker(x, y) == true) {
                if (roboGuessGrid[x][y] >= 2) {
                    validInput = false;
                } else {
                }
            } else {
                validInput = false;
            }
        } while (validInput == false);
        robo.hitCounter(hitCounter);
        if (robo.shipSunkCheck() == true) {
            hitCounter = 0;
            hitPattern = 1;
        }
        if (roboGuessGrid[x][y] == 1) {
            hitCounter = hitCounter + 1;
            color = Color.red;
        } else if (roboGuessGrid[x][y] == 0) {
            color = Color.white;
        }
        gridUpdater(x, y);
        robo.attackConvertor(x, y, color);
    }
    //this is medium difficulty where the robot makes random guesses but tries adjacent spots in random directions after getting hits

    public void roboEasyGuess() {
        int x = (int) (10 * Math.random());
        int y = (int) (10 * Math.random());
        validInput = false;
        do {
            x = (int) (10 * Math.random());
            y = (int) (10 * Math.random());
            if (roboGuessGrid[x][y] <= 1) {
                validInput = true;
            }
        } while (validInput == false);
        if (roboGuessGrid[x][y] == 1) {
            color = Color.red;
        } else {
            color = Color.white;
        }
        gridUpdater(x, y);
        robo.attackConvertor(x, y, color);
    }
    //this is easy difficulty where the robot just makes completely random guesses without any strategy

    public void roboPlacing() {
        int roboCarrierShip = 5;
        int roboBattleShip = 4;
        int roboCruiser = 3;
        int roboSubmarine = 3;
        int roboDestroyer = 2;
        roboPlace(roboDestroyer, 0);
        roboPlace(roboCruiser, 1);
        roboPlace(roboSubmarine, 2);
        roboPlace(roboBattleShip, 3);
        roboPlace(roboCarrierShip, 4);
    }
    //this sets up all the robot's ships by calling roboPlace for each ship with their lengths

    public void roboPlace(int ship, int shipNum) {
        int rotPlace;
        //if it's 1 it extends to the right if it's 2 it extends down
        int yBase;
        int xBase;
        int yTest;
        int xTest;
        int[] ys = new int[5];
        int[] xs = new int[5];
        int m;
        validInput = false;
        do {
            do {
                validInput = true;
                yBase = (int) (10 * Math.random());
                xBase = (int) (10 * Math.random());
                if (userGuessGrid[xBase][yBase] > 0) {
                    validInput = false;
                }
            } while (validInput == false);
            rotPlace = (int) (2 * Math.random() + 1);
            validInput = true;
            for (m = 0; m < ship; m++) {
                yTest = yBase;
                xTest = xBase;
                if (rotPlace == 2) {
                    xTest = xTest;
                    yTest = yTest + m;
                } else if (rotPlace == 1) {
                    xTest = xTest + m;
                    yTest = yTest;
                }
                if (gridChecker(xTest, yTest) == false || userGuessGrid[xTest][yTest] >= 1) {
                    validInput = false;
                    break;
                }
                xs[m] = xTest;
                ys[m] = yTest;
            }
        } while (validInput == false);
        for (int i = 0; i < ship; i++) {
            userGuessGrid[xs[i]][ys[i]] = 1;
        }
    }
    //this randomly places a robot ship on the grid by picking a starting position and direction then checking if all spots are valid before placing

    public void gridUpdater(int x, int y) {
        if (roboGuessGrid[x][y] == 1) {
            roboGuessGrid[x][y] = 3;
        } else if (roboGuessGrid[x][y] == 0) {
            roboGuessGrid[x][y] = 2;
        }
    }
    //this updates the robot's guess grid to mark spots as hit or missed after making a guess

    public boolean gridChecker(int x, int y) {
        if (x < 0 || y < 0 || x > 9 || y > 9) {
            return false;
        }
        return true;
    }
    //this checks if the given coordinates are within the valid 10x10 grid boundaries

    public void validHardSearcher() {
        int x;
        int y;
        x = xHard;
        y = yHard;
        do {
            validInput = true;
            if (hitCounter == 0) {
                x = (int) (10 * Math.random());
                y = (int) (10 * Math.random());
            } else {
                if (hitPattern == 1 && y != 9) {
                    y++;
                } else if (hitPattern == 2 && x != 9) {
                    x++;
                } else if (hitPattern == 3 && y != 0) {
                    y--;
                } else if (hitPattern == 4 && x != 0) {
                    x--;
                }
                if (gridChecker(x, y) == false || roboGuessGrid[x][y] == 2|| roboGuessGrid[x][y] == 3) {
                    if (hitCounter > 0 && patternChangeCounter == 0) {
                        hitPattern = oppositeDirection(hitPattern);
                        if(hitPattern == 0){
                            hitPattern = 4;
                        }
                        x = a;
                        y = b;
                    } else {
                        hitPattern = nextDirection(hitPattern);
                        x = xHardLastGuess;
                        y = yHardLastGuess;
                    }
                    patternChangeCounter = patternChangeCounter + 1;
                    validInput = false;
                } else {
                    if (roboGuessGrid[x][y] == 0) {
                        hitPattern = nextDirection(hitPattern);
                    }
                    validInput = true;
                }
                if (patternChangeCounter == 4) {
                    hitCounter = 0;
                }
            }
        } while (validInput == false);
        xHard = x;
        yHard = y;
    }
    //this finds valid positions for hard mode by making random guesses until hitting then systematically searching in all four directions to sink the ship
    
    public int nextDirection(int direction){
        direction = (direction%4)+1;
        return direction;
    }
    //this cycles to the next direction in the pattern sequence using modulo math
    
    public int oppositeDirection(int direction){
        direction = ((direction+2)%4);
        if(direction == 0){
            direction = 4;
        }
        return direction;
    }
    //this calculates the opposite direction for when the robot needs to reverse its search pattern after hitting an edge or miss
}