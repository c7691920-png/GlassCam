package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Typeface;
import androidx.compose.ui.unit.LayoutDirection;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class w4 implements ew, wb1, an0, y7, tk0, t31, ol, u61, t30, ht0 {
    public final /* synthetic */ int d;

    public /* synthetic */ w4(int i, boolean z) {
        this.d = i;
    }

    public static final float b(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i = -(iBinarySearch + 1);
            int i2 = i - 1;
            if (i2 >= fArr.length - 1) {
                float f6 = fArr[fArr.length - 1];
                float f7 = fArr2[fArr.length - 1];
                if (f6 == 0.0f) {
                    return 0.0f;
                }
                return (f7 / f6) * f;
            }
            if (i2 == -1) {
                float f8 = fArr[0];
                f4 = fArr2[0];
                f5 = f8;
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                float f9 = fArr[i2];
                float f10 = fArr[i];
                f2 = fArr2[i2];
                f3 = f9;
                f4 = fArr2[i];
                f5 = f10;
            }
            fMax = fSignum * (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2);
        }
        return fMax;
    }

    public static Typeface f(String str, vw vwVar, int i) {
        if (tw.a(i, 0) && g60.p(vwVar, vw.f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), vwVar.d, tw.a(i, 1));
    }

    public static ac0 l(List list) {
        return new ac0(list, wk0.a(0.0f, 0.0f), wk0.a(0.0f, Float.POSITIVE_INFINITY), 0);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cx, s70] */
    @Override // defpackage.tk0
    public Object c(cv0 cv0Var) {
        return cv0Var.a.a();
    }

    @Override // defpackage.y7
    public void d(int i, ej0 ej0Var, int[] iArr, int[] iArr2) {
        switch (this.d) {
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                z7.c(i, iArr, iArr2, false);
                break;
            default:
                z7.b(iArr, iArr2, false);
                break;
        }
    }

    @Override // defpackage.ht0
    public Typeface e(vw vwVar, int i) {
        return f(null, vwVar, i);
    }

    @Override // defpackage.t31
    public oq0 g(long j, LayoutDirection layoutDirection, rn rnVar) {
        switch (this.d) {
            case 9:
                float fH = rnVar.h(fg.a);
                return new mq0(new vv0(0.0f, -fH, g41.d(j), g41.b(j) + fH));
            default:
                float fH2 = rnVar.h(fg.a);
                return new mq0(new vv0(-fH2, 0.0f, g41.d(j) + fH2, g41.b(j)));
        }
    }

    @Override // defpackage.ht0
    public Typeface h(s20 s20Var, vw vwVar, int i) {
        s20Var.getClass();
        return f("sans-serif", vwVar, i);
    }

    public int j() {
        switch (this.d) {
            case 25:
                return 16;
            default:
                return 8;
        }
    }

    public Signature[] k(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public String toString() {
        switch (this.d) {
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return "Arrangement#Bottom";
            case 4:
                return "Arrangement#Top";
            case 11:
                return "Empty";
            default:
                return super.toString();
        }
    }

    public w4(int i) {
        this.d = i;
        switch (i) {
            case 22:
                new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                new kr();
                d41 d41Var = new d41();
                d41Var.a = yi0.b;
                d41Var.b = yi0.c;
                d41Var.c = 0;
                break;
        }
    }
}
