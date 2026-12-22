package defpackage;

import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class q4 implements SurfaceHolder.Callback {
    public final gl a;
    public hd b;
    public l c;
    public g71 d;
    public int e = -1;
    public int f = -1;

    public q4(gl glVar) {
        this.a = glVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.e == i2 && this.f == i3) {
            return;
        }
        this.e = i2;
        this.f = i3;
        surfaceHolder.getSurface();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.e = surfaceFrame.width();
        this.f = surfaceFrame.height();
        Surface surface = surfaceHolder.getSurface();
        int i = this.e;
        int i2 = this.f;
        if (this.b != null) {
            this.d = yi0.y(this.a, null, CoroutineStart.g, new a9(this, surface, i, i2, null), 1);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder.getSurface();
        l lVar = this.c;
        if (lVar != null) {
            lVar.g(surface);
        }
        g71 g71Var = this.d;
        if (g71Var != null) {
            g71Var.a(null);
        }
        this.d = null;
    }
}
