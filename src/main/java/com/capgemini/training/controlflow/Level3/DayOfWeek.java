package com.capgemini.training.controlflow.Level3;

class DayOfWeek {
    public static void main(String[] args) {

        // Check whether three command-line arguments are provided
        if (args.length != 3) {
            System.out.println("Please provide month, day and year.");
            return;
        }

        // Get month, day and year from command-line arguments
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Check valid month
        if (m < 1 || m > 12 || d < 1) {
            System.out.println("Invalid date.");
            return;
        }

        // Calculate adjusted year
        int y0 = y - (14 - m) / 12;

        // Calculate year value
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate adjusted month
        int m0 = m + 12 * ((14 - m) / 12) - 2;

        // Calculate day of the week
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Display day based on calculated value
        switch (d0) {

            case 0:
                System.out.println("Sunday");
                break;

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            default:
                System.out.println("Invalid date.");
        }
    }
}