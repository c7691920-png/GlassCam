package defpackage;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o10 implements SurfaceTexture.OnFrameAvailableListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ o10(Object obj, boolean[] zArr, int i) {
        this.a = i;
        this.b = obj;
        this.c = zArr;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                Object obj = this.b;
                boolean[] zArr = this.c;
                synchronized (obj) {
                    zArr[0] = true;
                    obj.notifyAll();
                    break;
                }
                return;
            default:
                Object obj2 = this.b;
                boolean[] zArr2 = this.c;
                synchronized (obj2) {
                    zArr2[0] = true;
                    obj2.notifyAll();
                    break;
                }
                return;
        }
    }
}
