import java.awt.*;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.util.Random;

public class BattleGrid implements ActionListener {

    JFrame mainWindow = new JFrame();
    buttonListeners listener = new buttonListeners(this);
    //I made the listener object and Main JframeWindow
    
    JButton[][] placementButtons = new OtherButton[11][11];
    JButton[][] fireButtons = new OtherButton[11][11];
    boolean[][] placementButtonsBol = new boolean[11][11];
    boolean[][] fireButtonsBol = new boolean[11][11];
    JButton[] ships = new JButton[5];
    boolean[] shipsBol = new boolean[5];
    JButton[][] rotateButtons = new OtherButton[4][4];
    //I made a bunch of arrays, both 2d and not to use later on in the code
    
        JButton carrier = new JButton("Carrier");
        JButton battleShip = new JButton("Battleship");
        JButton cruiser = new JButton("Cruiser");
        JButton submarine = new JButton("Submarine");
        JButton destroyer = new JButton("Destroyer");
        //these are all the ship JButtons
    
    JPanel mainPlacePanel = new JPanel();
    JPanel mainAttackPanel = new JPanel();
    JPanel mainRotatePanel = new JPanel();
    JPanel mainShipPanel = new JPanel();
    JPanel mainActionButtons = new JPanel();
    //these are the main jPanles that get put in the mainWindow
    JLabel endMessage = new JLabel();
        //this is an end message JLabel that tells the player the results of their game
    private Difficulties Diff;
    //this is a private instance of Difficulties being created to be used in this class
    
    Border border = BorderFactory.createLineBorder(Color.blue, 3);
    //this is a border for all the main panels
    boolean isHorizontal = false;
    //this is a boolean that controls the rotation of a ship
    int count = 0;
    int countTwo = 0;
    //these are counters for the label numbers around the grids

    public BattleGrid() {
        mainWindow.setTitle("BATTLESHIPS");
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainWindow.setSize(1920, 1080);
        mainWindow.getContentPane().setBackground(Color.gray);// CONTROLS COLOR, CHANGE LATER
        mainWindow.setLayout(null);
        mainWindow.setExtendedState(Frame.MAXIMIZED_BOTH);
        //this is where the properties of the mainWindow get created such at size, title, background opening in full screen, and more
        Cover();
        //the first big thing that happens in the game is the cover aka title screen showing up
        mainWindow.setVisible(true);
        //sets the main window to visible
    }

    public void placeGrid() {
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(11, 11));
        count = 0;
        countTwo = 0;

        for (int row = 0; row < 11; row++) {
            for (int col = 0; col < 11; col++) {
                if (row == 0 && col == 0) {
                    JLabel label = new JLabel();
                    gridPanel.add(label);
                } else if (row == 0) {
                    count = count + 1;
                    JLabel label = new JLabel();
                    label.setText(count + "           ");
                    gridPanel.add(label);

                } else if (col == 0) {
                    countTwo = countTwo + 1;
                    JLabel label = new JLabel();
                    label.setText(countTwo + "");
                    gridPanel.add(label);
                } else {
                    OtherButton button = new OtherButton();
                    button.row = row;
                    button.col = col;
                    int rows = row;
                    int cols = col;
                    Random random = new Random();
                    int randomNum = random.nextInt((255 - 100) + 1) + 100;
                    placementButtons[row][col] = button;
                    placementButtons[row][col].addActionListener(e -> listener.placeShip(rows,cols));
                    placementButtons[row][col].addMouseListener( new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                         listener.mouseEnt(e,rows,cols);
                        }
                    @Override
                    public void mouseExited(MouseEvent e) {
                         listener.mouseExt(e,rows,cols);
                        }
                    });
                    
                    placementButtons[row][col] = button;
                    placementButtons[row][col].setBackground(new Color(0,0,randomNum));
                    gridPanel.add(button);
                    mainPlacePanel.add(gridPanel);
                }
            }
        }
        mainWindow.add(mainPlacePanel);
    }
