public class RuleBase {

    private static double min(double... values) {
        double min = values[0];
        for (double value : values) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }

    public static RuleResult[] hitungRule(
            double kR, double kS, double kT,
            double eR, double eS, double eT,
            double pR, double pS, double pT,
            double pmR, double pmS, double pmT) {

        RuleResult[] rules = new RuleResult[9];

        // Output Sugeno orde nol berupa konstanta:
        // Kurang = 40, Baik = 70, Sangat Baik = 90

        rules[0] = new RuleResult(
                "R1: IF Kehadiran Rendah THEN Kurang",
                kR,
                40
        );

        rules[1] = new RuleResult(
                "R2: IF Evaluasi Rendah AND Penelitian Rendah THEN Kurang",
                min(eR, pR),
                40
        );

        rules[2] = new RuleResult(
                "R3: IF Kehadiran Sedang AND Evaluasi Sedang AND Penelitian Sedang AND Pengabdian Sedang THEN Baik",
                min(kS, eS, pS, pmS),
                70
        );

        rules[3] = new RuleResult(
                "R4: IF Kehadiran Tinggi AND Evaluasi Tinggi AND Penelitian Tinggi THEN Sangat Baik",
                min(kT, eT, pT),
                90
        );

        rules[4] = new RuleResult(
                "R5: IF Evaluasi Tinggi AND Penelitian Tinggi THEN Sangat Baik",
                min(eT, pT),
                90
        );

        rules[5] = new RuleResult(
                "R6: IF Kehadiran Tinggi AND Evaluasi Sedang AND Penelitian Sedang THEN Baik",
                min(kT, eS, pS),
                70
        );

        rules[6] = new RuleResult(
                "R7: IF Kehadiran Sedang AND Evaluasi Tinggi AND Pengabdian Sedang THEN Baik",
                min(kS, eT, pmS),
                70
        );

        rules[7] = new RuleResult(
                "R8: IF Kehadiran Sedang AND Evaluasi Sedang AND Penelitian Rendah THEN Baik",
                min(kS, eS, pR),
                70
        );

        rules[8] = new RuleResult(
                "R9: IF Kehadiran Tinggi AND Evaluasi Sedang AND Penelitian Sedang AND Pengabdian Sedang THEN Sangat Baik",
                min(kT, eS, pS, pmS),
                90
        );

        return rules;
    }
}
