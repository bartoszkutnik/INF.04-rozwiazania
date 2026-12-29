import javax.sound.sampled.Line;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;

public class Okno extends JFrame {
    public Okno(){
        setTitle("Szyfrowanie. Wykonane przez: Bartosz Kutnik");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setOpaque(true);
        mainPanel.setBackground(Color.decode("#5F9EA0"));

        JLabel wartoscKluczaLabel = new JLabel("Podaj wartość klucza");
        wartoscKluczaLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        wartoscKluczaLabel.setForeground(Color.decode("#FAEBD7"));
        wartoscKluczaLabel.setBounds(20, 15, 300, 30);
        mainPanel.add(wartoscKluczaLabel);

        JLabel podajTekstLabel = new JLabel("Podaj tekst");
        podajTekstLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        podajTekstLabel.setForeground(Color.decode("#FAEBD7"));
        podajTekstLabel.setBounds(20, 160, 300, 30);
        mainPanel.add(podajTekstLabel);

        JLabel tekstZaszyfrowanyLabel = new JLabel("Tekst zaszyfrowany");
        tekstZaszyfrowanyLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        tekstZaszyfrowanyLabel.setForeground(Color.decode("#FAEBD7"));
        tekstZaszyfrowanyLabel.setBounds(500, 15, 300, 30);
        mainPanel.add(tekstZaszyfrowanyLabel);

        JTextField wartoscKluczaField = new JTextField();
        wartoscKluczaField.setBounds(160, 80, 50, 20);
        mainPanel.add(wartoscKluczaField);

        JTextArea tekstJawnyArea = new JTextArea();
        tekstJawnyArea.setLineWrap(true);
        tekstJawnyArea.setWrapStyleWord(true);
        tekstJawnyArea.setBounds(30, 210, 300, 230);
        mainPanel.add(tekstJawnyArea);

        JPanel tekstZaszyfrowanyPanel = new JPanel(null);
        tekstZaszyfrowanyPanel.setBounds(500, 70, 330, 300);
        tekstZaszyfrowanyPanel.setOpaque(false);
        tekstZaszyfrowanyPanel.setBorder(new LineBorder(Color.decode("#FAEBD7"), 3, true));

        JLabel zaszyfrowanyTekst = new JLabel("");
        zaszyfrowanyTekst.setFont(new Font("Arial", Font.PLAIN, 18));
        zaszyfrowanyTekst.setBounds(20, 20, 300, 30);
        zaszyfrowanyTekst.setForeground(Color.white);
        tekstZaszyfrowanyPanel.add(zaszyfrowanyTekst);
        mainPanel.add(tekstZaszyfrowanyPanel);

        JButton zaszyfrujButton = new JButton("Zaszyfruj");
        zaszyfrujButton.setBackground(Color.decode("#ADD8E6"));
        zaszyfrujButton.setMargin(new Insets(0,0,0,0));
        zaszyfrujButton.setBounds(380, 280, 65, 30);
        mainPanel.add(zaszyfrujButton);

        JButton zapiszWPlikuButton = new JButton("Zapisz szyfr w pliku");
        zapiszWPlikuButton.setBackground(Color.decode("#ADD8E6"));
        zapiszWPlikuButton.setMargin(new Insets(0,0,0,0));
        zapiszWPlikuButton.setBounds(550, 400, 200, 30);
        mainPanel.add(zapiszWPlikuButton);


        add(mainPanel);

        zaszyfrujButton.addActionListener(v->{
            String tekstJawny = tekstJawnyArea.getText();
            int klucz = 0;
            try{
                klucz = Integer.parseInt(wartoscKluczaField.getText());
            }catch(NumberFormatException ex){
                klucz = 0;
            }

            String zaszyfrowanyTekstCezarem = zaszyfrujCezarem(tekstJawny,klucz);
            zaszyfrowanyTekst.setText(zaszyfrowanyTekstCezarem);
        });
        zapiszWPlikuButton.addActionListener(v->{
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    Files.writeString(fc.getSelectedFile().toPath(), zaszyfrowanyTekst.getText());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
    public static String zaszyfrujCezarem(String tekstJawny, int klucz) {
        StringBuilder zaszyfrowanyTekst = new StringBuilder();

        for (int i = 0; i < tekstJawny.length(); i++) {
            char znak = tekstJawny.charAt(i);

            if (znak >= 'a' && znak <= 'z') {
                int pozycja = znak - 'a';
                int nowaPozycja = (pozycja + klucz) % 26;
                if (nowaPozycja < 0) {
                    nowaPozycja += 26;
                }
                char zaszyfrowanyZnak = (char) (nowaPozycja + 'a');
                zaszyfrowanyTekst.append(zaszyfrowanyZnak);
            } else {
                zaszyfrowanyTekst.append(znak);
            }
        }


        return zaszyfrowanyTekst.toString();
    }
}
