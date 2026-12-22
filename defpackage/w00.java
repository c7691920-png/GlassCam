package defpackage;

import android.graphics.Canvas;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w00 implements ic0, ck0 {
    public final /* synthetic */ Object a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w00(gx gxVar) {
        this.a = (s70) gxVar;
    }

    public void a() {
        s70 s70Var = (s70) this.a;
        synchronized (x51.b) {
            try {
                List list = (List) x51.g;
                g60.v(list, "<this>");
                ArrayList arrayList = new ArrayList(ng.e0(list));
                boolean z = false;
                for (Object obj : list) {
                    boolean z2 = true;
                    if (!z && g60.p(obj, s70Var)) {
                        z = true;
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(obj);
                    }
                }
                x51.g = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ic0
    public void b(Canvas canvas, View view) {
        TextureView textureView;
        c20 c20Var = (c20) this.a;
        if (!c20Var.A || (textureView = c20Var.c0) == null || textureView.getVisibility() != 0) {
            c20Var.l0.draw(canvas);
            return;
        }
        c20Var.e.c(canvas, view);
        w10 w10Var = c20Var.m0;
        if (w10Var != null) {
            w10Var.draw(canvas);
        }
    }

    @Override // defpackage.ck0
    public void c(int i, int i2) {
        while (i < i2) {
            bk0 bk0Var = (bk0) this.a;
            float f = bk0Var.d[i];
            float fMax = Math.max(0.0f, bk0Var.e[i] - (f * f));
            float f2 = fMax / (1.21E-4f + fMax);
            bk0Var.g[i] = f2;
            bk0Var.h[i] = (1.0f - f2) * f;
            i++;
        }
    }

    public /* synthetic */ w00(Object obj) {
        this.a = obj;
    }
}
