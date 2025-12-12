package utilities;

public class RemoteController implements Controller {

    private int sound;
    private boolean on;
    private boolean functional;

    public RemoteController() {
        this.sound = 50;
        this.on = true;
        this.functional = false;
    }

    @Override
    public void on() {
        this.setOn(true);
    }

    @Override
    public void off() {
        this.setOn(false);
    }

    @Override
    public void openMenu() {
        if (this.getOn()) {
        System.out.println();
        System.out.println("-----Opening Menu-----");
        System.out.println("Is connected? " + this.getOn());
        System.out.println("Is playing " + this.getFunctional());
        System.out.println("Sound: " + this.getSound());

        for (int i = 0; i <= this.getSound(); i += 10) {
            System.out.print(">");
            }
        } else  {
            System.out.println("The menu cannot be opened without turning on the controller.");
        }
    }

    @Override
    public void closeMenu() {
        if (this.getOn()) {
            System.out.println();
            System.out.println("-----Closing menu-----");
        } else {
            System.out.println("The menu cannot be closed without the remote being turned on.\n");
        }
    }

    @Override
    public void moreSound() {
        if (this.getOn()) {
            this.setSound(this.getSound() + 5);
        } else  {
            System.out.println("The volume cannot be changed without the remote control being turned on.");
        }
    }

    @Override
    public void lessSound() {
        if (this.getOn()) {
            this.setSound(this.getSound() - 5);
        } else   {
            System.out.println("The volume cannot be changed without the remote control being turned on.");
        }

    }

    @Override
    public void muteSound() {
        if (this.getOn() && this.getSound() > 0) {
            this.setSound(0);

        } else   {
            System.out.println("It's not possible to change it with the controller turned off.");
        }
    }

    @Override
    public void unmuteSound() {
        if (this.getOn() && this.getSound() <= 0) {
            this.setSound(50);
        } else   {
            System.out.println("It's not possible to change it with the controller turned off.");
        }
    }

    @Override
    public void playSound() {
        if (this.getOn() && !(this.getFunctional())) {
            this.setFunctional(true);
        } else {
            System.out.println();
            System.out.println("You cannot play or pause with the remote control turned off.");
        }
    }

    @Override
    public void stopSound() {
        if (this.getOn() && this.getFunctional()) {
            this.setFunctional(false);
        } else  {
            System.out.println();
            System.out.println("You cannot play or pause with the remote control turned off.");
        }
    }

    private int getSound() {
        return sound;
    }

    private void setSound(int sound) {
        this.sound = sound;
    }

    private boolean getOn() {
        return on;
    }

    private void setOn(boolean on) {
        this.on = on;
    }

    private boolean getFunctional() {
        return functional;
    }

    private void setFunctional(boolean functional) {
        this.functional = functional;
    }
}
