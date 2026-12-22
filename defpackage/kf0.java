package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$CamIconView;
import com.ellioxf.smoothcam.LiquidGlass$CameraOverlayView;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.LiquidGlass$GlassButton;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kf0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ kf0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pi0 pi0VarX3;
        LiquidGlass$CamIconView liquidGlass$CamIconView;
        final Bitmap bitmap;
        TextureView textureView;
        int i = 0;
        int i2 = 1;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = this.b;
                boolean z = !mainActivity.A2;
                mainActivity.A2 = z;
                mainActivity.v9.setActiveStyle(z, mainActivity.d);
                mainActivity.r();
                break;
            case 1:
                MainActivity mainActivity2 = this.b;
                if (mainActivity2.G8 && !mainActivity2.y1()) {
                    mainActivity2.H8 = !mainActivity2.H8;
                    mainActivity2.W4();
                    mainActivity2.U3(mainActivity2.H8);
                    mainActivity2.V4();
                    mainActivity2.g4(mainActivity2.H8 ? "PRO VIDEO" : "PRO PHOTO", true, 900L);
                    break;
                }
                break;
            case 2:
                CaptureResult.Key key = MainActivity.Gb;
                MainActivity mainActivity3 = this.b;
                mainActivity3.getClass();
                yh.m(view, 0);
                mainActivity3.C3(true);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key2 = MainActivity.Gb;
                MainActivity mainActivity4 = this.b;
                if (!mainActivity4.y1()) {
                    if (mainActivity4.S7 == 0) {
                        mainActivity4.y2(1);
                    } else {
                        mainActivity4.m1();
                    }
                    break;
                }
                break;
            case 4:
                CaptureResult.Key key3 = MainActivity.Gb;
                this.b.A4(view);
                break;
            case 5:
                MainActivity mainActivity5 = this.b;
                if (mainActivity5.Qa && !mainActivity5.q2) {
                    mainActivity5.Ra = false;
                    mainActivity5.Sa = false;
                    mainActivity5.Ua = SystemClock.uptimeMillis();
                    mainActivity5.Va = 0L;
                    mainActivity5.Wa = 0;
                    if (mainActivity5.k2 > 1.05f) {
                        mainActivity5.m(MainActivity.R(1.0f, mainActivity5.i2, mainActivity5.j2));
                    }
                    LiquidGlass$CameraOverlayView liquidGlass$CameraOverlayView = mainActivity5.h7;
                    if (liquidGlass$CameraOverlayView != null) {
                        liquidGlass$CameraOverlayView.setAiComposeStage(1);
                    }
                    mainActivity5.A3(1, null);
                    b2 b2Var = mainActivity5.Xa;
                    if (b2Var != null) {
                        b2Var.j();
                        mainActivity5.Xa.i();
                    }
                    Handler handler = mainActivity5.k;
                    gi0 gi0Var = mainActivity5.db;
                    handler.removeCallbacks(gi0Var);
                    handler.postDelayed(gi0Var, 150L);
                    break;
                }
                break;
            case 6:
                CaptureResult.Key key4 = MainActivity.Gb;
                this.b.y2(6);
                break;
            case 7:
                CaptureResult.Key key5 = MainActivity.Gb;
                this.b.z3(false);
                break;
            case 8:
                MainActivity mainActivity6 = this.b;
                CaptureResult.Key key6 = MainActivity.Gb;
                mainActivity6.getClass();
                try {
                    try {
                        Intent intent = new Intent(mainActivity6, (Class<?>) GalleryActivity.class);
                        if (mainActivity6.N != null) {
                            intent.putExtra("initial_uri", mainActivity6.N.toString());
                            intent.putExtra("initial_mime", mainActivity6.O);
                        }
                        mainActivity6.startActivity(intent);
                    } catch (Exception unused) {
                        Toast.makeText(mainActivity6, "No Gallery app found", 0).show();
                        return;
                    }
                } catch (Exception unused2) {
                    if (mainActivity6.N == null || !"content".equalsIgnoreCase(mainActivity6.N.getScheme())) {
                        mainActivity6.startActivity(new Intent("android.intent.action.VIEW", "video/mp4".equals(mainActivity6.O) ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
                        return;
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setDataAndType(mainActivity6.N, mainActivity6.O);
                    intent2.addFlags(1);
                    mainActivity6.startActivity(intent2);
                    return;
                }
                break;
            case 9:
                CaptureResult.Key key7 = MainActivity.Gb;
                MainActivity mainActivity7 = this.b;
                if (!mainActivity7.y1() && mainActivity7.d0 != null) {
                    mainActivity7.E2.c();
                    LiquidGlass$CameraOverlayView liquidGlass$CameraOverlayView2 = mainActivity7.h7;
                    if (liquidGlass$CameraOverlayView2 != null) {
                        liquidGlass$CameraOverlayView2.a();
                    }
                    LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity7.Na;
                    if (liquidGlass$CircleIconButton != null && (liquidGlass$CamIconView = liquidGlass$CircleIconButton.G) != null) {
                        liquidGlass$CamIconView.animate().cancel();
                        mainActivity7.Na.G.animate().rotationBy(180.0f).setDuration(ad0.a(420L)).setInterpolator(ad0.h).start();
                    }
                    mainActivity7.U();
                    mainActivity7.h4();
                    mainActivity7.h2 = !mainActivity7.h2;
                    mainActivity7.m1();
                    if (!mainActivity7.h2 && (pi0VarX3 = mainActivity7.x3()) != null) {
                        mainActivity7.W = pi0VarX3;
                        mainActivity7.x0(pi0VarX3);
                        mainActivity7.t();
                    }
                    mainActivity7.w2(mainActivity7.h2 ? mainActivity7.d0 : mainActivity7.W);
                    break;
                }
                break;
            case 10:
                CaptureResult.Key key8 = MainActivity.Gb;
                this.b.E3(false);
                break;
            case 11:
                CaptureResult.Key key9 = MainActivity.Gb;
                MainActivity mainActivity8 = this.b;
                mainActivity8.getClass();
                yh.m(view, 1);
                if (!mainActivity8.z1()) {
                    mainActivity8.F3(1);
                } else {
                    mainActivity8.F3(mainActivity8.y9 != 1 ? 1 : 0);
                }
                break;
            case 12:
                CaptureResult.Key key10 = MainActivity.Gb;
                MainActivity mainActivity9 = this.b;
                mainActivity9.getClass();
                yh.m(view, 1);
                mainActivity9.F3(mainActivity9.y9 == 2 ? 0 : 2);
                break;
            case 13:
                CaptureResult.Key key11 = MainActivity.Gb;
                MainActivity mainActivity10 = this.b;
                if (!mainActivity10.y1()) {
                    mainActivity10.y2(9);
                }
                break;
            case 14:
                CaptureResult.Key key12 = MainActivity.Gb;
                this.b.y2(17);
                break;
            case 15:
                CaptureResult.Key key13 = MainActivity.Gb;
                this.b.y2(17);
                break;
            case 16:
                CaptureResult.Key key14 = MainActivity.Gb;
                MainActivity mainActivity11 = this.b;
                mainActivity11.getClass();
                yh.m(view, 0);
                mainActivity11.C3(false);
                break;
            case 17:
                CaptureResult.Key key15 = MainActivity.Gb;
                this.b.A4(view);
                break;
            case 18:
                CaptureResult.Key key16 = MainActivity.Gb;
                MainActivity mainActivity12 = this.b;
                mainActivity12.D3(false);
                mainActivity12.y2(17);
                break;
            case 19:
                CaptureResult.Key key17 = MainActivity.Gb;
                MainActivity mainActivity13 = this.b;
                mainActivity13.getClass();
                yh.m(view, 0);
                boolean z2 = !mainActivity13.A2;
                mainActivity13.A2 = z2;
                mainActivity13.d9.setActiveStyle(z2, mainActivity13.d);
                LiquidGlass$GlassButton liquidGlass$GlassButton = mainActivity13.v9;
                if (liquidGlass$GlassButton != null) {
                    liquidGlass$GlassButton.setActiveStyle(mainActivity13.A2, mainActivity13.d);
                }
                mainActivity13.r();
                break;
            case 20:
                CaptureResult.Key key18 = MainActivity.Gb;
                MainActivity mainActivity14 = this.b;
                if (!mainActivity14.y1()) {
                    yh.m(view, 0);
                    mainActivity14.D3(!mainActivity14.g9);
                    break;
                }
                break;
            case 21:
                MainActivity mainActivity15 = this.b;
                if (!mainActivity15.h2 && !mainActivity15.r2 && !mainActivity15.y1()) {
                    mainActivity15.M3(!mainActivity15.S1);
                    break;
                }
                break;
            case 22:
                MainActivity mainActivity16 = this.b;
                pg1 pg1Var = mainActivity16.S0;
                TextureView textureView2 = (mainActivity16.E3 == null || (textureView = mainActivity16.c7) == null || !textureView.isAvailable()) ? mainActivity16.b7 : mainActivity16.c7;
                if (textureView2 != null && textureView2.isAvailable()) {
                    yh.m(mainActivity16.R0, 0);
                    try {
                        int iMin = Math.min(960, Math.max(320, textureView2.getWidth()));
                        bitmap = textureView2.getBitmap(iMin, Math.max(240, Math.round((textureView2.getHeight() * iMin) / Math.max(1, textureView2.getWidth()))));
                    } catch (Exception unused3) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        if (pg1Var != null) {
                            int iE = z1.e(((RectF) pg1Var.a).left, bitmap.getWidth(), 0);
                            int iE2 = z1.e(((RectF) pg1Var.a).top, bitmap.getHeight(), 0);
                            try {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iE, iE2, z1.f(((RectF) pg1Var.a).width(), bitmap.getWidth(), bitmap.getWidth() - iE, 32), z1.f(((RectF) pg1Var.a).height(), bitmap.getHeight(), bitmap.getHeight() - iE2, 32));
                                if (bitmapCreateBitmap != bitmap) {
                                    bitmap.recycle();
                                }
                                bitmap = bitmapCreateBitmap;
                                break;
                            } catch (Exception unused4) {
                            }
                        }
                        final boolean[] zArr = {false};
                        ImageView imageView = new ImageView(mainActivity16);
                        imageView.setImageBitmap(bitmap);
                        imageView.setAdjustViewBounds(true);
                        imageView.setPadding(ad0.f(mainActivity16, 16.0f), ad0.f(mainActivity16, 12.0f), ad0.f(mainActivity16, 16.0f), ad0.f(mainActivity16, 8.0f));
                        new AlertDialog.Builder(mainActivity16).setTitle("Live Text Detected").setView(imageView).setPositiveButton("Share / Lens", new ey(mainActivity16, zArr, bitmap, 2)).setNegativeButton(r7.c("cancel"), (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fg0
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                Bitmap bitmap2 = bitmap;
                                CaptureResult.Key key19 = MainActivity.Gb;
                                if (zArr[0]) {
                                    return;
                                }
                                try {
                                    if (bitmap2.isRecycled()) {
                                        return;
                                    }
                                    bitmap2.recycle();
                                } catch (Exception unused5) {
                                }
                            }
                        }).show();
                        break;
                    }
                    break;
                }
                break;
            case 23:
                MainActivity mainActivity17 = this.b;
                mw mwVar = mainActivity17.Q0;
                if (mwVar != null) {
                    yh.m(mainActivity17.O0, 0);
                    boolean zEquals = "url".equals((String) mwVar.g);
                    String str = (String) mwVar.e;
                    if (zEquals) {
                        try {
                            mainActivity17.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            break;
                        } catch (Exception unused5) {
                        }
                    }
                    new AlertDialog.Builder(mainActivity17).setTitle("QR Code").setMessage(str).setPositiveButton("Copy", new bg0(i, mainActivity17, str)).setNeutralButton("Share", new bg0(i2, mainActivity17, str)).setNegativeButton(r7.c("cancel"), (DialogInterface.OnClickListener) null).show();
                    break;
                }
                break;
            case 24:
                CaptureResult.Key key19 = MainActivity.Gb;
                this.b.t0();
                break;
            case 25:
                CaptureResult.Key key20 = MainActivity.Gb;
                this.b.L3(0);
                break;
            case 26:
                CaptureResult.Key key21 = MainActivity.Gb;
                this.b.L3(1);
                break;
            case 27:
                CaptureResult.Key key22 = MainActivity.Gb;
                this.b.L3(2);
                break;
            case 28:
                CaptureResult.Key key23 = MainActivity.Gb;
                this.b.G2();
                break;
            default:
                CaptureResult.Key key24 = MainActivity.Gb;
                this.b.y2(1);
                break;
        }
    }
}
