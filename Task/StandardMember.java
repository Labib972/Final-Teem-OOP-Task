class StandardMember extends Member implements IMemberOperation {
    private boolean groupClassAccess;
 
    public StandardMember() {}
 
    public StandardMember(String memberID, double monthlyFee, boolean groupClassAccess) {
        super(memberID, monthlyFee);
        this.groupClassAccess = groupClassAccess;
    }
 
    @Override
    public double discountedFee() {
        if (monthlyFee > 8000) {
            return monthlyFee * 0.92;
        }
        return monthlyFee;
    }
 
    @Override
    public void showInfo() {
        System.out.println("Standard Member ID: " + memberID);
        System.out.println("Monthly Fee: " + monthlyFee);
        System.out.println("Discounted Fee: " + discountedFee());
        System.out.println("Group Class Access: " + groupClassAccess);
        System.out.println("---------------------------");
    }
}