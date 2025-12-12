package application;

import utilities.RemoteController;

public class Program {

    static void main(String[] args) {

        RemoteController controller1 = new RemoteController();
        controller1.on();
        controller1.moreSound();
        controller1.lessSound();
        controller1.muteSound();
        controller1.unmuteSound();
        controller1.playSound();
        controller1.stopSound();
        controller1.openMenu();
        controller1.closeMenu();

    }

}
