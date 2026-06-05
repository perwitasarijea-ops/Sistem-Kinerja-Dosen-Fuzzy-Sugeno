public class RuleResult {
    private final String namaRule;
    private final double alpha;
    private final double z;

    public RuleResult(String namaRule, double alpha, double z) {
        this.namaRule = namaRule;
        this.alpha = alpha;
        this.z = z;
    }

    public String getNamaRule() {
        return namaRule;
    }

    public double getAlpha() {
        return alpha;
    }

    public double getZ() {
        return z;
    }

    public double getAlphaZ() {
        return alpha * z;
    }
}
