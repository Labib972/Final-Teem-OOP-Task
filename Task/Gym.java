class Gym {
    private String name;
    private Member mm[];
 
    public Gym() {}
 
    public Gym(String name, int count) {
        this.name = name;
        this.mm = new Member[count];
    }
 
    public void addMember(Member m) {
        for (int i = 0; i < mm.length; i++) {
            if (mm[i] == null) {
                mm[i] = m;
                System.out.println("Member " + m.memberID + " added to " + name);
                return;
            }
        }
        System.out.println("Gym is full!");
    }
 
    public void removeMember(String memberID) {
        for (int i = 0; i < mm.length; i++) {
            if (mm[i] != null && mm[i].memberID.equals(memberID)) {
                mm[i] = null;
                System.out.println("Member " + memberID + " removed.");
                return;
            }
        }
        System.out.println("Member not found.");
    }
 
    public void showMembers() {
        System.out.println("\n--- All Members in " + name + " ---");
        for (Member m : mm) {
            if (m != null) {
                m.showInfo();
            }
        }
    }
 
    public void totalRevenue() {
        double total = 0;
        for (Member m : mm) {
            if (m != null) {
                if (m instanceof IMemberOperation) {
                    total += ((IMemberOperation) m).discountedFee();
                } else {
                    total += m.monthlyFee;
                }
            }
        }
        System.out.println("Total Monthly Revenue for " + name + ": " + total);
    }
}