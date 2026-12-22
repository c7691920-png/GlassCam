package defpackage;

import com.ellioxf.smoothcam.ui.glass.LiquidGlassThemeEngine$OpticalMode;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jd0 implements ex {
    public final /* synthetic */ int d;
    public final /* synthetic */ gm0 e;

    public /* synthetic */ jd0(gm0 gm0Var, int i) {
        this.d = i;
        this.e = gm0Var;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.d) {
            case 0:
                this.e.setValue(new z50(((z50) obj).a));
                break;
            case 1:
                LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode = (LiquidGlassThemeEngine$OpticalMode) obj;
                g60.v(liquidGlassThemeEngine$OpticalMode, "it");
                gm0 gm0Var = this.e;
                int i = ((ld0) gm0Var.getValue()).b;
                int i2 = ((ld0) gm0Var.getValue()).c;
                int i3 = ((ld0) gm0Var.getValue()).d;
                boolean z = ((ld0) gm0Var.getValue()).h;
                p71 p71Var = nd0.a;
                while (true) {
                    Object value = p71Var.getValue();
                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode2 = liquidGlassThemeEngine$OpticalMode;
                    LiquidGlassThemeEngine$OpticalMode liquidGlassThemeEngine$OpticalMode3 = liquidGlassThemeEngine$OpticalMode;
                    p71 p71Var2 = p71Var;
                    if (!p71Var2.i(value, ld0.a((ld0) value, liquidGlassThemeEngine$OpticalMode2, vn0.n(i, 0, 100), vn0.n(i2, 0, 100), vn0.n(i3, 0, 100), 0.0f, 0, z, false, 368))) {
                        p71Var = p71Var2;
                        liquidGlassThemeEngine$OpticalMode = liquidGlassThemeEngine$OpticalMode3;
                    }
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                g60.v(str, "it");
                this.e.setValue(str);
                break;
            default:
                at atVar = (at) obj;
                g60.v(atVar, "it");
                this.e.setValue(atVar);
                break;
        }
        return ie1.a;
    }
}
