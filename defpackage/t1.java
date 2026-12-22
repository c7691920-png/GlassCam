package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends s70 implements cx {
    public final /* synthetic */ int e;
    public static final t1 f = new t1(0, 0);
    public static final t1 g = new t1(0, 1);
    public static final t1 h = new t1(0, 2);
    public static final t1 i = new t1(0, 3);
    public static final t1 j = new t1(0, 4);
    public static final t1 k = new t1(0, 5);
    public static final t1 l = new t1(0, 6);
    public static final t1 m = new t1(0, 7);
    public static final t1 n = new t1(0, 8);
    public static final t1 o = new t1(0, 9);
    public static final t1 p = new t1(0, 10);
    public static final t1 q = new t1(0, 11);
    public static final t1 r = new t1(0, 12);
    public static final t1 s = new t1(0, 13);
    public static final t1 t = new t1(0, 14);
    public static final t1 u = new t1(0, 15);
    public static final t1 v = new t1(0, 16);
    public static final t1 w = new t1(0, 17);
    public static final t1 x = new t1(0, 18);
    public static final t1 y = new t1(0, 19);
    public static final t1 z = new t1(0, 20);
    public static final t1 A = new t1(0, 21);
    public static final t1 B = new t1(0, 22);
    public static final t1 C = new t1(0, 23);
    public static final t1 D = new t1(0, 24);
    public static final t1 E = new t1(0, 25);
    public static final t1 F = new t1(0, 26);
    public static final t1 G = new t1(0, 27);
    public static final t1 H = new t1(0, 28);
    public static final t1 I = new t1(0, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    @Override // defpackage.cx
    public final Object a() {
        Choreographer choreographer;
        ie1 ie1Var = ie1.a;
        switch (this.e) {
            case 0:
                return Looper.getMainLooper() != null ? lm.d : r11.d;
            case 1:
                i4.b("LocalConfiguration");
                throw null;
            case 2:
                i4.b("LocalContext");
                throw null;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                i4.b("LocalImageVectorCache");
                throw null;
            case 4:
                i4.b("LocalResourceIdCache");
                throw null;
            case 5:
                i4.b("LocalSavedStateRegistryOwner");
                throw null;
            case 6:
                i4.b("LocalView");
                throw null;
            case 7:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    fn fnVar = mo.a;
                    choreographer = (Choreographer) yi0.E(ui0.a, new p5(2, null));
                }
                s5 s5Var = new s5(choreographer, od1.A(Looper.getMainLooper()));
                return g60.R(s5Var, s5Var.o);
            case 8:
            case 9:
            case 10:
                return ie1Var;
            case 11:
                return null;
            case 12:
                return xg.c(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1);
            case 13:
                return Boolean.TRUE;
            case 14:
            case 15:
                return null;
            case 16:
                dk.b("LocalAutofillTree");
                throw null;
            case 17:
                dk.b("LocalClipboardManager");
                throw null;
            case 18:
                dk.b("LocalDensity");
                throw null;
            case 19:
                dk.b("LocalFocusManager");
                throw null;
            case 20:
                dk.b("LocalFontFamilyResolver");
                throw null;
            case 21:
                dk.b("LocalFontLoader");
                throw null;
            case 22:
                dk.b("LocalGraphicsContext");
                throw null;
            case 23:
                dk.b("LocalHapticFeedback");
                throw null;
            case 24:
                dk.b("LocalInputManager");
                throw null;
            case 25:
                dk.b("LocalLayoutDirection");
                throw null;
            case 26:
                return null;
            case 27:
                return Boolean.FALSE;
            case 28:
            default:
                return null;
        }
    }
}
