package daily_homework;

public class Switch {

    public static void main(String[] args) {

        // 1. Print month name on the basis of month number
        int month = 3;
        switch (month) {
            case 1: System.out.println("January"); break;
            case 2: System.out.println("February"); break;
            case 3: System.out.println("March"); break;
            case 4: System.out.println("April"); break;
            case 5: System.out.println("May"); break;
            case 6: System.out.println("June"); break;
            case 7: System.out.println("July"); break;
            case 8: System.out.println("August"); break;
            case 9: System.out.println("September"); break;
            case 10: System.out.println("October"); break;
            case 11: System.out.println("November"); break;
            case 12: System.out.println("December"); break;
            default: System.out.println("Invalid month number");
        }

        // 2. Print month number on the basis of month name
        String monthName = "March";
        switch (monthName) {
            case "January": System.out.println(1); break;
            case "February": System.out.println(2); break;
            case "March": System.out.println(3); break;
            case "April": System.out.println(4); break;
            default: System.out.println("Invalid month name");
        }

        // 3. Print week name on the basis of week number
        int week = 5;
        switch (week) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid week number");
        }

        // 4. Print employee ID on the basis of employee name
        String empName = "Harish";
        switch (empName) {
            case "Harish": System.out.println("EMP101"); break;
            case "Om": System.out.println("EMP102"); break;
            case "Ravi": System.out.println("EMP103"); break;
            default: System.out.println("Employee not found");
        }
    }
}

