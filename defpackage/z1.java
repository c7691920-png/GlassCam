package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ellioxf.smoothcam.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class z1 {
    public static float A(float f, float f2, float f3, float f4) {
        return (f * f2 * f3) + f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return ((f / f2) * f3) + f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static float b(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) - f3) * f4) + f5;
    }

    public static float c(float f, float f2, float f3, float f4, Paint paint) {
        paint.setStrokeWidth(f * f2);
        return f3 * f4;
    }

    public static int d(float f, float f2, float f3) {
        return Math.round((f * f2) + f3);
    }

    public static int e(float f, float f2, int i) {
        return Math.max(i, Math.round(f * f2));
    }

    public static int f(float f, float f2, int i, int i2) {
        return Math.max(i2, Math.min(i, Math.round(f * f2)));
    }

    public static int g(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int h(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static Paint i(int i, int i2) {
        Paint paint = new Paint(i);
        paint.setColor(i2);
        return paint;
    }

    public static GradientDrawable j(TextView textView, int i, int i2, int i3, int i4) {
        textView.setPadding(i, i2, i3, i4);
        return new GradientDrawable();
    }

    public static LinearLayout k(MainActivity mainActivity, int i, int i2) {
        LinearLayout linearLayout = new LinearLayout(mainActivity);
        linearLayout.setOrientation(i);
        linearLayout.setGravity(i2);
        return linearLayout;
    }

    public static String l(String str, int i) {
        return str + i;
    }

    public static String m(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String n(String str, int i, String str2, int i2) {
        return str + i + str2 + i2;
    }

    public static String o(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder q(String str, String str2) {
        g60.u(str, str2);
        return new StringBuilder();
    }

    public static void r(int i, int i2, int i3, int i4, int i5) {
        g60.c(i);
        g60.c(i2);
        g60.c(i3);
        g60.c(i4);
        g60.c(i5);
    }

    public static void s(int i, sj sjVar, int i2, u3 u3Var) {
        sjVar.d0(Integer.valueOf(i));
        sjVar.b(Integer.valueOf(i2), u3Var);
    }

    public static void t(long j, ViewPropertyAnimator viewPropertyAnimator) {
        viewPropertyAnimator.setDuration(ad0.a(j)).start();
    }

    public static void u(long j, StringBuilder sb, String str) {
        sb.append((Object) sg.i(j));
        sb.append(str);
    }

    public static /* synthetic */ void v(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void w(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static float x(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static void y(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        k2.A(sb.toString());
        throw null;
    }

    public static float z(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) * f3);
    }
}
