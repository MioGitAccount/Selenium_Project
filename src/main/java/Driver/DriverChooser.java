package Driver;


import Util.Constants;

public class DriverChooser {
    public static DriverType chooseDriver(String driverName){
        switch (driverName){
            case Constants.Chrome:
                return new Chrome();
            case Constants.FireFox:
                return new FireFox();
            default: return null;
        }
    }
}
