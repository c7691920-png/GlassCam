package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class rw {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile z61 b = new z61();
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.c((int) 115.0f, new sw(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.c((int) 130.0f, new sw(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.c((int) 150.0f, new sw(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.c((int) 180.0f, new sw(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.c((int) 200.0f, new sw(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.d[0] / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static qw a(float f) {
        float f2;
        qw swVar;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        qw qwVar = (qw) b.b(i);
        if (qwVar != null) {
            return qwVar;
        }
        z61 z61Var = b;
        int iV = od1.v(z61Var.f, i, z61Var.d);
        if (iV >= 0) {
            return (qw) b.e[iV];
        }
        int i2 = -(iV + 1);
        int i3 = i2 - 1;
        if (i2 >= b.f) {
            sw swVar2 = new sw(new float[]{1.0f}, new float[]{f});
            b(f, swVar2);
            return swVar2;
        }
        float[] fArr = a;
        if (i3 < 0) {
            swVar = new sw(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = b.d[i3] / 100.0f;
            swVar = (qw) b.e[i3];
        }
        float f3 = b.d[i2] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f2 == f3 ? 0.0f : (f - f2) / (f3 - f2))) * 1.0f) + 0.0f;
        qw qwVar2 = (qw) b.e[i2];
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f4 = fArr[i4];
            float fB = swVar.b(f4);
            fArr2[i4] = ((qwVar2.b(f4) - fB) * fMax) + fB;
        }
        sw swVar3 = new sw(fArr, fArr2);
        b(f, swVar3);
        return swVar3;
    }

    public static void b(float f, sw swVar) {
        synchronized (c) {
            z61 z61VarA = b.clone();
            z61VarA.c((int) (f * 100.0f), swVar);
            b = z61VarA;
        }
    }
}
