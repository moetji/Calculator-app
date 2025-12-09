import java.awt.*;
import java.awt.event.*;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class calculate implements ActionListener{
    JFrame frame;
    JTextField textField;
    JButton [] numButtons = new JButton[10];
    JButton[] numfunction = new JButton[8];

    JButton addButton , divButton,sButton, mulButton ,equalButton,deleteButton, decimButton,clrButton;
    JPanel panel;
    
    Font myFont = new Font("Ink free",Font.BOLD,30);
    
    double num1 =0 ,num2 =0, result = 0;
    char operation; 

    calculate(){
        //setting the frame 
        frame = new JFrame("calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 550);
        frame.setLayout(null);

        //setting up the text field
        textField = new JTextField();
        textField.setBounds(50,25,300,50);
        textField.setFont(myFont);
        textField.setEditable(false);

        //adding buttons
        addButton = new JButton("+");
        sButton = new JButton("-");
        equalButton = new JButton("=");
        divButton = new JButton("/");
        mulButton = new JButton("*");
        deleteButton = new JButton("delete");
        decimButton = new JButton(".");
        clrButton = new JButton("clear");

        numfunction[0] = addButton;
        numfunction[1] = sButton;
        numfunction[2] = divButton;
        numfunction[3] = equalButton;
        numfunction[4] = mulButton;
        numfunction[5] = decimButton;
        numfunction[6] = clrButton;
        numfunction[7] = deleteButton;

        for(int i =0; i < 8 ; i++){
            numfunction[i].addActionListener(this);
            numfunction[i].setFont(myFont);
            numfunction[i].setFocusable(false);
        }
        for(int i =0; i < 10 ; i++){
           numButtons[i] = new JButton(String.valueOf(i));
           numButtons[i].addActionListener(this);
           numButtons[i].setFont(myFont);
           numButtons[i].setFocusable(false);
        }

        deleteButton.setBounds(50,430,145,50);
        clrButton.setBounds(205,430,145,50);

        panel = new JPanel();
        panel.setBounds(50,100,300,300);
        panel.setLayout(new GridLayout(4,4,10,10));
        panel.setBackground(Color.red);//background color

        //adding the buttons
        panel.add(numButtons[1]);
        panel.add(numButtons[2]);
        panel.add(numButtons[3]);
        panel.add(addButton);

        //second row 

        panel.add(numButtons[4]);
        panel.add(numButtons[5]);
        panel.add(numButtons[6]);
        panel.add(sButton);
        
        //third row
        panel.add(numButtons[7]);
        panel.add(numButtons[8]);
        panel.add(numButtons[9]);
        panel.add(mulButton);
        panel.add(decimButton);
        panel.add(numButtons[0]);
        panel.add(equalButton);
        panel.add(divButton);
      

         //adding to the frame
         frame.add(panel);
         frame.add(deleteButton);
         frame.add(clrButton);
        frame.add(textField);
        frame.setVisible(true);
    }
    public static void main(String[] args) {
       calculate calc = new calculate();

       
    }
    @Override
    public void actionPerformed(ActionEvent e){
        for(int i =0; i <10;i++){
            if(e.getSource()== numButtons[i]){
                textField.setText(textField.getText().concat(String.valueOf(i)));
            }
        }
        if(e.getSource()==decimButton){
             textField.setText(textField.getText().concat("."));
        }
         if(e.getSource()==addButton){
            num1 =Double.parseDouble(textField.getText());
            operation = '+';
            textField.setText("");
        }
          if(e.getSource()==sButton){
            num1 =Double.parseDouble(textField.getText());
            operation = '-';
            textField.setText("");
        }
          if(e.getSource()==mulButton){
            num1 =Double.parseDouble(textField.getText());
            operation = '*';
            textField.setText("");
        }
          if(e.getSource()==divButton){
            num1 =Double.parseDouble(textField.getText());
            operation = '/';
            textField.setText("");
        }
        //clear  
        if(e.getSource()== clrButton){
            textField.setText("");
        }

        if(e.getSource()== deleteButton){
            String text = textField.getText();
            if(text.length()>0){
                textField.setText(text.substring(0, text.length() -1));
            }
        }

        //eqUAL button
        if(e.getSource()==equalButton){
            num2 = Double.parseDouble(textField.getText());
            switch(operation){
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1/ num2; break;
            }
            textField.setText(String.valueOf(result));
        }

      
      
      
      
    }
}