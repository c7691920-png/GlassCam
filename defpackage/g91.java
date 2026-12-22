package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class g91 extends ok0 implements rn, rt0 {
    public Object q;
    public Object r;
    public Object[] s;
    public gx t;
    public g71 u;
    public jt0 y;
    public jt0 v = a91.a;
    public final lm0 w = new lm0(new e91[16]);
    public final lm0 x = new lm0(new e91[16]);
    public long z = 0;

    public g91(Object obj, Object obj2, Object[] objArr, gx gxVar) {
        this.q = obj;
        this.r = obj2;
        this.s = objArr;
        this.t = gxVar;
    }

    @Override // defpackage.rt0
    public final void H() {
        z0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.rt0
    public final void R() {
        jt0 jt0Var = this.y;
        if (jt0Var == null) {
            return;
        }
        ?? r1 = jt0Var.a;
        int size = r1.size();
        for (int i = 0; i < size; i++) {
            if (((ot0) r1.get(i)).d) {
                ArrayList arrayList = new ArrayList(r1.size());
                int size2 = r1.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ot0 ot0Var = (ot0) r1.get(i2);
                    long j = ot0Var.a;
                    boolean z = ot0Var.d;
                    long j2 = ot0Var.b;
                    long j3 = ot0Var.c;
                    arrayList.add(new ot0(j, j2, j3, false, ot0Var.e, j2, j3, z, z, 1, 0L));
                }
                jt0 jt0Var2 = new jt0(arrayList, null);
                this.v = jt0Var2;
                y0(jt0Var2, PointerEventPass.d);
                y0(jt0Var2, PointerEventPass.e);
                y0(jt0Var2, PointerEventPass.f);
                this.y = null;
                return;
            }
        }
    }

    @Override // defpackage.rn
    public final float getDensity() {
        return g60.U(this).u.getDensity();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.rt0
    public final void h0(jt0 jt0Var, PointerEventPass pointerEventPass, long j) {
        this.z = j;
        if (pointerEventPass == PointerEventPass.d) {
            this.v = jt0Var;
        }
        if (this.u == null) {
            this.u = yi0.y(m0(), null, CoroutineStart.g, new f91(this, null), 1);
        }
        y0(jt0Var, pointerEventPass);
        ?? r5 = jt0Var.a;
        int size = r5.size();
        for (int i = 0; i < size; i++) {
            if (!vn0.i((ot0) r5.get(i))) {
                this.y = jt0Var;
            }
        }
        jt0Var = null;
        this.y = jt0Var;
    }

    @Override // defpackage.rt0
    public final void j() {
        z0();
    }

    @Override // defpackage.rn
    public final float p() {
        return g60.U(this).u.p();
    }

    @Override // defpackage.ok0
    public final void r0() {
        z0();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void y0(jt0 jt0Var, PointerEventPass pointerEventPass) {
        lm0 lm0Var;
        int i;
        Object[] objArr;
        int i2;
        e91 e91Var;
        pd pdVar;
        pd pdVar2;
        synchronized (this.w) {
            lm0 lm0Var2 = this.x;
            lm0Var2.c(lm0Var2.f, this.w);
        }
        try {
            int iOrdinal = pointerEventPass.ordinal();
            if (iOrdinal == 0) {
                lm0Var = this.x;
                i = lm0Var.f;
                if (i > 0) {
                    objArr = lm0Var.d;
                    i2 = 0;
                    do {
                        e91Var = (e91) objArr[i2];
                        if (pointerEventPass == e91Var.g && (pdVar = e91Var.f) != null) {
                            e91Var.f = null;
                            pdVar.o(jt0Var);
                        }
                        i2++;
                    } while (i2 < i);
                }
            } else if (iOrdinal == 1) {
                lm0 lm0Var3 = this.x;
                int i3 = lm0Var3.f;
                if (i3 > 0) {
                    int i4 = i3 - 1;
                    Object[] objArr2 = lm0Var3.d;
                    do {
                        e91 e91Var2 = (e91) objArr2[i4];
                        if (pointerEventPass == e91Var2.g && (pdVar2 = e91Var2.f) != null) {
                            e91Var2.f = null;
                            pdVar2.o(jt0Var);
                        }
                        i4--;
                    } while (i4 >= 0);
                }
            } else if (iOrdinal == 2) {
                lm0Var = this.x;
                i = lm0Var.f;
                if (i > 0) {
                    objArr = lm0Var.d;
                    i2 = 0;
                    do {
                        e91Var = (e91) objArr[i2];
                        if (pointerEventPass == e91Var.g) {
                            e91Var.f = null;
                            pdVar.o(jt0Var);
                        }
                        i2++;
                    } while (i2 < i);
                }
            }
        } finally {
            this.x.g();
        }
    }

    public final void z0() {
        g71 g71Var = this.u;
        if (g71Var != null) {
            g71Var.C(new af("Pointer input was reset", 5));
            this.u = null;
        }
    }
}
