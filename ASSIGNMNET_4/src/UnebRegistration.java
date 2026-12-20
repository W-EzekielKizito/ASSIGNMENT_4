public class UnebRegistration {
    Candidate candidate;
    String regId;

    UnebRegistration(String name, String school, String centre, double paid) {
        candidate = new Candidate(name, school, centre, paid);
        regId = "UNEB-" + Candidate.examYear + "-" + centre;
    }

    void approveIfPaid(double extraAmount) {
        if (paidTotal(extraAmount) >= Candidate.regFee) {
            candidate.status = "REGISTERED";
        }
    }
    double paidTotal(double extraAmount) {
        return "REGISTERED".equals(candidate.status) ? Candidate.regFee : extraAmount;
    }

    void showInfo() {
        System.out.println(regId + " | " + candidate.name + " | " + candidate.status);
    }

    public static void main(String[] args) {
        UnebRegistration c1 = new UnebRegistration("Grace", "MengO SS", "U0045", 120000);
        UnebRegistration c2 = new UnebRegistration("David", "Kisubi", "U0112", 50000);

        c2.approveIfPaid(70000);
        c1.showInfo();
        c2.showInfo();
    }
}
