package defpackage;

import android.graphics.Path;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed implements ex {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ed(int i, Object obj, Object obj2) {
        this.d = i;
        this.e = obj;
        this.f = obj2;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.d) {
            case 0:
                q4 q4Var = (q4) obj;
                g60.v(q4Var, "$this$AndroidExternalSurface");
                q4Var.b = new hd((hx) this.e, (cx) this.f, null);
                return ie1.a;
            case 1:
                nq nqVar = (nq) obj;
                g60.v(nqVar, "$this$Canvas");
                float fD = g41.d(nqVar.f());
                float fB = g41.b(nqVar.f());
                for (int i = 1; i < 4; i++) {
                    float f = i;
                    float f2 = (fD * f) / 4.0f;
                    float f3 = (f * fB) / 4.0f;
                    long j = sg.c;
                    nqVar.k(sg.b(0.12f, j), wk0.a(f2, 0.0f), wk0.a(f2, fB), 1.0f, 0, 1.0f, null, 3);
                    nqVar.k(sg.b(0.12f, j), wk0.a(0.0f, f3), wk0.a(fD, f3), 1.0f, 0, 1.0f, null, 3);
                }
                float f4 = 0.0f;
                nqVar.k(sg.b(0.22f, sg.c), wk0.a(0.0f, fB), wk0.a(fD, 0.0f), 1.5f, 0, 1.0f, null, 3);
                List listA0 = ((at) this.e).b;
                if (listA0.isEmpty()) {
                    listA0 = mg.a0(Float.valueOf(0.0f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f));
                }
                List list = listA0;
                h5 h5VarC = yi0.c();
                int i2 = 0;
                int i3 = 0;
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        mg.d0();
                        throw null;
                    }
                    float fFloatValue = ((Number) obj2).floatValue();
                    float f5 = i3 * fD;
                    int size = list.size() - 1;
                    if (size < 1) {
                        size = 1;
                    }
                    float f6 = f5 / size;
                    float f7 = f4;
                    float fM = (1.0f - vn0.m(fFloatValue, f7, 1.0f)) * fB;
                    Path path = h5VarC.a;
                    if (i3 == 0) {
                        path.moveTo(f6, fM);
                    } else {
                        path.lineTo(f6, fM);
                    }
                    i3 = i4;
                    f4 = f7;
                }
                float f8 = f4;
                nq.j0(nqVar, h5VarC, m51.e, new l81(4.0f), 52);
                for (Object obj3 : list) {
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        mg.d0();
                        throw null;
                    }
                    float fFloatValue2 = ((Number) obj3).floatValue();
                    float f9 = i2 * fD;
                    int size2 = list.size() - 1;
                    if (size2 < 1) {
                        size2 = 1;
                    }
                    float f10 = f9 / size2;
                    float fM2 = (1.0f - vn0.m(fFloatValue2, f8, 1.0f)) * fB;
                    or0 or0Var = (or0) this.f;
                    nqVar.Y(i2 == or0Var.g() ? m51.e : sg.c, i2 == or0Var.g() ? 9.0f : 6.5f, (120 & 4) != 0 ? nqVar.t() : wk0.a(f10, fM2), 1.0f, bu.q, null, 3);
                    i2 = i5;
                }
                return ie1.a;
            case 2:
                float fD2 = io0.d(((io0) obj).a);
                int i6 = (int) (((g91) this.e).z >> 32);
                if (i6 < 1) {
                    i6 = 1;
                }
                ((or0) this.f).h(vn0.n((int) (vn0.m(fD2 / i6, 0.0f, 1.0f) * 4.0f), 0, 4));
                return ie1.a;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((r30) this.e).f.removeCallbacks((q30) this.f);
                return ie1.a;
            case 4:
                ((um0) this.e).d(((tm0) this.f).e);
                return ie1.a;
            default:
                float fFloatValue3 = ((Float) obj).floatValue();
                nd0.b(fFloatValue3);
                gm0 gm0Var = (gm0) this.f;
                ((cd) this.e).b(fFloatValue3, ((bd) gm0Var.getValue()).v, ((bd) gm0Var.getValue()).w, ((bd) gm0Var.getValue()).x, ((bd) gm0Var.getValue()).y, ((bd) gm0Var.getValue()).z, ((bd) gm0Var.getValue()).A);
                return ie1.a;
        }
    }
}
