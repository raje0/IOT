/*Q.1 Write a Java Program to implement Facade Design Pattern for Home Theater */
class DVDPlayer {
    void on() { System.out.println("DVD Player ON"); }
    void play(String movie) { System.out.println("Playing movie: " + movie); }
    void off() { System.out.println("DVD Player OFF"); }
}

class Projector {
    void on() { System.out.println("Projector ON"); }
    void wideScreenMode() { System.out.println("Projector in Widescreen Mode"); }
    void off() { System.out.println("Projector OFF"); }
}

class TheaterLights {
    void dim(int level) { System.out.println("Lights dimmed to " + level + "%"); }
    void on() { System.out.println("Lights ON"); }
}

class Amplifier {
    void on() { System.out.println("Amplifier ON"); }
    void setVolume(int v) { System.out.println("Volume set to " + v); }
    void off() { System.out.println("Amplifier OFF"); }
}

class HomeTheaterFacade {
    DVDPlayer dvd;
    Projector projector;
    TheaterLights lights;
    Amplifier amp;

    HomeTheaterFacade(DVDPlayer d, Projector p, TheaterLights l, Amplifier a) {
        dvd = d;
        projector = p;
        lights = l;
        amp = a;
    }

    void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        lights.dim(10);
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }

    void endMovie() {
        System.out.println("Shutting movie theater down...");
        lights.on();
        projector.off();
        amp.off();
        dvd.off();
    }
}

public class Q1 {
    public static void main(String[] args) {
        DVDPlayer dvd = new DVDPlayer();
        Projector projector = new Projector();
        TheaterLights lights = new TheaterLights();
        Amplifier amp = new Amplifier();

        HomeTheaterFacade home = new HomeTheaterFacade(dvd, projector, lights, amp);

        home.watchMovie("Avengers");
        System.out.println();
        home.endMovie();
    }
}
