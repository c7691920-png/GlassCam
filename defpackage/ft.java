package defpackage;

import android.view.KeyEvent;
import android.view.View;
import com.ellioxf.smoothcam.GalleryActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ft implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ int c;

    public /* synthetic */ ft(vt vtVar, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                float[] fArr = rs.a;
                this.b = vtVar;
                this.c = i;
                break;
            default:
                float[] fArr2 = rs.a;
                this.b = vtVar;
                this.c = i;
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        KeyEvent.Callback callback = this.b;
        switch (this.a) {
            case 0:
                ps psVar = rs.e;
                vt vtVar = (vt) callback;
                vtVar.getClass();
                yh.m(view, 1);
                psVar.a();
                if (i == 1) {
                    psVar.b = 0.82f;
                    psVar.c = 0.85f;
                    psVar.d = 0.94f;
                    psVar.e = 0.96f;
                    psVar.f = 0.85f;
                    psVar.g = 1.08f;
                    psVar.h = 1.18f;
                    psVar.i = 0.8f;
                    psVar.k = 0.02f;
                    psVar.m = 0.08f;
                } else if (i == 2) {
                    psVar.b = 1.38f;
                    psVar.c = 1.32f;
                    psVar.d = 1.08f;
                    psVar.e = 1.02f;
                    psVar.f = 1.08f;
                    psVar.j = 0.06f;
                    psVar.i = 0.82f;
                    psVar.n = 97;
                } else if (i == 3) {
                    psVar.b = 0.88f;
                    psVar.c = 0.9f;
                    psVar.d = 0.96f;
                    psVar.e = 0.95f;
                    psVar.f = 0.9f;
                    psVar.g = 1.24f;
                    psVar.i = 1.48f;
                    psVar.j = 0.04f;
                } else if (i == 4) {
                    psVar.b = 1.22f;
                    psVar.c = 1.28f;
                    psVar.d = 1.18f;
                    psVar.e = 1.12f;
                    psVar.f = 1.28f;
                    psVar.g = 1.32f;
                    psVar.h = 1.25f;
                    psVar.j = 0.08f;
                }
                if (i > 0) {
                    psVar.a = true;
                }
                rs.k(vtVar.getContext());
                mh0 mh0Var = vtVar.d;
                if (mh0Var != null) {
                    mh0Var.c();
                }
                vtVar.j();
                vtVar.l();
                break;
            case 1:
                qs qsVar = rs.d;
                vt vtVar2 = (vt) callback;
                vtVar2.getClass();
                yh.m(view, 1);
                qsVar.b();
                float[] fArr = qsVar.r;
                float[] fArr2 = qsVar.q;
                float[] fArr3 = qsVar.b;
                float[] fArr4 = qsVar.e;
                if (i != 1) {
                    float[] fArr5 = qsVar.c;
                    if (i == 2) {
                        qsVar.a = "Teal Orange Cinema";
                        qsVar.h = 0.2f;
                        qsVar.j = 0.14f;
                        qsVar.m = 0.04f;
                        fArr3[1] = 0.21f;
                        fArr3[3] = 0.79f;
                        fArr5[1] = 0.2f;
                        fArr5[3] = 0.8f;
                        fArr4[1] = 0.29f;
                        fArr4[3] = 0.7f;
                        fArr2[1] = -5.0f;
                        fArr[1] = 0.24f;
                        fArr2[4] = -14.0f;
                        fArr[4] = 0.2f;
                        fArr[3] = -0.25f;
                    } else if (i == 3) {
                        qsVar.a = "Fuji Classic Custom";
                        qsVar.f = 0.98f;
                        qsVar.h = 0.12f;
                        qsVar.i = -0.06f;
                        qsVar.j = 0.12f;
                        qsVar.k = -0.08f;
                        qsVar.l = -0.05f;
                        qsVar.m = 0.04f;
                        qsVar.d[1] = 0.26f;
                        fArr4[0] = 0.02f;
                        fArr2[3] = 10.0f;
                        fArr[3] = -0.14f;
                        fArr2[4] = -8.0f;
                        fArr[0] = 0.12f;
                    } else if (i == 4) {
                        qsVar.a = "Warm Vintage Film";
                        qsVar.f = 1.06f;
                        qsVar.g = 0.03f;
                        qsVar.h = -0.04f;
                        qsVar.i = -0.14f;
                        qsVar.k = 0.3f;
                        qsVar.m = 0.11f;
                        fArr5[0] = 0.04f;
                        fArr4[4] = 0.91f;
                    } else if (i != 5) {
                        qsVar.a = "My Custom LUT";
                    } else {
                        qsVar.a = "Noir Film BW";
                        qsVar.h = 0.34f;
                        qsVar.i = -1.0f;
                        qsVar.m = 0.04f;
                        fArr3[1] = 0.18f;
                        fArr3[3] = 0.83f;
                    }
                } else {
                    qsVar.a = "Kodak Gold Custom";
                    qsVar.f = 1.04f;
                    qsVar.h = 0.14f;
                    qsVar.j = 0.16f;
                    qsVar.k = 0.26f;
                    qsVar.l = 0.04f;
                    qsVar.m = 0.05f;
                    fArr3[1] = 0.22f;
                    fArr3[3] = 0.78f;
                    fArr4[0] = 0.03f;
                    fArr4[4] = 0.94f;
                    fArr2[2] = -6.0f;
                    fArr[1] = 0.18f;
                    fArr[3] = -0.1f;
                    qsVar.s[4] = -0.08f;
                }
                rs.k(vtVar2.getContext());
                vtVar2.j();
                vtVar2.l();
                break;
            default:
                int[] iArr = GalleryActivity.f4;
                GalleryActivity galleryActivity = (GalleryActivity) callback;
                galleryActivity.getClass();
                yh.m(view, 0);
                galleryActivity.u0(i, true);
                break;
        }
    }

    public /* synthetic */ ft(GalleryActivity galleryActivity, int i) {
        this.a = 2;
        this.b = galleryActivity;
        this.c = i;
    }
}
