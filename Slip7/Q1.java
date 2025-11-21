// Q.1 Write a Java Program to implement undo command to test Ceiling fan.
interface Command {
    void execute();
    void undo();
}

class CeilingFan {
    static final int HIGH = 3;
    static final int MEDIUM = 2;
    static final int LOW = 1;
    static final int OFF = 0;
    
    int speed = OFF;

    void high() {
        speed = HIGH;
        System.out.println("Ceiling Fan HIGH");
    }

    void medium() {
        speed = MEDIUM;
        System.out.println("Ceiling Fan MEDIUM");
    }

    void low() {
        speed = LOW;
        System.out.println("Ceiling Fan LOW");
    }

    void off() {
        speed = OFF;
        System.out.println("Ceiling Fan OFF");
    }

    int getSpeed() {
        return speed;
    }
}

class FanHighCommand implements Command {
    CeilingFan fan;
    int prevSpeed;

    FanHighCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.high();
    }

    public void undo() {
        if (prevSpeed == CeilingFan.HIGH) fan.high();
        else if (prevSpeed == CeilingFan.MEDIUM) fan.medium();
        else if (prevSpeed == CeilingFan.LOW) fan.low();
        else fan.off();
    }
}

class FanOffCommand implements Command {
    CeilingFan fan;
    int prevSpeed;

    FanOffCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.off();
    }

    public void undo() {
        if (prevSpeed == CeilingFan.HIGH) fan.high();
        else if (prevSpeed == CeilingFan.MEDIUM) fan.medium();
        else if (prevSpeed == CeilingFan.LOW) fan.low();
        else fan.off();
    }
}

class RemoteControl {
    Command slot;
    Command undoCommand;

    void setCommand(Command command) {
        slot = command;
    }

    void buttonPressed() {
        slot.execute();
        undoCommand = slot;
    }

    void undoButtonPressed() {
        if (undoCommand != null)
            undoCommand.undo();
    }
}

public class Q1 {
    public static void main(String[] args) {
        CeilingFan fan = new CeilingFan();
        RemoteControl remote = new RemoteControl();

        Command fanHigh = new FanHighCommand(fan);
        Command fanOff = new FanOffCommand(fan);

        remote.setCommand(fanHigh);
        remote.buttonPressed();

        remote.setCommand(fanOff);
        remote.buttonPressed();

        remote.undoButtonPressed();
    }
}