//this sets labels around a 10 by 10 grid it makes, where the player places their ships
    
        public void attackGrid() {
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(11, 11));

        count = 0;
        countTwo = 0;

        for (int row = 0; row < 11; row++) {
            for (int col = 0; col < 11; col++) {
                if (row == 0 && col == 0) {
                    JLabel label = new JLabel();
                    gridPanel.add(label);
                } else if (row == 0) {
                    count = count + 1;
                    JLabel label = new JLabel();
                    label.setText(count + "           ");
                    gridPanel.add(label);

                } else if (col == 0) {
                    countTwo = countTwo + 1;
                    JLabel label = new JLabel();
                    label.setText(countTwo + "");
                    gridPanel.add(label);
                } else {
                    OtherButton button = new OtherButton();
                    int r = row;
                    int c = col;
                    button.row = row;
                    button.col = col;
                    Random random = new Random();
                    int randomNum = random.nextInt((255 - 100) + 1) + 100;
                    fireButtons[row][col] = button;
                    fireButtons[row][col].setEnabled(false);
                    fireButtons[row][col].setBackground(new Color(0,0,randomNum));
                    button.addActionListener(e -> listener.grids(button,r,c));
                    gridPanel.add(button);

                }
            }
        }

        mainAttackPanel.add(gridPanel);
        mainWindow.add(mainAttackPanel);
        mainWindow.setVisible(true);
    }
//this sets labels around a 10 by 10 grid it makes, where the player shoots at the enemys ships
        
    public void orientationGrid() {
        JButton rotate = new JButton("Rotate");
        rotate.setBounds(100, 200, 100, 50);
        rotate.setBackground(new Color(0, 172, 193));
        rotate.addActionListener(e -> listener.flip());
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(3, 3));
        gridPanel.setBounds(80, 20, 150, 150);
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(3, 1));

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                OtherButton button = new OtherButton();
                button.row = row;
                button.col = col;
                button.setPreferredSize(new Dimension(40, 40));
                gridPanel.add(button);
                rotateButtons[row][col] = button;
                rotateButtons[row][col].setBorderPainted(false);
                rotateButtons[row][col].setBackground(Color.green);
                rotateButtons[row][col].setEnabled(false);
            }
        }
        //cuts Corners
        for (int i = 0; i < 3; i++) {
            rotateButtons[i][0].setVisible(false);
            rotateButtons[i][2].setVisible(false);
        }

        mainRotatePanel.add(gridPanel);
        mainRotatePanel.add(rotate);

        //mainPanel.add(bottomPanel);
        mainWindow.add(mainRotatePanel);
        mainWindow.add(mainRotatePanel, BorderLayout.CENTER);
        mainWindow.setVisible(true);

    }
//this creates a 3x3 grid of buttons and alters them to make it seem like a long thick line, when the player clicks a rotate button it alters the look or the grid, making it look horizontal or vertical
    
    public void ships() {
        carrier.setBounds(50, 50, 400, 50);
        carrier.addActionListener(e -> listener.shipListener(0,5));
        //carrier.setBounds(50, 50, 400, 50); og values
        ships[0] = carrier;
        shipsBol[0] = false;

        battleShip.setBounds(50, 120, 320, 50);
        battleShip.addActionListener(e -> listener.shipListener(1,4));
        //battleShip.setBounds(50, 120, 300, 50); og values
        ships[1] = battleShip;
        shipsBol[1] = false;

        cruiser.setBounds(50, 190, 240, 50);
        cruiser.addActionListener(e -> listener.shipListener(2,3));
        //cruiser.setBounds(50, 190, 230, 50); og values
        ships[2] = cruiser;
        shipsBol[2] = false;

        submarine.setBounds(50, 260, 160, 50);
        submarine.addActionListener(e -> listener.shipListener(3,3));
        //submarine.setBounds(50, 262, 170, 50); og values
        ships[3] = submarine;
        shipsBol[3] = false;

        destroyer.setBounds(50, 330, 100, 50);
        destroyer.addActionListener(e -> listener.shipListener(4,2));
        //destroyer.setBounds(50, 330, 100, 50); og values
        ships[4] = destroyer;
        shipsBol[4] = false;
        
        for(int i = 0; i < 5;i++){
            ships[i].setBackground(new Color(240, 240, 240));
        }

        mainShipPanel.add(carrier);
        mainShipPanel.add(battleShip);
        mainShipPanel.add(cruiser);
        mainShipPanel.add(submarine);
        mainShipPanel.add(destroyer);

        mainWindow.add(mainShipPanel);
        mainWindow.setVisible(true);
    }
