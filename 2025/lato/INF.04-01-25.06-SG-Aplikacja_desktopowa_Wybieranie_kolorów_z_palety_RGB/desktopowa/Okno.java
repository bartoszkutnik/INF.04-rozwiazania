import javax.swing.*;
import java.awt.*;

public class Okno extends JFrame {
    int R = 255, G = 255, B = 255;

    public Okno() {
        setTitle("Wzornik kolorów. RGB. Wykonał Bartosz Kutnik");
        setSize(800, 490);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.decode("#FFF8DC"));

        JPanel kolorPanel = new JPanel(null);
        kolorPanel.setBackground(Color.WHITE);
        kolorPanel.setBounds(40, 25, 700, 90);
        mainPanel.add(kolorPanel);

        JLabel infoLabel = new JLabel("Dobierz kolor suwakami i zapisz przyciskiem: ");
        infoLabel.setBounds(40, 150, 300, 30);
        mainPanel.add(infoLabel);

        JLabel RLabel = new JLabel("R");
        RLabel.setBounds(40, 190, 50, 30);
        mainPanel.add(RLabel);

        JSlider RSlider = new JSlider(JSlider.HORIZONTAL, 0, 255, 255);
        RSlider.setBounds(70, 190, 630, 30);
        RSlider.setBackground(null);
        mainPanel.add(RSlider);

        JLabel RWartoscLabel = new JLabel("255");
        RWartoscLabel.setBounds(720, 190, 50, 30);
        mainPanel.add(RWartoscLabel);

        JLabel GLabel = new JLabel("G");
        GLabel.setBounds(40, 240, 50, 30);
        mainPanel.add(GLabel);

        JSlider GSlider = new JSlider(JSlider.HORIZONTAL, 0, 255, 255);
        GSlider.setBounds(70, 240, 630, 30);
        GSlider.setBackground(null);
        mainPanel.add(GSlider);

        JLabel GWartoscLabel = new JLabel("255");
        GWartoscLabel.setBounds(720, 240, 50, 30);
        mainPanel.add(GWartoscLabel);


        JLabel BLabel = new JLabel("B");
        BLabel.setBounds(40, 290, 50, 30);
        mainPanel.add(BLabel);

        JSlider BSlider = new JSlider(JSlider.HORIZONTAL, 0, 255, 255);
        BSlider.setBounds(70, 290, 630, 30);
        BSlider.setBackground(null);
        mainPanel.add(BSlider);

        JLabel BWartoscLabel = new JLabel("255");
        BWartoscLabel.setBounds(720, 290, 50, 30);
        mainPanel.add(BWartoscLabel);

        JButton pobierzButton = new JButton("Pobierz");
        pobierzButton.setBackground(Color.decode("#CD853F"));
        pobierzButton.setBounds(280, 330, 180, 28);
        mainPanel.add(pobierzButton);

        JLabel wartoscSuwakowLabel = new JLabel("255, 255, 255");
        wartoscSuwakowLabel.setBackground(Color.white);
        wartoscSuwakowLabel.setOpaque(true);
        wartoscSuwakowLabel.setBounds(280, 390, 180, 28);
        mainPanel.add(wartoscSuwakowLabel);

        add(mainPanel);

        RSlider.addChangeListener(e -> {
            R = RSlider.getValue();
            RWartoscLabel.setText(String.valueOf(R));
            kolorPanel.setBackground(new Color(R, G, B));
        });
        GSlider.addChangeListener(e -> {
            G = GSlider.getValue();
            GWartoscLabel.setText(String.valueOf(G));
            kolorPanel.setBackground(new Color(R, G, B));
        });
        BSlider.addChangeListener(e -> {
            B = BSlider.getValue();
            BWartoscLabel.setText(String.valueOf(B));
            kolorPanel.setBackground(new Color(R, G, B));
        });

        pobierzButton.addActionListener(v -> {
            wartoscSuwakowLabel.setText(R + ", " + G + ", " + B);
            wartoscSuwakowLabel.setBackground(new Color(R, G, B));
        });


    }
}
