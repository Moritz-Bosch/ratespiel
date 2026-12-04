import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.concurrent.ThreadLocalRandom;

public class Zahlenraten {
    static int MyNumber = ThreadLocalRandom.current().nextInt(0, 1000 + 1);
    static int tries = 0;
    static JLabel text = new JLabel("Bitte gebe eine Zahl von 0 - 1000 ein");

    static void main() {
        //NextRound();
        openUI();

    }

    static void openUI() {
            JFrame frame = new JFrame("Guess the Number");
            frame.setSize(500, 500);
            frame.setLocation(100, 150);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JFrame.setDefaultLookAndFeelDecorated(true);

            Container frameContainer = new Container();
            frameContainer.setBounds(0, 0, 480, 480);
            frameContainer.setLayout(new BoxLayout(frameContainer, BoxLayout.Y_AXIS));

            Container textContainer = new Container();
            textContainer.setBounds(0, 50, 480, 50);
            textContainer.setLayout(new FlowLayout(FlowLayout.CENTER));
            textContainer.add(text);

            JButton button = new JButton("GUESS");
            Container buttonContainer = new Container();
            buttonContainer.setBounds(0, 180, 480, 50);
            buttonContainer.setLayout(new FlowLayout(FlowLayout.CENTER));
            buttonContainer.add(button);
            button.setPreferredSize(new Dimension(330, 40));

            JButton Restartbutton = new JButton("RESTART");
            Container RestartbuttonContainer = new Container();
            RestartbuttonContainer.setBounds(0, 180, 480, 50);
            RestartbuttonContainer.setLayout(new FlowLayout(FlowLayout.CENTER));
            RestartbuttonContainer.add(Restartbutton);
            Restartbutton.setPreferredSize(new Dimension(330, 40));
            Restartbutton.setVisible(false);

            JTextField textField = new JTextField();
            textField.setPreferredSize(new Dimension(350, 50));
            textField.addActionListener(event -> {
                button.doClick();
            });
            Container textFieldContainer = new Container();
            textFieldContainer.setBounds(0, 100, 480, 57);
            textFieldContainer.setLayout(new FlowLayout(FlowLayout.CENTER));
            textFieldContainer.add(textField);

            JLabel Fehlversuche = new JLabel();
            setTries(Fehlversuche);

            Restartbutton.addActionListener(event -> {
                button.setEnabled(true);
                Restartbutton.setVisible(false);
                MyNumber = ThreadLocalRandom.current().nextInt(0, 100 + 1);
                textField.setText("");
                tries = 0;
                setTries(Fehlversuche);
                text.setText("Bitte gebe eine Zahl von 0 - 1000 ein");
            });

            button.addActionListener(NextButtonClick -> {
                String TextFromTextfield = textField.getText();
                try {
                    int number = Integer.parseInt(TextFromTextfield);
                    guess(number, textField, Fehlversuche, button, Restartbutton);
                } catch (NumberFormatException e) {
                    text.setText("Nur Zahlen erlaubt! Rate weiter!");
                    textField.setText("");
                }
            });
            Container container = new Container();
            container.setPreferredSize(new Dimension(480, 150));
            container.add(Fehlversuche);
            container.setLayout(new FlowLayout(FlowLayout.RIGHT));
            frameContainer.add(container);
            frameContainer.add(textContainer);
            frameContainer.add(textFieldContainer);
            frameContainer.add(buttonContainer);
            frameContainer.add(RestartbuttonContainer);
            frameContainer.add(Box.createVerticalGlue());
            frameContainer.add(Box.createVerticalStrut(150));
            frame.add(frameContainer);
            frame.setLayout(null);
            frame.setVisible(true);
        }

        // static void NextRound() {
        // tries++;
        // Scanner scan = new Scanner(System.in);
        // System.out.println("Bitte gebe eine Zahl ein:");
        // int number = scan.nextInt();
        // guess(number);
        // }

        static void guess ( int number, JTextField textField, JLabel Fehlversuche, JButton button, JButton Restartbutton)
        {
            tries++;
            setTries(Fehlversuche);
            if (number == MyNumber) {
                text.setText("Richtig geraten. Du hattest " + tries + " Fehlversuche.");
                button.setEnabled(false);
                Restartbutton.setVisible(true);
            } else {
                textField.setText("");
                if (number < MyNumber) {
                    text.setText("Falsch geraten. Deine Zahl ist zu klein.");
                } else {
                    text.setText("Falsch geraten. Deine Zahl ist zu groß.");
                }
                // NextRound();
            }
        }

        private static void setTries (JLabel Fehlversuche){
            Fehlversuche.setText("Fehlversuche: " + tries);

        }
    }