import java.util.*;
public class HealthKiosk {
    public static void main(String[] args) {
        // Task 0
        System.out.println("Hello! Welcome to Ashesi Health Kiosk");

        // Task 1: Service Router
        char sc;
        System.out.print("""
        Select
        P → Pharmacy
        L → Lab
        T → Triage
        C → Counseling
        """);
        System.out.print("Enter a service code (P/L/T/C): ");
        Scanner input = new Scanner(System.in);
        sc = input.next().charAt(0);
        sc = Character.toUpperCase(sc);
        int service = 0;
        switch (sc) {
            case 'P'->{
                    service = 1;
                    System.out.println("Go to: Pharmacy Desk");
            }
            case 'L'->{
                    service = 2;
                    System.out.println("Go to: Lab Desk");
            }
            case 'T'->{
                    service = 3;
                    System.out.println("Go to: Triage Desk");
            }
            case 'C'->{
                    service = 4;
                    System.out.println("Go to: Counseling Desk");
            }
            default ->
                    System.out.println("Invalid service code");
        }

        //Task 2: Mini Health Metric
        double metric = 0;
        if (service == 3) {
            System.out.println("Choose health metric: A=BMI, B=Dosage round-up, C=Trig helper");
            char option;
            option = input.next().charAt(0);
            option = Character.toUpperCase(option);

            //BMI
            double bmi = 0;
            if (option == 'A') {
                System.out.print("Enter weight(kg): ");
                double weight;
                weight = input.nextDouble();
                System.out.print("Enter height(m): ");
                double height;
                height = input.nextDouble();
                bmi = weight / (height * height);
                System.out.println("BMI: " + Math.round(bmi * 10) / 10.0);
                metric = Math.round(bmi * 10) / 10.0;
                if (bmi < 18.5) {
                    System.out.println("Category: Underweight");
                } else if (bmi < 25.0) {
                    System.out.println("Category: Normal");
                } else if (bmi < 30.0) {
                    System.out.println("Category: Overweight");
                } else if (bmi >= 30.0) {
                    System.out.println("Category: Obese");
                }
            }

        // Dosage round-up

        else if (option == 'B') {
            int tablets;
            System.out.print("Enter required dosage (mg): ");
            double dosage;
            dosage = input.nextDouble();
            tablets = (int) Math.ceil(dosage / 250.0);
            System.out.println("Number of tablets: " + tablets);
            metric = tablets;
            }
        //Simple trig helper
        else if (option == 'C') {
            System.out.print("Enter angle (degrees): ");
            double angle;
            angle = input.nextDouble();
            double radians = Math.toRadians(angle);
            double sinValue = Math.round(Math.sin(radians) * 1000) / 1000.0;
            double cosValue = Math.round(Math.cos(radians) * 1000) / 1000.0;
            System.out.println("sin of "+angle+" = " + sinValue + "  and its cos = " + cosValue);
            metric = sinValue * 100;
            }
        //Task 3: ID sanity check
        char randCharacter;
        randCharacter = (char) ('A' + (int)(Math.random() * 26)); //Random letter between A and Z
        String id;
        id = "" + randCharacter;
        int num1 = 3 + (int)((Math.random()*7)); // Random number between 3 and 9
        id += num1;
        int num2 = 3 + (int)((Math.random()*7)); // Random number between 3 and 9
        id += num2;
        int num3 = 3 + (int)((Math.random()*7)); // Random number between 3 and 9
        id += num3;
        int num4 = 3 + (int)((Math.random()*7)); // Random number between 3 and 9
        id += num4;

        boolean correctId = true;
        if (id.length() != 5) {
            System.out.println("Invalid length");
            correctId = false;
            }
        else if (!Character.isLetter(id.charAt(0))) {
            System.out.println("Invalid: first character must be a letter");
            correctId = false;
            }
        else {
            if (!Character.isDigit(num1)) {
                System.out.println("Invalid: last 4 must be digits");
                correctId = false;
                }
            else if (!Character.isDigit(num2)) {
                System.out.println("Invalid: last 4 must be digits");
                correctId = false;
            }
            else if (!Character.isDigit(num3)) {
                System.out.println("Invalid: last 4 must be digits");
                correctId = false;
            }
            else if (!Character.isDigit(num4)) {
                System.out.println("Invalid: last 4 must be digits");
                correctId = false;
            }
        }

        if (correctId) {
            System.out.println("ID OK");
            System.out.println("ID is " + id);
        }

        //Task 4: Secure Display Code
        System.out.println("Enter your first name: ");
        String firstName = input.nextLine();
        char baseCode = Character.toUpperCase(firstName.charAt(0));
        char shiftedLetter = (char) ('A' + (baseCode - 'A' + 2) % 26);
        String idLast2 = id.substring(3);
        int metricInt = (int) Math.round(metric);
        String code = shiftedLetter + idLast2 + "-"  + metricInt;
        System.out.println("Display code: " + code);

        //Task 5: Service summary
        System.out.print("Summary: ");
        if (service == 1) {
            System.out.print("PHARMACY | ");
            System.out.println("ID= "+id+" | Code="+code);
        }
        else if( service == 2) {
            System.out.print("LAB | ");
            System.out.println("ID= "+id+" | Code="+code);
        }
        else if( service == 3) {
            System.out.print("TRIAGE | ");
            System.out.print("ID= " + id + " | Code=" + code);
            if (option == 'A') {
                System.out.println(" | BMI="+ bmi);
            }
            else if (option == 'B') {
                System.out.println("Number of tablets: " + metric);
            }
            else if (option == 'C') {
                System.out.println("Metric: "+ metric);
            }
            }
        else if( service == 4) {
            System.out.print("COUNSELING | ");
            System.out.println("ID= " + id + " | Code=" + code);

        }}
    }
}