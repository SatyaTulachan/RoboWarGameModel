import robocode.*;

public class MyRobot extends Robot {

    public void run() {
        while (true) {
            ahead(100);        // move forward 100 pixels
            turnRight(90);     // turn right 90 degrees
        }
    }

    // fires when it sees an enemy
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(2);               // shoot with power 2
    }
}