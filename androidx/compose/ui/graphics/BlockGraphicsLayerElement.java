package androidx.compose.ui.graphics;

import defpackage.ex;
import defpackage.g60;
import defpackage.m9;
import defpackage.ok0;
import defpackage.uk0;
import defpackage.un0;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends uk0 {
    public final ex a;

    public BlockGraphicsLayerElement(ex exVar) {
        this.a = exVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && g60.p(this.a, ((BlockGraphicsLayerElement) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.uk0
    public final ok0 i() {
        m9 m9Var = new m9();
        m9Var.q = this.a;
        return m9Var;
    }

    @Override // defpackage.uk0
    public final void j(ok0 ok0Var) {
        m9 m9Var = (m9) ok0Var;
        m9Var.q = this.a;
        un0 un0Var = g60.S(m9Var, 2).p;
        if (un0Var != null) {
            un0Var.T0(m9Var.q, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.a + ')';
    }
}
