/*Q.1 Write a Java Program to implement Command Design Pattern for Command Interface 
with execute() . Use this to create variety of commands for LightOnCommand, 
LightOffCommand, GarageDoorUpCommand, StereoOnWithCDComman.*/
interface Command {
    void execute();
}

class Light {
    void on() {
        System.out.println("Light is ON");
    }
    void off() {
        System.out.println("Light is OFF");
    }
}

class GarageDoor {
    void up() {
        System.out.println("Garage Door is OPEN");
    }
}

class Stereo {
    void on() {
        System.out.println("Stereo is ON");
    }
    void setCD() {
        System.out.println("CD is Inserted");
    }
    void setVolume(int v) {
        System.out.println("Volume set to " + v);
    }
}

class LightOnCommand implements Command {
    Light light;
    LightOnCommand(Light light) {
        this.light = light;
    }
    public void execute() {
        light.on();
    }
}

class LightOffCommand implements Command {
    Light light;
    LightOffCommand(Light light) {
        this.light = light;
    }
    public void execute() {
        light.off();
    }
}

class GarageDoorUpCommand implements Command {
    GarageDoor door;
    GarageDoorUpCommand(GarageDoor door) {
        this.door = door;
    }
    public void execute() {
        door.up();
    }
}

class StereoOnWithCDCommand implements Command {
    Stereo stereo;
    StereoOnWithCDCommand(Stereo stereo) {
        this.stereo = stereo;
    }
    public void execute() {
        stereo.on();
        stereo.setCD();
        stereo.setVolume(10);
    }
}

class RemoteControl {
    Command slot;
    void setCommand(Command c) {
        slot = c;
    }
    void buttonPressed() {
        slot.execute();
    }
}

public class Q1 {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light light = new Light();
        GarageDoor door = new GarageDoor();
        Stereo stereo = new Stereo();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command garageUp = new GarageDoorUpCommand(door);
        Command stereoCD = new StereoOnWithCDCommand(stereo);

        remote.setCommand(lightOn);
        remote.buttonPressed();

        remote.setCommand(lightOff);
        remote.buttonPressed();

        remote.setCommand(garageUp);
        remote.buttonPressed();

        remote.setCommand(stereoCD);
        remote.buttonPressed();
    }
}
