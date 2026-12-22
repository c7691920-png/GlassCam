package defpackage;

import com.ellioxf.smoothcam.camera.CameraUiStateHolder$CameraMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$HorizonLockMode;
import com.ellioxf.smoothcam.camera.CameraUiStateHolder$StabilizationMode;

/* JADX INFO: loaded from: classes.dex */
public final class bd {
    public final boolean A;
    public final CameraUiStateHolder$CameraMode a;
    public final String b;
    public final boolean c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final int k;
    public final CameraUiStateHolder$StabilizationMode l;
    public final CameraUiStateHolder$HorizonLockMode m;
    public final String n;
    public final float o;
    public final float p;
    public final int q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final float u;
    public final boolean v;
    public final int w;
    public final int x;
    public final boolean y;
    public final boolean z;

    public bd(CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode, String str, boolean z, float f, float f2, float f3, int i, boolean z2, boolean z3, long j, int i2, CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode, CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode, String str2, float f4, float f5, int i3, boolean z4, boolean z5, boolean z6, float f6, boolean z7, int i4, int i5, boolean z8, boolean z9, boolean z10) {
        g60.v(cameraUiStateHolder$CameraMode, "mode");
        g60.v(str, "activeCameraId");
        g60.v(cameraUiStateHolder$StabilizationMode, "stabilizationMode");
        g60.v(cameraUiStateHolder$HorizonLockMode, "horizonLockMode");
        g60.v(str2, "activeLutId");
        this.a = cameraUiStateHolder$CameraMode;
        this.b = str;
        this.c = z;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = i;
        this.h = z2;
        this.i = z3;
        this.j = j;
        this.k = i2;
        this.l = cameraUiStateHolder$StabilizationMode;
        this.m = cameraUiStateHolder$HorizonLockMode;
        this.n = str2;
        this.o = f4;
        this.p = f5;
        this.q = i3;
        this.r = z4;
        this.s = z5;
        this.t = z6;
        this.u = f6;
        this.v = z7;
        this.w = i4;
        this.x = i5;
        this.y = z8;
        this.z = z9;
        this.A = z10;
    }

    public static bd a(bd bdVar, CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode, String str, boolean z, float f, float f2, float f3, boolean z2, long j, int i, CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode, CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode, String str2, float f4, float f5, boolean z3, int i2, int i3, boolean z4, boolean z5, boolean z6, int i4) {
        CameraUiStateHolder$CameraMode cameraUiStateHolder$CameraMode2 = (i4 & 1) != 0 ? bdVar.a : cameraUiStateHolder$CameraMode;
        String str3 = (i4 & 2) != 0 ? bdVar.b : str;
        boolean z7 = (i4 & 4) != 0 ? bdVar.c : z;
        float f6 = (i4 & 8) != 0 ? bdVar.d : f;
        float f7 = (i4 & 16) != 0 ? bdVar.e : f2;
        float f8 = (i4 & 32) != 0 ? bdVar.f : f3;
        int i5 = bdVar.g;
        boolean z8 = bdVar.h;
        boolean z9 = (i4 & 256) != 0 ? bdVar.i : z2;
        long j2 = (i4 & 512) != 0 ? bdVar.j : j;
        int i6 = (i4 & 1024) != 0 ? bdVar.k : i;
        CameraUiStateHolder$StabilizationMode cameraUiStateHolder$StabilizationMode2 = (i4 & 2048) != 0 ? bdVar.l : cameraUiStateHolder$StabilizationMode;
        CameraUiStateHolder$HorizonLockMode cameraUiStateHolder$HorizonLockMode2 = (i4 & 4096) != 0 ? bdVar.m : cameraUiStateHolder$HorizonLockMode;
        int i7 = i6;
        String str4 = (i4 & 8192) != 0 ? bdVar.n : str2;
        long j3 = j2;
        float f9 = (i4 & 16384) != 0 ? bdVar.o : f4;
        float f10 = bdVar.p;
        int i8 = bdVar.q;
        boolean z10 = bdVar.r;
        boolean z11 = bdVar.s;
        boolean z12 = bdVar.t;
        float f11 = (i4 & 1048576) != 0 ? bdVar.u : f5;
        boolean z13 = (2097152 & i4) != 0 ? bdVar.v : z3;
        int i9 = (4194304 & i4) != 0 ? bdVar.w : i2;
        int i10 = (8388608 & i4) != 0 ? bdVar.x : i3;
        boolean z14 = (16777216 & i4) != 0 ? bdVar.y : z4;
        boolean z15 = (33554432 & i4) != 0 ? bdVar.z : z5;
        boolean z16 = (i4 & 67108864) != 0 ? bdVar.A : z6;
        bdVar.getClass();
        g60.v(cameraUiStateHolder$CameraMode2, "mode");
        g60.v(str3, "activeCameraId");
        g60.v(cameraUiStateHolder$StabilizationMode2, "stabilizationMode");
        g60.v(cameraUiStateHolder$HorizonLockMode2, "horizonLockMode");
        g60.v(str4, "activeLutId");
        return new bd(cameraUiStateHolder$CameraMode2, str3, z7, f6, f7, f8, i5, z8, z9, j3, i7, cameraUiStateHolder$StabilizationMode2, cameraUiStateHolder$HorizonLockMode2, str4, f9, f10, i8, z10, z11, z12, f11, z13, i9, i10, z14, z15, z16);
    }

