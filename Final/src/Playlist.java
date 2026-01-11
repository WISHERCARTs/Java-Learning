import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private List<Media> mediaList = new ArrayList<>();

    public void addMedia(Media media) {
        mediaList.add(media);
    }

    // รวมความยาวของทุก media ที่อยู่ใน Playlist
    public int getTotalDuration() {
        int total = 0;
        for (Media m : mediaList) { 
            total += m.getDuration(); 
        }
        return total;
    }
    
    // สั่งให้เล่น media ทุกตัวที่สามารถ play ได้
    public void playAll() {
        for (Media m : mediaList) {
            if (m instanceof Playable) {
                ((Playable) m).play(); // แคสต์ให้เป็น Playable แล้วเรียก play()
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Creating Media...");

        Song song = new Song("Bohemian Rhapsody", 355, "Queen", "Rock");
        Movie movie = new Movie("Inception", 148, "Christopher Nolan", 8.8);
        Podcast podcast = new Podcast("The Daily", 20, "Michael Barbaro", "News");

        System.out.println(song);
        System.out.println(movie);
        System.out.println(podcast);

        System.out.println("\nAdding Media to Playlist...");
        Playlist playlist = new Playlist();
        playlist.addMedia(song);
        playlist.addMedia(movie);
        playlist.addMedia(podcast);

        System.out.println("Total Playlist Duration: " + playlist.getTotalDuration() + " minutes");

        System.out.println("\nPlaying Playlist:");
        playlist.playAll();
    }
}
