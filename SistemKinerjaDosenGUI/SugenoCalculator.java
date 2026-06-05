public class SugenoCalculator {

    public static SugenoResult hitung(double kehadiran, double evaluasi, double penelitian, double pengabdian) {
        SugenoResult result = new SugenoResult();

        // Kehadiran dan Evaluasi: domain 0 - 100
        result.kR = MembershipFunction.rendah(kehadiran, 50, 75);
        result.kS = MembershipFunction.sedang(kehadiran, 50, 75, 100);
        result.kT = MembershipFunction.tinggi(kehadiran, 75, 100);

        result.eR = MembershipFunction.rendah(evaluasi, 50, 75);
        result.eS = MembershipFunction.sedang(evaluasi, 50, 75, 100);
        result.eT = MembershipFunction.tinggi(evaluasi, 75, 100);

        // Penelitian: domain 0 - 5
        result.pR = MembershipFunction.rendah(penelitian, 1, 3);
        result.pS = MembershipFunction.sedang(penelitian, 1, 3, 5);
        result.pT = MembershipFunction.tinggi(penelitian, 3, 5);

        // Pengabdian: domain 0 - 4
        result.pmR = MembershipFunction.rendah(pengabdian, 1, 2.5);
        result.pmS = MembershipFunction.sedang(pengabdian, 1, 2.5, 4);
        result.pmT = MembershipFunction.tinggi(pengabdian, 2.5, 4);

        result.rules = RuleBase.hitungRule(
                result.kR, result.kS, result.kT,
                result.eR, result.eS, result.eT,
                result.pR, result.pS, result.pT,
                result.pmR, result.pmS, result.pmT
        );

        double totalAlphaZ = 0;
        double totalAlpha = 0;

        for (RuleResult rule : result.rules) {
            totalAlphaZ += rule.getAlphaZ();
            totalAlpha += rule.getAlpha();
        }

        if (totalAlpha == 0) {
            result.hasil = 0;
        } else {
            result.hasil = totalAlphaZ / totalAlpha;
        }

        if (result.hasil < 60) {
            result.kategori = "Kurang";
        } else if (result.hasil < 80) {
            result.kategori = "Baik";
        } else {
            result.kategori = "Sangat Baik";
        }

        return result;
    }
}
