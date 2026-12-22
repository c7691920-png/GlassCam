package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class ny0 implements t31 {
    public final ml d;
    public final ml e;
    public final ml f;
    public final ml g;

    public ny0(ml mlVar, ml mlVar2, ml mlVar3, ml mlVar4) {
        this.d = mlVar;
        this.e = mlVar2;
        this.f = mlVar3;
        this.g = mlVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ny0)) {
            return false;
        }
        ny0 ny0Var = (ny0) obj;
        if (!g60.p(this.d, ny0Var.d)) {
            return false;
        }
        if (!g60.p(this.e, ny0Var.e)) {
            return false;
        }
        if (g60.p(this.f, ny0Var.f)) {
            return g60.p(this.g, ny0Var.g);
        }
        return false;
    }

    @Override // defpackage.t31
    public final oq0 g(long j, LayoutDirection layoutDirection, rn rnVar) {
        float fA = this.d.a(j, rnVar);
        float fA2 = this.e.a(j, rnVar);
        float fA3 = this.f.a(j, rnVar);
        float fA4 = this.g.a(j, rnVar);
        float fC = g41.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new mq0(wk0.b(0L, j));
        }
        vv0 vv0VarB = wk0.b(0L, j);
        LayoutDirection layoutDirection2 = LayoutDirection.d;
        float f5 = layoutDirection == layoutDirection2 ? fA : fA2;
        long jC = f60.c(f5, f5);
        if (layoutDirection == layoutDirection2) {
            fA = fA2;
        }
        long jC2 = f60.c(fA, fA);
        float f6 = layoutDirection == layoutDirection2 ? fA3 : fA4;
        long jC3 = f60.c(f6, f6);
        if (layoutDirection != layoutDirection2) {
            fA4 = fA3;
        }
        return new nq0(new my0(vv0VarB.a, vv0VarB.b, vv0VarB.c, vv0VarB.d, jC, jC2, jC3, f60.c(fA4, fA4)));
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + (this.d.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.d + ", topEnd = " + this.e + ", bottomEnd = " + this.f + ", bottomStart = " + this.g + ')';
    }
}
