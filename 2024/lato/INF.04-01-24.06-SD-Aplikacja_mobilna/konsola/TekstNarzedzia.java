//************************************************
//        klasa: TekstNarzedzia
//        opis: Klasa reprezentuje narzędzia do pracy z tekstem. Wykonuje zliczanie samogłosek oraz usuwanie powtórzeń w tekscie.
//        metody: zliczSamogloski(String tekst) - zwraca liczbe samogłosek w podanym tekscie
//        usunPowtorzenia(String tekst) - zwraca tekst bez powtórzeń (duplikatów)
//        autor: Bartosz Kutnik
//************************************************

public class TekstNarzedzia {
    public static int zliczSamogloski(String tekst) {
        if (tekst == null || tekst.isEmpty()) {
            return 0;
        }
        int liczbaSamoglosek = 0;
        String samogloski = "aąeęiouóyAĄEĘIOUÓY";

        for (int i = 0; i < tekst.length(); i++) {
            char c = tekst.charAt(i);

            if (samogloski.indexOf(c) != -1) {
                liczbaSamoglosek++;
            }
        }
        return liczbaSamoglosek;
    }

    public static String usunPowtorzenia(String tekst) {
        if (tekst == null || tekst.isEmpty()) {
            return "";
        }
        StringBuilder czystyTekst = new StringBuilder();
        czystyTekst.append(tekst.charAt(0));

        for (int i = 1; i < tekst.length(); i++) {
            char aktualny = tekst.charAt(i);
            char poprzedni = tekst.charAt(i - 1);

            if (aktualny != poprzedni) {
                czystyTekst.append(aktualny);
            }
        }
        return czystyTekst.toString();
    }
}
