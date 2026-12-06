import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Album> albumy = new ArrayList<>();

    public static void main(String[] args) {
        albumy = wczytajAlbumy();
        wyswietlAlbumy();
    }
    public static ArrayList<Album> wczytajAlbumy(){
        ArrayList<Album> albumy = new ArrayList<>();
        File dane = new File("src/Data.txt");
        try {
            Scanner scanner = new Scanner(dane);
            while(scanner.hasNextLine()){
                String artist = scanner.nextLine();
                String album = scanner.nextLine();
                int songsNumber = Integer.parseInt(scanner.nextLine());
                int year = Integer.parseInt(scanner.nextLine());
                int downloadNumber = Integer.parseInt(scanner.nextLine());

                albumy.add(new Album(artist,album,songsNumber,year,downloadNumber));

                if(scanner.hasNextLine()){
                    scanner.nextLine();
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return albumy;
    }
//    **********************************************
//    nazwa funkcji: wczytajAlbumy
//    opis funkcji: funkcja wyswietla wszystkie albumy z kolekcji w ktorej przechowywane sa albumy
//    parametry: brak
//    zwracany typ i opis: brak
//    autor: Bartosz Kutnik
//***********************************************
    public static void wyswietlAlbumy(){
        for (Album album : albumy){
            System.out.println(album);
            System.out.println();
        }
    }
}