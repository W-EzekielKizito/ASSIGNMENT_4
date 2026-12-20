public class UnebRegistration {
    Candidate candidate;
    String regId;

    UnebRegistration(String name, String school, String centre, double paid) {
        candidate = new Candidate(name, school, centre, paid);
        regId = "UNEB-" + Candidate.examYear + "-" + centre;
    }
}
