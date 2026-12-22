package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dh {
    public static final float[] a;
    public static final float[] b;
    public static final lx0 c;
    public static final lx0 d;
    public static final lx0 e;
    public static final lx0 f;
    public static final lx0 g;
    public static final lx0 h;
    public static final lx0 i;
    public static final lx0 j;
    public static final lx0 k;
    public static final lx0 l;
    public static final lx0 m;
    public static final lx0 n;
    public static final lx0 o;
    public static final lx0 p;
    public static final r70 q;
    public static final r70 r;
    public static final lx0 s;
    public static final jo0 t;
    public static final yg[] u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        qc1 qc1Var = new qc1(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        qc1 qc1Var2 = new qc1(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        yg1 yg1Var = hm.l;
        lx0 lx0Var = new lx0("sRGB IEC61966-2.1", fArr, yg1Var, qc1Var, 0);
        c = lx0Var;
        lx0 lx0Var2 = new lx0("sRGB IEC61966-2.1 (Linear)", fArr, yg1Var, 1.0d, 0.0f, 1.0f, 1);
        d = lx0Var2;
        lx0 lx0Var3 = new lx0("scRGB-nl IEC 61966-2-2:2003", fArr, yg1Var, null, new ch(0), new ch(1), -0.799f, 2.399f, qc1Var, 2);
        e = lx0Var3;
        lx0 lx0Var4 = new lx0("scRGB IEC 61966-2-2:2003", fArr, yg1Var, 1.0d, -0.5f, 7.499f, 3);
        f = lx0Var4;
        lx0 lx0Var5 = new lx0("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, yg1Var, new qc1(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        g = lx0Var5;
        lx0 lx0Var6 = new lx0("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, yg1Var, new qc1(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        h = lx0Var6;
        lx0 lx0Var7 = new lx0("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new yg1(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        i = lx0Var7;
        lx0 lx0Var8 = new lx0("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, yg1Var, qc1Var, 7);
        j = lx0Var8;
        lx0 lx0Var9 = new lx0("NTSC (1953)", fArr2, hm.i, new qc1(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        k = lx0Var9;
        lx0 lx0Var10 = new lx0("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, yg1Var, new qc1(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        l = lx0Var10;
        lx0 lx0Var11 = new lx0("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, yg1Var, 2.2d, 0.0f, 1.0f, 10);
        m = lx0Var11;
        lx0 lx0Var12 = new lx0("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, hm.j, new qc1(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        n = lx0Var12;
        yg1 yg1Var2 = hm.k;
        lx0 lx0Var13 = new lx0("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, yg1Var2, 1.0d, -65504.0f, 65504.0f, 12);
        o = lx0Var13;
        lx0 lx0Var14 = new lx0("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, yg1Var2, 1.0d, -65504.0f, 65504.0f, 13);
        p = lx0Var14;
        r70 r70Var = new r70(14, 1, vg.b, "Generic XYZ");
        q = r70Var;
        long j2 = vg.c;
        r70 r70Var2 = new r70(15, 0, j2, "Generic L*a*b*");
        r = r70Var2;
        lx0 lx0Var15 = new lx0("None", fArr, yg1Var, qc1Var2, 16);
        s = lx0Var15;
        jo0 jo0Var = new jo0(17, j2, "Oklab");
        t = jo0Var;
        u = new yg[]{lx0Var, lx0Var2, lx0Var3, lx0Var4, lx0Var5, lx0Var6, lx0Var7, lx0Var8, lx0Var9, lx0Var10, lx0Var11, lx0Var12, lx0Var13, lx0Var14, r70Var, r70Var2, lx0Var15, jo0Var};
    }
}
