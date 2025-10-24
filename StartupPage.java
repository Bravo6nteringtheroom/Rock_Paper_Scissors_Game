import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class StartupPage implements ActionListener {

    private JFrame frame;
    private JButton b1, b2;

    public StartupPage() {
        frame = new JFrame("Game");
        frame.setSize(480, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(Box.createVerticalGlue());

        JLabel message = new JLabel("Welcome to My Game");
        message.setFont(new Font("Arial", Font.BOLD, 32));
        message.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        message.setHorizontalAlignment(JLabel.CENTER);
        message.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        frame.add(message);

        b1 = new JButton("Play");
        b1.setAlignmentX(JButton.CENTER_ALIGNMENT);
        b1.setMaximumSize(new Dimension(320, 50));
        b1.setFocusable(false);
        b1.addActionListener(this);
        frame.add(b1);

        frame.add(Box.createVerticalStrut(20));

        b2 = new JButton("Exit");
        b2.setAlignmentX(JButton.CENTER_ALIGNMENT);
        b2.setMaximumSize(new Dimension(320, 50));
        b2.setFocusable(false);
        b2.addActionListener(this);
        frame.add(b2);

        frame.add(Box.createVerticalGlue());
        frame.setVisible(true);
    }

    static class Play_Frame extends JFrame implements ActionListener {

        JPanel panel = new JPanel();
        JLabel label = new JLabel();
        JButton Rock = new JButton();
        JButton Paper = new JButton();
        JButton Scissor = new JButton();
        JLabel result = new JLabel("");
        String[] Choices = {"Rock", "Paper", "Scissor"};
        String Result = "";
        String Winner = "";

        public Play_Frame() {
            setTitle("Play_Frame");
            setSize(480, 480);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setVisible(true);
            label.setAlignmentX(CENTER_ALIGNMENT);

            Rock.setText("Rock");
            Paper.setText("Paper");
            Scissor.setText("Scissor");

            Dimension buttonSize = new Dimension(150, 50);
            Rock.setPreferredSize(buttonSize);
            Rock.setMaximumSize(buttonSize);
            Rock.setMinimumSize(buttonSize);
            Paper.setPreferredSize(buttonSize);
            Paper.setMaximumSize(buttonSize);
            Paper.setMinimumSize(buttonSize);
            Scissor.setPreferredSize(buttonSize);
            Scissor.setMaximumSize(buttonSize);
            Scissor.setMinimumSize(buttonSize);

            Rock.addActionListener(this);
            Paper.addActionListener(this);
            Scissor.addActionListener(this);

            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

            label.setAlignmentX(CENTER_ALIGNMENT);
            Rock.setAlignmentX(CENTER_ALIGNMENT);
            Paper.setAlignmentX(CENTER_ALIGNMENT);
            Scissor.setAlignmentX(CENTER_ALIGNMENT);

            panel.add(label);
            panel.add(Box.createVerticalStrut(30));
            panel.add(Rock);
            panel.add(Box.createVerticalStrut(30));
            panel.add(Paper);
            panel.add(Box.createVerticalStrut(30));
            panel.add(Scissor);
            panel.add(Box.createVerticalStrut(20));
            panel.add(result);

            panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
            panel.setSize(80, 50);
            panel.add(label);
            add(panel);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == Rock) {
                Result = "Rock";
            } else if (e.getSource() == Paper) {
                Result = "Paper";
            } else {
                Result = "Scissor";
            }

            int Computer_Random_index = (int) (Math.random() * Choices.length);
            String Computer_Choice = Choices[Computer_Random_index];

            System.out.print(getResult());
            System.out.println("Computer choice is: " + Computer_Choice);

            if (getResult().equals(Computer_Choice)) {
                System.out.println("Its a tie");
                Winner = "Its a tie";
            } else {
                if (getResult().equals("Rock") && Computer_Choice.equals("Scissor")) {
                    System.out.println("You Won");
                    Winner = "You Won";
                }
                if (getResult().equals("Paper") && Computer_Choice.equals("Rock")) {
                    System.out.println("You Won");
                    Winner = "You Won";
                }
                if (getResult().equals("Scissor") && Computer_Choice.equals("Paper")) {
                    System.out.println("You Won");
                    Winner = "You Won";
                } else {
                    System.out.println("The Computer Won");
                    Winner = "The Bot Won";
                }
            }
            result.setText("You choose : " + Result + "|| The Bot choose " + Computer_Choice + "||" + Winner);
            result.setFont(new Font("Arial", Font.BOLD, 20));
            panel.add(result);
        }

        public String getResult() {
            return Result;
        }
    }

    class Play_Label extends JLabel {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            frame.dispose();
            Play_Frame play = new Play_Frame();
        } else if (e.getSource() == b2) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new StartupPage();
    }
}
