package defpackage;

import android.content.Context;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends s70 implements ex {
    public final /* synthetic */ int e;
    public static final i1 f = new i1(1, 0);
    public static final i1 g = new i1(1, 1);
    public static final i1 h = new i1(1, 2);
    public static final i1 i = new i1(1, 3);
    public static final i1 j = new i1(1, 4);
    public static final i1 k = new i1(1, 5);
    public static final i1 l = new i1(1, 6);
    public static final i1 m = new i1(1, 7);
    public static final i1 n = new i1(1, 8);
    public static final i1 o = new i1(1, 9);
    public static final i1 p = new i1(1, 10);
    public static final i1 q = new i1(1, 11);
    public static final i1 r = new i1(1, 12);
    public static final i1 s = new i1(1, 13);
    public static final i1 t = new i1(1, 14);
    public static final i1 u = new i1(1, 15);
    public static final i1 v = new i1(1, 16);
    public static final i1 w = new i1(1, 17);
    public static final i1 x = new i1(1, 18);
    public static final i1 y = new i1(1, 19);
    public static final i1 z = new i1(1, 20);
    public static final i1 A = new i1(1, 21);
    public static final i1 B = new i1(1, 22);
    public static final i1 C = new i1(1, 23);
    public static final i1 D = new i1(1, 24);
    public static final i1 E = new i1(1, 25);
    public static final i1 F = new i1(1, 26);
    public static final i1 G = new i1(1, 27);
    public static final i1 H = new i1(1, 28);
    public static final i1 I = new i1(1, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    @Override // defpackage.ex
    public final Object g(Object obj) {
        boolean z2;
        switch (this.e) {
            case 0:
                return ie1.a;
            case 1:
                return ie1.a;
            case 2:
                return Boolean.TRUE;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                return Boolean.FALSE;
            case 4:
                x11 x11VarO = ((l80) obj).o();
                if (x11VarO != null) {
                    if (x11VarO.e) {
                        z2 = x11VarO.d.containsKey(f21.v);
                    }
                }
                return Boolean.valueOf(z2);
            case 5:
                return ie1.a;
            case 6:
                AndroidViewHolder androidViewHolder = (AndroidViewHolder) obj;
                androidViewHolder.getHandler().post(new x1(6, androidViewHolder.q));
                return ie1.a;
            case 7:
                return ie1.a;
            case 8:
                return ie1.a;
            case 9:
                return ie1.a;
            case 10:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 11:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 12:
                ((y8) obj).A0();
                return ie1.a;
            case 13:
                ((n80) obj).a();
                return ie1.a;
            case 14:
                return ie1.a;
            case 15:
                return ie1.a;
            case 16:
                zr0 zr0Var = (zr0) obj;
                d81 d81Var = i4.b;
                zr0Var.getClass();
                if (((Context) wi0.S(zr0Var, d81Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return qa.b;
                }
                oa.a.getClass();
                return na.c;
            case 17:
                ((Number) obj).longValue();
                return ie1.a;
            case 18:
                return Boolean.valueOf(!(((nk0) obj) instanceof mj));
            case 19:
                return Boolean.valueOf(hm.q(obj));
            case 20:
                return Boolean.TRUE;
            case 21:
                return ie1.a;
            case 22:
                return zr.b;
            case 23:
                ((lv) obj).c(false);
                return ie1.a;
            case 24:
                int i2 = ((ev) obj).a;
                return qv.b;
            case 25:
                int i3 = ((ev) obj).a;
                return qv.b;
            case 26:
                return Boolean.valueOf(f60.G((sv) obj));
            case 27:
                return Boolean.valueOf(f60.G((sv) obj));
            case 28:
                return ie1.a;
            default:
                nq.u((nq) obj, sg.f, 0L, 0L, null, 126);
                return ie1.a;
        }
    }
}
