package application.ui.custom.panel;

import application.ui.custom.Input.NumberText;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;

import static java.awt.Color.black;

public class SudokuPanel extends JPanel {

   public SudokuPanel(final List<NumberText> textFields){
       var dimension = new Dimension(170,170);
       setSize(dimension);
       setPreferredSize(dimension);
       setBorder(new LineBorder(black, 2, true));
       setVisible(true);
       textFields.forEach(this::add);
   }
}
