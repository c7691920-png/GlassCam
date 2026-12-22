package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qj extends vj {
    public final int a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final qr0 f = wk0.E(yr0.g, d2.K);
    public final /* synthetic */ sj g;

    public qj(sj sjVar, int i, boolean z, boolean z2, ek ekVar) {
        this.g = sjVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.vj
    public final void a(yj yjVar, ri riVar) {
        this.g.b.a(yjVar, riVar);
    }

    @Override // defpackage.vj
    public final void b() {
        this.g.z--;
    }

    @Override // defpackage.vj
    public final boolean c() {
        return this.g.b.c();
    }

    @Override // defpackage.vj
    public final boolean d() {
        return this.b;
    }

    @Override // defpackage.vj
    public final boolean e() {
        return this.c;
    }

    @Override // defpackage.vj
    public final zr0 f() {
        return (zr0) this.f.getValue();
    }

    @Override // defpackage.vj
    public final int g() {
        return this.a;
    }

    @Override // defpackage.vj
    public final pl h() {
        return this.g.b.h();
    }

    @Override // defpackage.vj
    public final void i(yj yjVar) {
        sj sjVar = this.g;
        sjVar.b.i(sjVar.g);
        sjVar.b.i(yjVar);
    }

    @Override // defpackage.vj
    public final void j(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.vj
    public final void k(sj sjVar) {
        this.e.add(sjVar);
    }

    @Override // defpackage.vj
    public final void l(yj yjVar) {
        this.g.b.l(yjVar);
    }

    @Override // defpackage.vj
    public final void m() {
        this.g.z++;
    }

    @Override // defpackage.vj
    public final void n(sj sjVar) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                g60.t(sjVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(sjVar.c);
            }
        }
        LinkedHashSet linkedHashSet = this.e;
        od1.r(linkedHashSet);
        linkedHashSet.remove(sjVar);
    }

    @Override // defpackage.vj
    public final void o(yj yjVar) {
        this.g.b.o(yjVar);
    }

    public final void p() {
        LinkedHashSet<sj> linkedHashSet = this.e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.d;
        if (hashSet != null) {
            for (sj sjVar : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(sjVar.c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
