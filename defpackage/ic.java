package defpackage;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.b;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ic implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ic(vt vtVar, int[] iArr, lt ltVar) {
        this.a = 2;
        float[] fArr = rs.a;
        this.b = vtVar;
        this.c = iArr;
        this.d = ltVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                uc ucVar = (uc) this.b;
                boolean z = !ucVar.d;
                ucVar.b(z, true);
                yh.m((LinearLayout) this.c, 0);
                xc xcVar = (xc) this.d;
                if (xcVar != null) {
                    xcVar.b(z);
                }
                break;
            case 1:
                ad adVar = (ad) this.b;
                wc wcVar = (wc) this.c;
                yc ycVar = (yc) this.d;
                adVar.getClass();
                yh.m(view, 0);
                wcVar.q = ycVar.a;
                wcVar.r = ycVar.b;
                StringBuilder sb = new StringBuilder();
                sb.append(ycVar.a);
                sb.append(" · ");
                wcVar.p = z1.o(sb, ycVar.b, " fps");
                for (zc zcVar : adVar.k) {
                    zcVar.c.setVisibility(zcVar.a.equals(ycVar.a) && zcVar.b == ycVar.b ? 0 : 4);
                }
                mh0 mh0Var = adVar.d;
                if (mh0Var != null) {
                    String str = ycVar.a;
                    int i = ycVar.b;
                    MainActivity mainActivity = mh0Var.a;
                    List<si0> list = (List) mainActivity.J6.get(mainActivity.n4 ? "4:3" : mainActivity.K6);
                    if (list == null) {
                        MainActivity mainActivity2 = mh0Var.a;
                        list = (List) mainActivity2.J6.get(mainActivity2.K6);
                    }
                    if (list != null) {
                        for (si0 si0Var : list) {
                            if (si0Var.b.equals(str)) {
                                MainActivity mainActivity3 = mh0Var.a;
                                mainActivity3.K6 = si0Var.a;
                                mainActivity3.M6 = si0Var;
                            }
                        }
                    }
                    MainActivity mainActivity4 = mh0Var.a;
                    mainActivity4.N6 = i;
                    mainActivity4.a4 = false;
                    mainActivity4.Z3 = false;
                    mainActivity4.b4 = false;
                    mh0Var.a.c4 = false;
                    mh0Var.a.d4 = false;
                    MainActivity mainActivity5 = mh0Var.a;
                    mainActivity5.m2(mainActivity5.M6, mainActivity5.N6);
                    mh0Var.a.T();
                    mh0Var.a.e3();
                    MainActivity mainActivity6 = mh0Var.a;
                    if (mainActivity6.o6) {
                        mainActivity6.c3();
                    }
                    mh0Var.a.q3();
                    MainActivity mainActivity7 = mh0Var.a;
                    if (mainActivity7.q2 && !mainActivity7.w4()) {
                        mh0Var.a.m4();
                        break;
                    }
                }
                break;
            case 2:
                vt vtVar = (vt) this.b;
                vtVar.getClass();
                yh.m(view, 1);
                int i2 = ((int[]) this.c)[0];
                qs qsVar = rs.d;
                qsVar.q[i2] = 0.0f;
                qsVar.r[i2] = 0.0f;
                qsVar.s[i2] = 0.0f;
                ((lt) this.d).run();
                rs.k(vtVar.getContext());
                vtVar.l();
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                boolean[] zArr = (boolean[]) this.b;
                zArr[0] = !zArr[0];
                yh.m(view, 0);
                ((bp0) this.c).run();
                TextView textView = (TextView) this.d;
                textView.setScaleX(0.75f);
                textView.setScaleY(0.75f);
                textView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator(2.0f)).start();
                break;
            default:
                b bVar = (b) this.b;
                boolean z2 = ((boolean[]) this.d)[0];
                MainActivity mainActivity8 = bVar.a;
                if (z2) {
                    mainActivity8.getSharedPreferences("smoothcam_prefs", 0).edit().putBoolean("legal_consent_v1", true).apply();
                    if (mainActivity8.checkSelfPermission("android.permission.CAMERA") == 0 && mainActivity8.checkSelfPermission("android.permission.RECORD_AUDIO") == 0 && bVar.e()) {
                        b.c(bVar.i, bVar.k, new vo0(bVar, 0));
                    } else {
                        kc kcVar = bVar.l;
                        if (kcVar != null) {
                            kcVar.run();
                        }
                        b.c(bVar.i, bVar.j, new vo0(bVar, 1));
                    }
                } else {
                    Toast.makeText(mainActivity8, r7.c("inspect_legal_required"), 0).show();
                    LinearLayout linearLayout = (LinearLayout) this.c;
                    linearLayout.animate().translationX(ad0.f(mainActivity8, 6.0f)).setDuration(60L).withEndAction(new to0(1, bVar, linearLayout)).start();
                }
                break;
        }
    }

    public /* synthetic */ ic(b bVar, boolean[] zArr, LinearLayout linearLayout) {
        this.a = 4;
        this.b = bVar;
        this.d = zArr;
        this.c = linearLayout;
    }

    public /* synthetic */ ic(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
