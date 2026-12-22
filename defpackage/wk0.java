package defpackage;

import android.view.View;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class wk0 {
    public static int A(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        throw new IllegalArgumentException(z1.l("type needs to be >= FIRST and <= LAST, type=", i));
    }

    public static final int B(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final boolean C(long j) {
        long j2 = (j & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j2) & (j2 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public static final boolean D(long j) {
        return (j & 9223372034707292159L) == 9205357640488583168L;
    }

    public static final qr0 E(Object obj, d61 d61Var) {
        int i = u1.b;
        return new qr0(obj, d61Var);
    }

    public static final gm0 F(Object obj, sj sjVar) {
        Object objK = sjVar.K();
        if (objK == nj.a) {
            objK = E(obj, d2.M);
            sjVar.d0(objK);
        }
        gm0 gm0Var = (gm0) objK;
        gm0Var.setValue(obj);
        return gm0Var;
    }

    public static final int G(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((j2) arrayList.get(i4)).a;
            if (i5 < 0) {
                i5 += i2;
            }
            int iA = g60.A(i5, i);
            if (iA < 0) {
                i3 = i4 + 1;
            } else {
                if (iA <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final void H(sj sjVar, gx gxVar, Object obj) {
        if (sjVar.O || !g60.p(sjVar.K(), obj)) {
            sjVar.d0(obj);
            sjVar.b(obj, gxVar);
        }
    }

    public static final void I(kq0 kq0Var, int i, int i2) {
        int i3 = 1 << i;
        int i4 = kq0Var.g;
        if ((i4 & i3) == 0) {
            kq0Var.g = i3 | i4;
            kq0Var.c[(kq0Var.d - kq0Var.t().a) + i] = i2;
        } else {
            k2.A("Already pushed argument " + kq0Var.t().b(i));
            throw null;
        }
    }

    public static final void J(kq0 kq0Var, int i, Object obj) {
        int i2 = 1 << i;
        int i3 = kq0Var.h;
        if ((i3 & i2) == 0) {
            kq0Var.h = i2 | i3;
            kq0Var.e[(kq0Var.f - kq0Var.t().b) + i] = obj;
        } else {
            k2.A("Already pushed argument " + kq0Var.t().c(i));
            throw null;
        }
    }

    public static final void K(String str) {
        g60.v(str, "message");
        throw new IllegalArgumentException(str);
    }

    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final vv0 b(long j, long j2) {
        return new vv0(io0.d(j), io0.e(j), g41.d(j2) + io0.d(j), g41.b(j2) + io0.e(j));
    }

    public static final boolean c(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 67108864) != 0;
    }

    public static final int d(int i, int[] iArr) {
        return iArr[(i * 5) + 4];
    }

    public static final int e(int i, int[] iArr) {
        return iArr[(i * 5) + 3];
    }

    public static final boolean f(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 268435456) != 0;
    }

    public static final boolean g(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 536870912) != 0;
    }

    public static final Object[] h(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        j8.a0(objArr, objArr2, 0, i, 6);
        j8.Y(objArr, objArr2, i + 2, i, objArr.length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final boolean i(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final int j(ArrayList arrayList, int i, int i2) {
        int iG = G(arrayList, i, i2);
        return iG >= 0 ? iG : -(iG + 1);
    }

    public static final int k(int i, int[] iArr) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final int l(int i, int[] iArr) {
        return iArr[(i * 5) + 2];
    }

    public static final Object[] m(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 2];
        j8.a0(objArr, objArr2, 0, i, 6);
        j8.Y(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] n(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 1];
        j8.a0(objArr, objArr2, 0, i, 6);
        j8.Y(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    public static final int o(int i, int[] iArr) {
        int i2 = i * 5;
        return s(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    public static final void p(int i, int i2, int[] iArr) {
        hm.c0(i2 >= 0);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void q(int i, int i2, int[] iArr) {
        hm.c0(i2 >= 0 && i2 < 67108863);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    public static final gm0 r(fv0 fv0Var, sj sjVar) {
        or orVar = or.d;
        Object value = fv0Var.getValue();
        boolean zH = sjVar.h(orVar) | sjVar.h(fv0Var);
        Object objK = sjVar.K();
        Object obj = nj.a;
        if (zH || objK == obj) {
            objK = new j61(orVar, fv0Var, null);
            sjVar.d0(objK);
        }
        gx gxVar = (gx) objK;
        Object objK2 = sjVar.K();
        if (objK2 == obj) {
            objK2 = E(value, d2.M);
            sjVar.d0(objK2);
        }
        gm0 gm0Var = (gm0) objK2;
        boolean zH2 = sjVar.h(gxVar);
        Object objK3 = sjVar.K();
        if (zH2 || objK3 == obj) {
            objK3 = new g61(gxVar, gm0Var, null);
            sjVar.d0(objK3);
        }
        g60.e(fv0Var, orVar, (gx) objK3, sjVar);
        return gm0Var;
    }

    public static final int s(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final lm0 t() {
        p7 p7Var = e61.b;
        lm0 lm0Var = (lm0) p7Var.g();
        if (lm0Var != null) {
            return lm0Var;
        }
        lm0 lm0Var2 = new lm0(new rj[0]);
        p7Var.s(lm0Var2);
        return lm0Var2;
    }

    public static final xn u(cx cxVar) {
        p7 p7Var = e61.a;
        return new xn(cxVar, null);
    }

    public static final boolean v(int i, int i2) {
        return i == i2;
    }

    public static final boolean w(int i, int i2) {
        return i == i2;
    }

    public static final vk0 x(pl plVar) {
        vk0 vk0Var = (vk0) plVar.c(d2.D);
        if (vk0Var != null) {
            return vk0Var;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final Object y(x11 x11Var, i21 i21Var) {
        Object obj = x11Var.d.get(i21Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final ut0 z(View view) {
        ut0 ut0Var = (ut0) view.getTag(2131034174);
        if (ut0Var != null) {
            return ut0Var;
        }
        ut0 ut0Var2 = new ut0();
        view.setTag(2131034174, ut0Var2);
        return ut0Var2;
    }
}
