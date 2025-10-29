import java.io.*;
import org.json.simple.*;
import org.json.simple.parser.*;

public class Main {
    public static void main(String[] args) {
        try {
            JSONParser parser = new JSONParser();
            JSONObject obj = (JSONObject) parser.parse(new FileReader("question.json"));
            JSONObject keys = (JSONObject) obj.get("keys");
            int n = ((Long) keys.get("n")).intValue();
            int k = ((Long) keys.get("k")).intValue();
            double[][] pts = new double[n][2];
            int idx = 0;
            for (int i = 1; i <= n; i++) {
                JSONObject d = (JSONObject) obj.get(String.valueOf(i));
                if (d == null) continue;
                int base = Integer.parseInt((String) d.get("base"));
                String val = (String) d.get("value");
                double dec = new java.math.BigInteger(val, base).doubleValue();
                pts[idx][0] = i;
                pts[idx][1] = dec;
                idx++;
            }
            int m = k - 1;
            double[][] A = new double[k][k + 1];
            for (int i = 0; i < k; i++) {
                double x = pts[i][0];
                double y = pts[i][1];
                for (int j = 0; j < k; j++) A[i][j] = Math.pow(x, m - j);
                A[i][k] = y;
            }
            double[] coeff = gauss(A, k);
            for (int i = 0; i < coeff.length; i++)
                System.out.print((char)('a' + i) + "=" + coeff[i] + " ");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static double[] gauss(double[][] a, int n) {
        for (int i = 0; i < n; i++) {
            int max = i;
            for (int j = i + 1; j < n; j++)
                if (Math.abs(a[j][i]) > Math.abs(a[max][i])) max = j;
            double[] t = a[i]; a[i] = a[max]; a[max] = t;
            for (int j = i + 1; j < n; j++) {
                double f = a[j][i] / a[i][i];
                for (int k = i; k <= n; k++) a[j][k] -= f * a[i][k];
            }
        }
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double s = a[i][n];
            for (int j = i + 1; j < n; j++) s -= a[i][j] * x[j];
            x[i] = s / a[i][i];
        }
        return x;
    }
}
