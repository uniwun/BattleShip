import java.awt.*;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.*;

public class OtherButton extends JButton {
    int row;
    int col;
    //these are the row and column positions for each button in the grid
    
    public OtherButton() {
        super();
        this.row = 0;
        this.col = 0;
    }
    //this creates a custom button that extends JButton and initializes its row and column to 0
}