package defpackage;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qy implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ GalleryActivity e;

    public /* synthetic */ qy(GalleryActivity galleryActivity, int i) {
        this.d = i;
        this.e = galleryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m00 m00Var;
        m00 m00Var2;
        LinearLayout linearLayout;
        GalleryActivity galleryActivity = this.e;
        switch (this.d) {
            case 0:
                galleryActivity.s0(!galleryActivity.Y2);
                break;
            case 1:
                if (galleryActivity.X && !galleryActivity.b0 && (m00Var = galleryActivity.L) != null) {
                    if (m00Var.w) {
                        m00Var.w = false;
                        m00Var.invalidate();
                    }
                    galleryActivity.c0(true);
                    break;
                }
                break;
            case 2:
                int[] iArr = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                if (galleryActivity.X && !galleryActivity.b0 && (m00Var2 = galleryActivity.L) != null) {
                    if (m00Var2.w) {
                        m00Var2.w = false;
                        m00Var2.invalidate();
                    }
                    galleryActivity.c0(true);
                    break;
                }
                break;
            case 4:
                galleryActivity.p0(!galleryActivity.I1);
                break;
            case 5:
                int[] iArr2 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 6:
                int[] iArr3 = GalleryActivity.f4;
                galleryActivity.u();
                break;
            case 7:
                int[] iArr4 = GalleryActivity.f4;
                if (!galleryActivity.isFinishing() && !galleryActivity.isDestroyed()) {
                    galleryActivity.L0();
                    galleryActivity.O0();
                    galleryActivity.e();
                    if (galleryActivity.l) {
                        galleryActivity.Y(false);
                        galleryActivity.X();
                        if (galleryActivity.H3) {
                            galleryActivity.W();
                        }
                        if (galleryActivity.s3) {
                            galleryActivity.a0();
                        }
                    }
                    a00 a00Var = galleryActivity.S2;
                    if (a00Var != null) {
                        a00Var.g();
                    }
                    a00 a00Var2 = galleryActivity.T2;
                    if (a00Var2 != null) {
                        a00Var2.g();
                    }
                    if (!galleryActivity.l) {
                        galleryActivity.c0(true);
                    } else {
                        galleryActivity.g0(true);
                    }
                    break;
                }
                break;
            case 8:
                int[] iArr5 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
            case 9:
                int[] iArr6 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 10:
                int[] iArr7 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
            case 11:
                int[] iArr8 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 12:
                int[] iArr9 = GalleryActivity.f4;
                galleryActivity.g0(false);
                break;
            case 13:
                int[] iArr10 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 14:
                int[] iArr11 = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 15:
                galleryActivity.j2.setVisibility(8);
                break;
            case 16:
                if (galleryActivity.e2 && (linearLayout = galleryActivity.b1) != null) {
                    linearLayout.setVisibility(4);
                    break;
                }
                break;
            case 17:
                galleryActivity.J1.setVisibility(8);
                break;
            case 18:
                galleryActivity.w0.setVisibility(galleryActivity.A ? 4 : 0);
                if (!galleryActivity.A) {
                    galleryActivity.c0(true);
                }
                break;
            case 19:
                galleryActivity.b1.setVisibility(galleryActivity.A ? 4 : 0);
                if (!galleryActivity.A) {
                    galleryActivity.c0(true);
                }
                break;
            case 20:
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = galleryActivity.S0;
                if (liquidGlass$LiquidGlassPanel != null) {
                    liquidGlass$LiquidGlassPanel.setVisibility(galleryActivity.A ? 4 : 0);
                }
                break;
            case 21:
                int[] iArr12 = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 22:
                int[] iArr13 = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 23:
                int[] iArr14 = GalleryActivity.f4;
                galleryActivity.c0(true);
                break;
            case 24:
                a00 a00Var3 = galleryActivity.S2;
                if (a00Var3 != null) {
                    a00Var3.g();
                }
                galleryActivity.g0(true);
                break;
            case 25:
                int[] iArr15 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 26:
                int[] iArr16 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 27:
                int[] iArr17 = GalleryActivity.f4;
                galleryActivity.g0(true);
                break;
            case 28:
                int[] iArr18 = GalleryActivity.f4;
                galleryActivity.g0(true);
                EditText editText = galleryActivity.p3;
                if (editText != null && galleryActivity.s3) {
                    editText.requestFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) galleryActivity.getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(galleryActivity.p3, 1);
                    }
                    break;
                }
                break;
            default:
                galleryActivity.h3.setVisibility(8);
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = galleryActivity.o3;
                if (liquidGlass$LiquidGlassPanel2 != null) {
                    liquidGlass$LiquidGlassPanel2.setScaleX(1.0f);
                    galleryActivity.o3.setScaleY(1.0f);
                    galleryActivity.o3.setTranslationX(0.0f);
                    galleryActivity.o3.setAlpha(1.0f);
                }
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = galleryActivity.r3;
                if (liquidGlass$LiquidGlassPanel3 != null) {
                    liquidGlass$LiquidGlassPanel3.setScaleX(1.0f);
                    galleryActivity.r3.setScaleY(1.0f);
                    galleryActivity.r3.setAlpha(1.0f);
                }
                galleryActivity.g0(true);
                break;
        }
    }
}
