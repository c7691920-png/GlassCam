package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import com.ellioxf.smoothcam.LogFileProvider;
import com.ellioxf.smoothcam.MainActivity;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tg0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ Bitmap f;

    public /* synthetic */ tg0(MainActivity mainActivity, Bitmap bitmap, int i) {
        this.d = i;
        this.e = mainActivity;
        this.f = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity = this.e;
        Bitmap bitmap = this.f;
        switch (this.d) {
            case 0:
                mainActivity.Ia.setImageBitmap(bitmap);
                mainActivity.Ia.setVisibility(0);
                mainActivity.Ja.setVisibility(8);
                mainActivity.Ha.animate().cancel();
                mainActivity.Ha.setScaleX(0.86f);
                mainActivity.Ha.setScaleY(0.86f);
                mainActivity.Ha.animate().scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.h).start();
                return;
            default:
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                try {
                    try {
                        File fileN = hm.N(mainActivity);
                        fileN.mkdirs();
                        File file = new File(fileN, "live_text_crop.jpg");
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            if (!bitmap.isRecycled()) {
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 94, fileOutputStream);
                                break;
                            }
                            fileOutputStream.close();
                            Uri uriB = LogFileProvider.b(mainActivity, file);
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("image/jpeg");
                            intent.putExtra("android.intent.extra.STREAM", uriB);
                            intent.addFlags(1);
                            mainActivity.k.post(new w1(23, mainActivity, intent));
                            if (bitmap.isRecycled()) {
                                return;
                            }
                            bitmap.recycle();
                            return;
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Exception unused) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                    } catch (Throwable th3) {
                        try {
                            if (!bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                        throw th3;
                    }
                } catch (Exception unused3) {
                    return;
                }
                break;
        }
    }
}
