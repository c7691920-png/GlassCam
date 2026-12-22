package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.hardware.camera2.CaptureResult;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ao implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ao(Object obj, int i, Object obj2, int i2) {
        this.d = i2;
        this.f = obj;
        this.e = i;
        this.g = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap;
        int i = 0;
        switch (this.d) {
            case 0:
                ((bo) this.f).b.d(this.e, (Serializable) this.g);
                break;
            case 1:
                c20 c20Var = (c20) this.f;
                c20Var.getClass();
                yh.m((LinearLayout) this.g, 0);
                c20Var.x();
                v10 v10Var = c20Var.p;
                v10Var.w = true;
                v10Var.x = this.e;
                c20Var.v();
                c20Var.C();
                break;
            case 2:
                ((c20) this.f).x = this.e;
                yh.m((View) this.g, 0);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity = (MainActivity) this.f;
                mainActivity.getClass();
                Bitmap bitmap2 = (Bitmap) this.g;
                if (bitmap2 != null) {
                    int iMin = Math.min(bitmap2.getWidth(), bitmap2.getHeight());
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, Math.max(0, (bitmap2.getWidth() - iMin) / 2), Math.max(0, (bitmap2.getHeight() - iMin) / 2), iMin, iMin);
                    if (bitmap2 != bitmapCreateBitmap) {
                        bitmap2.recycle();
                    }
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(56, 56, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 56.0f, 56.0f, -2510225, -12690836, Shader.TileMode.CLAMP));
                    canvas.drawRect(0.0f, 0.0f, 56.0f, 56.0f, paint);
                }
                Bitmap[] bitmapArr = new Bitmap[10];
                while (i < 10) {
                    Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.ARGB_8888, true);
                    if (i != 0) {
                        float[][] fArr = ss0.a;
                        ss0.b(bitmapCopy, null, 0.0f, i, new rs0(false, 0, 0.0f, 0.0f, 1.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, false, 0.0f, 0.0f, 0.0f));
                    }
                    bitmapArr[i] = bitmapCopy;
                    i++;
                }
                bitmapCreateBitmap.recycle();
                mainActivity.k.post(new ao(mainActivity, this.e, bitmapArr, 4));
                break;
            case 4:
                MainActivity mainActivity2 = (MainActivity) this.f;
                int i2 = mainActivity2.Db;
                int i3 = this.e;
                Bitmap[] bitmapArr2 = (Bitmap[]) this.g;
                if (i3 == i2) {
                    while (i < 10) {
                        Bitmap[] bitmapArr3 = mainActivity2.Cb;
                        Bitmap bitmap3 = bitmapArr3[i];
                        bitmapArr3[i] = bitmapArr2[i];
                        ImageView imageView = mainActivity2.Ab[i];
                        if (imageView != null && (bitmap = bitmapArr2[i]) != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                        if (bitmap3 != null && bitmap3 != bitmapArr2[i] && !bitmap3.isRecycled()) {
                            bitmap3.recycle();
                        }
                        i++;
                    }
                } else {
                    int length = bitmapArr2.length;
                    while (i < length) {
                        Bitmap bitmap4 = bitmapArr2[i];
                        if (bitmap4 != null) {
                            bitmap4.recycle();
                        }
                        i++;
                    }
                }
                break;
            default:
                fi0 fi0Var = (fi0) this.f;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.g;
                int i4 = this.e;
                fi0Var.getClass();
                if (atomicBoolean.compareAndSet(false, true)) {
                    fi0Var.u.H5 = false;
                    fi0Var.u.F0(i4);
                    MainActivity mainActivity3 = fi0Var.u;
                    mainActivity3.k.post(mainActivity3.h6);
                }
                break;
        }
    }

    public /* synthetic */ ao(Object obj, Object obj2, int i, int i2) {
        this.d = i2;
        this.f = obj;
        this.g = obj2;
        this.e = i;
    }
}
