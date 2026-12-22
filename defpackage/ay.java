package defpackage;

import android.app.Activity;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ay implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Activity e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ay(Activity activity, Serializable serializable, Object obj, int i, int i2) {
        this.d = i2;
        this.e = activity;
        this.g = serializable;
        this.h = obj;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object value;
        l20 l20Var;
        int i;
        int i2;
        int i3;
        boolean z;
        File file;
        o20 o20Var;
        q61 q61Var;
        boolean z2;
        boolean z3;
        q61 q61Var2 = null;
        switch (this.d) {
            case 0:
                int[] iArr = GalleryActivity.f4;
                GalleryActivity galleryActivity = (GalleryActivity) this.e;
                if (galleryActivity.isFinishing() || galleryActivity.isDestroyed()) {
                    return;
                }
                ArrayList arrayList = galleryActivity.q;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.g);
                ArrayList arrayList2 = galleryActivity.r;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.h);
                int size = arrayList.size();
                int size2 = arrayList2.size();
                p71 p71Var = galleryActivity.d.a;
                do {
                    value = p71Var.getValue();
                    l20Var = (l20) value;
                    i = size < 0 ? 0 : size;
                    i2 = size2 < 0 ? 0 : size2;
                    i3 = this.f;
                } while (!p71Var.i(value, l20.a(l20Var, i, i2, size > 0 ? vn0.n(i3, 0, size - 1) : 0, null, 504)));
                if (arrayList.isEmpty()) {
                    z = false;
                    galleryActivity.z2.setVisibility(0);
                    galleryActivity.K.setVisibility(8);
                    galleryActivity.b1.setVisibility(8);
                    galleryActivity.G0.setVisibility(8);
                    galleryActivity.B0.setText("Smooth Camera");
                    galleryActivity.C0.setText(m20.a("%d items", 0));
                } else {
                    z = false;
                    galleryActivity.z2.setVisibility(8);
                    galleryActivity.K.setVisibility(0);
                    galleryActivity.b1.setVisibility(0);
                    galleryActivity.G0.setVisibility(0);
                    galleryActivity.i();
                    galleryActivity.u0(i3, false);
                }
                if (galleryActivity.l) {
                    galleryActivity.Y(z);
                    galleryActivity.X();
                    if (galleryActivity.H3) {
                        galleryActivity.W();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                GalleryActivity galleryActivity2 = (GalleryActivity) this.e;
                int i4 = galleryActivity2.Z3;
                int i5 = this.f;
                if (i5 != i4 || !galleryActivity2.b0 || galleryActivity2.isFinishing() || galleryActivity2.isDestroyed()) {
                    return;
                }
                int i6 = galleryActivity2.U;
                h00 h00Var = (h00) this.g;
                if (i6 <= 0) {
                    i6 = h00Var.h;
                }
                galleryActivity2.f0 = i6;
                int i7 = galleryActivity2.V;
                if (i7 <= 0) {
                    i7 = h00Var.i;
                }
                galleryActivity2.g0 = i7;
                int i8 = galleryActivity2.W;
                galleryActivity2.h0 = i8;
                galleryActivity2.c0 = i6;
                galleryActivity2.d0 = i7;
                galleryActivity2.e0 = i8;
                galleryActivity2.e();
                galleryActivity2.x0(null, (File) this.h, i5, true, 0);
                return;
            case 2:
                GalleryActivity galleryActivity3 = (GalleryActivity) this.e;
                int i9 = galleryActivity3.Z3;
                File file2 = (File) this.g;
                int i10 = this.f;
                if (i10 != i9 || !galleryActivity3.b0 || galleryActivity3.isFinishing() || galleryActivity3.isDestroyed()) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                File file3 = galleryActivity3.R;
                if (file3 != null) {
                    try {
                        file3.delete();
                        break;
                    } catch (Exception unused2) {
                    }
                    galleryActivity3.R = null;
                }
                galleryActivity3.R = file2;
                int[] iArr2 = (int[]) this.h;
                int i11 = iArr2[0];
                galleryActivity3.f0 = i11;
                int i12 = iArr2[1];
                galleryActivity3.g0 = i12;
                int i13 = iArr2[2];
                galleryActivity3.h0 = i13;
                galleryActivity3.c0 = i11;
                galleryActivity3.d0 = i12;
                galleryActivity3.e0 = i13;
                galleryActivity3.e();
                galleryActivity3.x0(null, file2, i10, true, 0);
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                final GalleryActivity galleryActivity4 = (GalleryActivity) this.e;
                final int i14 = this.f;
                String str = (String) this.g;
                final h00 h00Var2 = (h00) this.h;
                if (i14 == galleryActivity4.Z3 && galleryActivity4.b0) {
                    File file4 = (str.equals(galleryActivity4.S) && (file = galleryActivity4.T) != null && file.exists()) ? galleryActivity4.T : null;
                    if (file4 != null) {
                        galleryActivity4.e.post(new ay(galleryActivity4, i14, h00Var2, file4, 1));
                        return;
                    }
                    long jR = h00Var2.k;
                    if (!h00Var2.j || jR <= 0) {
                        jR = galleryActivity4.R(h00Var2.a);
                        h00Var2.k = jR;
                        h00Var2.j = true;
                    }
                    if (jR <= 1024) {
                        final int i15 = 0;
                        galleryActivity4.e.post(new Runnable() { // from class: py
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i15) {
                                    case 0:
                                        GalleryActivity galleryActivity5 = galleryActivity4;
                                        if (i14 == galleryActivity5.Z3) {
                                            galleryActivity5.b0 = false;
                                            galleryActivity5.N0(h00Var2);
                                        }
                                        break;
                                    default:
                                        GalleryActivity galleryActivity6 = galleryActivity4;
                                        if (i14 == galleryActivity6.Z3) {
                                            galleryActivity6.b0 = false;
                                            galleryActivity6.N0(h00Var2);
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    File fileS = galleryActivity4.s(h00Var2.a, jR);
                    if (fileS != null && fileS.exists() && fileS.length() >= 1024) {
                        galleryActivity4.e.post(new ay(galleryActivity4, i14, fileS, galleryActivity4.U(Uri.fromFile(fileS)), 2));
                        return;
                    } else {
                        final int i16 = 1;
                        galleryActivity4.e.post(new Runnable() { // from class: py
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i16) {
                                    case 0:
                                        GalleryActivity galleryActivity5 = galleryActivity4;
                                        if (i14 == galleryActivity5.Z3) {
                                            galleryActivity5.b0 = false;
                                            galleryActivity5.N0(h00Var2);
                                        }
                                        break;
                                    default:
                                        GalleryActivity galleryActivity6 = galleryActivity4;
                                        if (i14 == galleryActivity6.Z3) {
                                            galleryActivity6.b0 = false;
                                            galleryActivity6.N0(h00Var2);
                                        }
                                        break;
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            case 4:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) this.e;
                mainActivity.getClass();
                String str2 = (String) this.g;
                if (str2 == null || (o20Var = (o20) this.h) == null) {
                    Toast.makeText(mainActivity, r7.c("xml_import_failed"), 1).show();
                    return;
                }
                int i17 = this.f;
                Toast.makeText(mainActivity, i17 > 1 ? i17 + " XML configs imported · " + o20Var.a() : r7.b("xml_imported_fmt", o20Var.b + " (" + o20Var.a() + ")"), 1).show();
                mainActivity.v3(str2);
                return;
            default:
                MainActivity mainActivity2 = (MainActivity) this.e;
                File file5 = (File) this.g;
                int i18 = this.f;
                File file6 = (File) this.h;
                if (mainActivity2.E3 != null) {
                    sv0 sv0Var = mainActivity2.E3;
                    sv0Var.a4.incrementAndGet();
                    sv0Var.L3 = false;
                    Handler handler = sv0Var.j;
                    if (handler != null && !sv0Var.M3 && Thread.currentThread() != sv0Var.i) {
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        if (handler.post(new pv0(sv0Var, countDownLatch, 0))) {
                            try {
                                if (!countDownLatch.await(1500L, TimeUnit.MILLISECONDS)) {
                                    Log.w("SmoothCam", "stopEncodingSync: GL barrier timed out after 1500ms");
                                }
                            } catch (InterruptedException unused3) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                    break;
                } else if (mainActivity2.o != null) {
                    try {
                        mainActivity2.o4(false);
                        break;
                    } catch (Exception unused4) {
                    }
                    try {
                        mainActivity2.o.stopRepeating();
                        break;
                    } catch (Exception unused5) {
                    }
                }
                r61 r61Var = mainActivity2.F3;
                if (r61Var != null) {
                    synchronized (r61Var.h2) {
                        try {
                            if (r61Var.i2) {
                                r61Var.i2 = false;
                                if ((r61Var.m2 >= 16 || r61Var.U > 2) && r61Var.r2 >= 4) {
                                    long[] jArrCopyOf = Arrays.copyOf(r61Var.j2, r61Var.m2);
                                    float[] fArrCopyOf = Arrays.copyOf(r61Var.k2, r61Var.m2 * 4);
                                    float[] fArrCopyOf2 = Arrays.copyOf(r61Var.l2, r61Var.m2);
                                    int i19 = r61Var.m2;
                                    long[] jArrCopyOf2 = Arrays.copyOf(r61Var.n2, r61Var.r2);
                                    long[] jArrCopyOf3 = Arrays.copyOf(r61Var.o2, r61Var.r2);
                                    float[] fArrCopyOf3 = Arrays.copyOf(r61Var.p2, r61Var.r2);
                                    float[] fArrCopyOf4 = Arrays.copyOf(r61Var.q2, r61Var.r2);
                                    int i20 = r61Var.r2;
                                    float[] fArrCopyOf5 = Arrays.copyOf(r61Var.g, 9);
                                    float f = r61Var.s2;
                                    if (f <= 1.0E-4f) {
                                        f = r61Var.g0;
                                    }
                                    q61 q61Var3 = new q61(jArrCopyOf, fArrCopyOf, fArrCopyOf2, i19, jArrCopyOf2, jArrCopyOf3, fArrCopyOf3, fArrCopyOf4, i20, fArrCopyOf5, f, r61Var.t2, r61Var.U, r61Var.p1, r61Var.o1);
                                    r61Var.j2 = null;
                                    r61Var.k2 = null;
                                    r61Var.l2 = null;
                                    r61Var.n2 = null;
                                    r61Var.o2 = null;
                                    r61Var.p2 = null;
                                    r61Var.q2 = null;
                                    r61Var.m2 = 0;
                                    r61Var.r2 = 0;
                                    q61Var2 = q61Var3;
                                } else {
                                    r61Var.j2 = null;
                                    r61Var.k2 = null;
                                    r61Var.l2 = null;
                                    r61Var.n2 = null;
                                    r61Var.o2 = null;
                                    r61Var.p2 = null;
                                    r61Var.q2 = null;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    q61Var = q61Var2;
                } else {
                    q61Var = null;
                }
                try {
                    Thread.sleep(65L);
                    break;
                } catch (InterruptedException unused6) {
                    Thread.currentThread().interrupt();
                }
                try {
                    if (mainActivity2.H != null) {
                        mainActivity2.H.stop();
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z2 = z3;
                } catch (Exception unused7) {
                    z2 = false;
                }
                if (!z2) {
                    mainActivity2.J = false;
                }
                mainActivity2.h3();
                mainActivity2.k.post(new sf0(mainActivity2, 5));
                mainActivity2.l.execute(new rf0(mainActivity2, z2, file5, i18, file6, q61Var));
                if (!mainActivity2.E4 || mainActivity2.isFinishing() || mainActivity2.isDestroyed()) {
                    return;
                }
                mainActivity2.m4();
                return;
        }
    }

    public /* synthetic */ ay(GalleryActivity galleryActivity, int i, Object obj, Object obj2, int i2) {
        this.d = i2;
        this.e = galleryActivity;
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    public /* synthetic */ ay(MainActivity mainActivity, File file, int i, File file2) {
        this.d = 5;
        this.e = mainActivity;
        this.g = file;
        this.f = i;
        this.h = file2;
    }
}