//this sets up all the location of the ship buttons, sets their size's, and gives them a action listener
    
    public void labels() {
        JLabel lblHomeBase = new JLabel("HOME BASE GRID");
        lblHomeBase.setFont(new Font("JetBrains Mono", Font.PLAIN, 30));
        lblHomeBase.setBounds(620, -25, 100, 100);
        lblHomeBase.setSize(700, 100);

        JLabel lblAttack = new JLabel("ATTACK GRID");
        lblAttack.setFont(new Font("JetBrains Mono", Font.PLAIN, 30));
        lblAttack.setBounds(1200, -25, 100, 100);
        lblAttack.setSize(800, 100);

        JLabel lblShips = new JLabel("SHIPS");
        lblShips.setFont(new Font("JetBrains Mono", Font.PLAIN, 30));
        lblShips.setBounds(200, -25, 100, 100);
        lblShips.setSize(800, 100);

        JLabel lblRotation = new JLabel("ROTATION");
        lblRotation.setFont(new Font("JetBrains Mono", Font.PLAIN, 30));
        lblRotation.setBounds(180, 425, 100, 100);
        lblRotation.setSize(800, 100);
        
        
        endMessage.setFont(new Font("JetBrains Mono", Font.PLAIN, 30));
        endMessage.setForeground(Color.white);
        endMessage.setBounds(1050, 600, 100, 100);
        endMessage.setSize(800, 100);
        
        mainWindow.add(endMessage);
        mainWindow.add(lblHomeBase);
        mainWindow.add(lblAttack);
        mainWindow.add(lblShips);
        mainWindow.add(lblRotation);
    }
//the creates and sets the sizes/locations for all sorts of labels in the mainWindow
    
    public void Cover(){
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setBounds(0, 0, 2000, 2080);
        menu.setBackground(Color.gray);
        menu.setBorder(border);
        
        JButton btnStartGame = new JButton();
        btnStartGame.setBackground(Color.green);
        btnStartGame.setText("START");
        btnStartGame.setFont(new Font("Dialog", Font.PLAIN, 20));
        btnStartGame.addActionListener(e -> listener.started(menu));
        
        JButton btnQuit = new JButton();
        btnQuit.setBackground(Color.green);
        btnQuit.setText("QUIT");
        btnQuit.setFont(new Font("Dialog", Font.PLAIN, 20));
        btnQuit.addActionListener(e -> {
                System.exit(0);
                });
        
        int x = 100;
        int y = 700;
        
        JLabel label = new JLabel();
        label.setText("DIFFICULTY");
        label.setFont(new Font("JetBrains Mono", Font.PLAIN, 30));
        label.setForeground(Color.white);
        label.setBounds(x,y-200,700,300);
        
        JLabel title = new JLabel();
        title.setText("BATTLESHIP");
        title.setFont(new Font("Dialog", Font.PLAIN, 60));
        label.setForeground(Color.white);
        title.setBounds(750,0,700,300);
        
        JRadioButton easy = new JRadioButton();
        JRadioButton medium = new JRadioButton();
        JRadioButton hard = new JRadioButton();
        JRadioButton impossible = new JRadioButton();
        easy.setText("EASY");
        medium.setText("MEDIUM");
        hard.setText("HARD");
        impossible.setText("IMPOSSIBLE");
        
        easy.addActionListener(e -> listener.easy());
        medium.addActionListener(e -> listener.medium());
        hard.addActionListener(e -> listener.hard());
        impossible.addActionListener(e -> listener.impossible());

        
        ImageIcon topIcon = new ImageIcon(getClass().getResource("cover.png"));
        JLabel pic = new JLabel(topIcon);
        pic.setBounds(0,0,1920,1080);
        
        btnStartGame.setBounds(650,800,200,50);
        btnQuit.setBounds(1000,800,200,50);
        
        easy.setBounds(x,y,100,40);
        medium.setBounds(x,y+75,100,40);
        hard.setBounds(x,y+150,100,40);
        impossible.setBounds(x,y+225,100,40);
        
        ButtonGroup grp = new ButtonGroup();
        grp.add(easy);
        grp.add(medium);
        grp.add(hard);
        grp.add(impossible);
        
        menu.add(title);
        menu.add(label);
        menu.add(btnQuit);
        menu.add(easy);
        menu.add(medium);
        menu.add(hard);
        menu.add(impossible);
        menu.add(btnStartGame);
        menu.add(pic);
        mainWindow.add(menu);
        mainWindow.setVisible(true);
    }
//this is the title page that displays the quit and start buttons, title art, and difficulty settings
    
    public void actionButtons(){
        JButton start = new JButton();
        start.setBounds(15,14,185,50);
        start.setText("START");
        
        JButton restart = new JButton();
        restart.setBounds(210,14,185,50);
        restart.setText("RESTART");
        
        start.addActionListener( e -> listener.unlockAttack());
        restart.addActionListener( e -> listener.restart());
        
        
        
        mainActionButtons.add(restart);
        mainActionButtons.add(start);
        mainWindow.add(mainActionButtons);
    }
//these are the actionButtons, the start and restart in the game
    
    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}



