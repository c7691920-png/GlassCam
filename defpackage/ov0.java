package defpackage;

import android.util.Log;
import androidx.compose.runtime.Recomposer$State;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ov0 extends vj {
    public static final p71 v = od1.n(ks0.g);
    public static final AtomicReference w = new AtomicReference(Boolean.FALSE);
    public final sa a;
    public final Object b;
    public r60 c;
    public Throwable d;
    public final ArrayList e;
    public Object f;
    public em0 g;
    public final lm0 h;
    public final ArrayList i;
    public final ArrayList j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public ArrayList m;
    public LinkedHashSet n;
    public pd o;
    public d1 p;
    public boolean q;
    public final p71 r;
    public final t60 s;
    public final pl t;
    public final it0 u;

    public ov0(pl plVar) {
        sa saVar = new sa(new b(15, this));
        this.a = saVar;
        this.b = new Object();
        this.e = new ArrayList();
        this.g = new em0();
        this.h = new lm0(new yj[16]);
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.r = od1.n(Recomposer$State.f);
        t60 t60Var = new t60((r60) plVar.c(d2.B));
        t60Var.k(new h2(20, this));
        this.s = t60Var;
        this.t = plVar.u(saVar).u(t60Var);
        this.u = new it0(7);
    }

    public static /* synthetic */ void A(ov0 ov0Var, Exception exc, boolean z, int i) throws Exception {
        if ((i & 4) != 0) {
            z = false;
        }
        ov0Var.z(exc, null, z);
    }

    public static final yj p(ov0 ov0Var, yj yjVar, em0 em0Var) {
        fm0 fm0VarB;
        if (yjVar.t.E || yjVar.u) {
            return null;
        }
        LinkedHashSet linkedHashSet = ov0Var.n;
        if (linkedHashSet != null && linkedHashSet.contains(yjVar)) {
            return null;
        }
        h2 h2Var = new h2(21, yjVar);
        f4 f4Var = new f4(18, yjVar, em0Var);
        r51 r51VarK = x51.k();
        fm0 fm0Var = r51VarK instanceof fm0 ? (fm0) r51VarK : null;
        if (fm0Var == null || (fm0VarB = fm0Var.B(h2Var, f4Var)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            r51 r51VarJ = fm0VarB.j();
            if (em0Var != null) {
                try {
                    if (em0Var.h()) {
                        z2 z2Var = new z2(10, em0Var, yjVar);
                        sj sjVar = yjVar.t;
                        if (sjVar.E) {
                            hm.v("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        sjVar.E = true;
                        try {
                            z2Var.a();
                            sjVar.E = false;
                        } catch (Throwable th) {
                            sjVar.E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    r51.p(r51VarJ);
                    throw th2;
                }
            }
            boolean zU = yjVar.u();
            r51.p(r51VarJ);
            r(fm0VarB);
            if (!zU) {
                yjVar = null;
            }
            return yjVar;
        } catch (Throwable th3) {
            r(fm0VarB);
            throw th3;
        }
    }

    public static final boolean q(ov0 ov0Var) {
        boolean z;
        List listW;
        synchronized (ov0Var.b) {
            z = true;
            if (!ov0Var.g.g()) {
                d01 d01Var = new d01(ov0Var.g);
                ov0Var.g = new em0();
                synchronized (ov0Var.b) {
                    listW = ov0Var.w();
                }
                try {
                    int size = listW.size();
                    for (int i = 0; i < size; i++) {
                        ((yj) listW.get(i)).v(d01Var);
                        if (((Recomposer$State) ov0Var.r.getValue()).compareTo(Recomposer$State.e) <= 0) {
                            break;
                        }
                    }
                    synchronized (ov0Var.b) {
                        ov0Var.g = new em0();
                    }
                    synchronized (ov0Var.b) {
                        if (ov0Var.t() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                        }
                        if (!ov0Var.h.l() && !ov0Var.u()) {
                            z = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (ov0Var.b) {
                        em0 em0Var = ov0Var.g;
                        em0Var.getClass();
                        for (Object obj : d01Var) {
                            em0Var.b[em0Var.d(obj)] = obj;
                        }
                        throw th;
                    }
                }
            } else if (!ov0Var.h.l() && !ov0Var.u()) {
                z = false;
            }
        }
        return z;
    }

    public static void r(fm0 fm0Var) {
        try {
            if (fm0Var.v() instanceof s51) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            fm0Var.c();
        } catch (Throwable th) {
            fm0Var.c();
            throw th;
        }
    }

    public static final void x(ArrayList arrayList, ov0 ov0Var, yj yjVar) {
        arrayList.clear();
        synchronized (ov0Var.b) {
            Iterator it = ov0Var.j.iterator();
            if (it.hasNext()) {
                ((el0) it.next()).getClass();
                throw null;
            }
        }
    }

    public final void B(yj yjVar) {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.m = arrayList;
        }
        if (!arrayList.contains(yjVar)) {
            arrayList.add(yjVar);
        }
        this.e.remove(yjVar);
        this.f = null;
    }

    @Override // defpackage.vj
    public final void a(yj yjVar, ri riVar) throws Exception {
        fm0 fm0VarB;
        boolean z = yjVar.t.E;
        try {
            h2 h2Var = new h2(21, yjVar);
            f4 f4Var = new f4(18, yjVar, null);
            r51 r51VarK = x51.k();
            fm0 fm0Var = r51VarK instanceof fm0 ? (fm0) r51VarK : null;
            if (fm0Var == null || (fm0VarB = fm0Var.B(h2Var, f4Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                r51 r51VarJ = fm0VarB.j();
                try {
                    yjVar.i(riVar);
                    r51.p(r51VarJ);
                    r(fm0VarB);
                    if (!z) {
                        x51.k().m();
                    }
                    synchronized (this.b) {
                        if (((Recomposer$State) this.r.getValue()).compareTo(Recomposer$State.e) > 0 && !w().contains(yjVar)) {
                            this.e.add(yjVar);
                            this.f = null;
                        }
                    }
                    try {
                        synchronized (this.b) {
                            ArrayList arrayList = this.j;
                            if (arrayList.size() > 0) {
                                ((el0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            yjVar.d();
                            yjVar.f();
                            if (z) {
                                return;
                            }
                            x51.k().m();
                        } catch (Exception e) {
                            A(this, e, false, 6);
                        }
                    } catch (Exception e2) {
                        z(e2, yjVar, true);
                    }
                } catch (Throwable th) {
                    r51.p(r51VarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(fm0VarB);
                throw th2;
            }
        } catch (Exception e3) {
            z(e3, yjVar, true);
        }
    }

    @Override // defpackage.vj
    public final boolean c() {
        return ((Boolean) w.get()).booleanValue();
    }

    @Override // defpackage.vj
    public final boolean d() {
        return false;
    }

    @Override // defpackage.vj
    public final boolean e() {
        return false;
    }

    @Override // defpackage.vj
    public final int g() {
        return 1000;
    }

    @Override // defpackage.vj
    public final pl h() {
        return this.t;
    }

    @Override // defpackage.vj
    public final void i(yj yjVar) {
        nd ndVarT;
        synchronized (this.b) {
            if (this.h.h(yjVar)) {
                ndVarT = null;
            } else {
                this.h.b(yjVar);
                ndVarT = t();
            }
        }
        if (ndVarT != null) {
            ((pd) ndVarT).o(ie1.a);
        }
    }

    @Override // defpackage.vj
    public final void j(Set set) {
    }

    @Override // defpackage.vj
    public final void l(yj yjVar) {
        synchronized (this.b) {
            try {
                LinkedHashSet linkedHashSet = this.n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.n = linkedHashSet;
                }
                linkedHashSet.add(yjVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vj
    public final void o(yj yjVar) {
        synchronized (this.b) {
            this.e.remove(yjVar);
            this.f = null;
            this.h.m(yjVar);
            this.i.remove(yjVar);
        }
    }

    public final void s() {
        synchronized (this.b) {
            if (((Recomposer$State) this.r.getValue()).compareTo(Recomposer$State.h) >= 0) {
                p71 p71Var = this.r;
                Recomposer$State recomposer$State = Recomposer$State.e;
                p71Var.getClass();
                p71Var.j(null, recomposer$State);
            }
        }
        this.s.a(null);
    }

    public final nd t() {
        p71 p71Var = this.r;
        int iCompareTo = ((Recomposer$State) p71Var.getValue()).compareTo(Recomposer$State.e);
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.i;
        lm0 lm0Var = this.h;
        if (iCompareTo <= 0) {
            this.e.clear();
            this.f = qr.d;
            this.g = new em0();
            lm0Var.g();
            arrayList2.clear();
            arrayList.clear();
            this.m = null;
            pd pdVar = this.o;
            if (pdVar != null) {
                pdVar.G(null);
            }
            this.o = null;
            this.p = null;
            return null;
        }
        d1 d1Var = this.p;
        Recomposer$State recomposer$State = Recomposer$State.i;
        Recomposer$State recomposer$State2 = Recomposer$State.f;
        if (d1Var == null) {
            if (this.c == null) {
                this.g = new em0();
                lm0Var.g();
                if (u()) {
                    recomposer$State2 = Recomposer$State.g;
                }
            } else {
                recomposer$State2 = (lm0Var.l() || this.g.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || u()) ? recomposer$State : Recomposer$State.h;
            }
        }
        p71Var.getClass();
        p71Var.j(null, recomposer$State2);
        if (recomposer$State2 != recomposer$State) {
            return null;
        }
        pd pdVar2 = this.o;
        this.o = null;
        return pdVar2;
    }

    public final boolean u() {
        return (this.q || this.a.i.get() == 0) ? false : true;
    }

    public final boolean v() {
        boolean z;
        synchronized (this.b) {
            z = this.g.h() || this.h.l() || u();
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final List w() {
        Object obj = this.f;
        ?? r0 = obj;
        if (obj == null) {
            ArrayList arrayList = this.e;
            Object arrayList2 = arrayList.isEmpty() ? qr.d : new ArrayList(arrayList);
            this.f = arrayList2;
            r0 = arrayList2;
        }
        return r0;
    }

    public final List y(List list, em0 em0Var) {
        fm0 fm0VarB;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = list.get(i2);
            ((el0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            yj yjVar = (yj) entry.getKey();
            List list2 = (List) entry.getValue();
            hm.c0(!yjVar.t.E);
            h2 h2Var = new h2(21, yjVar);
            f4 f4Var = new f4(18, yjVar, em0Var);
            r51 r51VarK = x51.k();
            Object obj3 = null;
            fm0 fm0Var = r51VarK instanceof fm0 ? (fm0) r51VarK : null;
            if (fm0Var == null || (fm0VarB = fm0Var.B(h2Var, f4Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                r51 r51VarJ = fm0VarB.j();
                try {
                    synchronized (this.b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i3 = i;
                        while (i3 < size2) {
                            el0 el0Var = (el0) list2.get(i3);
                            LinkedHashMap linkedHashMap = this.k;
                            el0Var.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new er0(el0Var, obj));
                            i3++;
                            i = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        if (((er0) arrayList.get(i4)).e != null) {
                            int size4 = arrayList.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                if (((er0) arrayList.get(i5)).e == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i6 = 0; i6 < size5; i6++) {
                                        er0 er0Var = (er0) arrayList.get(i6);
                                        if (er0Var.e == null) {
                                        }
                                    }
                                    synchronized (this.b) {
                                        rg.g0(this.j, arrayList3);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i7 = 0; i7 < size6; i7++) {
                                        Object obj4 = arrayList.get(i7);
                                        if (((er0) obj4).e != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    yjVar.o(arrayList);
                    r51.p(r51VarJ);
                    r(fm0VarB);
                    i = 0;
                } catch (Throwable th) {
                    r51.p(r51VarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(fm0VarB);
                throw th2;
            }
        }
        return lg.q0(map.keySet());
    }

    public final void z(Exception exc, yj yjVar, boolean z) throws Exception {
        int i = 21;
        if (!((Boolean) w.get()).booleanValue() || (exc instanceof dj)) {
            synchronized (this.b) {
                d1 d1Var = this.p;
                if (d1Var != null) {
                    throw ((Exception) d1Var.e);
                }
                this.p = new d1(i, exc);
            }
            throw exc;
        }
        synchronized (this.b) {
            try {
                int i2 = u1.b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.i.clear();
                this.h.g();
                this.g = new em0();
                this.j.clear();
                this.k.clear();
                this.l.clear();
                this.p = new d1(i, exc);
                if (yjVar != null) {
                    B(yjVar);
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
