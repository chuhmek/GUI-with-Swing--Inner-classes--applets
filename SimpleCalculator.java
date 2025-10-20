import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.FlowLayout;

public class SimpleCalculator {
  public static void main(String[] args) {
    //create a panel
    JPanel windowContent= new JPanel();
    //set a layout manager
    FlowLayout f1 = new FlowLayout();
    windowContent.setLayout(f1);

    //instantiate controls
    JLabel label1 = new JLabel("Number 1:" );
    JTextField field1 = new JTextField(10);
    JLabel label2 = new JLabel("Number 2:" );
    JTextField field2 = new JTextField(10);
    JLabel label3 = new JLabel("Sum:" );
    JTextField result = new JTextField(10);
    result.setEditable(false);
    
    JButton go = new JButton("Add");
    

    //add controls to the panel
    windowContent.add(label1);
    windowContent.add(field1);
    windowContent.add(label2);
    windowContent.add(field2);
    windowContent.add(label3);
    windowContent.add(result);
    windowContent.add(go);

    JFrame frame = new JFrame("My first calculator");
    frame.setContentPane(windowContent);
    frame.setSize(400,100);
    frame.setVisible(true);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

   
        
  }
}
