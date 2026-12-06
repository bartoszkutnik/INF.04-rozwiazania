public class Album {
    String artist;
    String album;
    int songsNumber;
    int year;
    int downloadNumber;

    public Album(String artist, String album, int songsNumber, int year, int downloadNumber) {
        this.artist = artist;
        this.album = album;
        this.songsNumber = songsNumber;
        this.year = year;
        this.downloadNumber = downloadNumber;
    }

    public int getDownloadNumber() {
        return downloadNumber;
    }

    public void setDownloadNumber(int downloadNumber) {
        this.downloadNumber = downloadNumber;
    }

    @Override
    public String toString() {
        return
                artist + "\n" + album + "\n" + songsNumber + "\n" + year + "\n" + downloadNumber;
    }
}
