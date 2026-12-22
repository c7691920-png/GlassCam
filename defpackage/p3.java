package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class p3 implements Comparator {
    public static final p3 b = new p3(0);
    public static final p3 c = new p3(1);
    public static final p3 d = new p3(2);
    public static final p3 e = new p3(3);
    public static final p3 f = new p3(4);
    public final /* synthetic */ int a;

    public /* synthetic */ p3(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                vv0 vv0VarF = ((b21) obj).f();
                vv0 vv0VarF2 = ((b21) obj2).f();
                int iCompare = Float.compare(vv0VarF.a, vv0VarF2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(vv0VarF.b, vv0VarF2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(vv0VarF.d, vv0VarF2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(vv0VarF.c, vv0VarF2.c);
            case 1:
                vv0 vv0VarF3 = ((b21) obj).f();
                vv0 vv0VarF4 = ((b21) obj2).f();
                int iCompare4 = Float.compare(vv0VarF4.c, vv0VarF3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(vv0VarF3.b, vv0VarF4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(vv0VarF3.d, vv0VarF4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(vv0VarF4.a, vv0VarF3.a);
            case 2:
                er0 er0Var = (er0) obj;
                er0 er0Var2 = (er0) obj2;
                int iCompare7 = Float.compare(((vv0) er0Var.d).b, ((vv0) er0Var2.d).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((vv0) er0Var.d).d, ((vv0) er0Var2.d).d);
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                sv svVar = (sv) obj;
                sv svVar2 = (sv) obj2;
                int i = 0;
                if (!g60.N(svVar) || !g60.N(svVar2)) {
                    if (g60.N(svVar)) {
                        return -1;
                    }
                    return g60.N(svVar2) ? 1 : 0;
                }
                l80 l80VarU = g60.U(svVar);
                l80 l80VarU2 = g60.U(svVar2);
                if (g60.p(l80VarU, l80VarU2)) {
                    return 0;
                }
                Object[] objArrCopyOf = new l80[16];
                int i2 = 0;
                while (l80VarU != null) {
                    int i3 = i2 + 1;
                    if (objArrCopyOf.length < i3) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                        g60.u(objArrCopyOf, "copyOf(this, newSize)");
                    }
                    if (i2 != 0) {
                        j8.Y(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i2);
                    }
                    objArrCopyOf[0] = l80VarU;
                    i2++;
                    l80VarU = l80VarU.s();
                }
                Object[] objArrCopyOf2 = new l80[16];
                int i4 = 0;
                while (l80VarU2 != null) {
                    int i5 = i4 + 1;
                    if (objArrCopyOf2.length < i5) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i5, objArrCopyOf2.length * 2));
                        g60.u(objArrCopyOf2, "copyOf(this, newSize)");
                    }
                    if (i4 != 0) {
                        j8.Y(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i4);
                    }
                    objArrCopyOf2[0] = l80VarU2;
                    i4++;
                    l80VarU2 = l80VarU2.s();
                }
                int iMin = Math.min(i2 - 1, i4 - 1);
                if (iMin >= 0) {
                    while (g60.p(objArrCopyOf[i], objArrCopyOf2[i])) {
                        if (i != iMin) {
                            i++;
                        }
                    }
                    return g60.A(((l80) objArrCopyOf[i]).t(), ((l80) objArrCopyOf2[i]).t());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            case 4:
                l80 l80Var = (l80) obj;
                l80 l80Var2 = (l80) obj2;
                int iA = g60.A(l80Var2.n, l80Var.n);
                return iA != 0 ? iA : g60.A(l80Var.hashCode(), l80Var2.hashCode());
            case 5:
                return f60.l(Integer.valueOf(((j7) obj).b), Integer.valueOf(((j7) obj2).b));
            default:
                l80 l80Var3 = (l80) obj;
                l80 l80Var4 = (l80) obj2;
                int iA2 = g60.A(l80Var3.n, l80Var4.n);
                return iA2 != 0 ? iA2 : g60.A(l80Var3.hashCode(), l80Var4.hashCode());
        }
    }
}
