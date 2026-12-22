package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(int i, ma0 ma0Var, Object obj) {
        super(2);
        this.e = 5;
        this.g = ma0Var;
        this.f = i;
        this.h = obj;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.f | 1);
                i4.a((AndroidComposeView) this.g, (ri) this.h, (sj) obj, iO);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.f | 1);
                f60.b((pk0) this.g, (ex) this.h, (sj) obj, iO2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iO3 = eo0.o(this.f) | 1;
                ((ri) this.h).b(this.g, (sj) obj, iO3);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((Number) obj2).intValue();
                dv0[] dv0VarArr = (dv0[]) this.g;
                dv0[] dv0VarArr2 = (dv0[]) Arrays.copyOf(dv0VarArr, dv0VarArr.length);
                int iO4 = eo0.o(this.f | 1);
                vi1.c(dv0VarArr2, (ri) this.h, (sj) obj, iO4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iO5 = eo0.o(this.f | 1);
                vi1.b((dv0) this.g, (gx) this.h, (sj) obj, iO5);
                break;
            case 5:
                sj sjVar = (sj) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && sjVar.B()) {
                    sjVar.P();
                } else {
                    ((ma0) this.g).a(this.f, this.h, sjVar, 0);
                }
                break;
            case 6:
                ((Number) obj2).intValue();
                int iO6 = eo0.o(this.f | 1);
                ri riVar = (ri) this.h;
                hb1.a((vb1) this.g, riVar, (sj) obj, iO6);
                break;
            default:
                ((Number) obj2).intValue();
                int iO7 = eo0.o(this.f | 1);
                Boolean bool = (Boolean) this.h;
                ((ad1) this.g).a(bool, (sj) obj, iO7);
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(ri riVar, Object obj, int i) {
        super(2);
        this.e = 2;
        this.h = riVar;
        this.g = obj;
        this.f = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d4(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.e = i2;
        this.g = obj;
        this.h = obj2;
        this.f = i;
    }
}
