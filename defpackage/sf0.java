package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.TextureView;
import android.view.View;
import android.widget.Toast;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sf0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ sf0(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x02e4  */
    @Override // java.lang.Runnable
    public final void run() {
        LiquidGlass$CircleIconButton liquidGlass$CircleIconButton;
        ui1 ui1Var;
        r61 r61Var;
        Uri uriWithAppendedId = null;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = false;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                CaptureResult.Key key = MainActivity.Gb;
                mainActivity.getClass();
                try {
                    String[] strArr = {"_id", "date_added"};
                    long j = -1;
                    try {
                        ContentResolver contentResolver = mainActivity.getContentResolver();
                        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, "date_added DESC");
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(0));
                                    j = cursorQuery.getLong(1);
                                }
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        ContentResolver contentResolver2 = mainActivity.getContentResolver();
                        Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        Cursor cursorQuery2 = contentResolver2.query(uri2, strArr, null, null, "date_added DESC");
                        if (cursorQuery2 != null) {
                            try {
                                if (cursorQuery2.moveToFirst() && cursorQuery2.getLong(1) > j) {
                                    uriWithAppendedId = ContentUris.withAppendedId(uri2, cursorQuery2.getLong(0));
                                } else {
                                    z = false;
                                }
                            } catch (Throwable th3) {
                                try {
                                    cursorQuery2.close();
                                    break;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        } else {
                            z = false;
                        }
                        if (cursorQuery2 != null) {
                            try {
                                cursorQuery2.close();
                            } catch (Exception unused2) {
                                z3 = z;
                                z = z3;
                            }
                        }
                        break;
                    } catch (Exception unused3) {
                    }
                    if (uriWithAppendedId != null) {
                        mainActivity.N = uriWithAppendedId;
                        mainActivity.O = z ? "video/mp4" : "image/jpeg";
                        Bitmap bitmapV = yh.v(mainActivity, uriWithAppendedId, z, NativeBridge.FRAME_META_BYTES);
                        if (bitmapV != null) {
                            mainActivity.I3(bitmapV);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception unused4) {
                    return;
                }
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                this.e.Q0(true);
                return;
            case 2:
                this.e.a7.D = false;
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                MainActivity mainActivity2 = this.e;
                mainActivity2.v2 = 2;
                mainActivity2.q3();
                mainActivity2.L4();
                mainActivity2.e3();
                mainActivity2.m4();
                mainActivity2.X2(false);
                return;
            case 4:
                MainActivity mainActivity3 = this.e;
                CaptureResult.Key key3 = MainActivity.Gb;
                mainActivity3.Y(true);
                mainActivity3.h3();
                mainActivity3.f3();
                if (mainActivity3.r != null) {
                    try {
                        mainActivity3.r.close();
                        break;
                    } catch (Exception unused5) {
                    }
                    mainActivity3.r = null;
                }
                mainActivity3.b0();
                try {
                    mainActivity3.O5.shutdown();
                    break;
                } catch (Exception unused6) {
                }
                try {
                    mainActivity3.l.shutdown();
                    return;
                } catch (Exception unused7) {
                    return;
                }
            case 5:
                CaptureResult.Key key4 = MainActivity.Gb;
                this.e.V4();
                return;
            case 6:
                MainActivity mainActivity4 = this.e;
                mainActivity4.Na.setVisibility(mainActivity4.d0 != null ? 0 : 4);
                return;
            case 7:
                MainActivity mainActivity5 = this.e;
                if (!mainActivity5.X5 || (liquidGlass$CircleIconButton = mainActivity5.La) == null) {
                    return;
                }
                liquidGlass$CircleIconButton.setVisibility(4);
                return;
            case 8:
                MainActivity mainActivity6 = this.e;
                if (!mainActivity6.p3 || mainActivity6.Z2) {
                    return;
                }
                mainActivity6.c3 = true;
                return;
            case 9:
                CaptureResult.Key key5 = MainActivity.Gb;
                MainActivity mainActivity7 = this.e;
                mainActivity7.getClass();
                Toast.makeText(mainActivity7, "Processing slow-mo…", 0).show();
                return;
            case 10:
                CaptureResult.Key key6 = MainActivity.Gb;
                MainActivity mainActivity8 = this.e;
                mainActivity8.getClass();
                Toast.makeText(mainActivity8, "Recording too short", 0).show();
                return;
            case 11:
                CaptureResult.Key key7 = MainActivity.Gb;
                this.e.x4();
                return;
            case 12:
                MainActivity mainActivity9 = this.e;
                mainActivity9.m0(mainActivity9.b7.getWidth(), mainActivity9.b7.getHeight());
                return;
            case 13:
                MainActivity mainActivity10 = this.e;
                if (!mainActivity10.X5 || (ui1Var = mainActivity10.Fa) == null) {
                    return;
                }
                ui1Var.setVisibility(4);
                return;
            case 14:
                MainActivity mainActivity11 = this.e;
                mainActivity11.i3 = false;
                mainActivity11.k.post(new bf0(mainActivity11, 29));
                mainActivity11.G3(false);
                mainActivity11.p3 = false;
                return;
            case 15:
                MainActivity mainActivity12 = this.e;
                if (mainActivity12.p3) {
                    mainActivity12.i3 = true;
                    return;
                }
                return;
            case 16:
                CaptureResult.Key key8 = MainActivity.Gb;
                this.e.b3();
                return;
            case 17:
                CaptureResult.Key key9 = MainActivity.Gb;
                this.e.Q0(false);
                return;
            case 18:
                View view = this.e.P8;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            case 19:
                this.e.a7.D = false;
                return;
            case 20:
                MainActivity mainActivity13 = this.e;
                mainActivity13.b7.setAlpha(1.0f);
                mainActivity13.b7.invalidate();
                TextureView textureView = mainActivity13.c7;
                if (textureView != null) {
                    textureView.setAlpha(0.0f);
                    mainActivity13.c7.setClickable(false);
                }
                mainActivity13.a7.l = mainActivity13.b7;
                return;
            case 21:
                MainActivity mainActivity14 = this.e;
                CaptureResult.Key key10 = MainActivity.Gb;
                mainActivity14.getClass();
                try {
                    if (mainActivity14.E4 && !mainActivity14.isFinishing() && !mainActivity14.isDestroyed()) {
                        mu0 mu0Var = mainActivity14.sa;
                        if (mu0Var != null) {
                            mu0Var.f();
                        }
                        if (mainActivity14.H == null) {
                            mainActivity14.j1 = false;
                            if (mainActivity14.E4 && mainActivity14.q2) {
                                mainActivity14.m4();
                                return;
                            }
                            return;
                        }
                        if (mainActivity14.E3 != null && mainActivity14.E3.N && (r61Var = mainActivity14.F3) != null) {
                            sv0 sv0Var = mainActivity14.E3;
                            float fMax = sv0Var.e / (Math.max(1.0f, sv0Var.O0 * sv0Var.P0) * 2.0f);
                            sv0 sv0Var2 = mainActivity14.E3;
                            r61Var.D(fMax, sv0Var2.f / (Math.max(1.0f, sv0Var2.O0 * sv0Var2.P0) * 2.0f), mainActivity14.u2);
                        }
                        mainActivity14.H.start();
                        mainActivity14.J = true;
                        if (mainActivity14.E3 != null) {
                            mainActivity14.E3.D();
                            if (MainActivity.w1(mainActivity14.q)) {
                                mainActivity14.O2();
                            }
                        } else {
                            mainActivity14.o4(true);
                        }
                        mainActivity14.k.post(new bf0(mainActivity14, 27));
                        return;
                    }
                    mainActivity14.j1 = false;
                    return;
                } catch (Exception e) {
                    mainActivity14.j1 = false;
                    mainActivity14.J = false;
                    mainActivity14.h3();
                    mainActivity14.k.post(new qf0(mainActivity14, e, z2 ? 1 : 0));
                    if (mainActivity14.E4 && mainActivity14.q2) {
                        mainActivity14.m4();
                        return;
                    }
                    return;
                }
            case 22:
                CaptureResult.Key key11 = MainActivity.Gb;
                MainActivity mainActivity15 = this.e;
                mainActivity15.getClass();
                Toast.makeText(mainActivity15, r7.c("live_stab_nogyro"), 0).show();
                return;
            case 23:
                MainActivity mainActivity16 = this.e;
                mainActivity16.b7.setAlpha(1.0f);
                mainActivity16.b7.invalidate();
                TextureView textureView2 = mainActivity16.c7;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    mainActivity16.c7.setClickable(false);
                }
                mainActivity16.a7.l = mainActivity16.b7;
                return;
            case 24:
                jc0 jc0Var = this.e.a7;
                if (jc0Var != null) {
                    jc0Var.D = false;
                    return;
                }
                return;
            case 25:
                this.e.a7.D = false;
                return;
            case 26:
                CaptureResult.Key key12 = MainActivity.Gb;
                this.e.c3();
                return;
            case 27:
                MainActivity mainActivity17 = this.e;
                mainActivity17.m0(mainActivity17.b7.getWidth(), mainActivity17.b7.getHeight());
                return;
            case 28:
                CaptureResult.Key key13 = MainActivity.Gb;
                MainActivity mainActivity18 = this.e;
                mainActivity18.getClass();
                Toast.makeText(mainActivity18, r7.c("lut_nopipe"), 1).show();
                return;
            default:
                CaptureResult.Key key14 = MainActivity.Gb;
                MainActivity mainActivity19 = this.e;
                mainActivity19.getClass();
                Toast.makeText(mainActivity19, "Live Photo belum siap, foto disimpan biasa", 0).show();
                return;
        }
    }
}
