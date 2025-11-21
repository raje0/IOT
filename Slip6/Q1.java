// Q.1 Write a Java Program to implement command pattern to test Remote Control 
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

class RemoteControl {
    Command slot;
    void setCommand(Command command) {
        slot = command;
    }
    void buttonPressed() {
        slot.execute();
    }
}

public class Q1 {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();
        Light light = new Light();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        remote.setCommand(lightOn);
        remote.buttonPressed();

        remote.setCommand(lightOff);
        remote.buttonPressed();
    }
}
