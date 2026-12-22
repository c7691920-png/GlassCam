package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ri implements gx, hx, ix, jx, kx {
    public final int d;
    public final boolean e;
    public Object f;
    public iv0 g;
    public ArrayList h;

    public ri(int i, Object obj, boolean z) {
        this.d = i;
        this.e = z;
        this.f = obj;
    }

    public final Object b(Object obj, sj sjVar, int i) {
        sjVar.V(this.d);
        i(sjVar);
        int iO = sjVar.f(this) ? wi0.o(2, 1) : wi0.o(1, 1);
        Object obj2 = this.f;
        g60.t(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        od1.u(3, obj2);
        Object objE = ((hx) obj2).e(obj, sjVar, Integer.valueOf(iO | i));
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new d4(this, obj, i);
        }
        return objE;
    }

    @Override // defpackage.ix
    public final /* bridge */ /* synthetic */ Object d(Object obj, Comparable comparable, Object obj2, Object obj3) {
        return h(obj, comparable, (sj) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.hx
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
        return b(obj, (sj) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        sj sjVar = (sj) obj;
        int iIntValue = ((Number) obj2).intValue();
        sjVar.V(this.d);
        i(sjVar);
        int iO = iIntValue | (sjVar.f(this) ? wi0.o(2, 0) : wi0.o(1, 0));
        Object obj3 = this.f;
        g60.t(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        od1.u(2, obj3);
        Object objF = ((gx) obj3).f(sjVar, Integer.valueOf(iO));
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            od1.u(2, this);
            iv0VarT.d = this;
        }
        return objF;
    }

    public final Object h(Object obj, Comparable comparable, sj sjVar, int i) {
        sjVar.V(this.d);
        i(sjVar);
        int iO = sjVar.f(this) ? wi0.o(2, 2) : wi0.o(1, 2);
        Object obj2 = this.f;
        g60.t(obj2, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        od1.u(4, obj2);
        Object objD = ((ix) obj2).d(obj, comparable, sjVar, Integer.valueOf(iO | i));
        iv0 iv0VarT = sjVar.t();
        if (iv0VarT != null) {
            iv0VarT.d = new qi(this, obj, comparable, i, 0);
        }
        return objD;
    }

    public final void i(sj sjVar) {
        iv0 iv0VarY;
        if (!this.e || (iv0VarY = sjVar.y()) == null) {
            return;
        }
        iv0VarY.a |= 1;
        if (wi0.X(this.g, iv0VarY)) {
            this.g = iv0VarY;
            return;
        }
        ArrayList arrayList = this.h;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.h = arrayList2;
            arrayList2.add(iv0VarY);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (wi0.X((iv0) arrayList.get(i), iv0VarY)) {
                arrayList.set(i, iv0VarY);
                return;
            }
        }
        arrayList.add(iv0VarY);
    }
}
