package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.graphics.Path$Direction;

/* JADX INFO: loaded from: classes.dex */
public interface tr0 {
    static void a(tr0 tr0Var, my0 my0Var) {
        Path.Direction direction;
        Path$Direction path$Direction = Path$Direction.d;
        h5 h5Var = (h5) tr0Var;
        if (h5Var.b == null) {
            h5Var.b = new RectF();
        }
        RectF rectF = h5Var.b;
        g60.s(rectF);
        float f = my0Var.d;
        rectF.set(my0Var.a, my0Var.b, my0Var.c, f);
        if (h5Var.c == null) {
            h5Var.c = new float[8];
        }
        float[] fArr = h5Var.c;
        g60.s(fArr);
        long j = my0Var.e;
        fArr[0] = ll.b(j);
        fArr[1] = ll.c(j);
        long j2 = my0Var.f;
        fArr[2] = ll.b(j2);
        fArr[3] = ll.c(j2);
        long j3 = my0Var.g;
        fArr[4] = ll.b(j3);
        fArr[5] = ll.c(j3);
        long j4 = my0Var.h;
        fArr[6] = ll.b(j4);
        fArr[7] = ll.c(j4);
        RectF rectF2 = h5Var.b;
        g60.s(rectF2);
        float[] fArr2 = h5Var.c;
        g60.s(fArr2);
        int iOrdinal = path$Direction.ordinal();
        if (iOrdinal == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (iOrdinal != 1) {
                throw new ei();
            }
            direction = Path.Direction.CW;
        }
        h5Var.a.addRoundRect(rectF2, fArr2, direction);
    }

    static void b(tr0 tr0Var, vv0 vv0Var) {
        Path.Direction direction;
        Path$Direction path$Direction = Path$Direction.d;
        h5 h5Var = (h5) tr0Var;
        float f = vv0Var.a;
        if (!Float.isNaN(f)) {
            float f2 = vv0Var.b;
            if (!Float.isNaN(f2)) {
                float f3 = vv0Var.c;
                if (!Float.isNaN(f3)) {
                    float f4 = vv0Var.d;
                    if (!Float.isNaN(f4)) {
                        if (h5Var.b == null) {
                            h5Var.b = new RectF();
                        }
                        RectF rectF = h5Var.b;
                        g60.s(rectF);
                        rectF.set(f, f2, f3, f4);
                        RectF rectF2 = h5Var.b;
                        g60.s(rectF2);
                        int iOrdinal = path$Direction.ordinal();
                        if (iOrdinal == 0) {
                            direction = Path.Direction.CCW;
                        } else {
                            if (iOrdinal != 1) {
                                throw new ei();
                            }
                            direction = Path.Direction.CW;
                        }
                        h5Var.a.addRect(rectF2, direction);
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }
}
