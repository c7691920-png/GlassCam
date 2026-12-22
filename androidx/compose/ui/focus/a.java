package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.a01;
import defpackage.a3;
import defpackage.a6;
import defpackage.b3;
import defpackage.c3;
import defpackage.ck;
import defpackage.cx;
import defpackage.ei;
import defpackage.en0;
import defpackage.ev;
import defpackage.ex;
import defpackage.f60;
import defpackage.g60;
import defpackage.hm;
import defpackage.jv;
import defpackage.k2;
import defpackage.kv;
import defpackage.l80;
import defpackage.lm0;
import defpackage.mn;
import defpackage.mv;
import defpackage.nn;
import defpackage.nv;
import defpackage.o91;
import defpackage.ok0;
import defpackage.p70;
import defpackage.pk0;
import defpackage.qv;
import defpackage.rl0;
import defpackage.sv;
import defpackage.uk0;
import defpackage.uv;
import defpackage.vv0;
import defpackage.xj;
import defpackage.y2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements kv {
    public final b3 a;
    public final y2 b;
    public final c3 c;
    public final jv e;
    public rl0 h;
    public final sv d = new sv();
    public final uv f = new uv();
    public final pk0 g = new FocusPropertiesElement(new nv()).h(new uk0() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.a.d.hashCode();
        }

        @Override // defpackage.uk0
        public final ok0 i() {
            return this.a.d;
        }

        @Override // defpackage.uk0
        public final /* bridge */ /* synthetic */ void j(ok0 ok0Var) {
        }
    });

    public a(a3 a3Var, b3 b3Var, y2 y2Var, c3 c3Var) {
        this.a = b3Var;
        this.b = y2Var;
        this.c = c3Var;
        this.e = new jv(a3Var, new y2(0, this, a.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 3));
    }

    public final boolean a(int i, boolean z, boolean z2) {
        int iOrdinal;
        uv uvVar = this.f;
        ck ckVar = ck.r;
        try {
            if (uvVar.a) {
                uv.a(uvVar);
            }
            uvVar.a = true;
            ((lm0) uvVar.c).b(ckVar);
            sv svVar = this.d;
            boolean zJ = (z || !((iOrdinal = f60.B(svVar, i).ordinal()) == 1 || iOrdinal == 2 || iOrdinal == 3)) ? f60.j(svVar, z, true) : false;
            uv.b(uvVar);
            if (zJ && z2) {
                this.b.a();
            }
            return zJ;
        } catch (Throwable th) {
            uv.b(uvVar);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0393  */
    /* JADX WARN: Code duplicated, block: B:102:0x0399  */
    /* JADX WARN: Code duplicated, block: B:105:0x039e  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:112:0x03ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c6 A[ADDED_TO_REGION, LOOP:14: B:119:0x03c6->B:149:0x041b, LOOP_START, PHI: r6
  0x03c6: PHI (r6v31 ok0) = (r6v25 ok0), (r6v32 ok0) binds: [B:118:0x03c4, B:149:0x041b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:124:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:127:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x03de  */
    /* JADX WARN: Code duplicated, block: B:152:0x0424  */
    /* JADX WARN: Code duplicated, block: B:159:0x0434  */
    /* JADX WARN: Code duplicated, block: B:160:0x043a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0440  */
    /* JADX WARN: Code duplicated, block: B:164:0x0446  */
    /* JADX WARN: Code duplicated, block: B:166:0x044e  */
    /* JADX WARN: Code duplicated, block: B:168:0x045a A[ADDED_TO_REGION, LOOP:18: B:168:0x045a->B:198:0x04af, LOOP_START, PHI: r2
  0x045a: PHI (r2v26 ok0) = (r2v20 ok0), (r2v27 ok0) binds: [B:167:0x0458, B:198:0x04af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:169:0x045c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0462  */
    /* JADX WARN: Code duplicated, block: B:173:0x0466  */
    /* JADX WARN: Code duplicated, block: B:176:0x046c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0472  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:208:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:209:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:213:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:215:0x04df  */
    /* JADX WARN: Code duplicated, block: B:217:0x04eb A[ADDED_TO_REGION, LOOP:4: B:217:0x04eb->B:249:0x0549, LOOP_START, PHI: r0 r5
  0x04eb: PHI (r0v64 ok0) = (r0v18 ok0), (r0v65 ok0) binds: [B:216:0x04e9, B:249:0x0549] A[DONT_GENERATE, DONT_INLINE]
  0x04eb: PHI (r5v9 java.util.ArrayList) = (r5v7 java.util.ArrayList), (r5v10 java.util.ArrayList) binds: [B:216:0x04e9, B:249:0x0549] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:225:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:227:0x0506  */
    /* JADX WARN: Code duplicated, block: B:266:0x057e  */
    /* JADX WARN: Code duplicated, block: B:269:0x0585  */
    /* JADX WARN: Code duplicated, block: B:275:0x0593  */
    /* JADX WARN: Code duplicated, block: B:299:0x05e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:301:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:303:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:308:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:331:0x063a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0641  */
    /* JADX WARN: Code duplicated, block: B:337:0x064f A[LOOP:12: B:332:0x063f->B:337:0x064f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:338:0x0653 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:339:0x0655  */
    /* JADX WARN: Code duplicated, block: B:342:0x065c  */
    /* JADX WARN: Code duplicated, block: B:348:0x03a3 A[EDGE_INSN: B:348:0x03a3->B:108:0x03a3 BREAK  A[LOOP:2: B:99:0x0391->B:106:0x039f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x039f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x04fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0589 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x05f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x05ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x064d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x042d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x042f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x0430 A[EDGE_INSN: B:408:0x0430->B:157:0x0430 BREAK  A[LOOP:13: B:116:0x03b8->B:410:0x03b8, LOOP_LABEL: LOOP:13: B:116:0x03b8->B:410:0x03b8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x041b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0416 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04c1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x04c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x04c4 A[EDGE_INSN: B:430:0x04c4->B:206:0x04c4 BREAK  A[LOOP:17: B:165:0x044c->B:432:0x044c, LOOP_LABEL: LOOP:17: B:165:0x044c->B:432:0x044c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x04aa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0382  */
    /* JADX WARN: Code duplicated, block: B:96:0x0388  */
    /* JADX WARN: Code duplicated, block: B:98:0x038e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v19, types: [ok0] */
    /* JADX WARN: Type inference failed for: r0v20, types: [ok0] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v44, types: [ok0] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v37, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v43, types: [ok0] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v50, types: [lm0] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [ok0] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [ok0] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [ok0] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45, types: [lm0] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v100 */
    /* JADX WARN: Type inference failed for: r8v101 */
    /* JADX WARN: Type inference failed for: r8v102 */
    /* JADX WARN: Type inference failed for: r8v103 */
    /* JADX WARN: Type inference failed for: r8v104 */
    /* JADX WARN: Type inference failed for: r8v105 */
    /* JADX WARN: Type inference failed for: r8v106 */
    /* JADX WARN: Type inference failed for: r8v107 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51, types: [lm0] */
    /* JADX WARN: Type inference failed for: r8v98 */
    /* JADX WARN: Type inference failed for: r8v99 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [lm0] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    public final boolean b(KeyEvent keyEvent, cx cxVar) {
        a aVar;
        int iNumberOfTrailingZeros;
        sv svVar;
        sv svVarF;
        ok0 ok0Var;
        ok0 ok0Var2;
        l80 l80VarU;
        ?? N;
        mn mnVar;
        ok0 ok0Var3;
        xj xjVar;
        ?? r7;
        ok0 ok0Var4;
        l80 l80VarU2;
        ?? N2;
        mn mnVar2;
        xj xjVar2;
        ?? r8;
        ok0 ok0Var5;
        ok0 ok0Var6;
        l80 l80VarU3;
        ArrayList arrayList;
        KeyEvent keyEvent2;
        ?? N3;
        ?? r2;
        boolean z;
        ?? N4;
        ?? r9;
        int size;
        int i;
        int size2;
        xj xjVar3;
        ok0 ok0VarN;
        lm0 lm0Var;
        ok0 ok0Var7;
        ok0 ok0Var8;
        int i2;
        long j;
        long j2;
        int iB;
        if (this.e.a()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long jC = g60.c(keyEvent.getKeyCode());
        int iR = f60.r(keyEvent);
        if (!hm.F(iR, 2)) {
            if (hm.F(iR, 1)) {
                aVar = this;
                rl0 rl0Var = aVar.h;
                if (rl0Var == null || !rl0Var.a(jC)) {
                    return false;
                }
                rl0 rl0Var2 = aVar.h;
                if (rl0Var2 != null) {
                    int iHashCode = Long.hashCode(jC) * (-862048943);
                    int i3 = iHashCode ^ (iHashCode << 16);
                    int i4 = i3 & 127;
                    int i5 = rl0Var2.c;
                    int i6 = (i3 >>> 7) & i5;
                    int i7 = 0;
                    loop23: while (true) {
                        long[] jArr = rl0Var2.a;
                        int i8 = i6 >> 3;
                        int i9 = (i6 & 7) << 3;
                        long j3 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
                        long j4 = (((long) i4) * 72340172838076673L) ^ j3;
                        for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i6) & i5;
                            if (rl0Var2.b[iNumberOfTrailingZeros] == jC) {
                                break loop23;
                            }
                        }
                        if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        }
                        i7 += 8;
                        i6 = (i6 + i7) & i5;
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        rl0Var2.d--;
                        long[] jArr2 = rl0Var2.a;
                        int i10 = rl0Var2.c;
                        int i11 = iNumberOfTrailingZeros >> 3;
                        int i12 = (iNumberOfTrailingZeros & 7) << 3;
                        long j6 = (jArr2[i11] & (~(255 << i12))) | (254 << i12);
                        jArr2[i11] = j6;
                        jArr2[(((iNumberOfTrailingZeros - 7) & i10) + (i10 & 7)) >> 3] = j6;
                    }
                }
            }
            svVar = aVar.d;
            svVarF = g60.F(svVar);
            if (svVarF != null) {
                ok0Var7 = svVarF.d;
                if (ok0Var7.p) {
                    g60.Z("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((ok0Var7.g & 9216) != 0) {
                    ok0Var3 = null;
                    for (ok0Var8 = ok0Var7.i; ok0Var8 != null; ok0Var8 = ok0Var8.i) {
                        i2 = ok0Var8.f;
                        if ((i2 & 9216) == 0) {
                            if ((i2 & 1024) != 0) {
                                break;
                            }
                            ok0Var3 = ok0Var8;
                        }
                    }
                } else {
                    ok0Var3 = null;
                }
                if (ok0Var3 == null) {
                    if (svVarF != null) {
                        ok0Var4 = svVarF.d;
                        if (ok0Var4.p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        l80VarU2 = g60.U(svVarF);
                        loop13: while (true) {
                            if (l80VarU2 != null) {
                                N2 = 0;
                                break;
                            }
                            if ((((ok0) l80VarU2.B.f).g & 8192) != 0) {
                                while (ok0Var4 != null) {
                                    if ((ok0Var4.f & 8192) != 0) {
                                        r8 = 0;
                                        N2 = ok0Var4;
                                        while (N2 != 0) {
                                            if (N2 instanceof p70) {
                                                break loop13;
                                            }
                                            if ((N2.f & 8192) == 0 && (N2 instanceof nn)) {
                                                ok0 ok0Var9 = ((nn) N2).r;
                                                ?? lm0Var2 = r8;
                                                ?? r10 = N2;
                                                int i13 = 0;
                                                while (ok0Var9 != null) {
                                                    if ((ok0Var9.f & 8192) != 0) {
                                                        i13++;
                                                        lm0Var2 = lm0Var2;
                                                        if (i13 == 1) {
                                                            r10 = ok0Var9;
                                                        } else {
                                                            if (lm0Var2 == 0) {
                                                                lm0Var2 = new lm0(new ok0[16]);
                                                            }
                                                            if (r10 != 0) {
                                                                lm0Var2.b(r10);
                                                                r10 = 0;
                                                            }
                                                            lm0Var2.b(ok0Var9);
                                                        }
                                                    }
                                                    ok0Var9 = ok0Var9.i;
                                                    r10 = r10;
                                                    lm0Var2 = lm0Var2;
                                                }
                                                if (i13 == 1) {
                                                    N2 = r10;
                                                    r8 = lm0Var2;
                                                } else {
                                                    r8 = lm0Var2;
                                                }
                                            }
                                            N2 = g60.n(r8);
                                        }
                                    }
                                    ok0Var4 = ok0Var4.h;
                                }
                            }
                            l80VarU2 = l80VarU2.s();
                            ok0Var4 = (l80VarU2 != null || (xjVar2 = l80VarU2.B) == null) ? null : (o91) xjVar2.e;
                        }
                        mnVar2 = (p70) N2;
                        if (mnVar2 != null) {
                            ok0Var3 = ((ok0) mnVar2).d;
                        } else {
                            ok0Var = svVar.d;
                            if (ok0Var.p) {
                                throw new IllegalStateException("visitAncestors called on an unattached node");
                            }
                            ok0Var2 = ok0Var.h;
                            l80VarU = g60.U(svVar);
                            loop17: while (true) {
                                if (l80VarU != null) {
                                    N = 0;
                                    break;
                                }
                                if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                                    while (ok0Var2 != null) {
                                        if ((ok0Var2.f & 8192) != 0) {
                                            N = ok0Var2;
                                            r7 = 0;
                                            while (N != 0) {
                                                if (N instanceof p70) {
                                                    break loop17;
                                                }
                                                if ((N.f & 8192) == 0 && (N instanceof nn)) {
                                                    ok0 ok0Var10 = ((nn) N).r;
                                                    ?? lm0Var3 = r7;
                                                    ?? r11 = N;
                                                    int i14 = 0;
                                                    while (ok0Var10 != null) {
                                                        if ((ok0Var10.f & 8192) != 0) {
                                                            i14++;
                                                            lm0Var3 = lm0Var3;
                                                            if (i14 == 1) {
                                                                r11 = ok0Var10;
                                                            } else {
                                                                if (lm0Var3 == 0) {
                                                                    lm0Var3 = new lm0(new ok0[16]);
                                                                }
                                                                if (r11 != 0) {
                                                                    lm0Var3.b(r11);
                                                                    r11 = 0;
                                                                }
                                                                lm0Var3.b(ok0Var10);
                                                            }
                                                        }
                                                        ok0Var10 = ok0Var10.i;
                                                        r11 = r11;
                                                        lm0Var3 = lm0Var3;
                                                    }
                                                    if (i14 == 1) {
                                                        N = r11;
                                                        r7 = lm0Var3;
                                                    } else {
                                                        r7 = lm0Var3;
                                                    }
                                                }
                                                N = g60.n(r7);
                                            }
                                        }
                                        ok0Var2 = ok0Var2.h;
                                    }
                                }
                                l80VarU = l80VarU.s();
                                ok0Var2 = (l80VarU != null || (xjVar = l80VarU.B) == null) ? null : (o91) xjVar.e;
                            }
                            mnVar = (p70) N;
                            if (mnVar != null) {
                                ok0Var3 = ((ok0) mnVar).d;
                            } else {
                                ok0Var3 = null;
                            }
                        }
                    } else {
                        ok0Var = svVar.d;
                        if (ok0Var.p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        ok0Var2 = ok0Var.h;
                        l80VarU = g60.U(svVar);
                        loop17: while (true) {
                            if (l80VarU != null) {
                                N = 0;
                                break;
                            }
                            if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                                while (ok0Var2 != null) {
                                    if ((ok0Var2.f & 8192) != 0) {
                                        N = ok0Var2;
                                        r7 = 0;
                                        while (N != 0) {
                                            if (N instanceof p70) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((N.f & 8192) == 0) {
                                            }
                                            N = g60.n(r7);
                                        }
                                    }
                                    ok0Var2 = ok0Var2.h;
                                }
                            }
                            l80VarU = l80VarU.s();
                            if (l80VarU != null) {
                            }
                        }
                        mnVar = (p70) N;
                        if (mnVar != null) {
                            ok0Var3 = ((ok0) mnVar).d;
                        } else {
                            ok0Var3 = null;
                        }
                    }
                }
            } else if (svVarF != null) {
                ok0Var4 = svVarF.d;
                if (ok0Var4.p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                l80VarU2 = g60.U(svVarF);
                loop13: while (true) {
                    if (l80VarU2 != null) {
                        N2 = 0;
                        break;
                    }
                    if ((((ok0) l80VarU2.B.f).g & 8192) != 0) {
                        while (ok0Var4 != null) {
                            if ((ok0Var4.f & 8192) != 0) {
                                r8 = 0;
                                N2 = ok0Var4;
                                while (N2 != 0) {
                                    if (N2 instanceof p70) {
                                        break loop13;
                                        break loop13;
                                    }
                                    if ((N2.f & 8192) == 0) {
                                    }
                                    N2 = g60.n(r8);
                                }
                            }
                            ok0Var4 = ok0Var4.h;
                        }
                    }
                    l80VarU2 = l80VarU2.s();
                    if (l80VarU2 != null) {
                    }
                }
                mnVar2 = (p70) N2;
                if (mnVar2 != null) {
                    ok0Var3 = ((ok0) mnVar2).d;
                } else {
                    ok0Var = svVar.d;
                    if (ok0Var.p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    ok0Var2 = ok0Var.h;
                    l80VarU = g60.U(svVar);
                    loop17: while (true) {
                        if (l80VarU != null) {
                            N = 0;
                            break;
                        }
                        if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                            while (ok0Var2 != null) {
                                if ((ok0Var2.f & 8192) != 0) {
                                    N = ok0Var2;
                                    r7 = 0;
                                    while (N != 0) {
                                        if (N instanceof p70) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((N.f & 8192) == 0) {
                                        }
                                        N = g60.n(r7);
                                    }
                                }
                                ok0Var2 = ok0Var2.h;
                            }
                        }
                        l80VarU = l80VarU.s();
                        if (l80VarU != null) {
                        }
                    }
                    mnVar = (p70) N;
                    if (mnVar != null) {
                        ok0Var3 = ((ok0) mnVar).d;
                    } else {
                        ok0Var3 = null;
                    }
                }
            } else {
                ok0Var = svVar.d;
                if (ok0Var.p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                ok0Var2 = ok0Var.h;
                l80VarU = g60.U(svVar);
                loop17: while (true) {
                    if (l80VarU != null) {
                        N = 0;
                        break;
                    }
                    if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                        while (ok0Var2 != null) {
                            if ((ok0Var2.f & 8192) != 0) {
                                N = ok0Var2;
                                r7 = 0;
                                while (N != 0) {
                                    if (N instanceof p70) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((N.f & 8192) == 0) {
                                    }
                                    N = g60.n(r7);
                                }
                            }
                            ok0Var2 = ok0Var2.h;
                        }
                    }
                    l80VarU = l80VarU.s();
                    if (l80VarU != null) {
                    }
                }
                mnVar = (p70) N;
                if (mnVar != null) {
                    ok0Var3 = ((ok0) mnVar).d;
                } else {
                    ok0Var3 = null;
                }
            }
            if (ok0Var3 != null) {
                return false;
            }
            ok0Var5 = ok0Var3.d;
            if (ok0Var5.p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            ok0Var6 = ok0Var5.h;
            l80VarU3 = g60.U(ok0Var3);
            arrayList = null;
            while (l80VarU3 != null) {
                if ((((ok0) l80VarU3.B.f).g & 8192) != 0) {
                    while (ok0Var6 != null) {
                        if ((ok0Var6.f & 8192) != 0) {
                            ok0VarN = ok0Var6;
                            lm0Var = null;
                            while (ok0VarN != null) {
                                if (ok0VarN instanceof p70) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(ok0VarN);
                                } else if ((ok0VarN.f & 8192) == 0 && (ok0VarN instanceof nn)) {
                                    lm0 lm0Var4 = lm0Var;
                                    ok0 ok0Var11 = ok0VarN;
                                    int i15 = 0;
                                    for (ok0 ok0Var12 = ((nn) ok0VarN).r; ok0Var12 != null; ok0Var12 = ok0Var12.i) {
                                        if ((ok0Var12.f & 8192) != 0) {
                                            i15++;
                                            if (i15 == 1) {
                                                ok0Var11 = ok0Var12;
                                            } else {
                                                if (lm0Var4 == null) {
                                                    lm0Var4 = new lm0(new ok0[16]);
                                                }
                                                if (ok0Var11 != null) {
                                                    lm0Var4.b(ok0Var11);
                                                    ok0Var11 = null;
                                                }
                                                lm0Var4.b(ok0Var12);
                                            }
                                        }
                                    }
                                    if (i15 == 1) {
                                        ok0VarN = ok0Var11;
                                        lm0Var = lm0Var4;
                                    } else {
                                        lm0Var = lm0Var4;
                                    }
                                }
                                ok0VarN = g60.n(lm0Var);
                            }
                        }
                        ok0Var6 = ok0Var6.h;
                    }
                }
                l80VarU3 = l80VarU3.s();
                ok0Var6 = (l80VarU3 != null || (xjVar3 = l80VarU3.B) == null) ? null : (o91) xjVar3.e;
            }
            if (arrayList != null || (size2 = arrayList.size() - 1) < 0) {
                keyEvent2 = keyEvent;
            } else {
                while (true) {
                    int i16 = size2 - 1;
                    keyEvent2 = keyEvent;
                    if (((p70) arrayList.get(size2)).m(keyEvent2)) {
                        return true;
                    }
                    if (i16 < 0) {
                        break;
                    }
                    size2 = i16;
                }
            }
            N3 = ok0Var3.d;
            r2 = 0;
            while (N3 != 0) {
                if (N3 instanceof p70) {
                    if (((p70) N3).m(keyEvent2)) {
                        return true;
                    }
                } else if ((N3.f & 8192) == 0 && (N3 instanceof nn)) {
                    ok0 ok0Var13 = ((nn) N3).r;
                    ?? lm0Var5 = r2;
                    int i17 = 0;
                    N3 = N3;
                    while (ok0Var13 != null) {
                        if ((ok0Var13.f & 8192) != 0) {
                            i17++;
                            lm0Var5 = lm0Var5;
                            if (i17 == 1) {
                                N3 = ok0Var13;
                            } else {
                                if (lm0Var5 == 0) {
                                    lm0Var5 = new lm0(new ok0[16]);
                                }
                                if (N3 != 0) {
                                    lm0Var5.b(N3);
                                    N3 = 0;
                                }
                                lm0Var5.b(ok0Var13);
                            }
                        }
                        ok0Var13 = ok0Var13.i;
                        N3 = N3;
                        lm0Var5 = lm0Var5;
                    }
                    if (i17 == 1) {
                        r2 = lm0Var5;
                    } else {
                        r2 = lm0Var5;
                    }
                }
                N3 = g60.n(r2);
            }
            if (((Boolean) cxVar.a()).booleanValue()) {
                return true;
            }
            z = true;
            N4 = ok0Var3.d;
            r9 = 0;
            while (N4 != 0) {
                if (N4 instanceof p70) {
                    if (((p70) N4).q(keyEvent2)) {
                        return z;
                    }
                } else if ((N4.f & 8192) == 0 && (N4 instanceof nn)) {
                    ok0 ok0Var14 = ((nn) N4).r;
                    ?? lm0Var6 = r9;
                    ?? r12 = N4;
                    int i18 = 0;
                    while (ok0Var14 != null) {
                        if ((ok0Var14.f & 8192) != 0) {
                            i18++;
                            lm0Var6 = lm0Var6;
                            if (i18 == 1) {
                                r12 = ok0Var14;
                            } else {
                                if (lm0Var6 == 0) {
                                    lm0Var6 = new lm0(new ok0[16]);
                                }
                                if (r12 != 0) {
                                    lm0Var6.b(r12);
                                    r12 = 0;
                                }
                                lm0Var6.b(ok0Var14);
                            }
                        }
                        ok0Var14 = ok0Var14.i;
                        r12 = r12;
                        lm0Var6 = lm0Var6;
                    }
                    z = true;
                    if (i18 == 1) {
                        N4 = r12;
                        r9 = lm0Var6;
                    } else {
                        r9 = lm0Var6;
                    }
                }
                N4 = g60.n(r9);
                z = true;
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            for (i = 0; i < size; i++) {
                if (((p70) arrayList.get(i)).q(keyEvent2)) {
                    return true;
                }
            }
            return false;
        }
        rl0 rl0Var3 = this.h;
        if (rl0Var3 == null) {
            rl0Var3 = new rl0(3);
            this.h = rl0Var3;
        }
        rl0 rl0Var4 = rl0Var3;
        int iHashCode2 = Long.hashCode(jC) * (-862048943);
        int i19 = iHashCode2 ^ (iHashCode2 << 16);
        int i20 = i19 >>> 7;
        int i21 = i19 & 127;
        int i22 = rl0Var4.c;
        int i23 = i20 & i22;
        int i24 = 0;
        loop0: while (true) {
            long[] jArr3 = rl0Var4.a;
            int i25 = i23 >> 3;
            int i26 = (i23 & 7) << 3;
            long j7 = (jArr3[i25] >>> i26) | ((jArr3[i25 + 1] << (64 - i26)) & ((-i26) >> 63));
            long j8 = i21;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            for (long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                iB = (i23 + (Long.numberOfTrailingZeros(j10) >> 3)) & i22;
                if (rl0Var4.b[iB] == jC) {
                    j = jC;
                    break loop0;
                }
            }
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int iB2 = rl0Var4.b(i20);
                long j11 = 128;
                if (rl0Var4.e != 0 || ((rl0Var4.a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    j = jC;
                    j2 = j8;
                    iB = iB2;
                } else {
                    int i27 = rl0Var4.c;
                    if (i27 <= 8 || Long.compareUnsigned(((long) rl0Var4.d) * 32, ((long) i27) * 25) > 0) {
                        j = jC;
                        j2 = j8;
                        int iD = a01.d(rl0Var4.c);
                        long[] jArr4 = rl0Var4.a;
                        long[] jArr5 = rl0Var4.b;
                        int i28 = rl0Var4.c;
                        rl0Var4.c(iD);
                        long[] jArr6 = rl0Var4.a;
                        long[] jArr7 = rl0Var4.b;
                        int i29 = rl0Var4.c;
                        int i30 = 0;
                        while (i30 < i28) {
                            if (((jArr4[i30 >> 3] >> ((i30 & 7) << 3)) & 255) < 128) {
                                long j12 = jArr5[i30];
                                int iHashCode3 = Long.hashCode(j12) * (-862048943);
                                int i31 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB3 = rl0Var4.b(i31 >>> 7);
                                long j13 = i31 & 127;
                                int i32 = iB3 >> 3;
                                int i33 = (iB3 & 7) << 3;
                                long j14 = (jArr6[i32] & (~(255 << i33))) | (j13 << i33);
                                jArr6[i32] = j14;
                                jArr6[(((iB3 - 7) & i29) + (i29 & 7)) >> 3] = j14;
                                jArr7[iB3] = j12;
                            }
                            i30++;
                            jArr4 = jArr4;
                            jArr5 = jArr5;
                        }
                    } else {
                        long[] jArr8 = rl0Var4.a;
                        int i34 = rl0Var4.c;
                        long[] jArr9 = rl0Var4.b;
                        a01.a(jArr8, i34);
                        int i35 = 0;
                        int iB4 = -1;
                        while (i35 != i34) {
                            int i36 = i35 >> 3;
                            int i37 = (i35 & 7) << 3;
                            long j15 = (jArr8[i36] >> i37) & 255;
                            if (j15 == j11) {
                                iB4 = i35;
                                i35++;
                            } else if (j15 != 254) {
                                i35++;
                            } else {
                                int iHashCode4 = Long.hashCode(jArr9[i35]) * (-862048943);
                                int i38 = iHashCode4 ^ (iHashCode4 << 16);
                                int i39 = i38 >>> 7;
                                int iB5 = rl0Var4.b(i39);
                                int i40 = i39 & i34;
                                if (((iB5 - i40) & i34) / 8 == ((i35 - i40) & i34) / 8) {
                                    jArr8[i36] = (jArr8[i36] & (~(255 << i37))) | (((long) (i38 & 127)) << i37);
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i35++;
                                } else {
                                    int i41 = iB5 >> 3;
                                    long j16 = jArr8[i41];
                                    int i42 = (iB5 & 7) << 3;
                                    if (((j16 >> i42) & 255) == 128) {
                                        jArr8[i41] = ((~(255 << i42)) & j16) | (((long) (i38 & 127)) << i42);
                                        jArr8[i36] = (jArr8[i36] & (~(255 << i37))) | (128 << i37);
                                        jArr9[iB5] = jArr9[i35];
                                        jArr9[i35] = 0;
                                        iB4 = i35;
                                    } else {
                                        jArr8[i41] = (((long) (i38 & 127)) << i42) | (j16 & (~(255 << i42)));
                                        if (iB4 == -1) {
                                            iB4 = a01.b(jArr8, i35 + 1, i34);
                                        }
                                        jArr9[iB4] = jArr9[iB5];
                                        jArr9[iB5] = jArr9[i35];
                                        jArr9[i35] = jArr9[iB4];
                                        i35--;
                                    }
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i35++;
                                    jC = jC;
                                    j8 = j8;
                                }
                                j11 = 128;
                            }
                        }
                        j = jC;
                        j2 = j8;
                        rl0Var4.e = a01.c(rl0Var4.c) - rl0Var4.d;
                    }
                    iB = rl0Var4.b(i20);
                }
                rl0Var4.d++;
                int i43 = rl0Var4.e;
                long[] jArr10 = rl0Var4.a;
                int i44 = iB >> 3;
                long j17 = jArr10[i44];
                int i45 = (iB & 7) << 3;
                rl0Var4.e = i43 - (((j17 >> i45) & 255) == 128 ? 1 : 0);
                int i46 = rl0Var4.c;
                long j18 = (j17 & (~(255 << i45))) | (j2 << i45);
                jArr10[i44] = j18;
                jArr10[(((iB - 7) & i46) + (i46 & 7)) >> 3] = j18;
                break;
            }
            i24 += 8;
            i23 = (i23 + i24) & i22;
        }
        rl0Var4.b[iB] = j;
        aVar = this;
        svVar = aVar.d;
        svVarF = g60.F(svVar);
        if (svVarF != null) {
            ok0Var7 = svVarF.d;
            if (ok0Var7.p) {
                g60.Z("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((ok0Var7.g & 9216) != 0) {
                ok0Var3 = null;
                while (ok0Var8 != null) {
                    i2 = ok0Var8.f;
                    if ((i2 & 9216) == 0) {
                        if ((i2 & 1024) != 0) {
                            break;
                            break;
                        }
                        ok0Var3 = ok0Var8;
                    }
                }
            } else {
                ok0Var3 = null;
            }
            if (ok0Var3 == null) {
                if (svVarF != null) {
                    ok0Var4 = svVarF.d;
                    if (ok0Var4.p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    l80VarU2 = g60.U(svVarF);
                    loop13: while (true) {
                        if (l80VarU2 != null) {
                            N2 = 0;
                            break;
                        }
                        if ((((ok0) l80VarU2.B.f).g & 8192) != 0) {
                            while (ok0Var4 != null) {
                                if ((ok0Var4.f & 8192) != 0) {
                                    r8 = 0;
                                    N2 = ok0Var4;
                                    while (N2 != 0) {
                                        if (N2 instanceof p70) {
                                            break loop13;
                                            break loop13;
                                        }
                                        if ((N2.f & 8192) == 0) {
                                        }
                                        N2 = g60.n(r8);
                                    }
                                }
                                ok0Var4 = ok0Var4.h;
                            }
                        }
                        l80VarU2 = l80VarU2.s();
                        if (l80VarU2 != null) {
                        }
                    }
                    mnVar2 = (p70) N2;
                    if (mnVar2 != null) {
                        ok0Var3 = ((ok0) mnVar2).d;
                    } else {
                        ok0Var = svVar.d;
                        if (ok0Var.p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        ok0Var2 = ok0Var.h;
                        l80VarU = g60.U(svVar);
                        loop17: while (true) {
                            if (l80VarU != null) {
                                N = 0;
                                break;
                            }
                            if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                                while (ok0Var2 != null) {
                                    if ((ok0Var2.f & 8192) != 0) {
                                        N = ok0Var2;
                                        r7 = 0;
                                        while (N != 0) {
                                            if (N instanceof p70) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((N.f & 8192) == 0) {
                                            }
                                            N = g60.n(r7);
                                        }
                                    }
                                    ok0Var2 = ok0Var2.h;
                                }
                            }
                            l80VarU = l80VarU.s();
                            if (l80VarU != null) {
                            }
                        }
                        mnVar = (p70) N;
                        if (mnVar != null) {
                            ok0Var3 = ((ok0) mnVar).d;
                        } else {
                            ok0Var3 = null;
                        }
                    }
                } else {
                    ok0Var = svVar.d;
                    if (ok0Var.p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    ok0Var2 = ok0Var.h;
                    l80VarU = g60.U(svVar);
                    loop17: while (true) {
                        if (l80VarU != null) {
                            N = 0;
                            break;
                        }
                        if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                            while (ok0Var2 != null) {
                                if ((ok0Var2.f & 8192) != 0) {
                                    N = ok0Var2;
                                    r7 = 0;
                                    while (N != 0) {
                                        if (N instanceof p70) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((N.f & 8192) == 0) {
                                        }
                                        N = g60.n(r7);
                                    }
                                }
                                ok0Var2 = ok0Var2.h;
                            }
                        }
                        l80VarU = l80VarU.s();
                        if (l80VarU != null) {
                        }
                    }
                    mnVar = (p70) N;
                    if (mnVar != null) {
                        ok0Var3 = ((ok0) mnVar).d;
                    } else {
                        ok0Var3 = null;
                    }
                }
            }
        } else if (svVarF != null) {
            ok0Var4 = svVarF.d;
            if (ok0Var4.p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            l80VarU2 = g60.U(svVarF);
            loop13: while (true) {
                if (l80VarU2 != null) {
                    N2 = 0;
                    break;
                }
                if ((((ok0) l80VarU2.B.f).g & 8192) != 0) {
                    while (ok0Var4 != null) {
                        if ((ok0Var4.f & 8192) != 0) {
                            r8 = 0;
                            N2 = ok0Var4;
                            while (N2 != 0) {
                                if (N2 instanceof p70) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((N2.f & 8192) == 0) {
                                }
                                N2 = g60.n(r8);
                            }
                        }
                        ok0Var4 = ok0Var4.h;
                    }
                }
                l80VarU2 = l80VarU2.s();
                if (l80VarU2 != null) {
                }
            }
            mnVar2 = (p70) N2;
            if (mnVar2 != null) {
                ok0Var3 = ((ok0) mnVar2).d;
            } else {
                ok0Var = svVar.d;
                if (ok0Var.p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                ok0Var2 = ok0Var.h;
                l80VarU = g60.U(svVar);
                loop17: while (true) {
                    if (l80VarU != null) {
                        N = 0;
                        break;
                    }
                    if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                        while (ok0Var2 != null) {
                            if ((ok0Var2.f & 8192) != 0) {
                                N = ok0Var2;
                                r7 = 0;
                                while (N != 0) {
                                    if (N instanceof p70) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((N.f & 8192) == 0) {
                                    }
                                    N = g60.n(r7);
                                }
                            }
                            ok0Var2 = ok0Var2.h;
                        }
                    }
                    l80VarU = l80VarU.s();
                    if (l80VarU != null) {
                    }
                }
                mnVar = (p70) N;
                if (mnVar != null) {
                    ok0Var3 = ((ok0) mnVar).d;
                } else {
                    ok0Var3 = null;
                }
            }
        } else {
            ok0Var = svVar.d;
            if (ok0Var.p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            ok0Var2 = ok0Var.h;
            l80VarU = g60.U(svVar);
            loop17: while (true) {
                if (l80VarU != null) {
                    N = 0;
                    break;
                }
                if ((((ok0) l80VarU.B.f).g & 8192) != 0) {
                    while (ok0Var2 != null) {
                        if ((ok0Var2.f & 8192) != 0) {
                            N = ok0Var2;
                            r7 = 0;
                            while (N != 0) {
                                if (N instanceof p70) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((N.f & 8192) == 0) {
                                }
                                N = g60.n(r7);
                            }
                        }
                        ok0Var2 = ok0Var2.h;
                    }
                }
                l80VarU = l80VarU.s();
                if (l80VarU != null) {
                }
            }
            mnVar = (p70) N;
            if (mnVar != null) {
                ok0Var3 = ((ok0) mnVar).d;
            } else {
                ok0Var3 = null;
            }
        }
        if (ok0Var3 != null) {
            return false;
        }
        ok0Var5 = ok0Var3.d;
        if (ok0Var5.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0Var6 = ok0Var5.h;
        l80VarU3 = g60.U(ok0Var3);
        arrayList = null;
        while (l80VarU3 != null) {
            if ((((ok0) l80VarU3.B.f).g & 8192) != 0) {
                while (ok0Var6 != null) {
                    if ((ok0Var6.f & 8192) != 0) {
                        ok0VarN = ok0Var6;
                        lm0Var = null;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof p70) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(ok0VarN);
                            } else if ((ok0VarN.f & 8192) == 0) {
                            }
                            ok0VarN = g60.n(lm0Var);
                        }
                    }
                    ok0Var6 = ok0Var6.h;
                }
            }
            l80VarU3 = l80VarU3.s();
            if (l80VarU3 != null) {
            }
        }
        if (arrayList != null) {
            keyEvent2 = keyEvent;
        } else {
            keyEvent2 = keyEvent;
        }
        N3 = ok0Var3.d;
        r2 = 0;
        while (N3 != 0) {
            if (N3 instanceof p70) {
                if (((p70) N3).m(keyEvent2)) {
                    return true;
                }
            } else if ((N3.f & 8192) == 0) {
            }
            N3 = g60.n(r2);
        }
        if (((Boolean) cxVar.a()).booleanValue()) {
            return true;
        }
        z = true;
        N4 = ok0Var3.d;
        r9 = 0;
        while (N4 != 0) {
            if (N4 instanceof p70) {
                if (((p70) N4).q(keyEvent2)) {
                    return z;
                }
            } else if ((N4.f & 8192) == 0) {
            }
            N4 = g60.n(r9);
            z = true;
        }
        if (arrayList != null) {
            return false;
        }
        size = arrayList.size();
        while (i < size) {
            if (((p70) arrayList.get(i)).q(keyEvent2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r11
  0x0070: PHI (r11v16 qv) = (r11v13 qv), (r11v20 qv) binds: [B:43:0x0090, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [ex, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [ex, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [lm0] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [lm0] */
    public final Boolean c(int i, vv0 vv0Var, ex exVar) {
        sv svVar;
        sv svVar2;
        xj xjVar;
        boolean zE;
        qv qvVar;
        qv qvVar2;
        sv svVar3 = this.d;
        sv svVarF = g60.F(svVar3);
        c3 c3Var = this.c;
        int i2 = 4;
        if (svVarF != null) {
            LayoutDirection layoutDirection = (LayoutDirection) c3Var.get();
            mv mvVarY0 = svVarF.y0();
            if (ev.a(i, 1)) {
                qvVar = mvVarY0.b;
            } else if (ev.a(i, 2)) {
                qvVar = mvVarY0.c;
            } else if (ev.a(i, 5)) {
                qvVar = mvVarY0.d;
            } else if (ev.a(i, 6)) {
                qvVar = mvVarY0.e;
            } else if (ev.a(i, 3)) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal == 0) {
                    qvVar2 = mvVarY0.h;
                } else {
                    if (iOrdinal != 1) {
                        throw new ei();
                    }
                    qvVar2 = mvVarY0.i;
                }
                if (qvVar2 == qv.b) {
                    qvVar2 = null;
                }
                if (qvVar2 == null) {
                    qvVar = mvVarY0.f;
                } else {
                    qvVar = qvVar2;
                }
            } else if (ev.a(i, 4)) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    qvVar2 = mvVarY0.i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new ei();
                    }
                    qvVar2 = mvVarY0.h;
                }
                if (qvVar2 == qv.b) {
                    qvVar2 = null;
                }
                if (qvVar2 == null) {
                    qvVar = mvVarY0.g;
                } else {
                    qvVar = qvVar2;
                }
            } else if (ev.a(i, 7)) {
                qvVar = (qv) mvVarY0.j.g(new ev(i));
            } else {
                if (!ev.a(i, 8)) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                qvVar = (qv) mvVarY0.k.g(new ev(i));
            }
            if (g60.p(qvVar, qv.c)) {
                return null;
            }
            svVar = null;
            if (!g60.p(qvVar, qv.b)) {
                return Boolean.valueOf(qvVar.a(exVar));
            }
        } else {
            svVar = null;
            svVarF = null;
        }
        LayoutDirection layoutDirection2 = (LayoutDirection) c3Var.get();
        a6 a6Var = new a6(svVarF, this, exVar);
        if (ev.a(i, 1) ? true : ev.a(i, 2)) {
            if (ev.a(i, 1)) {
                zE = en0.k(svVar3, a6Var);
            } else {
                if (!ev.a(i, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zE = en0.e(svVar3, a6Var);
            }
            return Boolean.valueOf(zE);
        }
        if (ev.a(i, 3) ? true : ev.a(i, 4) ? true : ev.a(i, 5) ? true : ev.a(i, 6)) {
            return k2.D(i, a6Var, svVar3, vv0Var);
        }
        if (ev.a(i, 7)) {
            int iOrdinal3 = layoutDirection2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new ei();
                }
                i2 = 3;
            }
            sv svVarF2 = g60.F(svVar3);
            return svVarF2 != null ? k2.D(i2, a6Var, svVarF2, vv0Var) : svVar;
        }
        if (!ev.a(i, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) ev.b(i))).toString());
        }
        sv svVarF3 = g60.F(svVar3);
        boolean zBooleanValue = false;
        if (svVarF3 == null) {
            svVar2 = svVar;
            break;
        }
        ok0 ok0Var = svVarF3.d;
        if (!ok0Var.p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        ok0 ok0Var2 = ok0Var.h;
        l80 l80VarU = g60.U(svVarF3);
        loop0: while (true) {
            if (l80VarU == null) {
                svVar2 = svVar;
                break;
            }
            if ((((ok0) l80VarU.B.f).g & 1024) != 0) {
                while (ok0Var2 != null) {
                    if ((ok0Var2.f & 1024) != 0) {
                        ok0 ok0VarN = ok0Var2;
                        ?? lm0Var = svVar;
                        while (ok0VarN != null) {
                            if (ok0VarN instanceof sv) {
                                sv svVar4 = (sv) ok0VarN;
                                if (svVar4.y0().a) {
                                    svVar2 = svVar4;
                                    break loop0;
                                }
                            } else if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                ok0 ok0Var3 = ((nn) ok0VarN).r;
                                int i3 = 0;
                                lm0Var = lm0Var;
                                while (ok0Var3 != null) {
                                    if ((ok0Var3.f & 1024) != 0) {
                                        i3++;
                                        lm0Var = lm0Var;
                                        if (i3 == 1) {
                                            ok0VarN = ok0Var3;
                                        } else {
                                            if (lm0Var == 0) {
                                                lm0Var = new lm0(new ok0[16]);
                                            }
                                            if (ok0VarN != null) {
                                                lm0Var.b(ok0VarN);
                                                ok0VarN = svVar;
                                            }
                                            lm0Var.b(ok0Var3);
                                        }
                                    }
                                    ok0Var3 = ok0Var3.i;
                                    lm0Var = lm0Var;
                                }
                                if (i3 == 1) {
                                }
                            }
                            ok0VarN = g60.n(lm0Var);
                        }
                    }
                    ok0Var2 = ok0Var2.h;
                }
            }
            l80VarU = l80VarU.s();
            ok0Var2 = (l80VarU == null || (xjVar = l80VarU.B) == null) ? svVar : (o91) xjVar.e;
        }
        if (svVar2 != null && !svVar2.equals(svVar3)) {
            zBooleanValue = ((Boolean) a6Var.g(svVar2)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
