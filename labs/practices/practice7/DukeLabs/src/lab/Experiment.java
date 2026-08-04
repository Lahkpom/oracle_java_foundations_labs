package lab;

public class Experiment {
    String          summary;
    Measurement[]   measurements = new Measurement[10];

    void addMeasurement (String note, double value, String unit) {
        for (int idx = 0; idx < measurements.length; idx++) {
            if (measurements[idx] == null) {
                measurements[idx] = new Measurement(note, value, unit);
                break;
            }
        }
    }

    String experimentReport () {
        StringBuilder res = new StringBuilder(String.format("%n%s%nMeasurements:", this.summary));

        for (int i = 0;i < measurements.length; i++) {
            if (measurements[i] == null) break;

            res.append(String.format("%n\t%d %s", (i + 1), measurements[i].toString()));
        }

        return res.toString();
    }
}
