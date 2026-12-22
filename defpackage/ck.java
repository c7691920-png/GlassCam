package defpackage;

import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ck extends s70 implements cx {
    public final /* synthetic */ int e;
    public static final ck f = new ck(0, 0);
    public static final ck g = new ck(0, 1);
    public static final ck h = new ck(0, 2);
    public static final ck i = new ck(0, 3);
    public static final ck j = new ck(0, 4);
    public static final ck k = new ck(0, 5);
    public static final ck l = new ck(0, 6);
    public static final ck m = new ck(0, 7);
    public static final ck n = new ck(0, 8);
    public static final ck o = new ck(0, 9);
    public static final ck p = new ck(0, 10);
    public static final ck q = new ck(0, 11);
    public static final ck r = new ck(0, 12);
    public static final ck s = new ck(0, 13);
    public static final ck t = new ck(0, 14);
    public static final ck u = new ck(0, 15);
    public static final ck v = new ck(0, 16);
    public static final ck w = new ck(0, 17);
    public static final ck x = new ck(0, 18);
    public static final ck y = new ck(0, 19);
    public static final ck z = new ck(0, 20);
    public static final ck A = new ck(0, 21);
    public static final ck B = new ck(0, 22);
    public static final ck C = new ck(0, 23);
    public static final ck D = new ck(0, 24);
    public static final ck E = new ck(0, 25);
    public static final ck F = new ck(0, 26);
    public static final ck G = new ck(0, 27);
    public static final ck H = new ck(0, 28);
    public static final ck I = new ck(0, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck(int i2, int i3) {
        super(i2);
        this.e = i3;
    }

    @Override // defpackage.cx
    public final Object a() {
        switch (this.e) {
            case 0:
                dk.b("LocalTextToolbar");
                throw null;
            case 1:
                dk.b("LocalUriHandler");
                throw null;
            case 2:
                dk.b("LocalViewConfiguration");
                throw null;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                dk.b("LocalWindowInfo");
                throw null;
            case 4:
                hm.w("Unexpected call to default provider");
                throw null;
            case 5:
                return new sg(sg.b);
            case 6:
                return new LinkedHashMap();
            case 7:
                return ie1.a;
            case 8:
                return ie1.a;
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.TRUE;
            case 11:
                return Boolean.FALSE;
            case 12:
                return ie1.a;
            case 13:
                return pm.a;
            case 14:
                return null;
            case 15:
                return Boolean.TRUE;
            case 16:
                return new cp(48);
            case 17:
                return new l80(3, 0, false);
            case 18:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 19:
                return Boolean.FALSE;
            case 20:
                return new rq0();
            case 21:
                return null;
            case 22:
                return new xx0();
            case 23:
                return Boolean.FALSE;
            case 24:
                return zh.c;
            case 25:
                return new hz0(new LinkedHashMap());
            case 26:
                return null;
            case 27:
                return null;
            case 28:
                return new w31();
            default:
                return ce1.a;
        }
    }
}
