package defpackage;

import android.view.Surface;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hf implements Runnable {
    public final /* synthetic */ int d = 0;
    public final /* synthetic */ sv0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ hf(Cif cif, sv0 sv0Var, int i, int i2, int[] iArr, int i3) {
        this.i = cif;
        this.e = sv0Var;
        this.f = i;
        this.g = i2;
        this.j = iArr;
        this.h = i3;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0363 */
    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[Catch: all -> 0x0042, Exception -> 0x004b, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:5:0x001a, B:7:0x001e, B:10:0x0025, B:12:0x002b, B:20:0x0038, B:22:0x003e, B:25:0x0044, B:26:0x004b, B:27:0x0052, B:15:0x0030, B:28:0x0056, B:30:0x0067, B:32:0x006b, B:34:0x007d), top: B:207:0x001a, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf.run():void");
    }

    public /* synthetic */ hf(sv0 sv0Var, int i, int i2, int i3, Surface surface, CountDownLatch countDownLatch) {
        this.e = sv0Var;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = surface;
        this.j = countDownLatch;
    }
}
