package defpackage;

import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class a90 implements o81 {
    public final /* synthetic */ b90 a;
    public final /* synthetic */ Object b;

    public a90(b90 b90Var, Object obj) {
        this.a = b90Var;
        this.b = obj;
    }

    @Override // defpackage.o81
    public final void a() {
        b90 b90Var = this.a;
        b90Var.b();
        l80 l80Var = (l80) b90Var.m.remove(this.b);
        if (l80Var != null) {
            if (b90Var.r <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            l80 l80Var2 = b90Var.d;
            int iJ = ((im0) l80Var2.p()).d.j(l80Var);
            int i = ((im0) l80Var2.p()).d.f;
            int i2 = b90Var.r;
            if (iJ < i - i2) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            b90Var.q++;
            b90Var.r = i2 - 1;
            int i3 = (((im0) l80Var2.p()).d.f - b90Var.r) - b90Var.q;
            l80Var2.o = true;
            l80Var2.H(iJ, i3, 1);
            l80Var2.o = false;
            b90Var.a(i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [h2] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [ok0] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.o81
    public final void b(h2 h2Var) {
        xj xjVar;
        ok0 ok0Var;
        TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction;
        l80 l80Var = (l80) this.a.m.get(this.b);
        if (l80Var == null || (xjVar = l80Var.B) == null || (ok0Var = (ok0) xjVar.f) == null) {
            return;
        }
        ok0 ok0Var2 = ok0Var.d;
        if (!ok0Var2.p) {
            g60.Z("visitSubtreeIf called on an unattached node");
            throw null;
        }
        lm0 lm0Var = new lm0(new ok0[16]);
        ok0 ok0Var3 = ok0Var2.i;
        if (ok0Var3 == null) {
            g60.i(lm0Var, ok0Var2);
        } else {
            lm0Var.b(ok0Var3);
        }
        while (lm0Var.l()) {
            ok0 ok0Var4 = (ok0) lm0Var.n(lm0Var.f - 1);
            if ((ok0Var4.g & 262144) != 0) {
                ok0 ok0Var5 = ok0Var4;
                while (true) {
                    if (ok0Var5 != null) {
                        if ((ok0Var5.f & 262144) != 0) {
                            ?? lm0Var2 = 0;
                            ?? N = ok0Var5;
                            while (N != 0) {
                                if (N instanceof fd1) {
                                    fd1 fd1Var = (fd1) N;
                                    boolean zEquals = "gd1".equals(fd1Var.s());
                                    TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction2 = TraversableNode$Companion$TraverseDescendantsAction.e;
                                    if (zEquals) {
                                        h2Var.g(fd1Var);
                                        traversableNode$Companion$TraverseDescendantsAction = traversableNode$Companion$TraverseDescendantsAction2;
                                    } else {
                                        traversableNode$Companion$TraverseDescendantsAction = TraversableNode$Companion$TraverseDescendantsAction.d;
                                    }
                                    if (traversableNode$Companion$TraverseDescendantsAction != TraversableNode$Companion$TraverseDescendantsAction.f) {
                                        if (traversableNode$Companion$TraverseDescendantsAction == traversableNode$Companion$TraverseDescendantsAction2) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((N.f & 262144) != 0 && (N instanceof nn)) {
                                    ok0 ok0Var6 = ((nn) N).r;
                                    int i = 0;
                                    N = N;
                                    lm0Var2 = lm0Var2;
                                    while (ok0Var6 != null) {
                                        if ((ok0Var6.f & 262144) != 0) {
                                            i++;
                                            lm0Var2 = lm0Var2;
                                            if (i == 1) {
                                                N = ok0Var6;
                                            } else {
                                                if (lm0Var2 == 0) {
                                                    lm0Var2 = new lm0(new ok0[16]);
                                                }
                                                if (N != 0) {
                                                    lm0Var2.b(N);
                                                    N = 0;
                                                }
                                                lm0Var2.b(ok0Var6);
                                            }
                                        }
                                        ok0Var6 = ok0Var6.i;
                                        N = N;
                                        lm0Var2 = lm0Var2;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                N = g60.n(lm0Var2);
                            }
                        }
                        ok0Var5 = ok0Var5.i;
                    }
                }
            }
            g60.i(lm0Var, ok0Var4);
        }
    }

    @Override // defpackage.o81
    public final void c(long j, int i) {
        b90 b90Var = this.a;
        l80 l80Var = (l80) b90Var.m.get(this.b);
        if (l80Var == null || !l80Var.D()) {
            return;
        }
        int i2 = ((im0) l80Var.n()).d.f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
        if (l80Var.E()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        l80 l80Var2 = b90Var.d;
        l80Var2.o = true;
        ((AndroidComposeView) o80.a(l80Var)).t((l80) ((im0) l80Var.n()).get(i), j);
        l80Var2.o = false;
    }

    @Override // defpackage.o81
    public final int d() {
        l80 l80Var = (l80) this.a.m.get(this.b);
        if (l80Var != null) {
            return ((im0) l80Var.n()).d.f;
        }
        return 0;
    }
}
