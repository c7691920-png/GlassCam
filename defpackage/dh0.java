package defpackage;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dh0 implements Runnable {
    public final /* synthetic */ MainActivity d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ float h;
    public final /* synthetic */ int i;
    public final /* synthetic */ vg1 j;
    public final /* synthetic */ tf k;
    public final /* synthetic */ int l;
    public final /* synthetic */ te0 m;
    public final /* synthetic */ float n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ int p;
    public final /* synthetic */ rs0 q;
    public final /* synthetic */ dk0 r;

    public /* synthetic */ dh0(MainActivity mainActivity, byte[] bArr, boolean z, String str, float f, int i, vg1 vg1Var, tf tfVar, int i2, te0 te0Var, float f2, boolean z2, int i3, rs0 rs0Var, dk0 dk0Var) {
        this.d = mainActivity;
        this.e = bArr;
        this.f = z;
        this.g = str;
        this.h = f;
        this.i = i;
        this.j = vg1Var;
        this.k = tfVar;
        this.l = i2;
        this.m = te0Var;
        this.n = f2;
        this.o = z2;
        this.p = i3;
        this.q = rs0Var;
        this.r = dk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrU;
        MainActivity mainActivity = this.d;
        byte[] bArr = this.e;
        boolean z = this.f;
        String str = this.g;
        float f = this.h;
        int i = this.i;
        vg1 vg1Var = this.j;
        tf tfVar = this.k;
        int i2 = this.l;
        te0 te0Var = this.m;
        float f2 = this.n;
        boolean z2 = this.o;
        int i3 = this.p;
        rs0 rs0Var = this.q;
        dk0 dk0Var = this.r;
        CaptureResult.Key key = MainActivity.Gb;
        mainActivity.getClass();
        try {
            bArrU = fk0.u(bArr, z, str, f, true, i, vg1Var, tfVar, i2, te0Var, f2, z2, i3, rs0Var, dk0Var, null);
        } catch (Throwable th) {
            Log.w("SmoothCam", "Live still post-processing failed, keeping raw JPEG", th);
            bArrU = bArr;
        }
        if (bArrU == null) {
            bArrU = bArr;
        }
        mainActivity.N5 = bArrU;
    }
}
