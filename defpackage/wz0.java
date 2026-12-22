package defpackage;

import android.graphics.Matrix;
import android.view.View;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wz0 extends s70 implements gx {
    public final /* synthetic */ int e;
    public static final wz0 f = new wz0(2, 0);
    public static final wz0 g = new wz0(2, 1);
    public static final wz0 h = new wz0(2, 2);
    public static final wz0 i = new wz0(2, 3);
    public static final wz0 j = new wz0(2, 4);
    public static final wz0 k = new wz0(2, 5);
    public static final wz0 l = new wz0(2, 6);
    public static final wz0 m = new wz0(2, 7);
    public static final wz0 n = new wz0(2, 8);
    public static final wz0 o = new wz0(2, 9);
    public static final wz0 p = new wz0(2, 10);
    public static final wz0 q = new wz0(2, 11);
    public static final wz0 r = new wz0(2, 12);
    public static final wz0 s = new wz0(2, 13);
    public static final wz0 t = new wz0(2, 14);
    public static final wz0 u = new wz0(2, 15);
    public static final wz0 v = new wz0(2, 16);
    public static final wz0 w = new wz0(2, 17);
    public static final wz0 x = new wz0(2, 18);
    public static final wz0 y = new wz0(2, 19);
    public static final wz0 z = new wz0(2, 20);
    public static final wz0 A = new wz0(2, 21);
    public static final wz0 B = new wz0(2, 22);
    public static final wz0 C = new wz0(2, 23);
    public static final wz0 D = new wz0(2, 24);
    public static final wz0 E = new wz0(2, 25);
    public static final wz0 F = new wz0(2, 26);
    public static final wz0 G = new wz0(2, 27);
    public static final wz0 H = new wz0(2, 28);
    public static final wz0 I = new wz0(2, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wz0(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        String str;
        kx kxVar;
        switch (this.e) {
            case 0:
                cc0 cc0Var = (cc0) obj2;
                return mg.Y(cc0Var.a, zz0.a(cc0Var.b, zz0.i, (dz0) obj));
            case 1:
                long j2 = ((sg) obj2).a;
                return j2 == 16 ? Boolean.FALSE : Integer.valueOf(wi0.d0(j2));
            case 2:
                return Integer.valueOf(((vw) obj2).d);
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                dc0 dc0Var = (dc0) obj2;
                return mg.Y(dc0Var.a, zz0.a(dc0Var.b, zz0.i, (dz0) obj));
            case 4:
                dz0 dz0Var = (dz0) obj;
                List list = ((xd0) obj2).d;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(zz0.a((wd0) list.get(i2), zz0.t, dz0Var));
                }
                return arrayList;
            case 5:
                return ((wd0) obj2).a.toLanguageTag();
            case 6:
                long j3 = ((io0) obj2).a;
                if (io0.b(j3, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(io0.d(j3));
                q7 q7Var = zz0.a;
                return mg.Y(fValueOf, Float.valueOf(io0.e(j3)));
            case 7:
                dz0 dz0Var2 = (dz0) obj;
                lr0 lr0Var = (lr0) obj2;
                sa1 sa1Var = new sa1(lr0Var.a);
                q7 q7Var2 = zz0.a;
                ab1 ab1Var = new ab1(lr0Var.b);
                Object objA = zz0.a(new xb1(lr0Var.c), zz0.q, dz0Var2);
                eb1 eb1Var = eb1.c;
                return mg.Y(sa1Var, ab1Var, objA, zz0.a(lr0Var.d, zz0.l, dz0Var2));
            case 8:
                dz0 dz0Var3 = (dz0) obj;
                r31 r31Var = (r31) obj2;
                return mg.Y(zz0.a(new sg(r31Var.a), zz0.p, dz0Var3), zz0.a(new io0(r31Var.b), zz0.r, dz0Var3), Float.valueOf(r31Var.c));
            case 9:
                dz0 dz0Var4 = (dz0) obj;
                x61 x61Var = (x61) obj2;
                sg sgVar = new sg(x61Var.a.c());
                xz0 xz0Var = zz0.p;
                Object objA2 = zz0.a(sgVar, xz0Var, dz0Var4);
                xb1 xb1Var = new xb1(x61Var.b);
                xz0 xz0Var2 = zz0.q;
                Object objA3 = zz0.a(xb1Var, xz0Var2, dz0Var4);
                vw vwVar = vw.e;
                Object objA4 = zz0.a(x61Var.c, zz0.m, dz0Var4);
                Object objA5 = zz0.a(new xb1(x61Var.h), xz0Var2, dz0Var4);
                Object objA6 = zz0.a(x61Var.i, zz0.n, dz0Var4);
                Object objA7 = zz0.a(x61Var.j, zz0.k, dz0Var4);
                xd0 xd0Var = xd0.f;
                Object objA8 = zz0.a(x61Var.k, zz0.s, dz0Var4);
                Object objA9 = zz0.a(new sg(x61Var.l), xz0Var, dz0Var4);
                Object objA10 = zz0.a(x61Var.m, zz0.j, dz0Var4);
                r31 r31Var2 = r31.d;
                return mg.Y(objA2, objA3, objA4, x61Var.d, x61Var.e, -1, x61Var.g, objA5, objA6, objA7, objA8, objA9, objA10, zz0.a(x61Var.n, zz0.o, dz0Var4));
            case 10:
                return Integer.valueOf(((ya1) obj2).a);
            case 11:
                db1 db1Var = (db1) obj2;
                return mg.Y(Float.valueOf(db1Var.a), Float.valueOf(db1Var.b));
            case 12:
                dz0 dz0Var5 = (dz0) obj;
                eb1 eb1Var2 = (eb1) obj2;
                xb1 xb1Var2 = new xb1(eb1Var2.a);
                xz0 xz0Var3 = zz0.q;
                return mg.Y(zz0.a(xb1Var2, xz0Var3, dz0Var5), zz0.a(new xb1(eb1Var2.b), xz0Var3, dz0Var5));
            case 13:
                dz0 dz0Var6 = (dz0) obj;
                mb1 mb1Var = (mb1) obj2;
                x61 x61Var2 = mb1Var.a;
                q7 q7Var3 = zz0.h;
                return mg.Y(zz0.a(x61Var2, q7Var3, dz0Var6), zz0.a(mb1Var.b, q7Var3, dz0Var6), zz0.a(mb1Var.c, q7Var3, dz0Var6), zz0.a(mb1Var.d, q7Var3, dz0Var6));
            case 14:
                long j4 = ((ob1) obj2).a;
                int i3 = ob1.c;
                Integer numValueOf = Integer.valueOf((int) (j4 >> 32));
                q7 q7Var4 = zz0.a;
                return mg.Y(numValueOf, Integer.valueOf((int) (j4 & 4294967295L)));
            case 15:
                long j5 = ((xb1) obj2).a;
                if (xb1.a(j5, xb1.c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(xb1.c(j5));
                q7 q7Var5 = zz0.a;
                return mg.Y(fValueOf2, new yb1(xb1.b(j5)));
            case 16:
                String str2 = ((te1) obj2).a;
                q7 q7Var6 = zz0.a;
                return str2;
            case 17:
                String str3 = ((hf1) obj2).a;
                q7 q7Var7 = zz0.a;
                return str3;
            case 18:
                return Integer.valueOf(((q01) obj2).a.g());
            case 19:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    return list3;
                }
                ArrayList arrayListR0 = lg.r0(list2);
                arrayListR0.addAll(list3);
                return arrayListR0;
            case 20:
                return (ie1) obj;
            case 21:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 22:
                hy0 hy0Var = (hy0) obj;
                ((hy0) obj2).getClass();
                return hy0Var;
            case 23:
                return (String) obj;
            case 24:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 == null) {
                    return list5;
                }
                ArrayList arrayListR1 = lg.r0(list4);
                arrayListR1.addAll(list5);
                return arrayListR1;
            case 25:
                Float f2 = (Float) obj;
                ((Number) obj2).floatValue();
                return f2;
            case 26:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 27:
                k0 k0Var = (k0) obj;
                k0 k0Var2 = (k0) obj2;
                if (k0Var == null || (str = k0Var.a) == null) {
                    str = k0Var2.a;
                }
                if (k0Var == null || (kxVar = k0Var.b) == null) {
                    kxVar = k0Var2.b;
                }
                return new k0(str, kxVar);
            case 28:
                return obj == null ? obj2 : obj;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                return ie1.a;
        }
    }
}
