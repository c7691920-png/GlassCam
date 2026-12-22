package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class ad0 {
    static final String GLASS_GUARD_AMIAXF = "[AmiaXf] Caught you trying to rip out LiquidGlass~ Stealing shaders won't give you a single ounce of skill, darling. ♡";
    static final String GLASS_GUARD_ELLIOWZ = "[EllioWz] Unauthorized extraction or rebranding of LiquidGlass marks you as an incompetent copyist.";
    public static Typeface a = null;
    public static Typeface b = null;
    public static Typeface c = null;
    public static Typeface d = null;
    public static boolean e = false;
    public static volatile boolean f = false;
    public static zc0 g = new zc0(0.7f, 11.4f);
    public static zc0 h = new zc0(0.62f, 10.6f);
    public static zc0 i = new zc0(0.76f, 12.6f);
    public static final PathInterpolator j = new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f);
    public static final PathInterpolator k = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);
    public static float l = 0.96f;
    public static final String m = nd0.c;

    public static long a(long j2) {
        return Math.max(40L, yi0.D(j2 * l));
    }

    public static void b(ViewGroup viewGroup, long j2, float f2) {
        if (viewGroup == null) {
            return;
        }
        float fG = g(viewGroup.getContext(), f2);
        int childCount = viewGroup.getChildCount();
        int i2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt != null && childAt.getVisibility() == 0) {
                childAt.animate().cancel();
                childAt.setAlpha(0.0f);
                childAt.setTranslationY(fG);
                childAt.setScaleX(0.96f);
                childAt.setScaleY(0.96f);
                childAt.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(a(Math.min(220L, Math.max(12L, j2) * ((long) i2)))).setDuration(a(340L)).setInterpolator(g).withLayer().start();
                i2++;
            }
        }
    }

    public static void c(View view, boolean z, float f2) {
        view.animate().cancel();
        if (!z) {
            if (view.getVisibility() == 0) {
                view.animate().alpha(0.0f).scaleX(0.93f).scaleY(0.91f).translationY(f2 * 0.45f).setDuration(a(190L)).setInterpolator(j).withLayer().withEndAction(new gc0(view, 0)).start();
                return;
            }
            return;
        }
        view.setVisibility(0);
        view.setAlpha(0.0f);
        if (view.getLayoutParams() != null && view.getLayoutParams().width == -2) {
            int width = (!(view.getParent() instanceof View) || ((View) view.getParent()).getWidth() <= 0) ? 0 : ((View) view.getParent()).getWidth();
            view.measure(width > 0 ? View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE) : 0, 0);
            view.setPivotX(view.getMeasuredWidth() * 0.5f);
            view.setPivotY(f2 < 0.0f ? 0.0f : view.getMeasuredHeight());
        } else if (view.getHeight() > 0) {
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(f2 < 0.0f ? 0.0f : view.getHeight());
        }
        view.setScaleX(0.91f);
        view.setScaleY(0.89f);
        view.setTranslationY(f2 * 0.85f);
        view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(a(360L)).setInterpolator(g).withLayer().start();
    }

    public static void d(View view) {
        if (view == null) {
            return;
        }
        if (!f && !e) {
            h(view.getContext());
        }
        int i2 = 0;
        if (!(view instanceof TextView)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (i2 < childCount) {
                    d(viewGroup.getChildAt(i2));
                    i2++;
                }
                return;
            }
            return;
        }
        TextView textView = (TextView) view;
        Typeface typeface = textView.getTypeface();
        if (typeface == Typeface.MONOSPACE || typeface == Typeface.SERIF) {
            return;
        }
        if (typeface != null && typeface.isBold()) {
            i2 = 1;
        }
        if (typeface == null || !typeface.isItalic()) {
            textView.setTypeface(m(i2 != 0 ? 700 : 500));
        }
    }

    public static void e(View view, float f2) {
        final float fMax = Math.max(0.84f, Math.min(0.98f, f2));
        view.setOnTouchListener(new View.OnTouchListener() { // from class: hc0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    view2.animate().cancel();
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    float f3 = fMax;
                    viewPropertyAnimatorAnimate.scaleX(f3).scaleY(f3).setDuration(ad0.a(95L)).setInterpolator(ad0.j).start();
                    return false;
                }
                if (actionMasked != 1 && actionMasked != 3) {
                    return false;
                }
                view2.animate().cancel();
                view2.animate().scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.h).start();
                return false;
            }
        });
    }

    public static int f(Context context, float f2) {
        return Math.round(f2 * context.getResources().getDisplayMetrics().density);
    }

    public static float g(Context context, float f2) {
        return f2 * context.getResources().getDisplayMetrics().density;
    }

    public static void h(Context context) {
        if (e || context == null) {
            return;
        }
        e = true;
        try {
            AssetManager assets = context.getApplicationContext().getAssets();
            a = i(assets, "Inter-Regular.ttf");
            b = i(assets, "Inter-Medium.ttf");
            c = i(assets, "Inter-SemiBold.ttf");
            d = i(assets, "Inter-Bold.ttf");
        } catch (Throwable unused) {
        }
    }

    public static Typeface i(AssetManager assetManager, String str) {
        try {
            try {
                return Typeface.createFromAsset(assetManager, str);
            } catch (Throwable unused) {
                return Typeface.createFromAsset(assetManager, "fonts/".concat(str));
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void j(int i2) {
        p71 p71Var = nd0.a;
        int iN = vn0.n(i2, 0, 100);
        float f2 = iN / 100.0f;
        float f3 = 0.96f - (0.48f * f2);
        float f4 = 0.92f - (0.56f * f2);
        float f5 = 0.96f - (0.38f * f2);
        p71 p71Var2 = nd0.a;
        while (true) {
            Object value = p71Var2.getValue();
            int i3 = iN;
            if (p71Var2.i(value, ld0.a((ld0) value, null, 0, 0, 0, 0.0f, iN, false, false, 447))) {
                md0 md0Var = new md0(f3, 11.8f - (0.8f * f2));
                md0 md0Var2 = new md0(f4, 11.2f - (1.0f * f2));
                md0 md0Var3 = new md0(f5, 12.8f - (f2 * 0.6f));
                g = new zc0(md0Var);
                h = new zc0(md0Var2);
                i = new zc0(md0Var3);
                return;
            }
            iN = i3;
        }
    }

    public static void k(float f2) {
        nd0.b(f2);
    }

    public static void l(boolean z) {
        f = z;
    }

    public static Typeface m(int i2) {
        Typeface typeface;
        Typeface typeface2;
        Typeface typeface3;
        if (f) {
            if (Build.VERSION.SDK_INT >= 28) {
                return Typeface.create(Typeface.DEFAULT, Math.max(100, Math.min(900, i2)), false);
            }
            return i2 >= 600 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
        }
        if (i2 <= 450 && (typeface3 = a) != null) {
            return typeface3;
        }
        if (i2 <= 550 && (typeface2 = b) != null) {
            return typeface2;
        }
        if (i2 <= 650 && (typeface = c) != null) {
            return typeface;
        }
        Typeface typeface4 = d;
        if (typeface4 != null) {
            return typeface4;
        }
        Typeface typeface5 = c;
        if (typeface5 != null) {
            return typeface5;
        }
        Typeface typeface6 = b;
        if (typeface6 != null) {
            return typeface6;
        }
        Typeface typeface7 = a;
        if (typeface7 != null) {
            return typeface7;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return Typeface.create(Typeface.DEFAULT, i2, false);
        }
        return i2 >= 650 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
    }
}
