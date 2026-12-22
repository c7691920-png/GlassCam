package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public class d1 implements qv0, br, wc0, uu0, su, i7, af1 {
    public final /* synthetic */ int d;
    public Object e;

    public /* synthetic */ d1(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    public void A(Object obj) {
        boolean zG;
        am0 am0Var = (am0) this.e;
        long[] jArr = am0Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = am0Var.b[i4];
                        Object obj3 = am0Var.c[i4];
                        if (obj3 instanceof em0) {
                            g60.t(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            em0 em0Var = (em0) obj3;
                            em0Var.j(obj);
                            zG = em0Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            am0Var.h(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public int B() {
        int iIntValue;
        List list = (List) this.e;
        if (!(list.size() > 0)) {
            hm.v("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while (!list.isEmpty() && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, lg.m0(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i = 0;
            while (i < size2) {
                int iIntValue3 = ((Number) list.get(i)).intValue();
                int i2 = (i + 1) * 2;
                int i3 = i2 - 1;
                int iIntValue4 = ((Number) list.get(i3)).intValue();
                if (i2 < size && (iIntValue = ((Number) list.get(i2)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i, Integer.valueOf(iIntValue));
                    list.set(i2, Integer.valueOf(iIntValue3));
                    i = i2;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i, Integer.valueOf(iIntValue4));
                    list.set(i3, Integer.valueOf(iIntValue3));
                    i = i3;
                }
            }
        }
        return iIntValue2;
    }

    public void C(float f, float f2) {
        ((p7) this.e).h().o(f, f2);
    }

    @Override // defpackage.af1, defpackage.ye1
    public boolean a() {
        ((mw) this.e).getClass();
        return false;
    }

    @Override // defpackage.ye1
    public long b(h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return ((mw) this.e).b(h7Var, h7Var2, h7Var3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [gx, z81] */
    @Override // defpackage.su
    public Object c(tu tuVar, hl hlVar) throws Throwable {
        q qVar;
        Throwable th;
        ty0 ty0Var;
        if (hlVar instanceof q) {
            qVar = (q) hlVar;
            int i = qVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                qVar.j = i - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, hlVar);
            }
        } else {
            qVar = new q(this, hlVar);
        }
        Object obj = qVar.h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i2 = qVar.j;
        ie1 ie1Var = ie1.a;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ty0Var = qVar.g;
            try {
                k2.B(obj);
                ty0Var.l();
                return ie1Var;
            } catch (Throwable th2) {
                th = th2;
                ty0Var.l();
                throw th;
            }
        }
        k2.B(obj);
        pl plVar = qVar.e;
        g60.s(plVar);
        ty0 ty0Var2 = new ty0(tuVar, plVar);
        try {
            qVar.g = ty0Var2;
            qVar.j = 1;
            Object objF = ((z81) this.e).f(ty0Var2, qVar);
            if (objF != coroutineSingletons) {
                objF = ie1Var;
            }
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            ty0Var = ty0Var2;
            ty0Var.l();
            return ie1Var;
        } catch (Throwable th3) {
            th = th3;
            ty0Var = ty0Var2;
            ty0Var.l();
            throw th;
        }
    }

    @Override // defpackage.uu0
    public void d(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.e).setResultCode(i);
    }

    @Override // defpackage.uu0
    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.ye1
    public h7 g(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return ((mw) this.e).g(j, h7Var, h7Var2, h7Var3);
    }

    @Override // defpackage.i7
    public ou get(int i) {
        switch (this.d) {
            case 26:
                return (qu) this.e;
            default:
                return (ou) this.e;
        }
    }

    @Override // defpackage.ye1
    public h7 i(long j, h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return ((mw) this.e).i(j, h7Var, h7Var2, h7Var3);
    }

    @Override // defpackage.ye1
    public h7 j(h7 h7Var, h7 h7Var2, h7 h7Var3) {
        return ((mw) this.e).j(h7Var, h7Var2, h7Var3);
    }

    @Override // defpackage.br
    public void k(od1 od1Var) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ik("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new y1(this, od1Var, threadPoolExecutor, 1));
    }

    @Override // defpackage.wc0
    public void l(int i) {
        Runnable runnable = (Runnable) this.e;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // defpackage.qv0
    public boolean m(final int i, final int i2, int[] iArr) {
        boolean z;
        final float f;
        final float f2;
        final float f3;
        final float f4;
        final float f5;
        final float f6;
        final boolean z2;
        final uf ufVar = (uf) this.e;
        final sv0 sv0Var = ufVar.d;
        if (sv0Var == null || !ufVar.c.compareAndSet(false, true)) {
            z = false;
        } else {
            final int i3 = i * i2;
            final int i4 = ufVar.u;
            ufVar.u = i4 ^ 1;
            int[][] iArr2 = ufVar.s;
            int[] iArr3 = iArr2[i4];
            if (iArr3 == null || iArr3.length != i3) {
                iArr3 = new int[i3];
                iArr2[i4] = iArr3;
            }
            final int[] iArr4 = iArr3;
            System.arraycopy(iArr, 0, iArr4, 0, i3);
            synchronized (ufVar.b) {
                try {
                    f = ufVar.e;
                    f2 = ufVar.f;
                    f3 = ufVar.g;
                    f4 = ufVar.h;
                    f5 = SystemClock.uptimeMillis() <= ufVar.k ? ufVar.i : 0.0f;
                    f6 = SystemClock.uptimeMillis() <= ufVar.k ? ufVar.j : 0.0f;
                    z2 = ufVar.l;
                } catch (Throwable th) {
                    throw th;
                }
            }
            final float f7 = ufVar.m;
            try {
                try {
                    ufVar.a.execute(new Runnable() { // from class: sf
                        /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0023, B:5:0x0029, B:7:0x002f, B:9:0x0035, B:13:0x003d, B:29:0x0075, B:31:0x009b, B:33:0x009f, B:36:0x00a4, B:38:0x00bc, B:40:0x00c0, B:43:0x00c7, B:45:0x00d1, B:50:0x00e2, B:59:0x010a, B:63:0x011d, B:65:0x014e, B:66:0x0150, B:75:0x015f, B:64:0x0134, B:76:0x0160, B:42:0x00c3, B:37:0x00b0, B:17:0x004b, B:18:0x0053, B:26:0x006a, B:20:0x0056, B:21:0x0062, B:67:0x0151, B:69:0x0155, B:72:0x015c), top: B:80:0x0023, inners: #1, #2 }] */
                        /* JADX WARN: Code duplicated, block: B:42:0x00c3 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0023, B:5:0x0029, B:7:0x002f, B:9:0x0035, B:13:0x003d, B:29:0x0075, B:31:0x009b, B:33:0x009f, B:36:0x00a4, B:38:0x00bc, B:40:0x00c0, B:43:0x00c7, B:45:0x00d1, B:50:0x00e2, B:59:0x010a, B:63:0x011d, B:65:0x014e, B:66:0x0150, B:75:0x015f, B:64:0x0134, B:76:0x0160, B:42:0x00c3, B:37:0x00b0, B:17:0x004b, B:18:0x0053, B:26:0x006a, B:20:0x0056, B:21:0x0062, B:67:0x0151, B:69:0x0155, B:72:0x015c), top: B:80:0x0023, inners: #1, #2 }] */
                        /* JADX WARN: Code duplicated, block: B:45:0x00d1 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0023, B:5:0x0029, B:7:0x002f, B:9:0x0035, B:13:0x003d, B:29:0x0075, B:31:0x009b, B:33:0x009f, B:36:0x00a4, B:38:0x00bc, B:40:0x00c0, B:43:0x00c7, B:45:0x00d1, B:50:0x00e2, B:59:0x010a, B:63:0x011d, B:65:0x014e, B:66:0x0150, B:75:0x015f, B:64:0x0134, B:76:0x0160, B:42:0x00c3, B:37:0x00b0, B:17:0x004b, B:18:0x0053, B:26:0x006a, B:20:0x0056, B:21:0x0062, B:67:0x0151, B:69:0x0155, B:72:0x015c), top: B:80:0x0023, inners: #1, #2 }] */
                        /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
                        /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
                        /* JADX WARN: Code duplicated, block: B:57:0x0103  */
                        /* JADX WARN: Code duplicated, block: B:58:0x0107  */
                        /* JADX WARN: Code duplicated, block: B:62:0x011a  */
                        /* JADX WARN: Code duplicated, block: B:64:0x0134 A[Catch: all -> 0x0173, TryCatch #0 {all -> 0x0173, blocks: (B:3:0x0023, B:5:0x0029, B:7:0x002f, B:9:0x0035, B:13:0x003d, B:29:0x0075, B:31:0x009b, B:33:0x009f, B:36:0x00a4, B:38:0x00bc, B:40:0x00c0, B:43:0x00c7, B:45:0x00d1, B:50:0x00e2, B:59:0x010a, B:63:0x011d, B:65:0x014e, B:66:0x0150, B:75:0x015f, B:64:0x0134, B:76:0x0160, B:42:0x00c3, B:37:0x00b0, B:17:0x004b, B:18:0x0053, B:26:0x006a, B:20:0x0056, B:21:0x0062, B:67:0x0151, B:69:0x0155, B:72:0x015c), top: B:80:0x0023, inners: #1, #2 }] */
                        /* JADX WARN: Code duplicated, block: B:69:0x0155 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:67:0x0151, B:69:0x0155, B:72:0x015c), top: B:83:0x0151, outer: #0 }] */
                        /* JADX WARN: Code duplicated, block: B:83:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            sv0 sv0Var2;
                            int i5;
                            float f8;
                            float f9;
                            boolean z3;
                            nf nfVarA;
                            float[] fArr;
                            float[] fArr2;
                            int[] iArr5;
                            float f10;
                            float f11;
                            float fA;
                            float fA2;
                            float fMax;
                            float fMax2;
                            uf ufVar2 = ufVar;
                            float f12 = f;
                            float f13 = f2;
                            float f14 = f5;
                            float f15 = f6;
                            boolean z4 = z2;
                            int i6 = i;
                            int i7 = i2;
                            int[] iArr6 = iArr4;
                            float f16 = f7;
                            int i8 = i3;
                            float f17 = f3;
                            float f18 = f4;
                            int i9 = i4;
                            sv0 sv0Var3 = sv0Var;
                            ufVar2.getClass();
                            try {
                                wf wfVar = ufVar2.n;
                                boolean z5 = true;
                                if (wfVar != null) {
                                    sv0Var2 = sv0Var3;
                                    float[] fArr3 = ufVar2.o;
                                    vf vfVarI = wfVar.i(iArr6, i6, i7, (fArr3 != null && ufVar2.q == i6 && ufVar2.r == i7) ? fArr3 : null);
                                    int i10 = vfVarI.a;
                                    i5 = i9;
                                    if (i10 == 2 || i10 == 3) {
                                        float f19 = vfVarI.b;
                                        float f20 = vfVarI.c;
                                        f9 = f19;
                                        synchronized (ufVar2.b) {
                                            f8 = f20;
                                            float f21 = vfVarI.b;
                                            ufVar2.e = f21;
                                            ufVar2.g = f21;
                                            float f22 = vfVarI.c;
                                            ufVar2.f = f22;
                                            ufVar2.h = f22;
                                        }
                                        z3 = true;
                                    }
                                    sv0 sv0Var4 = sv0Var2;
                                    int i11 = i5;
                                    nfVarA = qf.a(iArr6, i6, i7, f9, f8, f14, f15, z3, f16);
                                    fArr = nfVarA.a;
                                    fArr2 = ufVar2.o;
                                    if (fArr2 == null && ufVar2.q == i6 && ufVar2.r == i7) {
                                        ufVar2.o = qf.b(fArr2, fArr, ufVar2.p, iArr6, 0.28f);
                                    } else {
                                        ufVar2.o = (float[]) fArr.clone();
                                        ufVar2.q = i6;
                                        ufVar2.r = i7;
                                    }
                                    iArr5 = ufVar2.p;
                                    if (iArr5 != null || iArr5.length != i8) {
                                        ufVar2.p = new int[i8];
                                    }
                                    System.arraycopy(iArr6, 0, ufVar2.p, 0, i8);
                                    if (!nfVarA.e) {
                                        f10 = nfVarA.d;
                                        if (f10 > 0.02f && f10 < 0.75f && !z4 && ((float) Math.hypot(nfVarA.b - f12, nfVarA.c - f13)) > 0.018f) {
                                            if (f14 <= 0.03f) {
                                                z5 = false;
                                            }
                                            if (z5) {
                                                f11 = 0.16f;
                                            } else {
                                                f11 = 0.12f;
                                            }
                                            fA = z1.a(nfVarA.b, f12, f11, f12);
                                            fA2 = z1.a(nfVarA.c, f13, f11, f13);
                                            if (z5) {
                                                fMax = Math.max(0.14f, Math.min(0.86f, fA));
                                                fMax2 = Math.max(0.14f, Math.min(0.84f, fA2));
                                            } else {
                                                fMax = Math.max(f17 - 0.25f, Math.min(f17 + 0.25f, fA));
                                                fMax2 = Math.max(f18 - 0.25f, Math.min(f18 + 0.25f, fA2));
                                            }
                                            synchronized (ufVar2.b) {
                                                try {
                                                    if (!ufVar2.l) {
                                                        ufVar2.e = fMax;
                                                        ufVar2.f = fMax2;
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                    }
                                    byte[] bArrO = qf.o(ufVar2.o, ufVar2.t[i11]);
                                    ufVar2.t[i11] = bArrO;
                                    sv0Var4.B(bArrO, i6, i7, iArr6);
                                    ufVar2.c.set(false);
                                }
                                sv0Var2 = sv0Var3;
                                i5 = i9;
                                f9 = f12;
                                f8 = f13;
                                z3 = z4;
                                sv0 sv0Var5 = sv0Var2;
                                int i12 = i5;
                                nfVarA = qf.a(iArr6, i6, i7, f9, f8, f14, f15, z3, f16);
                                fArr = nfVarA.a;
                                fArr2 = ufVar2.o;
                                if (fArr2 == null) {
                                    ufVar2.o = (float[]) fArr.clone();
                                    ufVar2.q = i6;
                                    ufVar2.r = i7;
                                } else {
                                    ufVar2.o = (float[]) fArr.clone();
                                    ufVar2.q = i6;
                                    ufVar2.r = i7;
                                }
                                iArr5 = ufVar2.p;
                                if (iArr5 != null) {
                                    ufVar2.p = new int[i8];
                                } else {
                                    ufVar2.p = new int[i8];
                                }
                                System.arraycopy(iArr6, 0, ufVar2.p, 0, i8);
                                if (!nfVarA.e) {
                                    f10 = nfVarA.d;
                                    if (f10 > 0.02f) {
                                        if (f14 <= 0.03f) {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            f11 = 0.16f;
                                        } else {
                                            f11 = 0.12f;
                                        }
                                        fA = z1.a(nfVarA.b, f12, f11, f12);
                                        fA2 = z1.a(nfVarA.c, f13, f11, f13);
                                        if (z5) {
                                            fMax = Math.max(0.14f, Math.min(0.86f, fA));
                                            fMax2 = Math.max(0.14f, Math.min(0.84f, fA2));
                                        } else {
                                            fMax = Math.max(f17 - 0.25f, Math.min(f17 + 0.25f, fA));
                                            fMax2 = Math.max(f18 - 0.25f, Math.min(f18 + 0.25f, fA2));
                                        }
                                        synchronized (ufVar2.b) {
                                            if (!ufVar2.l) {
                                                ufVar2.e = fMax;
                                                ufVar2.f = fMax2;
                                            }
                                        }
                                    }
                                }
                                byte[] bArrO2 = qf.o(ufVar2.o, ufVar2.t[i12]);
                                ufVar2.t[i12] = bArrO2;
                                sv0Var5.B(bArrO2, i6, i7, iArr6);
                            } catch (Throwable unused) {
                            }
                            ufVar2.c.set(false);
                        }
                    });
                    return true;
                } catch (Exception unused) {
                    ufVar = ufVar;
                    z = false;
                    ufVar.c.set(false);
                    return z;
                }
            } catch (Exception unused2) {
            }
        }
        return z;
    }

    @Override // defpackage.wc0
    public void o() {
    }

    @Override // defpackage.qv0
    public boolean p() {
        return ((uf) this.e).c.get();
    }

    public void q(int i) {
        List list = (List) this.e;
        if (list.isEmpty() || !(((Number) list.get(0)).intValue() == i || ((Number) list.get(list.size() - 1)).intValue() == i)) {
            int size = list.size();
            list.add(Integer.valueOf(i));
            while (size > 0) {
                int i2 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) list.get(i2)).intValue();
                if (i <= iIntValue) {
                    break;
                }
                list.set(size, Integer.valueOf(iIntValue));
                size = i2;
            }
            list.set(size, Integer.valueOf(i));
        }
    }

    public void r(Object obj, Object obj2) {
        am0 am0Var = (am0) this.e;
        int iD = am0Var.d(obj);
        boolean z = iD < 0;
        Object obj3 = z ? null : am0Var.c[iD];
        if (obj3 != null) {
            if (obj3 instanceof em0) {
                ((em0) obj3).a(obj2);
            } else if (obj3 != obj2) {
                em0 em0Var = new em0();
                em0Var.a(obj3);
                em0Var.a(obj2);
                obj2 = em0Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            am0Var.c[iD] = obj2;
            return;
        }
        int i = ~iD;
        am0Var.b[i] = obj;
        am0Var.c[i] = obj2;
    }

    public void s(int i, e1 e1Var, String str, Bundle bundle) {
    }

    public e1 t(int i) {
        return null;
    }

    public e1 u() {
        return null;
    }

    public m71 v() {
        cr crVarA = cr.a();
        if (crVarA.b() == 1) {
            return new p40(true);
        }
        qr0 qr0VarE = wk0.E(Boolean.FALSE, d2.M);
        xm xmVar = new xm(qr0VarE, this);
        crVarA.a.writeLock().lock();
        try {
            if (crVarA.c == 1 || crVarA.c == 2) {
                crVarA.d.post(new ar(Arrays.asList(xmVar), crVarA.c, null));
            } else {
                crVarA.b.add(xmVar);
            }
            return qr0VarE;
        } finally {
            crVarA.a.writeLock().unlock();
        }
    }

    public long w() {
        switch (this.d) {
            case 6:
                pn pnVar = (pn) this.e;
                long j = ((dy0) pnVar.v.e).c;
                if (j != 16) {
                    return j;
                }
                xx0 xx0Var = (xx0) od1.B(pnVar, zx0.b);
                if (xx0Var != null) {
                    long j2 = xx0Var.a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                return ((sg) od1.B(pnVar, zk.a)).a;
            default:
                return ((dy0) this.e).c;
        }
    }

    public boolean x(int i, int i2, Bundle bundle) {
        return false;
    }

    public uv y(q7 q7Var, AndroidComposeView androidComposeView) {
        Object obj;
        boolean z;
        long j;
        long j2;
        int i;
        ArrayList arrayList = (ArrayList) q7Var.e;
        ee0 ee0Var = new ee0(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            qt0 qt0Var = (qt0) arrayList.get(i2);
            long j3 = qt0Var.a;
            ee0 ee0Var2 = (ee0) this.e;
            int iW = od1.w(ee0Var2.e, ee0Var2.g, j3);
            Object obj2 = g60.d;
            if (iW < 0 || (obj = ee0Var2.f[iW]) == obj2) {
                obj = null;
            }
            pt0 pt0Var = (pt0) obj;
            if (pt0Var == null) {
                j2 = qt0Var.b;
                j = qt0Var.d;
                z = false;
            } else {
                long jE = androidComposeView.E(pt0Var.b);
                long j4 = pt0Var.a;
                z = pt0Var.c;
                j = jE;
                j2 = j4;
            }
            ArrayList arrayList2 = qt0Var.i;
            long j5 = qt0Var.j;
            long j6 = qt0Var.k;
            long j7 = qt0Var.a;
            ee0Var.b(j7, new ot0(j7, qt0Var.b, qt0Var.d, qt0Var.e, qt0Var.f, j2, j, z, qt0Var.g, arrayList2, j5, j6));
            long j8 = qt0Var.a;
            boolean z2 = qt0Var.e;
            if (z2) {
                i = i2;
                ee0Var2.b(j8, new pt0(qt0Var.b, qt0Var.c, z2));
            } else {
                i = i2;
                int iW2 = od1.w(ee0Var2.e, ee0Var2.g, j8);
                if (iW2 >= 0) {
                    Object[] objArr = ee0Var2.f;
                    if (objArr[iW2] != obj2) {
                        objArr[iW2] = obj2;
                        ee0Var2.d = true;
                    }
                }
            }
            i2 = i + 1;
        }
        return new uv(ee0Var, q7Var);
    }

    public boolean z(Object obj, Object obj2) {
        am0 am0Var = (am0) this.e;
        Object objE = am0Var.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof em0)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            am0Var.g(obj);
            return true;
        }
        em0 em0Var = (em0) objE;
        boolean zJ = em0Var.j(obj2);
        if (zJ && em0Var.g()) {
            am0Var.g(obj);
        }
        return zJ;
    }

    public d1(rn rnVar) {
        this.d = 25;
        this.e = new lu(a71.a, rnVar);
    }

    public d1(int i) {
        Object it0Var;
        boolean z = false;
        byte b = 0;
        this.d = i;
        switch (i) {
            case 11:
                this.e = new SparseArray(10);
                break;
            case 13:
                this.e = new CopyOnWriteArrayList();
                new HashMap();
                break;
            case 16:
                if (Build.VERSION.SDK_INT >= 28) {
                    it0Var = new w4(29, z);
                } else {
                    it0Var = new it0(b == true ? 1 : 0);
                }
                this.e = it0Var;
                break;
            case 17:
                this.e = new ee0(10);
                break;
            case 18:
                this.e = new ArrayList();
                break;
            case 24:
                long[] jArr = a01.a;
                this.e = new am0();
                break;
            default:
                this.e = new f1(this);
                break;
        }
    }

    public d1(Context context) {
        this.d = 9;
        this.e = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d1(gx gxVar) {
        this.d = 23;
        this.e = (z81) gxVar;
    }

    public d1(float f, float f2, h7 h7Var) {
        Object d1Var;
        this.d = 28;
        if (h7Var != null) {
            d1Var = new d71(f, f2, h7Var);
        } else {
            d1Var = new d1(f, f2);
        }
        this.e = new mw(3, d1Var);
    }

    public d1(float f, float f2) {
        this.d = 26;
        this.e = new qu(f, f2, 0.01f);
    }
}
