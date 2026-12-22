package defpackage;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g10 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ long f;
    public final /* synthetic */ int g;

    public /* synthetic */ g10(c20 c20Var, long j, int i, int i2) {
        this.d = i2;
        this.e = c20Var;
        this.f = j;
        this.g = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.d) {
            case 0:
                final c20 c20Var = (c20) this.e;
                final Bitmap bitmapS = c20.s(c20Var.G, this.f);
                if (bitmapS != null) {
                    Handler handler = c20Var.g;
                    final int i = this.g;
                    final int i2 = 0;
                    handler.post(new Runnable() { // from class: n10
                        @Override // java.lang.Runnable
                        public final void run() {
                            w10 w10Var;
                            switch (i2) {
                                case 0:
                                    c20 c20Var2 = c20Var;
                                    boolean z = c20Var2.z;
                                    Bitmap bitmap = bitmapS;
                                    if (z && c20Var2.B) {
                                        if (i == c20Var2.b0) {
                                            c20Var2.o = bitmap;
                                            w10 w10Var2 = c20Var2.m0;
                                            if (w10Var2 != null) {
                                                w10Var2.a(bitmap);
                                            }
                                            if (c20Var2.p.w) {
                                                c20Var2.J();
                                            }
                                            c20Var2.D();
                                        }
                                    }
                                    if (!bitmap.isRecycled()) {
                                        bitmap.recycle();
                                    }
                                    break;
                                default:
                                    c20 c20Var3 = c20Var;
                                    boolean z2 = c20Var3.z;
                                    Bitmap bitmap2 = bitmapS;
                                    if (z2 && c20Var3.A) {
                                        if (i == c20Var3.b0 && (w10Var = c20Var3.m0) != null) {
                                            w10Var.b(bitmap2, true);
                                            c20Var3.D();
                                        }
                                    }
                                    if (!bitmap2.isRecycled()) {
                                        bitmap2.recycle();
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                final int i3 = this.g;
                final c20 c20Var2 = (c20) this.e;
                c20Var2.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(c20Var2.d, c20Var2.m);
                    int i4 = Build.VERSION.SDK_INT;
                    long j = this.f;
                    final Bitmap scaledFrameAtTime = i4 >= 27 ? mediaMetadataRetriever.getScaledFrameAtTime(j * 1000, 2, 960, 960) : mediaMetadataRetriever.getFrameAtTime(j * 1000, 2);
                    if (scaledFrameAtTime != null) {
                        final int i5 = 1;
                        c20Var2.g.post(new Runnable() { // from class: n10
                            @Override // java.lang.Runnable
                            public final void run() {
                                w10 w10Var;
                                switch (i5) {
                                    case 0:
                                        c20 c20Var3 = c20Var2;
                                        boolean z = c20Var3.z;
                                        Bitmap bitmap = scaledFrameAtTime;
                                        if (z && c20Var3.B) {
                                            if (i3 == c20Var3.b0) {
                                                c20Var3.o = bitmap;
                                                w10 w10Var2 = c20Var3.m0;
                                                if (w10Var2 != null) {
                                                    w10Var2.a(bitmap);
                                                }
                                                if (c20Var3.p.w) {
                                                    c20Var3.J();
                                                }
                                                c20Var3.D();
                                            }
                                        }
                                        if (!bitmap.isRecycled()) {
                                            bitmap.recycle();
                                        }
                                        break;
                                    default:
                                        c20 c20Var4 = c20Var2;
                                        boolean z2 = c20Var4.z;
                                        Bitmap bitmap2 = scaledFrameAtTime;
                                        if (z2 && c20Var4.A) {
                                            if (i3 == c20Var4.b0 && (w10Var = c20Var4.m0) != null) {
                                                w10Var.b(bitmap2, true);
                                                c20Var4.D();
                                            }
                                        }
                                        if (!bitmap2.isRecycled()) {
                                            bitmap2.recycle();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    break;
                } catch (Exception unused) {
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                        break;
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
                try {
                    mediaMetadataRetriever.release();
                    return;
                } catch (Exception unused3) {
                    return;
                }
            default:
                sv0 sv0Var = (sv0) this.e;
                int i6 = this.g;
                long j2 = this.f;
                if (i6 != sv0Var.a4.get()) {
                    return;
                }
                sv0Var.J3.b(j2);
                sv0Var.P1 = j2;
                sv0Var.Q1 = 0;
                sv0Var.R1 = false;
                sv0Var.O = Long.MIN_VALUE;
                sv0Var.S1 = -1L;
                sv0Var.U3 = 0L;
                sv0Var.V3 = Long.MIN_VALUE;
                sv0Var.W3 = Long.MIN_VALUE;
                sv0Var.Y3 = false;
                sv0Var.V = 0;
                sv0Var.L3 = true;
                return;
        }
    }

    public /* synthetic */ g10(sv0 sv0Var, int i, long j) {
        this.d = 2;
        this.e = sv0Var;
        this.g = i;
        this.f = j;
    }
}
