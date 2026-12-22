package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public abstract class m7 {
    public static final yg a(Bitmap bitmap) {
        yg ygVarB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (ygVarB = bh.b(colorSpace)) == null) ? dh.c : ygVarB;
    }

    public static final Bitmap b(int i, int i2, int i3, boolean z, yg ygVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i, i2, wi0.g0(i3), z, bh.a(ygVar));
    }
}