    public final CameraUiStateHolder$CameraMode b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return this.a == bdVar.a && g60.p(this.b, bdVar.b) && this.c == bdVar.c && Float.compare(this.d, bdVar.d) == 0 && Float.compare(this.e, bdVar.e) == 0 && Float.compare(this.f, bdVar.f) == 0 && this.g == bdVar.g && this.h == bdVar.h && this.i == bdVar.i && this.j == bdVar.j && this.k == bdVar.k && this.l == bdVar.l && this.m == bdVar.m && g60.p(this.n, bdVar.n) && Float.compare(this.o, bdVar.o) == 0 && Float.compare(this.p, bdVar.p) == 0 && this.q == bdVar.q && this.r == bdVar.r && this.s == bdVar.s && this.t == bdVar.t && Float.compare(this.u, bdVar.u) == 0 && this.v == bdVar.v && this.w == bdVar.w && this.x == bdVar.x && this.y == bdVar.y && this.z == bdVar.z && this.A == bdVar.A;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.A) + r71.b(r71.b(r71.a(this.x, r71.a(this.w, r71.b(z1.g(this.u, r71.b(r71.b(r71.b(r71.a(this.q, z1.g(this.p, z1.g(this.o, (this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + r71.a(this.k, z1.h(this.j, r71.b(r71.b(r71.a(this.g, z1.g(this.f, z1.g(this.e, z1.g(this.d, r71.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31), 31), 31), 31, this.h), 31, this.i), 31), 31)) * 31)) * 31)) * 31, 31), 31), 31), 31, this.r), 31, this.s), 31, this.t), 31), 31, this.v), 31), 31), 31, this.y), 31, this.z);
    }

    public final String toString() {
        return "CameraUiState(mode=" + this.a + ", activeCameraId=" + this.b + ", isFrontFacing=" + this.c + ", zoomRatio=" + this.d + ", zoomMin=" + this.e + ", zoomMax=" + this.f + ", evCompensation=" + this.g + ", aeAfLocked=" + this.h + ", isRecording=" + this.i + ", recordingElapsedSec=" + this.j + ", timeLapseSpeed=" + this.k + ", stabilizationMode=" + this.l + ", horizonLockMode=" + this.m + ", activeLutId=" + this.n + ", lutIntensity=" + this.o + ", apertureFNumber=" + this.p + ", aiDepthEngine=" + this.q + ", livePhotoEnabled=" + this.r + ", rawDngEnabled=" + this.s + ", fullResolutionEnabled=" + this.t + ", uiScale=" + this.u + ", hapticEnabled=" + this.v + ", hapticStrength=" + this.w + ", hapticDurationMs=" + this.x + ", scanQrCodes=" + this.y + ", showDetectedText=" + this.z + ", lensCorrectionEnabled=" + this.A + ")";
    }
}
