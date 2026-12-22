package defpackage;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.a;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y2 extends mx implements cx {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y2(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.l = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cx
    public final Object a() {
        ContentCaptureSession contentCaptureSessionA;
        FocusStateImpl focusStateImpl;
        ie1 ie1Var;
        em0 em0Var;
        em0 em0Var2;
        jv jvVar;
        em0 em0Var3;
        int i;
        Object[] objArr;
        long[] jArr;
        FocusStateImpl focusStateImpl2;
        int i2;
        Object[] objArr2;
        long[] jArr2;
        FocusStateImpl focusStateImpl3;
        lm0 lm0Var;
        em0 em0Var4;
        jv jvVar2;
        Object[] objArr3;
        long[] jArr3;
        int i3;
        Object[] objArr4;
        long[] jArr4;
        lm0 lm0Var2;
        long[] jArr5;
        FocusStateImpl focusStateImpl4;
        ie1 ie1Var2;
        FocusStateImpl focusStateImpl5 = FocusStateImpl.f;
        ie1 ie1Var3 = ie1.a;
        Object obj = this.e;
        switch (this.l) {
            case 0:
                yk ykVar = null;
                View view = (View) obj;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30) {
                    yf1.a(view, 1);
                }
                if (i4 >= 29 && (contentCaptureSessionA = xf1.a(view)) != null) {
                    ykVar = new yk(contentCaptureSessionA, view);
                }
                return ykVar;
            case 1:
                AndroidComposeView androidComposeView = (AndroidComposeView) obj;
                Class cls = AndroidComposeView.B0;
                if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
                    androidComposeView.clearFocus();
                }
                return ie1Var3;
            case 2:
                jv jvVar3 = (jv) obj;
                em0 em0Var5 = jvVar3.e;
                Object[] objArr5 = em0Var5.b;
                long[] jArr6 = em0Var5.a;
                int length = jArr6.length - 2;
                char c = 7;
                em0 em0Var6 = jvVar3.c;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr6[i5];
                        em0Var = em0Var5;
                        if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    ok0 ok0Var = (ok0) ((ov) objArr5[(i5 << 3) + i7]);
                                    ok0 ok0VarN = ok0Var.d;
                                    objArr4 = objArr5;
                                    if (ok0VarN.p) {
                                        lm0 lm0Var3 = null;
                                        while (ok0VarN != null) {
                                            lm0 lm0Var4 = lm0Var3;
                                            if (ok0VarN instanceof sv) {
                                                em0Var6.a((sv) ok0VarN);
                                            } else {
                                                if ((ok0VarN.f & 1024) != 0 && (ok0VarN instanceof nn)) {
                                                    ok0 ok0Var2 = ((nn) ok0VarN).r;
                                                    jArr5 = jArr6;
                                                    int i8 = 0;
                                                    while (ok0Var2 != null) {
                                                        ie1 ie1Var4 = ie1Var3;
                                                        if ((ok0Var2.f & 1024) != 0) {
                                                            i8++;
                                                            if (i8 == 1) {
                                                                focusStateImpl5 = focusStateImpl5;
                                                                ok0VarN = ok0Var2;
                                                            } else {
                                                                lm0 lm0Var5 = lm0Var4 == null ? new lm0(new ok0[16]) : lm0Var4;
                                                                if (ok0VarN != null) {
                                                                    lm0Var5.b(ok0VarN);
                                                                    ok0VarN = null;
                                                                }
                                                                lm0Var5.b(ok0Var2);
                                                                lm0Var4 = lm0Var5;
                                                                i8 = i8;
                                                            }
                                                        } else {
                                                            focusStateImpl5 = focusStateImpl5;
                                                        }
                                                        ok0Var2 = ok0Var2.i;
                                                        ie1Var3 = ie1Var4;
                                                        focusStateImpl5 = focusStateImpl5;
                                                    }
                                                    focusStateImpl4 = focusStateImpl5;
                                                    ie1Var2 = ie1Var3;
                                                    if (i8 == 1) {
                                                        lm0Var3 = lm0Var4;
                                                    }
                                                    jArr6 = jArr5;
                                                    ie1Var3 = ie1Var2;
                                                    focusStateImpl5 = focusStateImpl4;
                                                }
                                                lm0Var3 = lm0Var4;
                                                ok0VarN = g60.n(lm0Var3);
                                                jArr6 = jArr5;
                                                ie1Var3 = ie1Var2;
                                                focusStateImpl5 = focusStateImpl4;
                                            }
                                            focusStateImpl4 = focusStateImpl5;
                                            ie1Var2 = ie1Var3;
                                            jArr5 = jArr6;
                                            lm0Var3 = lm0Var4;
                                            ok0VarN = g60.n(lm0Var3);
                                            jArr6 = jArr5;
                                            ie1Var3 = ie1Var2;
                                            focusStateImpl5 = focusStateImpl4;
                                        }
                                        focusStateImpl5 = focusStateImpl5;
                                        ie1Var3 = ie1Var3;
                                        jArr4 = jArr6;
                                        ok0 ok0Var3 = ok0Var.d;
                                        if (!ok0Var3.p) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        lm0 lm0Var6 = new lm0(new ok0[16]);
                                        ok0 ok0Var4 = ok0Var3.i;
                                        if (ok0Var4 == null) {
                                            g60.i(lm0Var6, ok0Var3);
                                        } else {
                                            lm0Var6.b(ok0Var4);
                                        }
                                        while (lm0Var6.l()) {
                                            ok0 ok0VarN2 = (ok0) lm0Var6.n(lm0Var6.f - 1);
                                            if ((ok0VarN2.g & 1024) == 0) {
                                                g60.i(lm0Var6, ok0VarN2);
                                            } else {
                                                while (ok0VarN2 != null) {
                                                    if ((ok0VarN2.f & 1024) != 0) {
                                                        lm0 lm0Var7 = null;
                                                        while (ok0VarN2 != null) {
                                                            if (ok0VarN2 instanceof sv) {
                                                                em0Var6.a((sv) ok0VarN2);
                                                            } else {
                                                                if ((ok0VarN2.f & 1024) != 0 && (ok0VarN2 instanceof nn)) {
                                                                    ok0 ok0Var5 = ((nn) ok0VarN2).r;
                                                                    int i9 = 0;
                                                                    while (ok0Var5 != null) {
                                                                        if ((ok0Var5.f & 1024) != 0) {
                                                                            i9++;
                                                                            if (i9 == 1) {
                                                                                lm0Var6 = lm0Var6;
                                                                                ok0VarN2 = ok0Var5;
                                                                            } else {
                                                                                if (lm0Var7 == null) {
                                                                                    lm0Var7 = new lm0(new ok0[16]);
                                                                                }
                                                                                if (ok0VarN2 != null) {
                                                                                    lm0Var7.b(ok0VarN2);
                                                                                    ok0VarN2 = null;
                                                                                }
                                                                                lm0Var7.b(ok0Var5);
                                                                            }
                                                                        } else {
                                                                            lm0Var6 = lm0Var6;
                                                                        }
                                                                        ok0Var5 = ok0Var5.i;
                                                                        lm0Var6 = lm0Var6;
                                                                    }
                                                                    lm0Var2 = lm0Var6;
                                                                    if (i9 == 1) {
                                                                    }
                                                                    lm0Var6 = lm0Var2;
                                                                }
                                                                ok0VarN2 = g60.n(lm0Var7);
                                                                lm0Var6 = lm0Var2;
                                                            }
                                                            lm0Var2 = lm0Var6;
                                                            ok0VarN2 = g60.n(lm0Var7);
                                                            lm0Var6 = lm0Var2;
                                                        }
                                                    }
                                                    ok0VarN2 = ok0VarN2.i;
                                                    lm0Var6 = lm0Var6;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    j >>= 8;
                                    i7++;
                                    objArr5 = objArr4;
                                    jArr6 = jArr4;
                                    ie1Var3 = ie1Var3;
                                    focusStateImpl5 = focusStateImpl5;
                                } else {
                                    objArr4 = objArr5;
                                }
                                jArr4 = jArr6;
                                j >>= 8;
                                i7++;
                                objArr5 = objArr4;
                                jArr6 = jArr4;
                                ie1Var3 = ie1Var3;
                                focusStateImpl5 = focusStateImpl5;
                            }
                            focusStateImpl = focusStateImpl5;
                            ie1Var = ie1Var3;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i3 = 1;
                            if (i6 == 8) {
                            }
                        } else {
                            focusStateImpl = focusStateImpl5;
                            ie1Var = ie1Var3;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i3 = 1;
                        }
                        if (i5 != length) {
                            i5 += i3;
                            em0Var5 = em0Var;
                            objArr5 = objArr3;
                            jArr6 = jArr3;
                            ie1Var3 = ie1Var;
                            focusStateImpl5 = focusStateImpl;
                            c = 7;
                        }
                    }
                } else {
                    focusStateImpl = focusStateImpl5;
                    ie1Var = ie1Var3;
                    em0Var = em0Var5;
                }
                em0Var.b();
                em0 em0Var7 = jvVar3.d;
                Object[] objArr6 = em0Var7.b;
                long[] jArr7 = em0Var7.a;
                int length2 = jArr7.length - 2;
                em0 em0Var8 = jvVar3.f;
                if (length2 >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j2 = jArr7[i10];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j2 & 255) < 128) {
                                    fv fvVar = (fv) objArr6[(i10 << 3) + i12];
                                    ok0 ok0Var6 = (ok0) fvVar;
                                    objArr2 = objArr6;
                                    ok0 ok0VarN3 = ok0Var6.d;
                                    jArr2 = jArr7;
                                    if (ok0VarN3.p) {
                                        FocusStateImpl focusStateImpl6 = focusStateImpl;
                                        boolean z = false;
                                        boolean z2 = true;
                                        sv svVar = null;
                                        lm0 lm0Var8 = null;
                                        while (ok0VarN3 != null) {
                                            FocusStateImpl focusStateImpl7 = focusStateImpl6;
                                            if (ok0VarN3 instanceof sv) {
                                                sv svVar2 = (sv) ok0VarN3;
                                                if (svVar != null) {
                                                    z = true;
                                                }
                                                if (em0Var6.c(svVar2)) {
                                                    em0Var8.a(svVar2);
                                                    z2 = false;
                                                }
                                                svVar = svVar2;
                                            } else {
                                                if ((ok0VarN3.f & 1024) != 0 && (ok0VarN3 instanceof nn)) {
                                                    ok0 ok0Var7 = ((nn) ok0VarN3).r;
                                                    em0Var4 = em0Var;
                                                    int i13 = 0;
                                                    while (ok0Var7 != null) {
                                                        jv jvVar4 = jvVar3;
                                                        if ((ok0Var7.f & 1024) != 0) {
                                                            i13++;
                                                            if (i13 == 1) {
                                                                em0Var7 = em0Var7;
                                                                ok0VarN3 = ok0Var7;
                                                            } else {
                                                                lm0 lm0Var9 = lm0Var8 == null ? new lm0(new ok0[16]) : lm0Var8;
                                                                if (ok0VarN3 != null) {
                                                                    lm0Var9.b(ok0VarN3);
                                                                    ok0VarN3 = null;
                                                                }
                                                                lm0Var9.b(ok0Var7);
                                                                lm0Var8 = lm0Var9;
                                                                i13 = i13;
                                                            }
                                                        } else {
                                                            em0Var7 = em0Var7;
                                                        }
                                                        ok0Var7 = ok0Var7.i;
                                                        jvVar3 = jvVar4;
                                                        em0Var7 = em0Var7;
                                                    }
                                                    em0Var7 = em0Var7;
                                                    jvVar2 = jvVar3;
                                                    if (i13 != 1) {
                                                        ok0VarN3 = g60.n(lm0Var8);
                                                    }
                                                }
                                                focusStateImpl6 = focusStateImpl7;
                                                em0Var = em0Var4;
                                                jvVar3 = jvVar2;
                                                em0Var7 = em0Var7;
                                            }
                                            jvVar2 = jvVar3;
                                            em0Var4 = em0Var;
                                            ok0VarN3 = g60.n(lm0Var8);
                                            focusStateImpl6 = focusStateImpl7;
                                            em0Var = em0Var4;
                                            jvVar3 = jvVar2;
                                            em0Var7 = em0Var7;
                                        }
                                        em0Var7 = em0Var7;
                                        focusStateImpl3 = focusStateImpl6;
                                        jvVar3 = jvVar3;
                                        em0Var = em0Var;
                                        ok0 ok0Var8 = ok0Var6.d;
                                        if (!ok0Var8.p) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        lm0 lm0Var10 = new lm0(new ok0[16]);
                                        ok0 ok0Var9 = ok0Var8.i;
                                        if (ok0Var9 == null) {
                                            g60.i(lm0Var10, ok0Var8);
                                        } else {
                                            lm0Var10.b(ok0Var9);
                                        }
                                        while (lm0Var10.l()) {
                                            ok0 ok0VarN4 = (ok0) lm0Var10.n(lm0Var10.f - 1);
                                            if ((ok0VarN4.g & 1024) == 0) {
                                                g60.i(lm0Var10, ok0VarN4);
                                            } else {
                                                while (true) {
                                                    if (ok0VarN4 != null) {
                                                        if ((ok0VarN4.f & 1024) != 0) {
                                                            lm0 lm0Var11 = null;
                                                            while (ok0VarN4 != null) {
                                                                if (ok0VarN4 instanceof sv) {
                                                                    sv svVar3 = (sv) ok0VarN4;
                                                                    if (svVar != null) {
                                                                        z = true;
                                                                    }
                                                                    if (em0Var6.c(svVar3)) {
                                                                        em0Var8.a(svVar3);
                                                                        z2 = false;
                                                                    }
                                                                    svVar = svVar3;
                                                                } else {
                                                                    if ((ok0VarN4.f & 1024) != 0 && (ok0VarN4 instanceof nn)) {
                                                                        ok0 ok0Var10 = ((nn) ok0VarN4).r;
                                                                        int i14 = 0;
                                                                        while (ok0Var10 != null) {
                                                                            if ((ok0Var10.f & 1024) != 0) {
                                                                                i14++;
                                                                                if (i14 == 1) {
                                                                                    ok0VarN4 = ok0Var10;
                                                                                } else {
                                                                                    if (lm0Var11 == null) {
                                                                                        lm0Var11 = new lm0(new ok0[16]);
                                                                                    }
                                                                                    if (ok0VarN4 != null) {
                                                                                        lm0Var11.b(ok0VarN4);
                                                                                        ok0VarN4 = null;
                                                                                    }
                                                                                    lm0Var11.b(ok0Var10);
                                                                                }
                                                                                ok0Var10 = ok0Var10.i;
                                                                                lm0Var10 = lm0Var10;
                                                                            }
                                                                            ok0Var10 = ok0Var10.i;
                                                                            lm0Var10 = lm0Var10;
                                                                        }
                                                                        lm0Var = lm0Var10;
                                                                        if (i14 == 1) {
                                                                        }
                                                                        lm0Var10 = lm0Var;
                                                                    }
                                                                    ok0VarN4 = g60.n(lm0Var11);
                                                                    lm0Var10 = lm0Var;
                                                                }
                                                                lm0Var = lm0Var10;
                                                                ok0VarN4 = g60.n(lm0Var11);
                                                                lm0Var10 = lm0Var;
                                                            }
                                                        } else {
                                                            ok0VarN4 = ok0VarN4.i;
                                                            lm0Var10 = lm0Var10;
                                                        }
                                                    }
                                                }
                                            }
                                            lm0Var10 = lm0Var10;
                                        }
                                        if (z2) {
                                            fvVar.N(z ? od1.G(fvVar) : svVar != null ? svVar.z0() : focusStateImpl3);
                                        }
                                    } else {
                                        FocusStateImpl focusStateImpl8 = focusStateImpl;
                                        fvVar.N(focusStateImpl8);
                                        focusStateImpl3 = focusStateImpl8;
                                    }
                                    j2 >>= 8;
                                    i12++;
                                    objArr6 = objArr2;
                                    jArr7 = jArr2;
                                    focusStateImpl = focusStateImpl3;
                                    em0Var = em0Var;
                                    jvVar3 = jvVar3;
                                    em0Var7 = em0Var7;
                                } else {
                                    objArr2 = objArr6;
                                    jArr2 = jArr7;
                                    focusStateImpl3 = focusStateImpl;
                                }
                                j2 >>= 8;
                                i12++;
                                objArr6 = objArr2;
                                jArr7 = jArr2;
                                focusStateImpl = focusStateImpl3;
                                em0Var = em0Var;
                                jvVar3 = jvVar3;
                                em0Var7 = em0Var7;
                            }
                            em0Var2 = em0Var7;
                            objArr = objArr6;
                            jArr = jArr7;
                            jvVar = jvVar3;
                            em0Var3 = em0Var;
                            focusStateImpl2 = focusStateImpl;
                            i2 = 1;
                            if (i11 == 8) {
                            }
                        } else {
                            em0Var2 = em0Var7;
                            objArr = objArr6;
                            jArr = jArr7;
                            jvVar = jvVar3;
                            em0Var3 = em0Var;
                            focusStateImpl2 = focusStateImpl;
                            i2 = 1;
                        }
                        if (i10 != length2) {
                            i10 += i2;
                            objArr6 = objArr;
                            jArr7 = jArr;
                            focusStateImpl = focusStateImpl2;
                            em0Var = em0Var3;
                            jvVar3 = jvVar;
                            em0Var7 = em0Var2;
                        }
                    }
                } else {
                    em0Var2 = em0Var7;
                    jvVar = jvVar3;
                    em0Var3 = em0Var;
                }
                em0Var2.b();
                Object[] objArr7 = em0Var6.b;
                long[] jArr8 = em0Var6.a;
                int length3 = jArr8.length - 2;
                if (length3 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j3 = jArr8[i15];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length3)) >>> 31);
                            for (int i17 = 0; i17 < i16; i17++) {
                                if ((j3 & 255) < 128) {
                                    sv svVar4 = (sv) objArr7[(i15 << 3) + i17];
                                    if (svVar4.p) {
                                        FocusStateImpl focusStateImplZ0 = svVar4.z0();
                                        svVar4.C0();
                                        if (focusStateImplZ0 != svVar4.z0() || em0Var8.c(svVar4)) {
                                            od1.R(svVar4);
                                        }
                                    }
                                }
                                j3 >>= 8;
                            }
                            i = 1;
                            if (i16 == 8) {
                            }
                        } else {
                            i = 1;
                        }
                        if (i15 != length3) {
                            i15 += i;
                        }
                    }
                }
                em0Var6.b();
                em0Var8.b();
                jvVar.b.a();
                if (!em0Var3.g()) {
                    g60.Z("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!em0Var2.g()) {
                    g60.Z("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (em0Var6.g()) {
                    return ie1Var;
                }
                g60.Z("Unprocessed FocusTarget nodes");
                throw null;
            default:
                a aVar = (a) obj;
                if (aVar.d.z0() == focusStateImpl5) {
                    aVar.b.a();
                }
                return ie1Var3;
        }
    }
}
