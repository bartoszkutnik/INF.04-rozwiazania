import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class Okno extends JFrame {
    JLabel zdjecieLabel = new JLabel(new ImageIcon(getClass().getResource("pocztowka.png")));
    JLabel cenaLabel = new JLabel("Cena: 1 zł");

    public Okno() {
        setSize(780, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Nadaj Przesyłkę, PESEL: 000000000");
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);

        JPanel rodzajPrzesylkiPanel = new JPanel(null);
        rodzajPrzesylkiPanel.setBorder(new TitledBorder("Rodzaj przesyłki"));
        rodzajPrzesylkiPanel.setBounds(40, 20, 230, 130);

        JRadioButton pocztowkaButton = new JRadioButton("Pocztówka");
        pocztowkaButton.setBounds(15, 25, 100, 30);
        pocztowkaButton.setSelected(true);

        JRadioButton listButton = new JRadioButton("List");
        listButton.setBounds(15, 55, 100, 30);

        JRadioButton paczkaButton = new JRadioButton("Paczka");
        paczkaButton.setBounds(15, 85, 100, 30);

        ButtonGroup radioGroup = new ButtonGroup();
        radioGroup.add(pocztowkaButton);
        radioGroup.add(listButton);
        radioGroup.add(paczkaButton);

        rodzajPrzesylkiPanel.add(pocztowkaButton);
        rodzajPrzesylkiPanel.add(listButton);
        rodzajPrzesylkiPanel.add(paczkaButton);

        mainPanel.add(rodzajPrzesylkiPanel);

        JPanel daneAdresowePanel = new JPanel(null);
        daneAdresowePanel.setBorder(new TitledBorder("Dane adresowe"));
        daneAdresowePanel.setBounds(370, 20, 350, 220);

        JLabel ulicaNumerLabel = new JLabel("Ulica z numerem");
        ulicaNumerLabel.setBounds(25, 20, 100, 30);
        JTextField ulicaNumerField = new JTextField();
        ulicaNumerField.setBounds(20, 50, 300, 25);

        JLabel kodPocztowyLabel = new JLabel("Kod pocztowy");
        kodPocztowyLabel.setBounds(25, 80, 100, 30);
        JTextField kodPocztowyField = new JTextField();
        kodPocztowyField.setBounds(20, 110, 150, 25);

        JLabel miastoLabel = new JLabel("Miasto");
        miastoLabel.setBounds(25, 140, 100, 30);
        JTextField miastoField = new JTextField();
        miastoField.setBounds(20, 170, 300, 25);


        daneAdresowePanel.add(ulicaNumerField);
        daneAdresowePanel.add(ulicaNumerLabel);
        daneAdresowePanel.add(kodPocztowyLabel);
        daneAdresowePanel.add(kodPocztowyField);
        daneAdresowePanel.add(miastoLabel);
        daneAdresowePanel.add(miastoField);

        mainPanel.add(daneAdresowePanel);

        JButton sprawdzCeneButton = new JButton("Sprawdź Cenę");
        sprawdzCeneButton.setBounds(40, 155, 230, 25);

        mainPanel.add(sprawdzCeneButton);


        zdjecieLabel.setBounds(40, 195, 100, 63);
        mainPanel.add(zdjecieLabel);


        cenaLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cenaLabel.setForeground(Color.BLACK);
        cenaLabel.setBounds(165, 185, 150, 50);
        mainPanel.add(cenaLabel);


        JButton zatwierdzButton = new JButton("Zatwierdź");
        zatwierdzButton.setBounds(40, 280, 680, 25);
        mainPanel.add(zatwierdzButton);

        add(mainPanel);

        sprawdzCeneButton.addActionListener(e -> {
            String cena;
            ImageIcon zdjecie;
            if (pocztowkaButton.isSelected()) {
                cena = "Cena: 1 zł";
                zdjecie = new ImageIcon(getClass().getResource("pocztowka.png"));
                zdjecieLabel.setIcon(zdjecie);
                cenaLabel.setText(cena);
            } else if (listButton.isSelected()) {
                cena = "Cena: 1,5 zł";
                zdjecie = new ImageIcon(getClass().getResource("list.png"));
                zdjecieLabel.setIcon(zdjecie);
                cenaLabel.setText(cena);
            } else if (paczkaButton.isSelected()) {
                cena = "Cena: 10 zł";
                zdjecie = new ImageIcon(getClass().getResource("paczka.png"));
                zdjecieLabel.setIcon(zdjecie);
                cenaLabel.setText(cena);
            }
        });

        zatwierdzButton.addActionListener(e -> {
            boolean czyPrawidlowy = true;
            String kodPocztowy = kodPocztowyField.getText();

            for (int i = 0; i < kodPocztowy.length(); i++) {
                char c = kodPocztowy.charAt(i);
                if (!Character.isDigit(c)) {
                    czyPrawidlowy = false;
                    break;
                }
                ;
            }

            if (kodPocztowy.length() != 5) {
                JOptionPane.showMessageDialog(this, "Nieprawidłowa liczba cyfr w kodzie pocztowym");
            } else if (!czyPrawidlowy) {
                JOptionPane.showMessageDialog(this, "Kod pocztowy powinien się składać z samych cyfr");
            } else {
                JOptionPane.showMessageDialog(this, "Dane przesyłki zostały wprowadzone");
            }
        });


    }
}
