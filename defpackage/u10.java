package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class u10 implements View.OnTouchListener {
    public float a;
    public float b;
    public boolean c;
    public final /* synthetic */ Runnable d;

    public u10(Runnable runnable) {
        this.d = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a = motionEvent.getRawX();
            this.b = motionEvent.getRawY();
            this.c = false;
            view.animate().cancel();
            z1.t(90L, view.animate().scaleX(0.92f).scaleY(0.92f));
        } else if (actionMasked == 1) {
            view.animate().cancel();
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(330L)).setInterpolator(ad0.h).start();
            if (motionEvent.getActionMasked() == 1 && !this.c) {
                Runnable runnable = this.d;
                yh.m(view, 0);
                runnable.run();
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                view.animate().cancel();
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(330L)).setInterpolator(ad0.h).start();
                if (motionEvent.getActionMasked() == 1) {
                    Runnable runnable2 = this.d;
                    yh.m(view, 0);
                    runnable2.run();
                }
            }
        } else if (!this.c && Math.hypot(motionEvent.getRawX() - this.a, motionEvent.getRawY() - this.b) > scaledTouchSlop) {
            this.c = true;
            z1.t(120L, view.animate().scaleX(1.0f).scaleY(1.0f));
        }
        return true;
    }
}
