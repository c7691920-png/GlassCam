package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class im implements x6 {
    public final mw a;
    public final q7 b;
    public final Object c;
    public final h7 d;
    public final h7 e;
    public final h7 f;
    public final Object g;
    public final long h;

    public im(jm jmVar, q7 q7Var, Object obj, h7 h7Var) {
        mw mwVar = new mw(4, jmVar.a);
        this.a = mwVar;
        this.b = q7Var;
        this.c = obj;
        h7 h7Var2 = (h7) ((ex) q7Var.e).g(obj);
        this.d = h7Var2;
        this.e = wi0.w(h7Var);
        if (((h7) mwVar.h) == null) {
            mwVar.h = h7Var2.c();
        }
        h7 h7Var3 = (h7) mwVar.h;
        String str = "targetVector";
        if (h7Var3 == null) {
            g60.b0("targetVector");
            throw null;
        }
        int iB = h7Var3.b();
        int i = 0;
        while (i < iB) {
            h7 h7Var4 = (h7) mwVar.h;
            if (h7Var4 == null) {
                g60.b0(str);
                throw null;
            }
            float fA = h7Var2.a(i);
            float fA2 = h7Var.a(i);
            lu luVar = (lu) ((d1) mwVar.e).e;
            double dB = luVar.b(fA2);
            double d = mu.a;
            float f = luVar.a * luVar.b;
            h7Var4.e((Math.signum(fA2) * ((float) (Math.exp((d / (d - 1.0d)) * dB) * ((double) f)))) + fA, i);
            i++;
            h7Var2 = h7Var2;
            str = str;
        }
        String str2 = str;
        h7 h7Var5 = (h7) mwVar.h;
        if (h7Var5 == null) {
            g60.b0(str2);
            throw null;
        }
        this.g = ((ex) q7Var.f).g(h7Var5);
        mw mwVar2 = this.a;
        h7 h7Var6 = this.d;
        if (((h7) mwVar2.g) == null) {
            mwVar2.g = h7Var6.c();
        }
        h7 h7Var7 = (h7) mwVar2.g;
        if (h7Var7 == null) {
            g60.b0("velocityVector");
            throw null;
        }
        int iB2 = h7Var7.b();
        long jMax = 0;
        for (int i2 = 0; i2 < iB2; i2++) {
            h7Var6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((lu) ((d1) mwVar2.e).e).b(h7Var.a(i2)) / (((double) mu.a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.h = jMax;
        h7 h7VarW = wi0.w(this.a.d(jMax, this.d, h7Var));
        this.f = h7VarW;
        int iB3 = h7VarW.b();
        for (int i3 = 0; i3 < iB3; i3++) {
            h7 h7Var8 = this.f;
            float fA3 = h7Var8.a(i3);
            this.a.getClass();
            this.a.getClass();
            h7Var8.e(vn0.m(fA3, -0.0f, 0.0f), i3);
        }
    }

    @Override // defpackage.x6
    public final boolean a() {
        return false;
    }

    @Override // defpackage.x6
    public final Object b(long j) {
        if (f(j)) {
            return this.g;
        }
        ex exVar = (ex) this.b.f;
        mw mwVar = this.a;
        h7 h7Var = (h7) mwVar.f;
        h7 h7Var2 = this.d;
        if (h7Var == null) {
            mwVar.f = h7Var2.c();
        }
        h7 h7Var3 = (h7) mwVar.f;
        String str = "valueVector";
        if (h7Var3 == null) {
            g60.b0("valueVector");
            throw null;
        }
        int iB = h7Var3.b();
        int i = 0;
        while (i < iB) {
            h7 h7Var4 = (h7) mwVar.f;
            if (h7Var4 == null) {
                g60.b0(str);
                throw null;
            }
            float fA = h7Var2.a(i);
            long j2 = j / 1000000;
            ku kuVarA = ((lu) ((d1) mwVar.e).e).a(this.e.a(i));
            String str2 = str;
            long j3 = kuVarA.c;
            h7Var4.e((Math.signum(kuVarA.a) * kuVarA.b * u4.a(j3 > 0 ? j2 / j3 : 1.0f).a) + fA, i);
            i++;
            str = str2;
        }
        String str3 = str;
        h7 h7Var5 = (h7) mwVar.f;
        if (h7Var5 != null) {
            return exVar.g(h7Var5);
        }
        g60.b0(str3);
        throw null;
    }

    @Override // defpackage.x6
    public final long c() {
        return this.h;
    }

    @Override // defpackage.x6
    public final q7 d() {
        return this.b;
    }

    @Override // defpackage.x6
    public final Object e() {
        return this.g;
    }

    @Override // defpackage.x6
    public final h7 g(long j) {
        if (f(j)) {
            return this.f;
        }
        return this.a.d(j, this.d, this.e);
    }
}
