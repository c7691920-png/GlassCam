package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m80 {
    public final vs0 a;
    public boolean c;
    public boolean d;
    public boolean e;
    public i2 f;
    public final /* synthetic */ int h;
    public boolean b = true;
    public final HashMap g = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public m80(i2 i2Var, int i) {
        this.h = i;
        this.a = (vs0) i2Var;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [gx, mx] */
    /* JADX WARN: Type inference failed for: r8v5, types: [i2, vs0] */
    public static final void a(m80 m80Var, z30 z30Var, int i, un0 un0Var) {
        m80Var.getClass();
        float f = i;
        long jA = wk0.a(f, f);
        while (true) {
            switch (m80Var.h) {
                case 0:
                    gx0 gx0Var = un0.H;
                    jA = un0Var.S0(jA, true);
                    break;
                default:
                    je0 je0VarZ0 = un0Var.z0();
                    g60.s(je0VarZ0);
                    long j = je0VarZ0.p;
                    jA = io0.h(wk0.a((int) (j >> 32), (int) (j & 4294967295L)), jA);
                    break;
            }
            un0Var = un0Var.q;
            g60.s(un0Var);
            if (un0Var.equals(m80Var.a.B())) {
                int iRound = Math.round(z30Var instanceof z30 ? io0.e(jA) : io0.d(jA));
                HashMap map = m80Var.g;
                if (map.containsKey(z30Var)) {
                    g60.v(map, "<this>");
                    Object obj = map.get(z30Var);
                    if (obj == null && !map.containsKey(z30Var)) {
                        throw new NoSuchElementException("Key " + z30Var + " is missing in the map.");
                    }
                    int iIntValue = ((Number) obj).intValue();
                    z30 z30Var2 = g2.a;
                    iRound = ((Number) z30Var.a.f(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(z30Var, Integer.valueOf(iRound));
                return;
            }
            if (m80Var.b(un0Var).containsKey(z30Var)) {
                float fC = m80Var.c(un0Var, z30Var);
                jA = wk0.a(fC, fC);
            }
        }
    }

    public final Map b(un0 un0Var) {
        switch (this.h) {
            case 0:
                return un0Var.h0().a();
            default:
                je0 je0VarZ0 = un0Var.z0();
                g60.s(je0VarZ0);
                return je0VarZ0.h0().a();
        }
    }

    public final int c(un0 un0Var, z30 z30Var) {
        switch (this.h) {
            case 0:
                return un0Var.Z(z30Var);
            default:
                je0 je0VarZ0 = un0Var.z0();
                g60.s(je0VarZ0);
                return je0VarZ0.Z(z30Var);
        }
    }

    public final boolean d() {
        return this.c || this.d || this.e;
    }

    public final boolean e() {
        h();
        return this.f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i2, vs0] */
    public final void f() {
        this.b = true;
        ?? r0 = this.a;
        i2 i2VarD = r0.d();
        if (i2VarD == null) {
            return;
        }
        if (this.c) {
            i2VarD.requestLayout();
        }
        if (this.d) {
            r0.G();
        }
        if (this.e) {
            r0.requestLayout();
        }
        i2VarD.a().f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [i2, vs0] */
    public final void g() {
        HashMap map = this.g;
        map.clear();
        h2 h2Var = new h2(0, this);
        ?? r2 = this.a;
        r2.o(h2Var);
        map.putAll(b(r2.B()));
        this.b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [i2, vs0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i2] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void h() {
        i2 i2Var;
        m80 m80VarA;
        m80 m80VarA2;
        boolean zD = d();
        ?? r1 = this.a;
        ?? r2 = r1;
        if (!zD) {
            i2 i2VarD = r1.d();
            if (i2VarD == null) {
                return;
            }
            i2 i2Var2 = i2VarD.a().f;
            if (i2Var2 == null) {
                i2Var = this.f;
                if (i2Var != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zD2 = i2Var2.a().d();
            r2 = i2Var2;
            if (!zD2) {
                i2Var = this.f;
                if (i2Var != null || i2Var.a().d()) {
                    return;
                }
                i2 i2VarD2 = i2Var.d();
                if (i2VarD2 != null && (m80VarA2 = i2VarD2.a()) != null) {
                    m80VarA2.h();
                }
                i2 i2VarD3 = i2Var.d();
                r2 = (i2VarD3 == null || (m80VarA = i2VarD3.a()) == null) ? 0 : m80VarA.f;
            }
        }
        this.f = r2;
    }
}
