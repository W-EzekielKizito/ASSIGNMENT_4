public class Candidate {
    static int examYear;
    static double regFee;
    static String gradingPolicy;

    String name;
    String school;
    String status;
    String centre;

    static {
        System.out.println("1. [STATIC BLOCK] Loading UNEB settings...");
        examYear = 2026;
        regFee = 120000;
        gradingPolicy = "D1=80-100%, D2=70-79%, C3=65-69%, P7=40-44%, F9<40%";
    }

    {
        System.out.println("2. [INSTANCE BLOCK] Setting default status and centre...");
        status = "PENDING";
        centre = "DEFAULT-CENTRE";
    }

    public Candidate(String name, String school, String centre, double paid) {
    }
}
