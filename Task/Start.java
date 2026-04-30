
public class Start {
    public static void main(String[] args) {
        // Polymorphic behavior: Creating Member references pointing to subclass objects
        Member m1 = new PlatinumMember("P-101", 9000.0, 5);
        Member m2 = new StandardMember("S-202", 5000.0, true);
 
        // Creating Gym object
        Gym fitZone = new Gym("FitZone Elite", 5);
 
        // Demonstrating relevant methods
        fitZone.addMember(m1);
        fitZone.addMember(m2);
 
        fitZone.showMembers();
        fitZone.totalRevenue();
 
        fitZone.removeMember("S-202");
        fitZone.showMembers();
    }
}