package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.Method;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class d2 implements ol, z90, db, r90, d61, x40, tq0, cb1, mt0 {
    public static final /* synthetic */ d2 A;
    public static final /* synthetic */ d2 B;
    public static final /* synthetic */ d2 C;
    public static final /* synthetic */ d2 D;
    public static final /* synthetic */ d2 E;
    public static final d2 F;
    public static final d2 G;
    public static final d2 H;
    public static final d2 I;
    public static final /* synthetic */ d2 J;
    public static final d2 K;
    public static final d2 L;
    public static final d2 M;
    public static final d2 N;
    public static final d2 O;
    public static final d2 P;
    public static final zh1 Q;
    public static final j9 e = new j9(-1.0f, -1.0f);
    public static final j9 f = new j9(0.0f, -1.0f);
    public static final j9 g = new j9(1.0f, -1.0f);
    public static final j9 h = new j9(-1.0f, 0.0f);
    public static final j9 i = new j9(0.0f, 0.0f);
    public static final j9 j = new j9(1.0f, 0.0f);
    public static final j9 k = new j9(-1.0f, 1.0f);
    public static final j9 l = new j9(0.0f, 1.0f);
    public static final j9 m = new j9(1.0f, 1.0f);
    public static final i9 n = new i9(-1.0f);
    public static final i9 o = new i9(0.0f);
    public static final h9 p;
    public static final h9 q;
    public static final d2 r;
    public static final /* synthetic */ d2 s;
    public static final /* synthetic */ d2 t;
    public static final d2 u;
    public static final d2 v;
    public static final d2 w;
    public static final sn x;
    public static final d2 y;
    public static final /* synthetic */ d2 z;
    public final /* synthetic */ int d;

    static {
        new i9(1.0f);
        p = new h9(-1.0f);
        q = new h9(0.0f);
        r = new d2(1);
        s = new d2(2);
        t = new d2(3);
        u = new d2(4);
        v = new d2(5);
        w = new d2(6);
        x = new sn(1.0f, 1.0f);
        y = new d2(7);
        z = new d2(8);
        A = new d2(9);
        B = new d2(10);
        C = new d2(11);
        D = new d2(12);
        E = new d2(13);
        F = new d2(14);
        G = new d2(15);
        H = new d2(16);
        I = new d2(17);
        J = new d2(18);
        K = new d2(19);
        L = new d2(20);
        M = new d2(21);
        N = new d2(22);
        O = new d2(23);
        P = new d2(24);
        Q = new zh1();
    }

    public /* synthetic */ d2(int i2) {
        this.d = i2;
    }

    public static final boolean n() {
        Class cls = AndroidComposeView.B0;
        try {
            if (AndroidComposeView.B0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                AndroidComposeView.B0 = cls2;
                AndroidComposeView.C0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = AndroidComposeView.C0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.cb1
    public float a() {
        return Float.NaN;
    }

    @Override // defpackage.d61
    public boolean b(Object obj, Object obj2) {
        switch (this.d) {
            case 15:
                return false;
            case 19:
                return obj == obj2;
            default:
                return g60.p(obj, obj2);
        }
    }

    @Override // defpackage.cb1
    public long c() {
        int i2 = sg.h;
        return sg.g;
    }

    @Override // defpackage.z90
    public void d() {
    }

    @Override // defpackage.z90
    public void e() {
    }

    @Override // defpackage.db
    public long f() {
        return 9205357640488583168L;
    }

    @Override // defpackage.cb1
    public ta g() {
        return null;
    }

    @Override // defpackage.db
    public rn getDensity() {
        return x;
    }

    @Override // defpackage.db
    public LayoutDirection getLayoutDirection() {
        return LayoutDirection.d;
    }

    @Override // defpackage.tq0
    public long h(long j2, int i2, h2 h2Var) {
        h2Var.getClass();
        p11 p11Var = (p11) h2Var.f;
        return new io0(p11.a(p11Var, p11Var.h, j2, p11Var.g)).a;
    }

    @Override // defpackage.tq0
    public pk0 i() {
        return mk0.a;
    }

    @Override // defpackage.r90
    public int j(Object obj) {
        return -1;
    }

    @Override // defpackage.x40
    public void k(n80 n80Var) {
        n80Var.a();
    }

    @Override // defpackage.tq0
    public Object l(long j2, n11 n11Var, hl hlVar) {
        n11 n11Var2 = new n11(n11Var.k, hlVar);
        n11Var2.j = j2;
        ie1 ie1Var = ie1.a;
        Object objK = n11Var2.k(ie1Var);
        return objK == CoroutineSingletons.d ? objK : ie1Var;
    }

    @Override // defpackage.tq0
    public boolean m() {
        return false;
    }

    public String toString() {
        switch (this.d) {
            case 15:
                return "NeverEqualPolicy";
            case 19:
                return "ReferentialEqualityPolicy";
            case 21:
                return "StructuralEqualityPolicy";
            default:
                return super.toString();
        }
    }

    public d2(AndroidComposeView androidComposeView) {
        this.d = 28;
        lt0.a.getClass();
    }
}
