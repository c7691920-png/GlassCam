package defpackage;

import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;

/* JADX INFO: loaded from: classes.dex */
public final class sc implements wc0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ wc e;
    public final /* synthetic */ LiquidGlass$LiquidSlider f;
    public final /* synthetic */ ad g;

    public /* synthetic */ sc(ad adVar, wc wcVar, LiquidGlass$LiquidSlider liquidGlass$LiquidSlider, int i) {
        this.d = i;
        this.g = adVar;
        this.e = wcVar;
        this.f = liquidGlass$LiquidSlider;
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // defpackage.wc0
    public final void l(int i) {
        switch (this.d) {
            case 0:
                int i2 = (i * 5) + 10;
                ad adVar = this.g;
                wc wcVar = adVar.l;
                wc wcVar2 = this.e;
                int i3 = wcVar != null ? wcVar.H : wcVar2.H;
                boolean z = wcVar != null ? wcVar.F : wcVar2.F;
                yh.d(i2, i3, z);
                yh.C(this.f, 1, true);
                mh0 mh0Var = adVar.d;
                if (mh0Var != null) {
                    mh0Var.b(i2, i3, z);
                }
                break;
            default:
                int i4 = (i * 2) + 4;
                ad adVar2 = this.g;
                wc wcVar3 = adVar2.l;
                wc wcVar4 = this.e;
                int i5 = wcVar3 != null ? wcVar3.G : wcVar4.G;
                boolean z2 = wcVar3 != null ? wcVar3.F : wcVar4.F;
                yh.d(i5, i4, z2);
                yh.C(this.f, 1, true);
                mh0 mh0Var2 = adVar2.d;
                if (mh0Var2 != null) {
                    mh0Var2.b(i5, i4, z2);
                }
                break;
        }
    }

    @Override // defpackage.wc0
    public final void o() {
        int i = this.d;
    }
}
