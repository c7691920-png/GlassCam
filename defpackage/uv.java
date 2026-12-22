package defpackage;

import androidx.activity.ComponentActivity;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.lifecycle.Lifecycle$State;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class uv {
    public boolean a;
    public final Object b;
    public final Object c;

    public uv(ee0 ee0Var, q7 q7Var) {
        this.b = ee0Var;
        this.c = q7Var;
    }

    public static final void a(uv uvVar) {
        ((am0) uvVar.b).a();
        int i = 0;
        uvVar.a = false;
        lm0 lm0Var = (lm0) uvVar.c;
        int i2 = lm0Var.f;
        if (i2 > 0) {
            Object[] objArr = lm0Var.d;
            do {
                ((cx) objArr[i]).a();
                i++;
            } while (i < i2);
        }
        lm0Var.g();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    public static final void b(uv uvVar) {
        am0 am0Var = (am0) uvVar.b;
        Object[] objArr = am0Var.b;
        long[] jArr = am0Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            sv svVar = (sv) objArr[(i << 3) + i3];
                            svVar.getClass();
                            FocusStateImpl focusStateImpl = (FocusStateImpl) ((am0) hm.b0(svVar).b).e(svVar);
                            if (focusStateImpl == null) {
                                g60.a0("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            svVar.s = focusStateImpl;
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        am0Var.a();
        uvVar.a = false;
        ((lm0) uvVar.c).g();
    }

    public boolean c(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((q7) this.c).e;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (nt0.a(((qt0) obj).a, j)) {
                break;
            }
            i++;
        }
        qt0 qt0Var = (qt0) obj;
        if (qt0Var != null) {
            return qt0Var.h;
        }
        return false;
    }

    public void d() {
        ComponentActivity componentActivity = (ComponentActivity) this.b;
        tb0 tb0Var = componentActivity.d;
        if (tb0Var.c != Lifecycle$State.e) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        tb0Var.a(new uv0(componentActivity, 0));
        rz0 rz0Var = (rz0) this.c;
        rz0Var.getClass();
        if (rz0Var.b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        tb0Var.a(new gi(2, rz0Var));
        rz0Var.b = true;
        this.a = true;
    }

    public uv(ComponentActivity componentActivity) {
        this.b = componentActivity;
        this.c = new rz0();
    }

    public uv() {
        long[] jArr = a01.a;
        this.b = new am0();
        this.c = new lm0(new cx[16]);
    }
}
