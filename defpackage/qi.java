package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class qi extends s70 implements gx {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(vq0 vq0Var, v5 v5Var, ri riVar, int i) {
        super(2);
        this.e = 1;
        this.h = vq0Var;
        this.i = v5Var;
        this.f = riVar;
        this.g = i;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                ((Number) obj2).intValue();
                int iO = eo0.o(this.g) | 1;
                Comparable comparable = (Comparable) this.i;
                ((ri) this.f).h(this.h, comparable, (sj) obj, iO);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iO2 = eo0.o(this.g | 1);
                dk.a((vq0) this.h, (v5) this.i, (ri) this.f, (sj) obj, iO2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iO3 = eo0.o(this.g | 1);
                ri riVar = (ri) this.f;
                ((eb0) this.i).b(this.h, riVar, (sj) obj, iO3);
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ((Number) obj2).intValue();
                int iO4 = eo0.o(this.g | 1);
                ri riVar2 = (ri) this.f;
                ((hz0) this.i).b(this.h, riVar2, (sj) obj, iO4);
                break;
            default:
                ((Number) obj2).intValue();
                int iO5 = eo0.o(this.g | 1);
                gx gxVar = (gx) this.i;
                wi0.n((q81) this.f, (pk0) this.h, gxVar, (sj) obj, iO5);
                break;
        }
        return ie1.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qi(ez0 ez0Var, Object obj, ri riVar, int i, int i2) {
        super(2);
        this.e = i2;
        this.i = ez0Var;
        this.h = obj;
        this.f = riVar;
        this.g = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qi(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(2);
        this.e = i2;
        this.f = obj;
        this.h = obj2;
        this.i = obj3;
        this.g = i;
    }
}
