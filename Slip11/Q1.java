//Q.1 Write a java program to implement Adapter pattern to design Heart Model to Beat Model 

interface BeatModelInterface {
    int getHeartRate();
}

class HeartModel {
    int getHeartRate() {
        return 72;
    }
}

class HeartAdapter implements BeatModelInterface {
    HeartModel heart;

    HeartAdapter(HeartModel heart) {
        this.heart = heart;
    }

    public int getHeartRate() {
        return heart.getHeartRate();
    }
}

public class Q1 {
    public static void main(String[] args) {
        HeartModel heart = new HeartModel();
        BeatModelInterface beat = new HeartAdapter(heart);

        System.out.println("Heart Rate : " + beat.getHeartRate());
    }
}
