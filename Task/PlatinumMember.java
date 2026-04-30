class PlatinumMember extends Member implements IMemberOperation {
    private int freeSessions;
 
    public PlatinumMember() {}
 
    public PlatinumMember(String memberID, double monthlyFee, int freeSessions) {
        super(memberID, monthlyFee);
        this.freeSessions = freeSessions;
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
        System.out.println("Platinum Member ID: " + memberID);
        System.out.println("Monthly Fee: " + monthlyFee);
        System.out.println("Discounted Fee: " + discountedFee());
        System.out.println("Free Sessions: " + freeSessions);
        System.out.println("---------------------------");
    }
}