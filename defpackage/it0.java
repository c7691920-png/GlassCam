package defpackage;

import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.unit.LayoutDirection;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.Serializable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class it0 implements ht0, du0, uu0, t31 {
    public static it0 e;
    public final /* synthetic */ int d;

    public /* synthetic */ it0(int i) {
        this.d = i;
    }

    public static final void a(it0 it0Var) {
        p71 p71Var;
        ls0 ls0Var;
        ks0 ks0Var;
        p71 p71Var2 = ov0.v;
        do {
            p71Var = ov0.v;
            ls0Var = (ls0) p71Var.getValue();
            ks0Var = (ks0) ls0Var;
            as0 as0VarA = ks0Var.f;
            fc0 fc0Var = (fc0) as0VarA.get(it0Var);
            if (fc0Var != null) {
                int iHashCode = it0Var != null ? it0Var.hashCode() : 0;
                jd1 jd1Var = as0VarA.d;
                jd1 jd1VarV = jd1Var.v(iHashCode, it0Var, 0);
                if (jd1Var != jd1VarV) {
                    as0VarA = jd1VarV == null ? as0.f : new as0(jd1VarV, as0VarA.e - 1);
                }
                d2 d2Var = d2.y;
                Object obj = fc0Var.a;
                boolean z = obj != d2Var;
                Object obj2 = fc0Var.b;
                if (z) {
                    Object obj3 = as0VarA.get(obj);
                    g60.s(obj3);
                    as0VarA = as0VarA.a(obj, new fc0(((fc0) obj3).a, obj2));
                }
                if (obj2 != d2Var) {
                    Object obj4 = as0VarA.get(obj2);
                    g60.s(obj4);
                    as0VarA = as0VarA.a(obj2, new fc0(obj, ((fc0) obj4).b));
                }
                Object obj5 = obj != d2Var ? ks0Var.d : obj2;
                if (obj2 != d2Var) {
                    obj = ks0Var.e;
                }
                ks0Var = new ks0(obj5, obj, as0VarA);
            }
            if (ls0Var == ks0Var) {
                return;
            }
        } while (!p71Var.i(ls0Var, ks0Var));
    }

    public static final g6 c(String str, int i) {
        WeakHashMap weakHashMap = xh1.u;
        return new g6(str, i);
    }

    public static final ve1 i(String str, int i) {
        WeakHashMap weakHashMap = xh1.u;
        return new ve1(k2.C(k50.e), str);
    }

    public static Typeface j(String str, vw vwVar, int i) {
        if (tw.a(i, 0) && g60.p(vwVar, vw.f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iT = vi1.t(vwVar, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iT) : Typeface.create(str, iT);
    }

    public static xh1 k(sj sjVar) {
        xh1 xh1Var;
        View view = (View) sjVar.k(i4.f);
        WeakHashMap weakHashMap = xh1.u;
        synchronized (weakHashMap) {
            try {
                Object xh1Var2 = weakHashMap.get(view);
                if (xh1Var2 == null) {
                    xh1Var2 = new xh1(view);
                    weakHashMap.put(view, xh1Var2);
                }
                xh1Var = (xh1) xh1Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zH = sjVar.h(xh1Var) | sjVar.h(view);
        Object objK = sjVar.K();
        if (zH || objK == nj.a) {
            objK = new f4(26, xh1Var, view);
            sjVar.d0(objK);
        }
        g60.b(xh1Var, (ex) objK, sjVar);
        return xh1Var;
    }

    private final void m() {
    }

    private final void n(int i, Serializable serializable) {
    }

    @Override // defpackage.du0
    public void b(bu0 bu0Var) {
    }

    @Override // defpackage.uu0
    public void d(int i, Serializable serializable) {
        String str;
        switch (this.d) {
            case 2:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i == 6 || i == 7 || i == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    @Override // defpackage.ht0
    public Typeface e(vw vwVar, int i) {
        return j(null, vwVar, i);
    }

    @Override // defpackage.uu0
    public void f() {
        switch (this.d) {
            case 2:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // defpackage.t31
    public oq0 g(long j, LayoutDirection layoutDirection, rn rnVar) {
        return new mq0(wk0.b(0L, j));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    @Override // defpackage.ht0
    public Typeface h(s20 s20Var, vw vwVar, int i) {
        String str;
        s20Var.getClass();
        int i2 = vwVar.d / 100;
        if (i2 >= 0 && i2 < 2) {
            str = "sans-serif-thin";
        } else if (2 <= i2 && i2 < 4) {
            str = "sans-serif-light";
        } else if (i2 == 4) {
            str = "sans-serif";
        } else if (i2 == 5) {
            str = "sans-serif-medium";
        } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
            str = "sans-serif-black";
        } else {
            str = "sans-serif";
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface typefaceJ = j(str, vwVar, i);
            if (!g60.p(typefaceJ, Typeface.create(Typeface.DEFAULT, vi1.t(vwVar, i))) && !g60.p(typefaceJ, j(null, vwVar, i))) {
                typeface = typefaceJ;
            }
        }
        return typeface == null ? j("sans-serif", vwVar, i) : typeface;
    }

    public boolean l(CharSequence charSequence) {
        return false;
    }

    public String toString() {
        switch (this.d) {
            case 8:
                return "RectangleShape";
            case 14:
                return "SharingStarted.Eagerly";
            case 15:
                return "SharingStarted.Lazily";
            case 16:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
