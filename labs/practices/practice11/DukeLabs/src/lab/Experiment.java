package lab;

public class Experiment {
    private static int counter = 0;

    private int             id;
    private String          summary;
    private Measurement[]   measurements = new Measurement[10];

    public Experiment () {
        this("New Experiment");
    }

    public Experiment (String summary) {
        this.id     = ++counter;
        this.summary = summary;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void addMeasurement (String note, double value, String unit) {
        try {
            for (int i = 0; i < measurements.length; i++) {
                if (measurements[i] == null) {
                    measurements[i] = new Measurement(note, value, unit);
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder(String.format("""
                Experiment #%d
                %s
                Measurements:""", this.id, this.summary));

        for (int i = 0;i < measurements.length; i++) {
            if (measurements[i] == null) break;

            res.append(String.format("%n\t%d %s", (i + 1), measurements[i]));
        }

        return res.toString();
    }
}
