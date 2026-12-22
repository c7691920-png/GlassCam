package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ok0 implements mn {
    public gl e;
    public int f;
    public ok0 h;
    public ok0 i;
    public ho0 j;
    public un0 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public ok0 d = this;
    public int g = -1;

    public final wl m0() {
        gl glVar = this.e;
        if (glVar != null) {
            return glVar;
        }
        gl glVarG = wi0.g(g60.V(this).getCoroutineContext().u(new t60((r60) g60.V(this).getCoroutineContext().c(d2.B))));
        this.e = glVarG;
        return glVarG;
    }

    public boolean n0() {
        return !(this instanceof wv);
    }

    public void o0() {
        if (this.p) {
            g60.Z("node attached multiple times");
            throw null;
        }
        if (this.k == null) {
            g60.Z("attach invoked on a node without a coordinator");
            throw null;
        }
        this.p = true;
        this.n = true;
    }

    public void p0() {
        if (!this.p) {
            g60.Z("Cannot detach a node that is not attached");
            throw null;
        }
        if (this.n) {
            g60.Z("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (this.o) {
            g60.Z("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.p = false;
        gl glVar = this.e;
        if (glVar != null) {
            wi0.s(glVar, new af("The Modifier.Node was detached", 2));
            this.e = null;
        }
    }

    public void q0() {
    }

    public void r0() {
    }

    public void s0() {
    }

    public void t0() {
        if (this.p) {
            s0();
        } else {
            g60.Z("reset() called on an unattached node");
            throw null;
        }
    }

    public void u0() {
        if (!this.p) {
            g60.Z("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.n) {
            g60.Z("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.n = false;
        q0();
        this.o = true;
    }

    public void v0() {
        if (!this.p) {
            g60.Z("node detached multiple times");
            throw null;
        }
        if (this.k == null) {
            g60.Z("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.o) {
            g60.Z("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.o = false;
        r0();
    }

    public void w0(ok0 ok0Var) {
        this.d = ok0Var;
    }

    public void x0(un0 un0Var) {
        this.k = un0Var;
    }
}
