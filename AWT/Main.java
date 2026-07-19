// Java AWT Label Program to Check
// if a number is Odd or event
// Using ActionListener
import java.awt.*;
import java.awt.event.*;

// Driver Class
public class Example3
    extends ActionListener {
    // Frame Label and Button Initialised
    private Frame frame;
    private Label label;
    private Button button;
    private Button button1;
    public int count = 0;

    // Constructor
    public Example3()
    {
        // Memory Allocated to frame
        frame = new Frame("Example 3 of AWT Label");

        // Memory Allocated to label
        label= new Label("Check if a Number is Even or Odd");
        //setLayout(new FlowLayout());
        // Memory Allocated to button
        button = new Button("Exit");
        button1 = new Button("Calculate");
       
        // button.setBounds(50,50,50,50);
        // Register ActionListener
        button.addActionListener(this);
        button1.addActionListener(this);
        
        // Add components to the frame
        frame.add(label, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);
        frame.add(button1, BorderLayout.NORTH);

        // Dimensions of Frame
        frame.setSize(500, 500);
        frame.setVisible(true);

        // Using WindowListener for closing the window
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
    }

    // Action Listener checks when
    // Button is Pressed
    @Override 
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == button) {
            String str;
            if (count % 2 == 0)
                str = count + " is Even";
            else
                str = count + " is odd";

            label.setText(str);
            count++;
        }
        if (e.getSource() == button1) {
            String str;
            if (count % 2 == 0)
                str = count + " is Even";
            else
                str = count + " is odd";

            label.setText(str);
            count++;
        }
       
    }

    // main function
    public static void main(String[] args)
    {
        Example3 example = new Example3();
    }
}