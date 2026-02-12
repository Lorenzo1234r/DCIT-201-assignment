public class GradeReport {

    // ==============================
    // Part 1: Overloaded methods
    // ==============================

    // Version 1: Two double scores
    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2.0;
    }

    // Version 2: Three double scores
    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3.0;
    }

    // Version 3: Array of double scores
    public static double calculateClassAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        double total = 0.0;
        for (double score : scores) {
            total += score;
        }
        return total / scores.length;
    }

    // ==============================
    // Part 2: High-level grade report
    // ==============================

    public static void executeGradeReport(double score) {
        if (!validateScore(score))
