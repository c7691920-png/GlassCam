package androidx.compose.ui.semantics;

import defpackage.ok0;
import defpackage.tr;
import defpackage.uk0;

/* JADX INFO: loaded from: classes.dex */
public final class EmptySemanticsElement extends uk0 {
    public final tr a;

    public EmptySemanticsElement(tr trVar) {
        this.a = trVar;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        return this.a;
    }

    @Override // defpackage.uk0
    public final /* bridge */ /* synthetic */ void j(ok0 ok0Var) {
    }
}
