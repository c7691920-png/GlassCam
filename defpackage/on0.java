package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class on0 extends fa {
    public final ok0 b;
    public final xw c;
    public final ee0 d;
    public un0 e;
    public jt0 f;
    public boolean g;
    public boolean h;
    public boolean i;

    public on0(ok0 ok0Var) {
        super(2);
        this.b = ok0Var;
        xw xwVar = new xw();
        xwVar.b = new long[2];
        this.c = xwVar;
        this.d = new ee0(2);
        this.h = true;
        this.i = true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0246  */
    /* JADX WARN: Code duplicated, block: B:117:0x024e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x0261  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [ok0] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.fa
    public final boolean a(ee0 ee0Var, a80 a80Var, uv uvVar, boolean z) {
        ee0 ee0Var2;
        xw xwVar;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        jt0 jt0Var;
        int i;
        boolean zA = super.a(ee0Var, a80Var, uvVar, z);
        ?? N = this.b;
        if (!N.p) {
            return true;
        }
        ?? lm0Var = 0;
        while (N != 0) {
            if (N instanceof rt0) {
                this.e = g60.S((rt0) N, 16);
            } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                ok0 ok0Var = ((nn) N).r;
                int i2 = 0;
                N = N;
                lm0Var = lm0Var;
                while (ok0Var != null) {
                    if ((ok0Var.f & 16) != 0) {
                        i2++;
                        lm0Var = lm0Var;
                        if (i2 == 1) {
                            N = ok0Var;
                        } else {
                            if (lm0Var == 0) {
                                lm0Var = new lm0(new ok0[16]);
                            }
                            if (N != 0) {
                                lm0Var.b(N);
                                N = 0;
                            }
                            lm0Var.b(ok0Var);
                        }
                    }
                    ok0Var = ok0Var.i;
                    N = N;
                    lm0Var = lm0Var;
                }
                if (i2 == 1) {
                }
            }
            N = g60.n(lm0Var);
        }
        int iC = ee0Var.c();
        int i3 = 0;
        while (true) {
            ee0Var2 = this.d;
            xwVar = this.c;
            if (i3 >= iC) {
                break;
            }
            long jA = ee0Var.a(i3);
            ot0 ot0Var = (ot0) ee0Var.d(i3);
            if (xwVar.b(jA)) {
                long j = ot0Var.g;
                if (io0.f(j)) {
                    long j2 = ot0Var.c;
                    if (io0.f(j2)) {
                        List list = ot0Var.k;
                        qr qrVar = qr.d;
                        if (list == null) {
                            list = qrVar;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        List list2 = ot0Var.k;
                        if (list2 == null) {
                            list2 = qrVar;
                        }
                        int size = list2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            int i5 = size;
                            v30 v30Var = (v30) list2.get(i4);
                            long j3 = jA;
                            long j4 = v30Var.b;
                            if (io0.f(j4)) {
                                un0 un0Var = this.e;
                                g60.s(un0Var);
                                arrayList.add(new v30(v30Var.a, un0Var.J0(a80Var, j4), v30Var.c));
                            }
                            i4++;
                            i3 = i3;
                            list2 = list2;
                            size = i5;
                            j2 = j2;
                            jA = j3;
                        }
                        i = i3;
                        un0 un0Var2 = this.e;
                        g60.s(un0Var2);
                        long jJ0 = un0Var2.J0(a80Var, j);
                        un0 un0Var3 = this.e;
                        g60.s(un0Var3);
                        ot0 ot0Var2 = new ot0(ot0Var.a, ot0Var.b, un0Var3.J0(a80Var, j2), ot0Var.d, ot0Var.e, ot0Var.f, jJ0, ot0Var.h, ot0Var.i, arrayList, ot0Var.j, ot0Var.l);
                        ot0Var2.m = ot0Var.m;
                        ee0Var2.b(jA, ot0Var2);
                    } else {
                        i = i3;
                    }
                } else {
                    i = i3;
                }
            } else {
                i = i3;
            }
            i3 = i + 1;
            iC = iC;
            zA = zA;
        }
        boolean z5 = zA;
        if (ee0Var2.c() == 0) {
            xwVar.a = 0;
            this.a.g();
            return true;
        }
        for (int i6 = xwVar.a - 1; -1 < i6; i6--) {
            long j5 = ((long[]) xwVar.b)[i6];
            if (ee0Var.d) {
                int i7 = ee0Var.g;
                long[] jArr = ee0Var.e;
                Object[] objArr = ee0Var.f;
                int i8 = 0;
                for (int i9 = 0; i9 < i7; i9++) {
                    Object obj2 = objArr[i9];
                    if (obj2 != g60.d) {
                        if (i9 != i8) {
                            jArr[i8] = jArr[i9];
                            objArr[i8] = obj2;
                            objArr[i9] = null;
                        }
                        i8++;
                    }
                }
                ee0Var.d = false;
                ee0Var.g = i8;
            }
            if (od1.w(ee0Var.e, ee0Var.g, j5) < 0) {
                xwVar.c(i6);
            }
        }
        ArrayList arrayList2 = new ArrayList(ee0Var2.c());
        int iC2 = ee0Var2.c();
        for (int i10 = 0; i10 < iC2; i10++) {
            arrayList2.add(ee0Var2.d(i10));
        }
        jt0 jt0Var2 = new jt0(arrayList2, uvVar);
        int size2 = arrayList2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i11);
            if (uvVar.c(((ot0) obj).a)) {
                break;
            }
            i11++;
        }
        ot0 ot0Var3 = (ot0) obj;
        if (ot0Var3 != null) {
            boolean z6 = ot0Var3.d;
            if (z) {
                z2 = false;
                if (!this.h && (z6 || ot0Var3.h)) {
                    un0 un0Var4 = this.e;
                    g60.s(un0Var4);
                    boolean zQ = vn0.q(ot0Var3, un0Var4.f);
                    z3 = true;
                    this.h = !zQ;
                }
                if (this.h == this.g && (eo0.e(jt0Var2.c, 3) || eo0.e(jt0Var2.c, 4) || eo0.e(jt0Var2.c, 5))) {
                    jt0Var2.c = this.h ? 4 : 5;
                } else if (!eo0.e(jt0Var2.c, 4) && this.g && !this.i) {
                    jt0Var2.c = 3;
                } else if (eo0.e(jt0Var2.c, 5) && this.h && z6) {
                    jt0Var2.c = 3;
                }
            } else {
                z2 = false;
                this.h = false;
            }
            z3 = true;
            if (this.h == this.g) {
                if (!eo0.e(jt0Var2.c, 4)) {
                    if (eo0.e(jt0Var2.c, 5)) {
                        jt0Var2.c = 3;
                    }
                } else if (eo0.e(jt0Var2.c, 5)) {
                    jt0Var2.c = 3;
                }
            } else if (!eo0.e(jt0Var2.c, 4)) {
                if (eo0.e(jt0Var2.c, 5)) {
                    jt0Var2.c = 3;
                }
            } else if (eo0.e(jt0Var2.c, 5)) {
                jt0Var2.c = 3;
            }
        } else {
            z2 = false;
            z3 = true;
        }
        if (!z5 && eo0.e(jt0Var2.c, 3) && (jt0Var = this.f) != null) {
            ?? r1 = jt0Var.a;
            int size3 = r1.size();
            ?? r5 = jt0Var2.a;
            if (size3 != r5.size()) {
                z4 = z3;
                break;
            }
            int size4 = r5.size();
            ?? r7 = z2;
            while (true) {
                if (r7 >= size4) {
                    z4 = z2;
                    break;
                }
                if (!io0.b(((ot0) r1.get(r7)).c, ((ot0) r5.get(r7)).c)) {
                    z4 = z3;
                    break;
                }
                r7++;
            }
        } else {
            z4 = z3;
            break;
        }
        this.f = jt0Var2;
        return z4;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.fa
    public final void c(uv uvVar) {
        super.c(uvVar);
        jt0 jt0Var = this.f;
        if (jt0Var == null) {
            return;
        }
        this.g = this.h;
        ?? r1 = jt0Var.a;
        int size = r1.size();
        for (int i = 0; i < size; i++) {
            ot0 ot0Var = (ot0) r1.get(i);
            boolean z = ot0Var.d;
            long j = ot0Var.a;
            boolean zC = uvVar.c(j);
            boolean z2 = this.h;
            if ((!z && !zC) || (!z && !z2)) {
                xw xwVar = this.c;
                int i2 = xwVar.a;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (j == ((long[]) xwVar.b)[i3]) {
                        xwVar.c(i3);
                        break;
                    }
                }
            }
        }
        this.h = false;
        this.i = eo0.e(jt0Var.c, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [ok0] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void f() {
        lm0 lm0Var = this.a;
        int i = lm0Var.f;
        if (i > 0) {
            Object[] objArr = lm0Var.d;
            int i2 = 0;
            do {
                ((on0) objArr[i2]).f();
                i2++;
            } while (i2 < i);
        }
        ?? N = this.b;
        ?? lm0Var2 = 0;
        while (N != 0) {
            if (N instanceof rt0) {
                ((rt0) N).R();
            } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                ok0 ok0Var = ((nn) N).r;
                int i3 = 0;
                N = N;
                lm0Var2 = lm0Var2;
                while (ok0Var != null) {
                    if ((ok0Var.f & 16) != 0) {
                        i3++;
                        lm0Var2 = lm0Var2;
                        if (i3 == 1) {
                            N = ok0Var;
                        } else {
                            if (lm0Var2 == 0) {
                                lm0Var2 = new lm0(new ok0[16]);
                            }
                            if (N != 0) {
                                lm0Var2.b(N);
                                N = 0;
                            }
                            lm0Var2.b(ok0Var);
                        }
                    }
                    ok0Var = ok0Var.i;
                    N = N;
                    lm0Var2 = lm0Var2;
                }
                if (i3 == 1) {
                }
            }
            N = g60.n(lm0Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [lm0] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean g(uv uvVar) {
        lm0 lm0Var;
        int i;
        ee0 ee0Var = this.d;
        boolean z = true;
        if (ee0Var.c() == 0) {
            z = false;
        } else {
            ok0 ok0Var = this.b;
            if (ok0Var.p) {
                jt0 jt0Var = this.f;
                g60.s(jt0Var);
                un0 un0Var = this.e;
                g60.s(un0Var);
                long j = un0Var.f;
                ?? N = ok0Var;
                ?? lm0Var2 = 0;
                while (N != 0) {
                    if (N instanceof rt0) {
                        ((rt0) N).h0(jt0Var, PointerEventPass.f, j);
                    } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                        ok0 ok0Var2 = ((nn) N).r;
                        int i2 = 0;
                        N = N;
                        lm0Var2 = lm0Var2;
                        while (ok0Var2 != null) {
                            if ((ok0Var2.f & 16) != 0) {
                                i2++;
                                lm0Var2 = lm0Var2;
                                if (i2 == 1) {
                                    N = ok0Var2;
                                } else {
                                    if (lm0Var2 == 0) {
                                        lm0Var2 = new lm0(new ok0[16]);
                                    }
                                    if (N != 0) {
                                        lm0Var2.b(N);
                                        N = 0;
                                    }
                                    lm0Var2.b(ok0Var2);
                                }
                            }
                            ok0Var2 = ok0Var2.i;
                            N = N;
                            lm0Var2 = lm0Var2;
                        }
                        if (i2 == 1) {
                        }
                    }
                    N = g60.n(lm0Var2);
                }
                if (ok0Var.p && (i = (lm0Var = this.a).f) > 0) {
                    Object[] objArr = lm0Var.d;
                    int i3 = 0;
                    do {
                        ((on0) objArr[i3]).g(uvVar);
                        i3++;
                    } while (i3 < i);
                }
            } else {
                z = false;
            }
        }
        c(uvVar);
        int i4 = ee0Var.g;
        Object[] objArr2 = ee0Var.f;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr2[i5] = null;
        }
        ee0Var.g = 0;
        ee0Var.d = false;
        this.e = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [ok0] */
    /* JADX WARN: Type inference failed for: r0v5, types: [ok0] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [ok0] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [lm0] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [lm0] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(uv uvVar, boolean z) {
        lm0 lm0Var;
        int i;
        if (this.d.c() == 0) {
            return false;
        }
        ?? N = this.b;
        if (!N.p) {
            return false;
        }
        jt0 jt0Var = this.f;
        g60.s(jt0Var);
        un0 un0Var = this.e;
        g60.s(un0Var);
        long j = un0Var.f;
        ?? N2 = N;
        ?? lm0Var2 = 0;
        while (N2 != 0) {
            if (N2 instanceof rt0) {
                ((rt0) N2).h0(jt0Var, PointerEventPass.d, j);
            } else if ((N2.f & 16) != 0 && (N2 instanceof nn)) {
                ok0 ok0Var = ((nn) N2).r;
                int i2 = 0;
                N2 = N2;
                lm0Var2 = lm0Var2;
                while (ok0Var != null) {
                    if ((ok0Var.f & 16) != 0) {
                        i2++;
                        lm0Var2 = lm0Var2;
                        if (i2 == 1) {
                            N2 = ok0Var;
                        } else {
                            if (lm0Var2 == 0) {
                                lm0Var2 = new lm0(new ok0[16]);
                            }
                            if (N2 != 0) {
                                lm0Var2.b(N2);
                                N2 = 0;
                            }
                            lm0Var2.b(ok0Var);
                        }
                    }
                    ok0Var = ok0Var.i;
                    N2 = N2;
                    lm0Var2 = lm0Var2;
                }
                if (i2 == 1) {
                }
            }
            N2 = g60.n(lm0Var2);
        }
        if (N.p && (i = (lm0Var = this.a).f) > 0) {
            Object[] objArr = lm0Var.d;
            int i3 = 0;
            do {
                on0 on0Var = (on0) objArr[i3];
                g60.s(this.e);
                on0Var.h(uvVar, z);
                i3++;
            } while (i3 < i);
        }
        if (N.p) {
            ?? lm0Var3 = 0;
            while (N != 0) {
                if (N instanceof rt0) {
                    ((rt0) N).h0(jt0Var, PointerEventPass.e, j);
                } else if ((N.f & 16) != 0 && (N instanceof nn)) {
                    ok0 ok0Var2 = ((nn) N).r;
                    int i4 = 0;
                    N = N;
                    lm0Var3 = lm0Var3;
                    while (ok0Var2 != null) {
                        if ((ok0Var2.f & 16) != 0) {
                            i4++;
                            lm0Var3 = lm0Var3;
                            if (i4 == 1) {
                                N = ok0Var2;
                            } else {
                                if (lm0Var3 == 0) {
                                    lm0Var3 = new lm0(new ok0[16]);
                                }
                                if (N != 0) {
                                    lm0Var3.b(N);
                                    N = 0;
                                }
                                lm0Var3.b(ok0Var2);
                            }
                        }
                        ok0Var2 = ok0Var2.i;
                        N = N;
                        lm0Var3 = lm0Var3;
                    }
                    if (i4 == 1) {
                    }
                }
                N = g60.n(lm0Var3);
            }
        }
        return true;
    }

    public final void i(long j, vl0 vl0Var) {
        xw xwVar = this.c;
        int i = 0;
        if (xwVar.b(j)) {
            Object[] objArr = vl0Var.a;
            int i2 = vl0Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    i3 = -1;
                    break;
                } else if (equals(objArr[i3])) {
                    break;
                } else {
                    i3++;
                }
            }
            if (!(i3 >= 0)) {
                int i4 = xwVar.a;
                for (int i5 = 0; i5 < i4; i5++) {
                    if (j == ((long[]) xwVar.b)[i5]) {
                        xwVar.c(i5);
                        break;
                    }
                }
                ee0 ee0Var = this.d;
                int iW = od1.w(ee0Var.e, ee0Var.g, j);
                if (iW >= 0) {
                    Object[] objArr2 = ee0Var.f;
                    Object obj = objArr2[iW];
                    Object obj2 = g60.d;
                    if (obj != obj2) {
                        objArr2[iW] = obj2;
                        ee0Var.d = true;
                    }
                }
            }
        }
        lm0 lm0Var = this.a;
        int i6 = lm0Var.f;
        if (i6 > 0) {
            Object[] objArr3 = lm0Var.d;
            do {
                ((on0) objArr3[i]).i(j, vl0Var);
                i++;
            } while (i < i6);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + this.a + ", pointerIds=" + this.c + ')';
    }
}
