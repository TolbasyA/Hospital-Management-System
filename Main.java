public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Aruzhan", 65, "Diabetes");
        Doctor d1 = new Doctor(501, "Dr. Miras", "Cardiology", 7);
        Appointment a1 = new Appointment(1, p1, d1, "2025-12-20");

        System.out.println(p1);
        System.out.println("Is senior? " + p1.isSenior());
        System.out.println("Risk: " + p1.riskLevel());

        System.out.println(d1);
        System.out.println("Experienced? " + d1.isExperienced());
        System.out.println("Level: " + d1.getLevel());

        System.out.println(a1);
        System.out.println(a1.summary());

        a1.reschedule("2025-12-30");
        System.out.println("After reschedule: " + a1.summary());
    }
}