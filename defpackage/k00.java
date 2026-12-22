package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class k00 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ m00 a;

    public k00(m00 m00Var) {
        this.a = m00Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        m00 m00Var = this.a;
        m00Var.B.removeCallbacks(m00Var.C);
        m00Var.v = true;
        if (m00Var.m > 1.25f) {
            m00.a(m00Var, 1.0f, 0.0f, 0.0f);
        } else {
            m00.a(m00Var, 2.5f, ((m00Var.getWidth() * 0.5f) - motionEvent.getX()) * 1.5f, ((m00Var.getHeight() * 0.5f) - motionEvent.getY()) * 1.5f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m00 m00Var = this.a;
        m00Var.B.removeCallbacks(m00Var.C);
        if (m00Var.m <= 1.02f && !m00Var.u && !m00Var.t && f2 < -680.0f && Math.abs(f2) > Math.abs(f) * 1.4f) {
            m00Var.t = true;
            m00Var.v = true;
            gz gzVar = m00Var.D;
            if (gzVar != null) {
                GalleryActivity galleryActivity = gzVar.e;
                if (!galleryActivity.I1 && galleryActivity.o() != null) {
                    galleryActivity.p0(true);
                }
            }
            return true;
        }
        if (m00Var.m <= 1.02f && !m00Var.u && !m00Var.t && Math.abs(f) > 580.0f && Math.abs(f) > Math.abs(f2)) {
            int i = f < 0.0f ? 1 : -1;
            if ((i > 0 && m00Var.h) || (i < 0 && m00Var.g)) {
                m00Var.s = false;
                m00Var.f(i);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m00 m00Var = this.a;
        if (!m00Var.u && !m00Var.t) {
            float f3 = m00Var.m;
            h3 h3Var = m00Var.C;
            Handler handler = m00Var.B;
            if (f3 > 1.02f) {
                handler.removeCallbacks(h3Var);
                m00Var.v = true;
                m00Var.n -= f;
                m00Var.o -= f2;
                m00Var.b();
                m00Var.invalidate();
                gz gzVar = m00Var.D;
                if (gzVar != null) {
                    gzVar.c();
                }
                return true;
            }
            float x = motionEvent2.getX() - m00Var.z;
            float y = motionEvent2.getY() - m00Var.A;
            float f4 = m00Var.getResources().getDisplayMetrics().density * 20.0f;
            if (!m00Var.s && Math.abs(y) > 1.6f * f4 && Math.abs(y) > Math.abs(x) * 1.35f) {
                handler.removeCallbacks(h3Var);
                m00Var.v = true;
                if (y < (-f4) * 1.8f) {
                    m00Var.t = true;
                    gz gzVar2 = m00Var.D;
                    if (gzVar2 != null) {
                        GalleryActivity galleryActivity = gzVar2.e;
                        if (!galleryActivity.I1 && galleryActivity.o() != null) {
                            galleryActivity.p0(true);
                        }
                    }
                }
                return true;
            }
            float fHypot = (float) Math.hypot(x, y);
            if (m00Var.s || (fHypot > f4 && Math.abs(x) >= Math.abs(y) * 0.85f)) {
                handler.removeCallbacks(h3Var);
                m00Var.v = true;
                m00Var.s = true;
                float f5 = m00Var.p;
                float f6 = f5 - f;
                if ((f6 <= 0.0f || m00Var.g) && (f6 >= 0.0f || m00Var.h)) {
                    m00Var.p = f6;
                } else {
                    m00Var.p = f5 - (f * 0.3f);
                }
                gz gzVar3 = m00Var.D;
                if (gzVar3 != null) {
                    float f7 = m00Var.p;
                    GalleryActivity galleryActivity2 = gzVar3.e;
                    galleryActivity2.i0 = f7;
                    galleryActivity2.f();
                    m00Var.D.c();
                }
                m00Var.invalidate();
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        m00 m00Var = this.a;
        if (m00Var.v || m00Var.u || m00Var.s || m00Var.t) {
            return false;
        }
        gz gzVar = m00Var.D;
        if (gzVar != null) {
            GalleryActivity galleryActivity = gzVar.e;
            if (galleryActivity.B) {
                galleryActivity.A0();
            } else if (galleryActivity.m2) {
                galleryActivity.q0(false);
            } else if (galleryActivity.I1) {
                galleryActivity.p0(false);
            } else {
                galleryActivity.k0(!galleryActivity.A);
            }
        }
        return true;
    }
}
