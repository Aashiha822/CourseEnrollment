package courseenrollment;

class PremiumStudent extends Student {
    private double discountPct;

    public PremiumStudent(String name, String email, double discountPct) {
        super(name, email);
        this.discountPct = discountPct;
    }

    @Override
    public double getPayableFee(Course c) {
        return c.getFee() * (1 - discountPct / 100);
    }

    @Override
    public String toString() {
        return super.getName() + " (Premium - " + discountPct + "% off)";
    }
}

