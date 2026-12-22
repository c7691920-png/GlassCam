package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ch implements ap, qq, rt {
    public final /* synthetic */ int a;

    @Override // defpackage.qq
    public float a(float f) {
        return f;
    }

    @Override // defpackage.ap
    public double b(double d) {
        double d2;
        switch (this.a) {
            case 0:
                double dPow = d < 0.0d ? -d : d;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d2 = 0.9478672985781991d;
                } else {
                    d2 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d2, d);
            default:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
        }
    }

    @Override // defpackage.rt
    public String c(float f) {
        switch (this.a) {
            case 5:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 6:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 7:
                Locale locale = Locale.US;
                return Math.round(f * 100.0f) + "%";
            case 8:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 9:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 10:
                return String.format(Locale.US, "%+.2f", Float.valueOf(f));
            case 11:
                return String.format(Locale.US, "%+.2f", Float.valueOf(f));
            case 12:
                Locale locale2 = Locale.US;
                return Math.round(f * 100.0f) + "%";
            case 13:
                return Math.round(f) + "%";
            case 14:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 15:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 16:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 17:
                return String.format(Locale.US, "%+d", Integer.valueOf(Math.round(f * 100.0f)));
            case 18:
                return String.format(Locale.US, "%+d%%", Integer.valueOf(Math.round(f * 100.0f)));
            case 19:
                return String.format(Locale.US, "%+d%%", Integer.valueOf(Math.round(f * 100.0f)));
            case 20:
                return String.format(Locale.US, "%+d", Integer.valueOf(Math.round(f * 100.0f)));
            case 21:
                return String.format(Locale.US, "%+d", Integer.valueOf(Math.round(f * 100.0f)));
            case 22:
                Locale locale3 = Locale.US;
                return Math.round(f * 100.0f) + "%";
            case 23:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 24:
                Locale locale4 = Locale.US;
                return Math.round(f * 100.0f) + "%";
            case 25:
                Locale locale5 = Locale.US;
                return Math.round(f * 100.0f) + "%";
            case 26:
                Locale locale6 = Locale.US;
                return Math.round(f * 100.0f) + "%";
            case 27:
                return String.format(Locale.US, "%+d°", Integer.valueOf(Math.round(f)));
            case 28:
                return String.format(Locale.US, "%+d%%", Integer.valueOf(Math.round(f * 100.0f)));
            default:
                return String.format(Locale.US, "%+d%%", Integer.valueOf(Math.round(f * 100.0f)));
        }
    }
}
