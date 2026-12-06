import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class calci extends JFrame implements ActionListener{
    JTextField tf1,tf2,tf3;
    JButton add,sub,mul,div,clear;
    calci()
    {
        JLabel l1=new JLabel("First Number");
        JLabel l2=new JLabel("Second Number");
        JLabel l3=new JLabel("Result");

        l1.setBounds(30,30,100,30);
        l2.setBounds(30,80,100,30);
        l3.setBounds(30,130,100,30);

        tf1=new JTextField();
        tf2=new JTextField();
        tf3=new JTextField();

        tf1.setText("0");
        tf2.setText("0");
        tf3.setText("0");

        tf1.setBounds(150,30,120,30);
        tf2.setBounds(150,80,120,30);
        tf3.setBounds(150,130,120,30);

        tf3.setEditable(false);

        add=new JButton("+");
        sub=new JButton("-");
        mul=new JButton("*");
        div=new JButton("/");
        clear=new JButton("Clear");

        add.setBounds(20, 190, 50, 40);
        sub.setBounds(80, 190, 50, 40);
        mul.setBounds(140, 190, 50, 40);
        div.setBounds(200, 190, 50, 40);
        clear.setBounds(90, 250, 100, 40);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);

        add(l1);
        add(tf1);

        add(l2);
        add(tf2);

        add(l3);
        add(tf3);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(clear);

        //FrameTitle
        setTitle("Rohit's Calculator");
        setSize(320,370);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == clear)
        {
            tf1.setText("0");
            tf2.setText("0");
            tf3.setText("0");
        }
        double a=Double.parseDouble(tf1.getText());
        double b=Double.parseDouble(tf2.getText());
        double result=0;

        if(e.getSource()==add)
        {
            result=a+b;
        }
        if(e.getSource() == sub)
            result=a-b;
        if(e.getSource() == mul)
            result=a*b;
        if(e.getSource() ==div)
            result=a/b;
        tf3.setText(String.valueOf(result));
    }
    public static void main(String[] args)
    {
        calci cal=new calci();
    }
}
