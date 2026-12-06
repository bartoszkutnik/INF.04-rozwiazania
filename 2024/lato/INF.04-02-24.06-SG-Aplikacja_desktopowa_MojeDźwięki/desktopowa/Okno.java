import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Okno extends JFrame {
    ArrayList<Album> albumy;
    JLabel artistLabel;
    JLabel albumLabel;
    JLabel songsNumberLabel;
    JLabel yearLabel;
    JLabel downloadNumber;
    int indeks = 0;

    public Okno() {
        albumy = wczytajAlbumy();
        setTitle("MojeDźwieki, Wykonał: 0000000000");
        setSize(1200, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.decode("#2E8B57"));

        JButton leftButton = new JButton(new ImageIcon("src/obraz3.png"));
        leftButton.setBounds(30, 130, 96, 70);
        mainPanel.add(leftButton);
        JButton rightButton = new JButton(new ImageIcon("src/obraz2.png"));
        rightButton.setBounds(getWidth() - 140, 130, 96, 70);
        mainPanel.add(rightButton);

        JLabel imageLabel = new JLabel(new ImageIcon("src/obraz.png"));
        imageLabel.setBounds(200, 30, 200, 200);
        mainPanel.add(imageLabel);

        artistLabel = new JLabel(albumy.getFirst().artist);
        artistLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        artistLabel.setForeground(Color.WHITE);
        artistLabel.setBounds(430, 60, 800, 50);
        mainPanel.add(artistLabel);


        albumLabel = new JLabel(albumy.getFirst().album);
        albumLabel.setFont(new Font("Arial", Font.ITALIC, 30));
        albumLabel.setForeground(Color.WHITE);
        albumLabel.setBounds(430, 120, 500, 50);
        mainPanel.add(albumLabel);


        songsNumberLabel = new JLabel(albumy.getFirst().songsNumber + " utworów");
        songsNumberLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        songsNumberLabel.setForeground(Color.decode("#61D918"));
        songsNumberLabel.setBounds(430, 180, 500, 30);
        mainPanel.add(songsNumberLabel);

        yearLabel = new JLabel(String.valueOf(albumy.getFirst().year));
        yearLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        yearLabel.setForeground(Color.decode("#61D918"));
        yearLabel.setBounds(580, 180, 500, 30);
        mainPanel.add(yearLabel);


        downloadNumber = new JLabel(String.valueOf(albumy.getFirst().downloadNumber));
        downloadNumber.setFont(new Font("Arial", Font.PLAIN, 20));
        downloadNumber.setForeground(Color.decode("#61D918"));
        downloadNumber.setBounds(200, 260, 500, 30);
        mainPanel.add(downloadNumber);


        JButton pobierzButton = new JButton("Pobierz");
        pobierzButton.setFont(new Font("Arial", Font.BOLD, 20));
        pobierzButton.setBackground(Color.decode("#61D918"));
        pobierzButton.setForeground(Color.BLACK);
        pobierzButton.setBounds(350, 255, 100, 40);
        pobierzButton.setMargin(new Insets(0, 0, 0, 0));
        mainPanel.add(pobierzButton);


        add(mainPanel);


        leftButton.addActionListener(v -> {
            if (indeks - 1 < 0) {
                indeks = albumy.size() - 1;
            } else {
                indeks -= 1;
            }
            zmienAlbum(indeks);
        });
        rightButton.addActionListener(v -> {
            if (indeks + 1 >= albumy.size()) {
                indeks = 0;
            } else {
                indeks += 1;
            }
            zmienAlbum(indeks);
        });
        pobierzButton.addActionListener(v -> {
            int aktualnaLiczbaPobran = albumy.get(indeks).downloadNumber;
            albumy.get(indeks).setDownloadNumber(aktualnaLiczbaPobran + 1);
            downloadNumber.setText(String.valueOf(albumy.get(indeks).downloadNumber));
        });
    }

    public void zmienAlbum(int indeks) {
        artistLabel.setText(albumy.get(indeks).artist);
        albumLabel.setText(albumy.get(indeks).album);
        songsNumberLabel.setText(albumy.get(indeks).songsNumber + " utworów");
        yearLabel.setText(String.valueOf(albumy.get(indeks).year));
        downloadNumber.setText(String.valueOf(albumy.get(indeks).downloadNumber));
    }

    public static ArrayList<Album> wczytajAlbumy() {
        ArrayList<Album> albumy = new ArrayList<>();
        File dane = new File("src/Data.txt");
        try {
            Scanner scanner = new Scanner(dane);
            while (scanner.hasNextLine()) {
                String artist = scanner.nextLine();
                String album = scanner.nextLine();
                int songsNumber = Integer.parseInt(scanner.nextLine());
                int year = Integer.parseInt(scanner.nextLine());
                int downloadNumber = Integer.parseInt(scanner.nextLine());

                albumy.add(new Album(artist, album, songsNumber, year, downloadNumber));

                if (scanner.hasNextLine()) {
                    scanner.nextLine();
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return albumy;
    }

    public static void main(String[] args) {
        Okno okno = new Okno();
        okno.setVisible(true);
    }
}
