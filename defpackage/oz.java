package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class oz implements View.OnTouchListener {
    public float a;
    public float b;
    public boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Runnable e;
    public final /* synthetic */ GalleryActivity f;

    public oz(GalleryActivity galleryActivity, boolean z, Runnable runnable) {
        this.f = galleryActivity;
        this.d = z;
        this.e = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int actionMasked = motionEvent.getActionMasked();
        boolean z = this.d;
        if (actionMasked == 0) {
            this.a = motionEvent.getRawX();
            this.b = motionEvent.getRawY();
            this.c = false;
            view.animate().cancel();
            view.animate().scaleX(z ? 0.93f : 0.96f).scaleY(z ? 0.93f : 0.96f).setDuration(ad0.a(90L)).setInterpolator(ad0.j).start();
        } else if (actionMasked == 1) {
            view.animate().cancel();
            view.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.h).start();
            if (motionEvent.getActionMasked() == 1 && !this.c) {
                Runnable runnable = this.e;
                yh.m(view, 0);
                runnable.run();
            }
        } else if (actionMasked == 2) {
            float rawX = motionEvent.getRawX() - this.a;
            float rawY = motionEvent.getRawY() - this.b;
            if (!z) {
                scaledTouchSlop *= 0.5f;
            }
            if (!this.c && Math.hypot(rawX, rawY) > scaledTouchSlop) {
                this.c = true;
                z1.t(130L, view.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f));
            }
            if (!this.c && z) {
                int[] iArr = GalleryActivity.f4;
                float fR = this.f.r(8.0f);
                float f = -fR;
                float fMax = Math.max(f, Math.min(fR, rawX * 0.16f));
                float fMax2 = Math.max(f, Math.min(fR, rawY * 0.16f));
                view.setTranslationX(fMax);
                view.setTranslationY(fMax2);
            }
        } else if (actionMasked == 3) {
            view.animate().cancel();
            view.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.h).start();
            if (motionEvent.getActionMasked() == 1) {
                Runnable runnable2 = this.e;
                yh.m(view, 0);
                runnable2.run();
            }
        }
        return true;
    }
}
