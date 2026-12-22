package defpackage;

import android.view.View;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class we1 extends s70 implements ex {
    public static final we1 f = new we1(1, 0);
    public static final we1 g = new we1(1, 1);
    public static final we1 h = new we1(1, 2);
    public static final we1 i = new we1(1, 3);
    public static final we1 j = new we1(1, 4);
    public static final we1 k = new we1(1, 5);
    public static final we1 l = new we1(1, 6);
    public static final we1 m = new we1(1, 7);
    public static final we1 n = new we1(1, 8);
    public static final we1 o = new we1(1, 9);
    public static final we1 p = new we1(1, 10);
    public static final we1 q = new we1(1, 11);
    public static final we1 r = new we1(1, 12);
    public static final we1 s = new we1(1, 13);
    public static final we1 t = new we1(1, 14);
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we1(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                e7 e7Var = (e7) obj;
                int iRound = Math.round(e7Var.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(e7Var.b);
                return new z50(wi0.l(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 1:
                return new d7(((Number) obj).intValue());
            case 2:
                return Integer.valueOf((int) ((d7) obj).a);
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                long j2 = ((io0) obj).a;
                return new e7(io0.d(j2), io0.e(j2));
            case 4:
                e7 e7Var2 = (e7) obj;
                return new io0(wk0.a(e7Var2.a, e7Var2.b));
            case 5:
                vv0 vv0Var = (vv0) obj;
                return new g7(vv0Var.a, vv0Var.b, vv0Var.c, vv0Var.d);
            case 6:
                g7 g7Var = (g7) obj;
                return new vv0(g7Var.a, g7Var.b, g7Var.c, g7Var.d);
            case 7:
                long j3 = ((g41) obj).a;
                return new e7(g41.d(j3), g41.b(j3));
            case 8:
                e7 e7Var3 = (e7) obj;
                return new g41(go0.a(e7Var3.a, e7Var3.b));
            case 9:
                View view = (View) obj;
                g60.v(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 10:
                View view2 = (View) obj;
                g60.v(view2, "viewParent");
                Object tag = view2.getTag(2131034196);
                if (tag instanceof rb0) {
                    return (rb0) tag;
                }
                return null;
            case 11:
                View view3 = (View) obj;
                g60.v(view3, "view");
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            case 12:
                View view4 = (View) obj;
                g60.v(view4, "view");
                Object tag2 = view4.getTag(2131034198);
                if (tag2 instanceof sz0) {
                    return (sz0) tag2;
                }
                return null;
            case 13:
                View view5 = (View) obj;
                g60.v(view5, "view");
                Object parent3 = view5.getParent();
                if (parent3 instanceof View) {
                    return (View) parent3;
                }
                return null;
            case 14:
                View view6 = (View) obj;
                g60.v(view6, "view");
                Object tag3 = view6.getTag(2131034199);
                if (tag3 instanceof jg1) {
                    return (jg1) tag3;
                }
                return null;
            case 15:
                hp hpVar = (hp) obj;
                if (!hpVar.d.p) {
                    return TraversableNode$Companion$TraverseDescendantsAction.e;
                }
                hpVar.q = null;
                return TraversableNode$Companion$TraverseDescendantsAction.d;
            default:
                k70[] k70VarArr = h21.a;
                i21 i21Var = f21.q;
                k70 k70Var = h21.a[12];
                i21Var.a((x11) obj, new hy0());
                return ie1.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we1(int i2, Object obj) {
        super(1);
        this.e = i2;
    }
}
