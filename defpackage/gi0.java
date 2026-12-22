package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.SystemClock;
import android.view.TextureView;
import android.widget.TextView;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class gi0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;

    public /* synthetic */ gi0(MainActivity mainActivity, int i) {
        this.d = i;
        this.e = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        TextureView textureView;
        mu0 mu0Var;
        b2 b2Var;
        TextureView textureView2;
        Object value;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                if (mainActivity.S4) {
                    int i = mainActivity.R4;
                    if (i > 0) {
                        TextView textView = mainActivity.T4;
                        if (textView != null) {
                            textView.setText(String.valueOf(i));
                            mainActivity.T4.setVisibility(0);
                            mainActivity.T4.setScaleX(1.32f);
                            mainActivity.T4.setScaleY(1.32f);
                            mainActivity.T4.setAlpha(0.0f);
                            mainActivity.T4.animate().cancel();
                            mainActivity.T4.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ad0.a(260L)).setInterpolator(ad0.g).start();
                        }
                        mainActivity.R4--;
                        mainActivity.k.postDelayed(this, 1000L);
                    } else {
                        mainActivity.S4 = false;
                        TextView textView2 = mainActivity.T4;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                        mainActivity.K0();
                    }
                    break;
                }
                break;
            case 1:
                MainActivity mainActivity2 = this.e;
                mainActivity2.getClass();
                if (mainActivity2.E4) {
                    this.e.getClass();
                }
                this.e.getClass();
                break;
            case 2:
                if (this.e.E4) {
                    MainActivity mainActivity3 = this.e;
                    if (mainActivity3.E0 || mainActivity3.F0) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        if (!this.e.r2 && !this.e.y1() && !this.e.t1()) {
                            MainActivity mainActivity4 = this.e;
                            if (mainActivity4.S7 == 0 && !mainActivity4.E9 && !mainActivity4.X5 && !mainActivity4.o5) {
                                if (mainActivity4.Q0 != null && jUptimeMillis - mainActivity4.Y0 > 2600) {
                                    this.e.W();
                                }
                                MainActivity mainActivity5 = this.e;
                                if (mainActivity5.S0 != null && jUptimeMillis - mainActivity5.Z0 > 2400) {
                                    this.e.X();
                                }
                                if (!this.e.W0.get() && jUptimeMillis - this.e.a1 >= 420) {
                                    TextureView textureView3 = (this.e.E3 == null || (textureView = this.e.c7) == null || !textureView.isAvailable()) ? this.e.b7 : this.e.c7;
                                    if (textureView3 != null && textureView3.isAvailable() && textureView3.getWidth() > 64 && textureView3.getHeight() > 64) {
                                        int iMax = Math.max(180, Math.round((textureView3.getHeight() * 320.0f) / textureView3.getWidth()));
                                        try {
                                            Bitmap bitmap2 = this.e.X0;
                                            if (bitmap2 == null || bitmap2.isRecycled() || this.e.X0.getWidth() != 320 || this.e.X0.getHeight() != iMax) {
                                                Bitmap bitmap3 = this.e.X0;
                                                if (bitmap3 != null && !bitmap3.isRecycled()) {
                                                    this.e.X0.recycle();
                                                }
                                                this.e.X0 = Bitmap.createBitmap(320, iMax, Bitmap.Config.ARGB_8888);
                                            }
                                            bitmap = textureView3.getBitmap(this.e.X0);
                                        } catch (Throwable unused) {
                                            bitmap = null;
                                        }
                                        if (bitmap != null) {
                                            this.e.a1 = jUptimeMillis;
                                            this.e.W0.set(true);
                                            MainActivity mainActivity6 = this.e;
                                            final boolean z = mainActivity6.E0;
                                            final boolean z2 = mainActivity6.F0;
                                            final float left = textureView3.getLeft();
                                            final float top = textureView3.getTop();
                                            final float width = textureView3.getWidth();
                                            final float height = textureView3.getHeight();
                                            try {
                                                final Bitmap bitmap4 = bitmap;
                                                this.e.l.execute(new Runnable() { // from class: mi0
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Bitmap bitmap5 = bitmap4;
                                                        boolean z3 = z;
                                                        boolean z4 = z2;
                                                        final gi0 gi0Var = this.d;
                                                        MainActivity mainActivity7 = gi0Var.e;
                                                        q7 q7VarA = null;
                                                        try {
                                                            if (!bitmap5.isRecycled()) {
                                                                q7VarA = qg1.a(bitmap5, z3, z4);
                                                            }
                                                        } catch (Throwable unused2) {
                                                        }
                                                        mainActivity7.W0.set(false);
                                                        final q7 q7Var = q7VarA;
                                                        Handler handler = mainActivity7.k;
                                                        final float f = width;
                                                        final float f2 = height;
                                                        final float f3 = left;
                                                        final float f4 = top;
                                                        handler.post(new Runnable() { // from class: ni0
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                String str;
                                                                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel;
                                                                gi0 gi0Var2 = gi0Var;
                                                                q7 q7Var2 = q7Var;
                                                                float f5 = f3;
                                                                float f6 = f4;
                                                                float f7 = f;
                                                                float f8 = f2;
                                                                if (!gi0Var2.e.E4 || q7Var2 == null) {
                                                                    return;
                                                                }
                                                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                                                mw mwVar = (mw) q7Var2.e;
                                                                if (mwVar != null) {
                                                                    MainActivity mainActivity8 = gi0Var2.e;
                                                                    if (mainActivity8.E0) {
                                                                        mw mwVar2 = mainActivity8.Q0;
                                                                        boolean z5 = mwVar2 == null || !((String) mwVar.e).equals((String) mwVar2.e);
                                                                        MainActivity mainActivity9 = gi0Var2.e;
                                                                        mainActivity9.Q0 = (mw) q7Var2.e;
                                                                        mainActivity9.Y0 = jUptimeMillis2;
                                                                        if ("url".equals((String) ((mw) q7Var2.e).g)) {
                                                                            str = "🔗 ";
                                                                        } else {
                                                                            str = "wifi".equals((String) ((mw) q7Var2.e).g) ? "📶 " : "QR · ";
                                                                        }
                                                                        TextView textView3 = gi0Var2.e.P0;
                                                                        if (textView3 != null) {
                                                                            textView3.setText(str + ((String) ((mw) q7Var2.e).f));
                                                                        }
                                                                        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = gi0Var2.e.O0;
                                                                        if (liquidGlass$LiquidGlassPanel2 != null && liquidGlass$LiquidGlassPanel2.getVisibility() != 0) {
                                                                            MainActivity mainActivity10 = gi0Var2.e;
                                                                            ad0.c(mainActivity10.O0, true, ad0.f(mainActivity10, 10.0f));
                                                                        }
                                                                        if (z5 && (liquidGlass$LiquidGlassPanel = gi0Var2.e.O0) != null) {
                                                                            yh.m(liquidGlass$LiquidGlassPanel, 0);
                                                                        }
                                                                        hd0 hd0Var = gi0Var2.e.T0;
                                                                        if (hd0Var != null) {
                                                                            hd0Var.f = MainActivity.b((RectF) ((mw) q7Var2.e).h, f5, f6, f7, f8);
                                                                            hd0Var.invalidate();
                                                                            hd0 hd0Var2 = gi0Var2.e.T0;
                                                                            hd0Var2.h = null;
                                                                            hd0Var2.invalidate();
                                                                        }
                                                                        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = gi0Var2.e.R0;
                                                                        if (liquidGlass$LiquidGlassPanel3 == null || liquidGlass$LiquidGlassPanel3.getVisibility() != 0) {
                                                                            return;
                                                                        }
                                                                        MainActivity mainActivity11 = gi0Var2.e;
                                                                        ad0.c(mainActivity11.R0, false, ad0.f(mainActivity11, 8.0f));
                                                                        return;
                                                                    }
                                                                }
                                                                pg1 pg1Var = (pg1) q7Var2.f;
                                                                if (pg1Var != null) {
                                                                    MainActivity mainActivity12 = gi0Var2.e;
                                                                    if (mainActivity12.F0) {
                                                                        mainActivity12.S0 = pg1Var;
                                                                        mainActivity12.Z0 = jUptimeMillis2;
                                                                        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel4 = gi0Var2.e.R0;
                                                                        if (liquidGlass$LiquidGlassPanel4 != null && liquidGlass$LiquidGlassPanel4.getVisibility() != 0) {
                                                                            MainActivity mainActivity13 = gi0Var2.e;
                                                                            ad0.c(mainActivity13.R0, true, ad0.f(mainActivity13, 8.0f));
                                                                        }
                                                                        MainActivity mainActivity14 = gi0Var2.e;
                                                                        hd0 hd0Var3 = mainActivity14.T0;
                                                                        if (hd0Var3 == null || mainActivity14.Q0 != null) {
                                                                            return;
                                                                        }
                                                                        hd0Var3.h = MainActivity.b((RectF) ((pg1) q7Var2.f).a, f5, f6, f7, f8);
                                                                        hd0Var3.invalidate();
                                                                    }
                                                                }
                                                            }
                                                        });
                                                    }
                                                });
                                            } catch (RejectedExecutionException unused2) {
                                                this.e.W0.set(false);
                                            }
                                        }
                                    }
                                }
                                this.e.k.postDelayed(this, 450L);
                            }
                        }
                        MainActivity mainActivity7 = this.e;
                        if (mainActivity7.Q0 != null) {
                            mainActivity7.W();
                        }
                        MainActivity mainActivity8 = this.e;
                        if (mainActivity8.S0 != null) {
                            mainActivity8.X();
                        }
                        this.e.k.postDelayed(this, 650L);
                    }
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                if (this.e.r2) {
                    MainActivity mainActivity9 = this.e;
                    if (mainActivity9.G8 && mainActivity9.q2) {
                        MediaRecorder mediaRecorder = mainActivity9.H;
                        if (mediaRecorder != null && (mu0Var = this.e.sa) != null) {
                            try {
                                mu0Var.c(mediaRecorder.getMaxAmplitude());
                                break;
                            } catch (Exception unused3) {
                            }
                        }
                        this.e.k.postDelayed(this, 42L);
                        break;
                    }
                }
                break;
            case 4:
                MainActivity mainActivity10 = this.e;
                if (mainActivity10.Qa && mainActivity10.E4) {
                    MainActivity mainActivity11 = this.e;
                    if (!mainActivity11.q2 && (b2Var = mainActivity11.Xa) != null) {
                        long j = (mainActivity11.Ra || mainActivity11.Ta == 2) ? mainActivity11.L2 ? 200L : 115L : mainActivity11.L2 ? 520L : 320L;
                        if (b2Var.g && !b2Var.h && b2Var.f != null) {
                            if (SystemClock.uptimeMillis() - b2Var.i >= (b2Var.c ? 520L : 320L)) {
                                TextureView textureView4 = (this.e.E3 == null || (textureView2 = this.e.c7) == null || !textureView2.isAvailable()) ? this.e.b7 : this.e.c7;
                                if (textureView4 != null && textureView4.isAvailable()) {
                                    try {
                                        MainActivity mainActivity12 = this.e;
                                        boolean z3 = mainActivity12.Ra || mainActivity12.Ta == 2;
                                        int i2 = 128;
                                        int i3 = z3 ? 96 : 128;
                                        if (!z3) {
                                            i2 = 170;
                                        }
                                        Bitmap bitmap5 = textureView4.getBitmap(i3, i2);
                                        if (bitmap5 != null) {
                                            this.e.Xa.k(bitmap5);
                                        }
                                        break;
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                        }
                        this.e.k.postDelayed(this, j);
                        break;
                    }
                }
                break;
            default:
                if (this.e.r2) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MainActivity mainActivity13 = this.e;
                    long j2 = (jUptimeMillis2 - mainActivity13.s2) / 1000;
                    cd cdVar = mainActivity13.f;
                    int i4 = mainActivity13.X8;
                    p71 p71Var = cdVar.a;
                    do {
                        value = p71Var.getValue();
                    } while (!p71Var.i(value, bd.a((bd) value, null, null, false, 0.0f, 0.0f, 0.0f, true, j2 < 0 ? 0L : j2, i4 < 1 ? 1 : i4, null, null, null, 0.0f, 0.0f, false, 0, 0, false, false, false, 134215935)));
                    MainActivity mainActivity14 = this.e;
                    mainActivity14.u7.setText(vi1.r(mainActivity14.X8, j2, mainActivity14.W8));
                    this.e.k.postDelayed(this, 500L);
                    break;
                }
                break;
        }
    }
}
