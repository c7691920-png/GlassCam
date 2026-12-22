package defpackage;

import android.hardware.camera2.CaptureResult;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rf implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ rf(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, "cine-depth");
                thread.setPriority(4);
                return thread;
            case 1:
                int[] iArr = GalleryActivity.f4;
                Thread thread2 = new Thread(runnable, "SmoothCamGalleryThumbs");
                thread2.setPriority(4);
                return thread2;
            case 2:
                int[] iArr2 = GalleryActivity.f4;
                Thread thread3 = new Thread(runnable, "SmoothCamGalleryMedia");
                thread3.setPriority(9);
                return thread3;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key = MainActivity.Gb;
                Thread thread4 = new Thread(runnable, "cam-io");
                thread4.setDaemon(true);
                return thread4;
            case 4:
                CaptureResult.Key key2 = MainActivity.Gb;
                Thread thread5 = new Thread(runnable, "still-proc-queue");
                thread5.setPriority(4);
                return thread5;
            case 5:
                Thread thread6 = new Thread(runnable, "sc-proc");
                thread6.setDaemon(true);
                thread6.setPriority(4);
                return thread6;
            case 6:
                Thread thread7 = new Thread(runnable, "sc-media-lane");
                thread7.setDaemon(true);
                thread7.setPriority(6);
                return thread7;
            default:
                Thread thread8 = new Thread(runnable, z1.l("sc-gallery-io-", k51.a.getAndIncrement()));
                thread8.setDaemon(true);
                thread8.setPriority(4);
                return thread8;
        }
    }
}
