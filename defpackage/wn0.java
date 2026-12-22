package defpackage;

import androidx.compose.ui.layout.b;
import androidx.compose.ui.node.a;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.AppendedSemanticsElement;

/* JADX INFO: loaded from: classes.dex */
public abstract class wn0 {
    public static final ul0 a;

    static {
        ul0 ul0Var = co0.a;
        a = new ul0();
    }

    public static final void a(ok0 ok0Var) {
        if (ok0Var.p) {
            b(ok0Var, -1, 1);
        } else {
            g60.Z("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(ok0 ok0Var, int i, int i2) {
        if (!(ok0Var instanceof nn)) {
            c(ok0Var, i & ok0Var.f, i2);
            return;
        }
        nn nnVar = (nn) ok0Var;
        c(ok0Var, nnVar.q & i, i2);
        int i3 = (~nnVar.q) & i;
        for (ok0 ok0Var2 = nnVar.r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
            b(ok0Var2, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(ok0 ok0Var, int i, int i2) {
        if (i2 != 0 || ok0Var.n0()) {
            if ((i & 2) != 0 && (ok0Var instanceof a)) {
                f60.v((a) ok0Var);
                if (i2 == 2) {
                    un0 un0VarS = g60.S(ok0Var, 2);
                    un0VarS.r = true;
                    un0VarS.E.a();
                    if (un0VarS.G != null) {
                        un0VarS.T0(null, false);
                        un0VarS.o.Q(false);
                    }
                }
            }
            if ((i & 128) != 0 && (ok0Var instanceof y70) && i2 != 2) {
                g60.U(ok0Var).A();
            }
            if ((i & 256) != 0 && (ok0Var instanceof t20) && i2 != 2) {
                l80 l80VarU = g60.U(ok0Var);
                s80 s80Var = l80VarU.C;
                if (!s80Var.e && !s80Var.d && !l80VarU.K) {
                    AndroidComposeView androidComposeView = (AndroidComposeView) o80.a(l80VarU);
                    ((lm0) androidComposeView.K.e.e).b(l80VarU);
                    l80VarU.K = true;
                    androidComposeView.D(null);
                }
            }
            if ((i & 4) != 0 && (ok0Var instanceof mq)) {
                f60.u((mq) ok0Var);
            }
            if ((i & 8) != 0 && (ok0Var instanceof z11)) {
                hl0.h((z11) ok0Var);
            }
            if ((i & 64) != 0 && (ok0Var instanceof rr0)) {
                s80 s80Var2 = g60.U((rr0) ok0Var).C;
                s80Var2.r.r = true;
                q80 q80Var = s80Var2.s;
                if (q80Var != null) {
                    q80Var.w = true;
                }
            }
            if ((i & 1024) != 0 && (ok0Var instanceof sv) && i2 != 2) {
                sv svVar = (sv) ok0Var;
                jv jvVar = ((androidx.compose.ui.focus.a) g60.V(svVar).getFocusOwner()).e;
                jvVar.b(jvVar.c, svVar);
            }
            if ((i & 2048) != 0 && (ok0Var instanceof ov)) {
                ov ovVar = (ov) ok0Var;
                kd.b = null;
                ovVar.n(kd.a);
                if (kd.b != null) {
                    if (i2 == 2) {
                        ok0 ok0Var2 = ((ok0) ovVar).d;
                        if (!ok0Var2.p) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        lm0 lm0Var = new lm0(new ok0[16]);
                        ok0 ok0Var3 = ok0Var2.i;
                        if (ok0Var3 == null) {
                            g60.i(lm0Var, ok0Var2);
                        } else {
                            lm0Var.b(ok0Var3);
                        }
                        while (lm0Var.l()) {
                            ok0 ok0VarN = (ok0) lm0Var.n(lm0Var.f - 1);
                            if ((ok0VarN.g & 1024) == 0) {
                                g60.i(lm0Var, ok0VarN);
                            } else {
                                while (ok0VarN != null) {
                                    if ((ok0VarN.f & 1024) != 0) {
                                        lm0 lm0Var2 = null;
                                        while (ok0VarN != null) {
                                            if (ok0VarN instanceof sv) {
                                                sv svVar2 = (sv) ok0VarN;
                                                jv jvVar2 = ((androidx.compose.ui.focus.a) g60.V(svVar2).getFocusOwner()).e;
                                                jvVar2.b(jvVar2.c, svVar2);
                                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                                int i3 = 0;
                                                for (ok0 ok0Var4 = ((nn) ok0VarN).r; ok0Var4 != null; ok0Var4 = ok0Var4.i) {
                                                    if ((ok0Var4.f & 1024) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
                                                            ok0VarN = ok0Var4;
                                                        } else {
                                                            if (lm0Var2 == null) {
                                                                lm0Var2 = new lm0(new ok0[16]);
                                                            }
                                                            if (ok0VarN != null) {
                                                                lm0Var2.b(ok0VarN);
                                                                ok0VarN = null;
                                                            }
                                                            lm0Var2.b(ok0Var4);
                                                        }
                                                    }
                                                }
                                                if (i3 == 1) {
                                                }
                                            }
                                            ok0VarN = g60.n(lm0Var2);
                                        }
                                        break;
                                    }
                                    ok0VarN = ok0VarN.i;
                                }
                            }
                        }
                    } else {
                        jv jvVar3 = ((androidx.compose.ui.focus.a) g60.V(ovVar).getFocusOwner()).e;
                        jvVar3.b(jvVar3.e, ovVar);
                    }
                }
            }
            if ((i & 4096) == 0 || !(ok0Var instanceof fv)) {
                return;
            }
            fv fvVar = (fv) ok0Var;
            jv jvVar4 = ((androidx.compose.ui.focus.a) g60.V(fvVar).getFocusOwner()).e;
            jvVar4.b(jvVar4.d, fvVar);
        }
    }

    public static final void d(ok0 ok0Var) {
        if (ok0Var.p) {
            b(ok0Var, -1, 0);
        } else {
            g60.Z("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(nk0 nk0Var) {
        int i = nk0Var instanceof b ? 3 : 1;
        if (nk0Var instanceof lq) {
            i |= 4;
        }
        if (nk0Var instanceof AppendedSemanticsElement) {
            i |= 8;
        }
        if (nk0Var instanceof st0) {
            i |= 16;
        }
        if ((nk0Var instanceof n50) || (nk0Var instanceof sk0)) {
            i |= 32;
        }
        return nk0Var instanceof s8 ? i | 256 : i;
    }

    public static final int f(ok0 ok0Var) {
        int i = ok0Var.f;
        if (i != 0) {
            return i;
        }
        Class<?> cls = ok0Var.getClass();
        ul0 ul0Var = a;
        int iC = ul0Var.c(cls);
        if (iC >= 0) {
            return ul0Var.c[iC];
        }
        int i2 = ok0Var instanceof a ? 3 : 1;
        if (ok0Var instanceof mq) {
            i2 |= 4;
        }
        if (ok0Var instanceof z11) {
            i2 |= 8;
        }
        if (ok0Var instanceof rt0) {
            i2 |= 16;
        }
        if (ok0Var instanceof rk0) {
            i2 |= 32;
        }
        if (ok0Var instanceof rr0) {
            i2 |= 64;
        }
        if (ok0Var instanceof y70) {
            i2 |= 128;
        }
        if (ok0Var instanceof t20) {
            i2 |= 256;
        }
        if (ok0Var instanceof sv) {
            i2 |= 1024;
        }
        if (ok0Var instanceof ov) {
            i2 |= 2048;
        }
        if (ok0Var instanceof fv) {
            i2 |= 4096;
        }
        if (ok0Var instanceof p70) {
            i2 |= 8192;
        }
        if (ok0Var instanceof ky0) {
            i2 |= 16384;
        }
        if (ok0Var instanceof zj) {
            i2 |= 32768;
        }
        int i3 = ok0Var instanceof fd1 ? 262144 | i2 : i2;
        ul0Var.f(i3, cls);
        return i3;
    }

    public static final int g(ok0 ok0Var) {
        if (!(ok0Var instanceof nn)) {
            return f(ok0Var);
        }
        nn nnVar = (nn) ok0Var;
        int iG = nnVar.q;
        for (ok0 ok0Var2 = nnVar.r; ok0Var2 != null; ok0Var2 = ok0Var2.i) {
            iG |= g(ok0Var2);
        }
        return iG;
    }

    public static final boolean h(int i) {
        return (i & 128) != 0;
    }
}
