package defpackage;

import android.hardware.camera2.CaptureResult;
import android.os.Handler;
import android.util.Log;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ng0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ ng0(MainActivity mainActivity, int i, int i2) {
        this.a = i2;
        this.b = mainActivity;
        this.c = i;
    }

    public void a(final String str) {
        switch (this.a) {
            case 0:
                final MainActivity mainActivity = this.b;
                Handler handler = mainActivity.k;
                final int i = this.c;
                final int i2 = 2;
                handler.post(new Runnable() { // from class: xg0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                MainActivity mainActivity2 = mainActivity;
                                int i3 = i;
                                String str2 = str;
                                if (i3 == mainActivity2.K && !mainActivity2.r2 && !mainActivity2.m0) {
                                    Log.w("SmoothCam", "Photo RecorderPipe fatal GL error (" + str2 + ") -> fallback direct");
                                    mainActivity2.m0 = true;
                                    mainActivity2.m4();
                                    break;
                                }
                                break;
                            case 1:
                                MainActivity mainActivity3 = mainActivity;
                                int i4 = i;
                                String str3 = str;
                                if (i4 == mainActivity3.K && !mainActivity3.r2 && !mainActivity3.m0) {
                                    Log.w("SmoothCam", "RecorderPipe fatal GL error (" + str3 + ") -> fallback direct");
                                    mainActivity3.m0 = true;
                                    mainActivity3.m4();
                                    break;
                                }
                                break;
                            default:
                                MainActivity mainActivity4 = mainActivity;
                                int i5 = i;
                                String str4 = str;
                                if (i5 == mainActivity4.K && !mainActivity4.r2 && !mainActivity4.m0) {
                                    Log.w("SmoothCam", "RecorderPipe fatal GL error (" + str4 + ") -> fallback direct");
                                    mainActivity4.m0 = true;
                                    mainActivity4.m4();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final MainActivity mainActivity2 = this.b;
                Handler handler2 = mainActivity2.k;
                final int i3 = this.c;
                final int i4 = 0;
                handler2.post(new Runnable() { // from class: xg0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                MainActivity mainActivity3 = mainActivity2;
                                int i5 = i3;
                                String str2 = str;
                                if (i5 == mainActivity3.K && !mainActivity3.r2 && !mainActivity3.m0) {
                                    Log.w("SmoothCam", "Photo RecorderPipe fatal GL error (" + str2 + ") -> fallback direct");
                                    mainActivity3.m0 = true;
                                    mainActivity3.m4();
                                    break;
                                }
                                break;
                            case 1:
                                MainActivity mainActivity4 = mainActivity2;
                                int i6 = i3;
                                String str3 = str;
                                if (i6 == mainActivity4.K && !mainActivity4.r2 && !mainActivity4.m0) {
                                    Log.w("SmoothCam", "RecorderPipe fatal GL error (" + str3 + ") -> fallback direct");
                                    mainActivity4.m0 = true;
                                    mainActivity4.m4();
                                    break;
                                }
                                break;
                            default:
                                MainActivity mainActivity5 = mainActivity2;
                                int i7 = i3;
                                String str4 = str;
                                if (i7 == mainActivity5.K && !mainActivity5.r2 && !mainActivity5.m0) {
                                    Log.w("SmoothCam", "RecorderPipe fatal GL error (" + str4 + ") -> fallback direct");
                                    mainActivity5.m0 = true;
                                    mainActivity5.m4();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final MainActivity mainActivity3 = this.b;
                Handler handler3 = mainActivity3.k;
                final int i5 = this.c;
                final int i6 = 1;
                handler3.post(new Runnable() { // from class: xg0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                MainActivity mainActivity4 = mainActivity3;
                                int i7 = i5;
                                String str2 = str;
                                if (i7 == mainActivity4.K && !mainActivity4.r2 && !mainActivity4.m0) {
                                    Log.w("SmoothCam", "Photo RecorderPipe fatal GL error (" + str2 + ") -> fallback direct");
                                    mainActivity4.m0 = true;
                                    mainActivity4.m4();
                                    break;
                                }
                                break;
                            case 1:
                                MainActivity mainActivity5 = mainActivity3;
                                int i8 = i5;
                                String str3 = str;
                                if (i8 == mainActivity5.K && !mainActivity5.r2 && !mainActivity5.m0) {
                                    Log.w("SmoothCam", "RecorderPipe fatal GL error (" + str3 + ") -> fallback direct");
                                    mainActivity5.m0 = true;
                                    mainActivity5.m4();
                                    break;
                                }
                                break;
                            default:
                                MainActivity mainActivity6 = mainActivity3;
                                int i9 = i5;
                                String str4 = str;
                                if (i9 == mainActivity6.K && !mainActivity6.r2 && !mainActivity6.m0) {
                                    Log.w("SmoothCam", "RecorderPipe fatal GL error (" + str4 + ") -> fallback direct");
                                    mainActivity6.m0 = true;
                                    mainActivity6.m4();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }

    public void b(float f) {
        int i = this.c;
        MainActivity mainActivity = this.b;
        switch (this.a) {
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.U4(i, (f * 0.36f) + 0.42f, null);
                break;
            case 4:
                CaptureResult.Key key2 = MainActivity.Gb;
                mainActivity.U4(i, (f * 0.14f) + 0.8f, null);
                break;
            default:
                CaptureResult.Key key3 = MainActivity.Gb;
                mainActivity.U4(i, f, null);
                break;
        }
    }
}
