package androidx.compose.ui.text;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.cc0;
import defpackage.dc0;
import defpackage.dz0;
import defpackage.ei;
import defpackage.g60;
import defpackage.gx;
import defpackage.hf1;
import defpackage.j7;
import defpackage.lr0;
import defpackage.mg;
import defpackage.q7;
import defpackage.s70;
import defpackage.te1;
import defpackage.x61;
import defpackage.zz0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends s70 implements gx {
    public static final a e = new a(2);

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        AnnotationType annotationType;
        dz0 dz0Var = (dz0) obj;
        j7 j7Var = (j7) obj2;
        Object obj3 = j7Var.a;
        if (obj3 instanceof lr0) {
            annotationType = AnnotationType.d;
        } else if (obj3 instanceof x61) {
            annotationType = AnnotationType.e;
        } else if (obj3 instanceof hf1) {
            annotationType = AnnotationType.f;
        } else if (obj3 instanceof te1) {
            annotationType = AnnotationType.g;
        } else if (obj3 instanceof dc0) {
            annotationType = AnnotationType.h;
        } else {
            annotationType = obj3 instanceof cc0 ? AnnotationType.i : AnnotationType.j;
        }
        int iOrdinal = annotationType.ordinal();
        Object objA = j7Var.a;
        switch (iOrdinal) {
            case 0:
                g60.t(objA, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                objA = zz0.a((lr0) objA, zz0.g, dz0Var);
                break;
            case 1:
                g60.t(objA, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                objA = zz0.a((x61) objA, zz0.h, dz0Var);
                break;
            case 2:
                g60.t(objA, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                objA = zz0.a((hf1) objA, zz0.c, dz0Var);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                g60.t(objA, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                objA = zz0.a((te1) objA, zz0.d, dz0Var);
                break;
            case 4:
                g60.t(objA, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                objA = zz0.a((dc0) objA, zz0.e, dz0Var);
                break;
            case 5:
                g60.t(objA, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                objA = zz0.a((cc0) objA, zz0.f, dz0Var);
                break;
            case 6:
                q7 q7Var = zz0.a;
                break;
            default:
                throw new ei();
        }
        return mg.Y(annotationType, objA, Integer.valueOf(j7Var.b), Integer.valueOf(j7Var.c), j7Var.d);
    }
}
