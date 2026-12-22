package defpackage;

import android.view.SurfaceView;

/* JADX INFO: loaded from: classes.dex */
public final class r4 extends s70 implements ex {
    public final /* synthetic */ long e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(long j, boolean z, int i, boolean z2) {
        super(1);
        this.e = j;
        this.f = z;
        this.g = i;
        this.h = z2;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        SurfaceView surfaceView = (SurfaceView) obj;
        long j = this.e;
        if (z50.a(j, 0L)) {
            surfaceView.getHolder().setSizeFromLayout();
        } else {
            surfaceView.getHolder().setFixedSize((int) (j >> 32), (int) (j & 4294967295L));
        }
        surfaceView.getHolder().setFormat(this.f ? -1 : -3);
        int i = this.g;
        if (i == 0) {
            surfaceView.setZOrderOnTop(false);
        } else if (i == 1) {
            surfaceView.setZOrderMediaOverlay(true);
        } else if (i == 2) {
            surfaceView.setZOrderOnTop(true);
        }
        surfaceView.setSecure(this.h);
        return ie1.a;
    }
}
