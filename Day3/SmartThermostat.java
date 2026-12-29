
public class SmartThermostat {
    public static void main(String[] args) {

        char season = 'S';
        int temp = 26;

        switch (season) {

            case 'S':
                if (temp > 28)
                    System.out.println("High Cool");
                else if (temp >= 23)
                    System.out.println("Eco Cool");
                else
                    System.out.println("Fan Only");
                break;

            case 'W':
                if (temp < 16)
                    System.out.println("High Heat");
                else if (temp <= 22)
                    System.out.println("Eco Heat");
                else
                    System.out.println("Fan Only");
                break;

            default:
                System.out.println("Invalid Season");
        }
    }
}

