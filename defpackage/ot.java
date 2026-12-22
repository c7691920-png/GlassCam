package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ot implements rt, ap {
    public final /* synthetic */ int a;

    @Override // defpackage.ap
    public double b(double d) {
        return d;
    }

    @Override // defpackage.rt
    public String c(float f) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.2f×", Float.valueOf(f));
            case 1:
                return String.format(Locale.US, "%.2f", Float.valueOf(f));
            default:
                return String.format(Locale.US, "%+d", Integer.valueOf(Math.round(f * 100.0f)));
        }
    }
}
