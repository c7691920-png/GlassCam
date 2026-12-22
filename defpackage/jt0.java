package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jt0 {
    public final Object a;
    public final uv b;
    public int c;

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    public jt0(List list, uv uvVar) {
        this.a = list;
        this.b = uvVar;
        MotionEvent motionEventA = a();
        int i = 0;
        if (motionEventA != null) {
            motionEventA.getButtonState();
        }
        MotionEvent motionEventA2 = a();
        if (motionEventA2 != null) {
            motionEventA2.getMetaState();
        }
        MotionEvent motionEventA3 = a();
        int i2 = 1;
        if (motionEventA3 != null) {
            int actionMasked = motionEventA3.getActionMasked();
            if (actionMasked == 0) {
                i = 1;
            } else if (actionMasked == 1) {
                i = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i = 1;
                        break;
                    case 6:
                        i = 2;
                        break;
                    case 7:
                        i = 3;
                        break;
                    case 8:
                        i = 6;
                        break;
                    case 9:
                        i = 4;
                        break;
                    case 10:
                        i = 5;
                        break;
                }
            } else {
                i = 3;
            }
            i2 = i;
        } else {
            int size = list.size();
            while (i < size) {
                ot0 ot0Var = (ot0) list.get(i);
                if (vn0.i(ot0Var)) {
                    i2 = 2;
                } else if (!vn0.h(ot0Var)) {
                    i++;
                }
            }
            i2 = 3;
        }
        this.c = i2;
    }

    public final MotionEvent a() {
        uv uvVar = this.b;
        if (uvVar != null) {
            return (MotionEvent) ((q7) uvVar.c).f;
        }
        return null;
    }
}
