package courseenrollment;

class Payment {
    private Enrollment enrollment;
    private double amount;

    public Payment(Enrollment enrollment, double amount) {
        this.enrollment = enrollment;
        this.amount = amount;
    }

    public double getAmount() { return amount; }

    public Receipt generateReceipt() {
        return new Receipt(enrollment.getStudent(), enrollment.getCourse(), amount);
    }
}