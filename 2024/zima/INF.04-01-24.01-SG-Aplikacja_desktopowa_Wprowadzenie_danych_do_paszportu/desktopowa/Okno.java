import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class Okno extends JFrame {
    JLabel leftImage;
    JLabel rightImage;
    String numer = "000";

    public Okno() {
        setTitle("Wprowadzanie danych do paszportu: Wykonał: Bartosz Kutnik");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.decode("#5F9EA0"));
        mainPanel.setOpaque(true);

        JPanel polaPanel = new JPanel(null);
        polaPanel.setBackground(Color.decode("#5F9EA0"));
        polaPanel.setBounds(40, 30, 330, 120);
        JLabel numerLabel = new JLabel("Numer");
        numerLabel.setBounds(0, 0, 100, 30);
        numerLabel.setForeground(Color.BLACK);
        JTextField numerField = new JTextField();
        numerField.setBackground(Color.decode("#F0FFFF"));
        numerField.setBounds(100, 5, 270, 20);

        JLabel imieLabel = new JLabel("Imię");
        imieLabel.setBounds(0, 40, 100, 30);
        imieLabel.setForeground(Color.BLACK);
        JTextField imieField = new JTextField();
        imieField.setBackground(Color.decode("#F0FFFF"));
        imieField.setBounds(100, 45, 270, 20);

        JLabel nazwiskoLabel = new JLabel("Nazwisko");
        nazwiskoLabel.setBounds(0, 80, 100, 30);
        nazwiskoLabel.setForeground(Color.BLACK);
        JTextField nazwiskoField = new JTextField();
        nazwiskoField.setBackground(Color.decode("#F0FFFF"));
        nazwiskoField.setBounds(100, 85, 270, 20);

        polaPanel.add(numerField);
        polaPanel.add(numerLabel);
        polaPanel.add(imieLabel);
        polaPanel.add(imieField);
        polaPanel.add(nazwiskoLabel);
        polaPanel.add(nazwiskoField);


        JPanel oczyPanel = new JPanel(null);
        oczyPanel.setBackground(Color.decode("#5F9EA0"));
        TitledBorder border = new TitledBorder(new LineBorder(Color.WHITE, 3, true), "Kolor oczu");
        border.setTitleColor(Color.BLACK);
        oczyPanel.setBorder(border);
        oczyPanel.setBounds(40, 170, 350, 130);

        JRadioButton niebieskieButton = new JRadioButton("niebieskie");
        niebieskieButton.setSelected(true);
        niebieskieButton.setOpaque(false);
        niebieskieButton.setForeground(Color.BLACK);
        niebieskieButton.setBounds(30, 25, 200, 20);

        JRadioButton zieloneButton = new JRadioButton("zielone");
        zieloneButton.setOpaque(false);
        zieloneButton.setForeground(Color.BLACK);
        zieloneButton.setBounds(30, 55, 200, 20);

        JRadioButton piwneButton = new JRadioButton("piwne");
        piwneButton.setOpaque(false);
        piwneButton.setForeground(Color.BLACK);
        piwneButton.setBounds(30, 85, 200, 20);

        ButtonGroup group = new ButtonGroup();
        group.add(niebieskieButton);
        group.add(zieloneButton);
        group.add(piwneButton);
        oczyPanel.add(niebieskieButton);
        oczyPanel.add(zieloneButton);
        oczyPanel.add(piwneButton);


        JPanel zdjeciaPanel = new JPanel(new BorderLayout());
        zdjeciaPanel.setBounds(420, 35, 350, 180);
        zdjeciaPanel.setOpaque(false);

        leftImage = new JLabel(skalujZdjecie("src/000-zdjecie.jpg"));
        rightImage = new JLabel(skalujZdjecie("src/000-odcisk.jpg"));

        zdjeciaPanel.add(leftImage, BorderLayout.WEST);
        zdjeciaPanel.add(rightImage, BorderLayout.EAST);


        JButton button = new JButton("OK");
        button.setBackground(Color.decode("#F0FFFF"));
        button.setBounds(480, 270, 220, 40);


        mainPanel.add(polaPanel);
        mainPanel.add(oczyPanel);
        mainPanel.add(zdjeciaPanel);
        mainPanel.add(button);

        add(mainPanel);


        numerField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {

            }

            @Override
            public void focusLost(FocusEvent e) {
                numer = numerField.getText();

                String sciezkaZdjecie = "src/" + numer + "-zdjecie.jpg";
                String sciezkaOdcisk = "src/" + numer + "-odcisk.jpg";

                leftImage.setIcon(skalujZdjecie(sciezkaZdjecie));
                rightImage.setIcon(skalujZdjecie(sciezkaOdcisk));
            }
        });
        button.addActionListener(v->{
            String imie = imieField.getText().trim();
            String nazwisko = nazwiskoField.getText().trim();
            String numer = numerField.getText().trim();
            String kolorOczu = "niebieskie";

            if(niebieskieButton.isSelected()){
                kolorOczu = "niebieskie";
            }else if(zieloneButton.isSelected()){
                kolorOczu = "zielone";
            }else if(piwneButton.isSelected()){
                kolorOczu = "piwne";
            }

            if(!imie.isEmpty() && !nazwisko.isEmpty() && !numer.isEmpty()){
                JOptionPane.showMessageDialog(this, imie+" "+nazwisko+" kolor oczu "+kolorOczu);
            }else{
                JOptionPane.showMessageDialog(this, "Wprowadź dane");
            }
        });
    }

    private ImageIcon skalujZdjecie(String sciezka) {
        Image img = new ImageIcon(sciezka).getImage();
        return new ImageIcon(img.getScaledInstance(-1, 180, Image.SCALE_SMOOTH));
    }
}
