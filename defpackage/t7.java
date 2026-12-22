package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class t7 implements v7 {
    public final /* synthetic */ int d;
    public final float e;

    public t7(int i) {
        this.d = i;
        switch (i) {
            case 1:
                this.e = 0;
                break;
            case 2:
                this.e = 0;
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                this.e = 0;
                break;
            default:
                this.e = 0;
                break;
        }
    }

    @Override // defpackage.u7, defpackage.y7
    public final float a() {
        switch (this.d) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.e;
    }

    @Override // defpackage.u7
    public final void b(rn rnVar, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.d) {
            case 0:
                if (layoutDirection != LayoutDirection.d) {
                    z7.a(i, iArr, iArr2, true);
                } else {
                    z7.a(i, iArr, iArr2, false);
                }
                break;
            case 1:
                if (layoutDirection != LayoutDirection.d) {
                    z7.d(i, iArr, iArr2, true);
                } else {
                    z7.d(i, iArr, iArr2, false);
                }
                break;
            case 2:
                if (layoutDirection != LayoutDirection.d) {
                    z7.e(i, iArr, iArr2, true);
                } else {
                    z7.e(i, iArr, iArr2, false);
                }
                break;
            default:
                if (layoutDirection != LayoutDirection.d) {
                    z7.f(i, iArr, iArr2, true);
                } else {
                    z7.f(i, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // defpackage.y7
    public final void d(int i, ej0 ej0Var, int[] iArr, int[] iArr2) {
        switch (this.d) {
            case 0:
                z7.a(i, iArr, iArr2, false);
                break;
            case 1:
                z7.d(i, iArr, iArr2, false);
                break;
            case 2:
                z7.e(i, iArr, iArr2, false);
                break;
            default:
                z7.f(i, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
