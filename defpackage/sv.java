package defpackage;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class sv extends ok0 implements zj, fo0, rk0 {
    public boolean q;
    public boolean r;
    public FocusStateImpl s;

    public static final boolean A0(sv svVar) {
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            g60.Z("visitSubtreeIf called on an unattached node");
            throw null;
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var2 = ok0Var.i;
        if (ok0Var2 == null) {
            g60.i(lm0Var, ok0Var);
        } else {
            lm0Var.b(ok0Var2);
        }
        while (lm0Var.l()) {
            ok0 ok0Var3 = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0Var3.g & 1024) != 0) {
                for (ok0 ok0Var4 = ok0Var3; ok0Var4 != null; ok0Var4 = ok0Var4.i) {
                    if ((ok0Var4.f & 1024) != 0) {
                        lm0 lm0Var2 = null;
                        ok0 ok0VarN = ok0Var4;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                if (svVar2.s != null) {
                                    int iOrdinal = svVar2.z0().ordinal();
                                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                        return true;
                                    }
                                    if (iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new ei();
                                }
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i = 0;
                                for (ok0 ok0Var5 = ((nn) ok0VarN).r; ok0Var5 != null; ok0Var5 = ok0Var5.i) {
                                    if ((ok0Var5.f & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            ok0VarN = ok0Var5;
                                        } else {
                                            if (lm0Var2 == null) {
                                                lm0Var2 = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var2.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var2.b(ok0Var5);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var2);
                        }
                    }
                }
            }
            g60.i(lm0Var, ok0Var3);
        }
        return false;
    }

    public static final boolean B0(sv svVar) {
        xj xjVar;
        ok0 ok0Var = svVar.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(svVar);
        while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 1024) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 1024) != 0) {
                        ok0 ok0VarN = ok0Var2;
                        lm0 lm0Var = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar2 = (sv) ok0VarN;
                                if (svVar2.s != null) {
                                    int iOrdinal = svVar2.z0().ordinal();
                                    if (iOrdinal == 0) {
                                        return false;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new ei();
                                }
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                int i = 0;
                                for (ok0 ok0Var3 = ((nn) ok0VarN).r; ok0Var3 != null; ok0Var3 = ok0Var3.i) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var == null) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var.b(ok0VarN);
                                                ok0VarN = null;
                                            }
                                            lm0Var.b(ok0Var3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        return false;
    }

    public final void C0() {
        FocusStateImpl focusStateImpl = this.s;
        if (focusStateImpl == null) {
            if (focusStateImpl != null) {
                throw new IllegalStateException("Re-initializing focus target node.");
            }
            uv uvVarB0 = hm.b0(this);
            try {
                if (uvVarB0.a) {
                    uv.a(uvVarB0);
                }
                uvVarB0.a = true;
                D0((B0(this) && A0(this)) ? FocusStateImpl.e : FocusStateImpl.f);
                uv.b(uvVarB0);
            } catch (Throwable th) {
                uv.b(uvVarB0);
                throw th;
            }
        }
        int iOrdinal = z0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            aw0 aw0Var = new aw0();
            go0.l(this, new z2(5, aw0Var, this));
            Object obj = aw0Var.d;
            if (obj == null) {
                g60.b0("focusProperties");
                throw null;
            }
            if (((lv) obj).b()) {
                return;
            }
            ((a) g60.V(this).getFocusOwner()).a(8, true, true);
        }
    }

    public final void D0(FocusStateImpl focusStateImpl) {
        ((am0) hm.b0(this).b).i(this, focusStateImpl);
    }

    @Override // defpackage.fo0
    public final void f0() {
        FocusStateImpl focusStateImplZ0 = z0();
        C0();
        if (focusStateImplZ0 != z0()) {
            od1.R(this);
        }
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // defpackage.ok0
    public final void r0() {
        int iOrdinal = z0().ordinal();
        if (iOrdinal == 0) {
            ((a) g60.V(this).getFocusOwner()).a(8, true, false);
            jv jvVar = ((a) g60.V(this).getFocusOwner()).e;
            jvVar.b(jvVar.c, this);
        } else if (iOrdinal == 1) {
            uv uvVarB0 = hm.b0(this);
            try {
                if (uvVarB0.a) {
                    uv.a(uvVarB0);
                }
                uvVarB0.a = true;
                D0(FocusStateImpl.f);
                uv.b(uvVarB0);
            } catch (Throwable th) {
                uv.b(uvVarB0);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((a) g60.V(this).getFocusOwner()).a(8, true, false);
            jv jvVar2 = ((a) g60.V(this).getFocusOwner()).e;
            jvVar2.b(jvVar2.c, this);
        }
        this.s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final mv y0() {
        xj xjVar;
        mv mvVar = new mv();
        mvVar.a = true;
        qv qvVar = qv.b;
        mvVar.b = qvVar;
        mvVar.c = qvVar;
        mvVar.d = qvVar;
        mvVar.e = qvVar;
        mvVar.f = qvVar;
        mvVar.g = qvVar;
        mvVar.h = qvVar;
        mvVar.i = qvVar;
        mvVar.j = i1.D;
        mvVar.k = i1.E;
        ok0 ok0Var = this.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        l80 l80VarU = g60.U(this);
        ok0 ok0Var2 = ok0Var;
        loop0: while (l80VarU != null) {
            if ((((ok0) l80VarU.B.f).g & 3072) != 0) {
                while (ok0Var2 != null) {
                    int i = ok0Var2.f;
                    if ((i & 3072) != 0) {
                        if (ok0Var2 != ok0Var && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            ?? N = ok0Var2;
                            ?? lm0Var = 0;
                            while (N != 0) {
                                if (N instanceof ov) {
                                    ((ov) N).n(mvVar);
                                } else if ((N.f & 2048) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var3 = ((nn) N).r;
                                    int i2 = 0;
                                    N = N;
                                    lm0Var = lm0Var;
                                    while (ok0Var3 != null) {
                                        if ((ok0Var3.f & 2048) != 0) {
                                            i2++;
                                            lm0Var = lm0Var;
                                            if (i2 == 1) {
                                                N = ok0Var3;
                                            } else {
                                                if (lm0Var == 0) {
                                                    lm0Var = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var.b(N);
                                                    N = 0;
                                                }
                                                lm0Var.b(ok0Var3);
                                            }
                                        }
                                        ok0Var3 = ok0Var3.i;
                                        N = N;
                                        lm0Var = lm0Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                N = g60.n(lm0Var);
                            }
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
        }
        return mvVar;
    }

    public final FocusStateImpl z0() {
        FocusStateImpl focusStateImpl;
        l80 l80Var;
        AndroidComposeView androidComposeView;
        kv focusOwner;
        un0 un0Var = this.d.k;
        uv uvVar = (un0Var == null || (l80Var = un0Var.o) == null || (androidComposeView = l80Var.l) == null || (focusOwner = androidComposeView.getFocusOwner()) == null) ? null : ((a) focusOwner).f;
        if (uvVar != null && (focusStateImpl = (FocusStateImpl) ((am0) uvVar.b).e(this)) != null) {
            return focusStateImpl;
        }
        FocusStateImpl focusStateImpl2 = this.s;
        return focusStateImpl2 == null ? FocusStateImpl.f : focusStateImpl2;
    }
}
