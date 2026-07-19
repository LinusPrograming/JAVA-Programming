// Program to Push Buttons

import java.awt.*;
import java.awt.event.*;

class AWT_Button extends Frame// implements ActionListener
{
	Button a,b;

	AWT_Button()
	{
		addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent w)
            {
                System.exit(0);
            }
		});

		// Set layout to insert buttons
		setLayout(new FlowLayout());
		
		// Create objects of button class
		
		b = new Button("Hello");
		a = new Button("Click");
			
		// set position of that buttons
		
	//b.setBounds(1000,1000,500,500);
	//	a.setBounds(1000,1000,500,500);

		// Add that buttons to frame
		this.add(a);
		this.add(b);
	}

	public static void main(String args[])
	{
		// Create new frame
		AWT_Button f = new AWT_Button();

		// set size of window
		f.setSize(400,400); 
		
		// set title of window
		f.setTitle("Linus Infosystems");

		// Display that frame
		f.setVisible(true);
	}
}
