package defpackage;

import android.hardware.camera2.CaptureResult;
import android.media.ImageReader;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.LiquidGlass$LiquidModeSwitcher;
import com.ellioxf.smoothcam.LiquidGlass$PhotoProgressView;
import com.ellioxf.smoothcam.LiquidGlass$ShutterButton;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ef0 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ MainActivity e;
    public final /* synthetic */ int f;

    public /* synthetic */ ef0(int i, MainActivity mainActivity, String str) {
        this.d = 3;
        this.e = mainActivity;
        this.f = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        float[] fArr;
        int i;
        boolean zI4;
        int i2 = 4;
        int i3 = 1;
        switch (this.d) {
            case 0:
                MainActivity mainActivity = this.e;
                int i4 = this.f;
                if (i4 == mainActivity.N3.get() && mainActivity.E4) {
                    byte b = (mainActivity.J8 || !mainActivity.t4 || mainActivity.E5 || mainActivity.B6 != null || mainActivity.C6 != null || mainActivity.T0() || mainActivity.K3) ? false : true;
                    byte b2 = (!mainActivity.u4 || mainActivity.J8 || mainActivity.E5 || mainActivity.B6 != null || mainActivity.C6 != null || mainActivity.T0() || mainActivity.K3) ? false : true;
                    if (mainActivity.B6 == null) {
                        Long l = mainActivity.C6;
                    }
                    if (mainActivity.G8 && !mainActivity.q2) {
                        boolean z = mainActivity.oa;
                    }
                    if (mainActivity.P2()) {
                        ImageReader imageReader = mainActivity.s;
                    }
                    if (!mainActivity.T0()) {
                        mainActivity.q1();
                    }
                    boolean z2 = fk0.a;
                    if (b2 == true) {
                        float[] fArr2 = mainActivity.L2 ? new float[]{0.0f, -1.0f, 0.0f} : new float[]{0.0f, 0.0f, -1.5f, 0.7f, 0.0f, 0.0f};
                        mainActivity.k.post(new qg0(mainActivity, i2));
                        mainActivity.l4(i4, 2, fArr2, 0, false, 20000L);
                    } else if (b != true) {
                        mainActivity.m3(new sf0(mainActivity, i3));
                    } else {
                        boolean z3 = mainActivity.v4;
                        o20 o20Var = p20.a;
                        int i5 = (o20Var == null || !o20Var.b()) ? 0 : o20Var.t;
                        if (z3 && !mainActivity.L2) {
                            fArr = i5 >= 5 ? new float[]{-2.4f, -1.2f, 0.0f, 0.8f, 1.6f} : new float[]{-2.2f, -0.9f, 0.0f, 1.1f};
                            i = 2;
                        } else {
                            float[] fArr3 = {-2.0f, 0.0f, 1.0f};
                            fArr = fArr3;
                            i = 1;
                        }
                        mainActivity.l4(i4, z3 ? 1 : 0, fArr, i, true, z3 ? 11500L : 8500L);
                    }
                } else {
                    mainActivity.F0(i4);
                }
                break;
            case 1:
                MainActivity mainActivity2 = this.e;
                LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher = mainActivity2.Oa;
                if (liquidGlass$LiquidModeSwitcher != null) {
                    int i6 = mainActivity2.N0;
                    int i7 = this.f;
                    if (i6 != i7) {
                        liquidGlass$LiquidModeSwitcher.g(i7, false);
                        mainActivity2.r2(i7);
                    }
                }
                break;
            case 2:
                CaptureResult.Key key = MainActivity.Gb;
                this.e.G1(this.f);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                MainActivity mainActivity3 = this.e;
                if (this.f == mainActivity3.N3.get() && !mainActivity3.isFinishing() && !mainActivity3.isDestroyed()) {
                    Handler handler = mainActivity3.k;
                    bf0 bf0Var = mainActivity3.T3;
                    handler.removeCallbacks(bf0Var);
                    handler.postDelayed(bf0Var, 24000L);
                    LiquidGlass$PhotoProgressView liquidGlass$PhotoProgressView = mainActivity3.S3;
                    if (liquidGlass$PhotoProgressView != null) {
                        liquidGlass$PhotoProgressView.setAccentColor(mainActivity3.d);
                        LiquidGlass$PhotoProgressView liquidGlass$PhotoProgressView2 = mainActivity3.S3;
                        liquidGlass$PhotoProgressView2.j = 0.14f;
                        liquidGlass$PhotoProgressView2.k = 0.1f;
                        liquidGlass$PhotoProgressView2.m = SystemClock.uptimeMillis();
                        liquidGlass$PhotoProgressView2.n = true;
                        liquidGlass$PhotoProgressView2.animate().cancel();
                        liquidGlass$PhotoProgressView2.setVisibility(0);
                        if (liquidGlass$PhotoProgressView2.getAlpha() < 0.05f) {
                            liquidGlass$PhotoProgressView2.setScaleX(0.84f);
                            liquidGlass$PhotoProgressView2.setScaleY(0.84f);
                        }
                        liquidGlass$PhotoProgressView2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(190L)).setInterpolator(ad0.g).start();
                        liquidGlass$PhotoProgressView2.invalidate();
                    }
                    LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher2 = mainActivity3.Oa;
                    if (liquidGlass$LiquidModeSwitcher2 != null) {
                        liquidGlass$LiquidModeSwitcher2.setEnabled(false);
                        mainActivity3.Oa.setAlpha(0.55f);
                    }
                    LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity3.Na;
                    if (liquidGlass$CircleIconButton != null) {
                        liquidGlass$CircleIconButton.setAlpha(0.45f);
                    }
                    LiquidGlass$ShutterButton liquidGlass$ShutterButton = mainActivity3.Ka;
                    if (liquidGlass$ShutterButton != null) {
                        liquidGlass$ShutterButton.setAlpha(0.65f);
                    }
                    break;
                }
                break;
            case 4:
                MainActivity mainActivity4 = this.e;
                if (this.f == mainActivity4.N3.get()) {
                    mainActivity4.k.removeCallbacks(mainActivity4.T3);
                    LiquidGlass$PhotoProgressView liquidGlass$PhotoProgressView3 = mainActivity4.S3;
                    if (liquidGlass$PhotoProgressView3 != null && (liquidGlass$PhotoProgressView3.n || liquidGlass$PhotoProgressView3.getVisibility() == 0)) {
                        liquidGlass$PhotoProgressView3.n = false;
                        liquidGlass$PhotoProgressView3.j = 1.0f;
                        liquidGlass$PhotoProgressView3.k = 1.0f;
                        liquidGlass$PhotoProgressView3.invalidate();
                        liquidGlass$PhotoProgressView3.animate().cancel();
                        liquidGlass$PhotoProgressView3.animate().alpha(0.0f).scaleX(0.86f).scaleY(0.86f).setStartDelay(55L).setDuration(ad0.a(170L)).withEndAction(new x1(17, liquidGlass$PhotoProgressView3)).start();
                    }
                    boolean z4 = mainActivity4.r2 || mainActivity4.eb;
                    LiquidGlass$LiquidModeSwitcher liquidGlass$LiquidModeSwitcher3 = mainActivity4.Oa;
                    if (liquidGlass$LiquidModeSwitcher3 != null) {
                        liquidGlass$LiquidModeSwitcher3.setEnabled(true ^ z4);
                        mainActivity4.Oa.setAlpha(z4 ? 0.45f : 1.0f);
                    }
                    LiquidGlass$CircleIconButton liquidGlass$CircleIconButton2 = mainActivity4.Na;
                    if (liquidGlass$CircleIconButton2 != null) {
                        liquidGlass$CircleIconButton2.setAlpha(1.0f);
                    }
                    LiquidGlass$ShutterButton liquidGlass$ShutterButton2 = mainActivity4.Ka;
                    if (liquidGlass$ShutterButton2 != null) {
                        liquidGlass$ShutterButton2.setAlpha(1.0f);
                    }
                    float f = mainActivity4.R3;
                    mainActivity4.R3 = -1.0f;
                    if (mainActivity4.E4 && !mainActivity4.isFinishing() && !mainActivity4.isDestroyed() && mainActivity4.n != null) {
                        if (f <= 0.0f || mainActivity4.q2 || mainActivity4.r2 || mainActivity4.H5 || mainActivity4.h2) {
                            zI4 = false;
                        } else {
                            zI4 = mainActivity4.I4(f);
                            if (!zI4) {
                                mainActivity4.m(MainActivity.R(f / mainActivity4.C(), mainActivity4.i2, mainActivity4.j2));
                            }
                        }
                        if (!zI4 && mainActivity4.L5 && mainActivity4.E5 && !mainActivity4.q2 && !mainActivity4.r2 && !mainActivity4.H5) {
                            mainActivity4.L5 = false;
                            mainActivity4.m4();
                            break;
                        }
                    }
                }
                break;
            default:
                MainActivity mainActivity5 = this.e;
                int i8 = this.f;
                if (mainActivity5.H5 && !mainActivity5.I5 && i8 == mainActivity5.N3.get()) {
                    Log.w("SmoothCam", "Live Photo still silent at 750ms, retrying alternate still template");
                    mainActivity5.k3 = true;
                    mainActivity5.Q0(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ef0(MainActivity mainActivity, int i, int i2) {
        this.d = i2;
        this.e = mainActivity;
        this.f = i;
    }
}
