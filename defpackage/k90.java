package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k90 extends ok0 implements mq {
    public a q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k90) && g60.p(this.q, ((k90) obj).q);
    }

    @Override // defpackage.mq
    public final void g(n80 n80Var) {
        ArrayList arrayList = this.q.h;
        if (arrayList.size() <= 0) {
            n80Var.a();
        } else {
            z1.v(arrayList.get(0));
            throw null;
        }
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // defpackage.ok0
    public final void q0() {
        this.q.getClass();
    }

    @Override // defpackage.ok0
    public final void r0() {
        this.q.d();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.q + ')';
    }
}
