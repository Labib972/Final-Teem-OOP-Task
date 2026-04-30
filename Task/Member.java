abstract class Member {
    protected String memberID;
    protected double monthlyFee;
 
    public Member() {}
 
    public Member(String memberID, double monthlyFee) {
        this.memberID = memberID;
        this.monthlyFee = monthlyFee;
    }
 
    public abstract void showInfo();
}