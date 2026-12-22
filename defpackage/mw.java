package defpackage;

import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.Base64;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mw implements af1 {
    public final /* synthetic */ int d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public /* synthetic */ mw(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.ye1
    public long b(h7 h7Var, h7 h7Var2, h7 h7Var3) {
        Iterator it = vn0.x(0, h7Var.b()).iterator();
        long jMax = 0;
        while (((u50) it).f) {
            int iA = ((u50) it).a();
            jMax = Math.max(jMax, ((i7) this.e).get(iA).d(h7Var.a(iA), h7Var2.a(iA), h7Var3.a(iA)));
        }
        return jMax;
    }

    public int c(oe0 oe0Var, int i) {
        short[] sArr = (short[]) this.e;
        if (oe0Var.a(sArr, 0) == 0) {
            return oe0Var.b(((short[][]) this.f)[i], 3);
        }
        return oe0Var.a(sArr, 1) == 0 ? oe0Var.b(((short[][]) this.g)[i], 3) + 8 : oe0Var.b((short[]) this.h, 8) + 16;
    }

    public h7 d(long j, h7 h7Var, h7 h7Var2) {
        if (((h7) this.g) == null) {
            this.g = h7Var.c();
        }
        h7 h7Var3 = (h7) this.g;
        if (h7Var3 == null) {
            g60.b0("velocityVector");
            throw null;
        }
        int iB = h7Var3.b();
        for (int i = 0; i < iB; i++) {
            h7 h7Var4 = (h7) this.g;
            if (h7Var4 == null) {
                g60.b0("velocityVector");
                throw null;
            }
            h7Var.getClass();
            long j2 = j / 1000000;
            ku kuVarA = ((lu) ((d1) this.e).e).a(h7Var2.a(i));
            long j3 = kuVarA.c;
            h7Var4.e((((Math.signum(kuVarA.a) * u4.a(j3 > 0 ? j2 / j3 : 1.0f).b) * kuVarA.b) / j3) * 1000.0f, i);
        }
        h7 h7Var5 = (h7) this.g;
        if (h7Var5 != null) {
            return h7Var5;
        }
        g60.b0("velocityVector");
        throw null;
    }

    public void e() {
        Arrays.fill((short[]) this.e, (short) 1024);
        for (short[] sArr : (short[][]) this.f) {
            Arrays.fill(sArr, (short) 1024);
        }
        for (short[] sArr2 : (short[][]) this.g) {
            Arrays.fill(sArr2, (short) 1024);
        }
        Arrays.fill((short[]) this.h, (short) 1024);
    }

    @Override // defpackage.ye1
    public h7 g(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        if (((h7) this.g) == null) {
            this.g = h7Var3.c();
        }
        h7 h7Var4 = (h7) this.g;
        if (h7Var4 == null) {
            g60.b0("velocityVector");
            throw null;
        }
        int iB = h7Var4.b();
        for (int i = 0; i < iB; i++) {
            h7 h7Var5 = (h7) this.g;
            if (h7Var5 == null) {
                g60.b0("velocityVector");
                throw null;
            }
            h7Var5.e(((i7) this.e).get(i).c(j, h7Var.a(i), h7Var2.a(i), h7Var3.a(i)), i);
        }
        h7 h7Var6 = (h7) this.g;
        if (h7Var6 != null) {
            return h7Var6;
        }
        g60.b0("velocityVector");
        throw null;
    }

    @Override // defpackage.ye1
    public h7 i(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        if (((h7) this.f) == null) {
            this.f = h7Var.c();
        }
        h7 h7Var4 = (h7) this.f;
        if (h7Var4 == null) {
            g60.b0("valueVector");
            throw null;
        }
        int iB = h7Var4.b();
        for (int i = 0; i < iB; i++) {
            h7 h7Var5 = (h7) this.f;
            if (h7Var5 == null) {
                g60.b0("valueVector");
                throw null;
            }
            h7Var5.e(((i7) this.e).get(i).b(j, h7Var.a(i), h7Var2.a(i), h7Var3.a(i)), i);
        }
        h7 h7Var6 = (h7) this.f;
        if (h7Var6 != null) {
            return h7Var6;
        }
        g60.b0("valueVector");
        throw null;
    }

    @Override // defpackage.ye1
    public h7 j(h7 h7Var, h7 h7Var2, h7 h7Var3) {
        if (((h7) this.h) == null) {
            this.h = h7Var3.c();
        }
        h7 h7Var4 = (h7) this.h;
        if (h7Var4 == null) {
            g60.b0("endVelocityVector");
            throw null;
        }
        int iB = h7Var4.b();
        for (int i = 0; i < iB; i++) {
            h7 h7Var5 = (h7) this.h;
            if (h7Var5 == null) {
                g60.b0("endVelocityVector");
                throw null;
            }
            h7Var5.e(((i7) this.e).get(i).e(h7Var.a(i), h7Var2.a(i), h7Var3.a(i)), i);
        }
        h7 h7Var6 = (h7) this.h;
        if (h7Var6 != null) {
            return h7Var6;
        }
        g60.b0("endVelocityVector");
        throw null;
    }

    public String toString() {
        switch (this.d) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.e) + ", mProviderPackage: " + ((String) this.f) + ", mQuery: " + ((String) this.g) + ", mCertificates:");
                int i = 0;
                while (true) {
                    List list = (List) this.h;
                    if (i >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public mw(String str, String str2, String str3, RectF rectF) {
        this.d = 5;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = rectF;
    }

    public mw(String str, String str2, String str3, List list) {
        this.d = 0;
        str.getClass();
        this.e = str;
        str2.getClass();
        this.f = str2;
        this.g = str3;
        list.getClass();
        this.h = list;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
    }

    public mw(Typeface typeface, hk0 hk0Var) {
        int i;
        int i2;
        this.d = 2;
        this.h = typeface;
        this.e = hk0Var;
        this.g = new ik0(1024);
        int iA = hk0Var.a(6);
        if (iA != 0) {
            int i3 = iA + hk0Var.a;
            i = hk0Var.b.getInt(hk0Var.b.getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.f = new char[i * 2];
        int iA2 = hk0Var.a(6);
        if (iA2 != 0) {
            int i4 = iA2 + hk0Var.a;
            i2 = hk0Var.b.getInt(hk0Var.b.getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            ud1 ud1Var = new ud1(this, i5);
            gk0 gk0VarC = ud1Var.c();
            int iA3 = gk0VarC.a(4);
            Character.toChars(iA3 != 0 ? gk0VarC.b.getInt(iA3 + gk0VarC.a) : 0, (char[]) this.f, i5 * 2);
            if (ud1Var.b() > 0) {
                ((ik0) this.g).a(ud1Var, 0, ud1Var.b() - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public mw() {
        this.d = 1;
        this.e = new short[2];
        Class cls = Short.TYPE;
        this.f = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.g = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.h = new short[256];
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mw(ou ouVar) {
        this(3, new d1(27, ouVar));
        this.d = 3;
    }
}
