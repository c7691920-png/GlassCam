package defpackage;

import android.hardware.camera2.CaptureResult;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.ellioxf.smoothcam.ColorWheelView;
import com.ellioxf.smoothcam.LiquidGlass$CamIconView;
import com.ellioxf.smoothcam.LiquidGlass$CineApertureRulerView;
import com.ellioxf.smoothcam.LiquidGlass$CircleIconButton;
import com.ellioxf.smoothcam.LiquidGlass$GlassButton;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import com.ellioxf.smoothcam.LiquidGlass$PhotoProgressView;
import com.ellioxf.smoothcam.LiquidGlassPreviewCard;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.util.ArrayList;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fc implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fc(ad adVar, int i, ColorWheelView colorWheelView, ob obVar) {
        this.a = 2;
        this.b = adVar;
        this.d = i;
        this.e = colorWheelView;
        this.c = obVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        switch (this.a) {
            case 0:
                ad adVar = (ad) this.b;
                adVar.getClass();
                yh.m(view, 0);
                wc wcVar = (wc) this.e;
                int i = this.d;
                wcVar.L = i;
                wcVar.M = r7.p(i);
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) this.c;
                    if (i2 >= arrayList.size()) {
                        mh0 mh0Var = adVar.d;
                        if (mh0Var != null) {
                            mh0Var.g(i, false);
                        }
                    } else {
                        ((TextView) arrayList.get(i2)).setVisibility(i2 == i ? 0 : 4);
                        i2++;
                    }
                    break;
                }
                break;
            case 1:
                ad adVar2 = (ad) this.b;
                adVar2.getClass();
                yh.m(view, 0);
                int i3 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) this.c;
                    if (i3 >= arrayList2.size()) {
                        mh0 mh0Var2 = adVar2.d;
                        if (mh0Var2 != null) {
                            String str = (String) ((q7) this.e).e;
                            r7.o(str);
                            MainActivity mainActivity = mh0Var2.a;
                            mainActivity.getSharedPreferences("smoothcam_prefs", 0).edit().putString("app_lang", str).apply();
                            mainActivity.v();
                            if (mainActivity.n1 != null && mainActivity.t1()) {
                                mainActivity.n1.s(mainActivity.J());
                            }
                        }
                        wc wcVar2 = adVar2.l;
                        if (wcVar2 != null) {
                            wcVar2.z = r7.d();
                        }
                        adVar2.f.setText(r7.c("set_lang_title"));
                    } else {
                        ((TextView) arrayList2.get(i3)).setVisibility(i3 == this.d ? 0 : 4);
                        i3++;
                    }
                    break;
                }
                break;
            case 2:
                ad adVar3 = (ad) this.b;
                adVar3.getClass();
                yh.m(view, 0);
                wc wcVar3 = adVar3.l;
                int i4 = this.d;
                if (wcVar3 != null) {
                    wcVar3.D = i4;
                }
                ((ColorWheelView) this.e).setColor(i4);
                ((ob) this.c).run();
                mh0 mh0Var3 = adVar3.d;
                if (mh0Var3 != null) {
                    CaptureResult.Key key = MainActivity.Gb;
                    MainActivity mainActivity2 = mh0Var3.a;
                    mainActivity2.d = i4;
                    mainActivity2.q3();
                    mainActivity2.e3();
                    LiquidGlass$CircleIconButton liquidGlass$CircleIconButton = mainActivity2.La;
                    if (liquidGlass$CircleIconButton != null) {
                        liquidGlass$CircleIconButton.setActive(mainActivity2.S7 != 0, i4);
                    }
                    LiquidGlass$CamIconView liquidGlass$CamIconView = mainActivity2.J7;
                    if (liquidGlass$CamIconView != null) {
                        liquidGlass$CamIconView.setIconColor(mainActivity2.S7 != 0 ? i4 : -1);
                    }
                    mainActivity2.c5();
                    LiquidGlass$GlassButton liquidGlass$GlassButton = mainActivity2.q8;
                    if (liquidGlass$GlassButton != null) {
                        liquidGlass$GlassButton.setActiveStyle(mainActivity2.r8, i4);
                    }
                    mainActivity2.a3();
                    mainActivity2.Y2();
                    mainActivity2.Y7.setAccentColor(i4);
                    LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = mainActivity2.a8;
                    if (liquidGlass$LiquidSlider != null) {
                        liquidGlass$LiquidSlider.setAccentColor(i4);
                    }
                    LiquidGlass$LiquidSlider liquidGlass$LiquidSlider2 = mainActivity2.c8;
                    if (liquidGlass$LiquidSlider2 != null) {
                        liquidGlass$LiquidSlider2.setAccentColor(i4);
                    }
                    LiquidGlass$LiquidSlider liquidGlass$LiquidSlider3 = mainActivity2.e8;
                    if (liquidGlass$LiquidSlider3 != null) {
                        liquidGlass$LiquidSlider3.setAccentColor(i4);
                    }
                    LiquidGlassPreviewCard liquidGlassPreviewCard = mainActivity2.d8;
                    if (liquidGlassPreviewCard != null) {
                        liquidGlassPreviewCard.setAccentColor(i4);
                    }
                    LiquidGlass$LiquidSlider liquidGlass$LiquidSlider4 = mainActivity2.i8;
                    if (liquidGlass$LiquidSlider4 != null) {
                        liquidGlass$LiquidSlider4.setAccentColor(i4);
                    }
                    LiquidGlass$LiquidSlider liquidGlass$LiquidSlider5 = mainActivity2.l8;
                    if (liquidGlass$LiquidSlider5 != null) {
                        liquidGlass$LiquidSlider5.setAccentColor(i4);
                    }
                    mainActivity2.g8.setAccentColor(i4);
                    mainActivity2.Da.setAccentColor(i4);
                    mainActivity2.Ba.setTextColor(i4);
                    mainActivity2.Oa.setAccentColor(i4);
                    LiquidGlass$PhotoProgressView liquidGlass$PhotoProgressView = mainActivity2.S3;
                    if (liquidGlass$PhotoProgressView != null) {
                        liquidGlass$PhotoProgressView.setAccentColor(i4);
                    }
                    ui1 ui1Var = mainActivity2.Fa;
                    if (ui1Var != null) {
                        ui1Var.f(i4);
                    }
                    gr0 gr0Var = mainActivity2.F9;
                    if (gr0Var != null) {
                        gr0Var.invalidate();
                    }
                    du duVar = mainActivity2.B9;
                    if (duVar != null && duVar.l != i4) {
                        duVar.l = i4;
                        duVar.e.setColor(i4);
                        duVar.invalidate();
                    }
                    if (mainActivity2.X5) {
                        mainActivity2.O4();
                    }
                    LiquidGlass$CineApertureRulerView liquidGlass$CineApertureRulerView = mainActivity2.j9;
                    if (liquidGlass$CineApertureRulerView != null) {
                        liquidGlass$CineApertureRulerView.setAccentColor(i4);
                    }
                    LiquidGlass$GlassButton liquidGlass$GlassButton2 = mainActivity2.c9;
                    if (liquidGlass$GlassButton2 != null) {
                        liquidGlass$GlassButton2.setActiveStyle(mainActivity2.v2 != 0, i4);
                    }
                    LiquidGlass$GlassButton liquidGlass$GlassButton3 = mainActivity2.d9;
                    if (liquidGlass$GlassButton3 != null) {
                        liquidGlass$GlassButton3.setActiveStyle(mainActivity2.A2, i4);
                    }
                    LiquidGlass$CircleIconButton liquidGlass$CircleIconButton2 = mainActivity2.m9;
                    if (liquidGlass$CircleIconButton2 != null) {
                        liquidGlass$CircleIconButton2.setActive(mainActivity2.v2 != 0, i4);
                    }
                    mainActivity2.j7.setAccentColor(i4);
                    mainActivity2.h7.setAccentColor(i4);
                    mainActivity2.e5();
                    if (mainActivity2.n1 != null && mainActivity2.t1()) {
                        mainActivity2.n1.D(mainActivity2.J());
                        break;
                    }
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                ad adVar4 = (ad) this.b;
                adVar4.getClass();
                yh.m(view, 0);
                int i5 = 0;
                while (true) {
                    ArrayList arrayList3 = (ArrayList) this.c;
                    int size = arrayList3.size();
                    int i6 = this.d;
                    if (i5 >= size) {
                        ((IntConsumer) this.e).accept(i6);
                    } else {
                        adVar4.m((TextView) arrayList3.get(i5), i5 == i6);
                        i5++;
                    }
                    break;
                }
                break;
            case 4:
                ad adVar5 = (ad) this.b;
                adVar5.getClass();
                yh.m(view, 0);
                int i7 = 0;
                while (true) {
                    ArrayList arrayList4 = (ArrayList) this.c;
                    int size2 = arrayList4.size();
                    int i8 = this.d;
                    if (i7 >= size2) {
                        cc ccVar = (cc) this.e;
                        int i9 = ccVar.a;
                        ad adVar6 = ccVar.b;
                        adVar6.getClass();
                        switch (i9) {
                            case 22:
                                z = i8 == 0;
                                wc wcVar4 = adVar6.l;
                                if (wcVar4 != null) {
                                    wcVar4.A = z;
                                }
                                mh0 mh0Var4 = adVar6.d;
                                if (mh0Var4 != null) {
                                    MainActivity mainActivity3 = mh0Var4.a;
                                    if (mainActivity3.A0 != z) {
                                        mainActivity3.A0 = z;
                                        ad0.f = z;
                                        mh0Var4.a.q3();
                                        ad0.d(mh0Var4.a.k7);
                                        MainActivity mainActivity4 = mh0Var4.a;
                                        if (mainActivity4.n1 != null && mainActivity4.t1()) {
                                            MainActivity mainActivity5 = mh0Var4.a;
                                            mainActivity5.n1.s(mainActivity5.J());
                                        }
                                    }
                                }
                                adVar6.post(new dc(adVar6, 14));
                                break;
                            case 23:
                                int i10 = i8 == 1 ? 27 : 26;
                                wc wcVar5 = adVar6.l;
                                if (wcVar5 != null) {
                                    wcVar5.B = i10;
                                }
                                mh0 mh0Var5 = adVar6.d;
                                if (mh0Var5 != null) {
                                    CaptureResult.Key key2 = MainActivity.Gb;
                                    MainActivity mainActivity6 = mh0Var5.a;
                                    mainActivity6.getClass();
                                    int i11 = i10 == 27 ? 27 : 26;
                                    if (mainActivity6.x7 != i11) {
                                        if (mainActivity6.D7) {
                                            mainActivity6.L0(false);
                                        }
                                        mainActivity6.x7 = i11;
                                        mainActivity6.e3();
                                        TextureView textureView = mainActivity6.b7;
                                        if (textureView != null && textureView.getWidth() > 0 && mainActivity6.b7.getHeight() > 0) {
                                            mainActivity6.m0(mainActivity6.b7.getWidth(), mainActivity6.b7.getHeight());
                                        }
                                        mainActivity6.q3();
                                    }
                                    if (mainActivity6.n1 != null && mainActivity6.t1()) {
                                        mainActivity6.n1.D(mainActivity6.J());
                                        break;
                                    }
                                }
                                break;
                            default:
                                z = i8 == 1;
                                wc wcVar6 = adVar6.l;
                                if (wcVar6 != null) {
                                    wcVar6.C = z;
                                }
                                mh0 mh0Var6 = adVar6.d;
                                if (mh0Var6 != null) {
                                    MainActivity mainActivity7 = mh0Var6.a;
                                    if (mainActivity7.W7 != z) {
                                        mainActivity7.W7 = z;
                                        mainActivity7.q3();
                                        if (mainActivity7.n1 != null && mainActivity7.t1()) {
                                            mainActivity7.n1.D(mainActivity7.J());
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    } else {
                        adVar5.m((TextView) arrayList4.get(i7), i7 == i8);
                        i7++;
                    }
                }
                break;
            default:
                vt vtVar = (vt) this.b;
                vtVar.getClass();
                yh.m(view, 0);
                int[] iArr = (int[]) this.e;
                int i12 = this.d;
                iArr[0] = i12;
                st stVar = vtVar.x;
                stVar.getClass();
                stVar.g = Math.max(0, Math.min(3, i12));
                stVar.invalidate();
                ((ob) this.c).run();
                break;
        }
    }

    public /* synthetic */ fc(ad adVar, ArrayList arrayList, int i, Object obj, int i2) {
        this.a = i2;
        this.b = adVar;
        this.c = arrayList;
        this.d = i;
        this.e = obj;
    }

    public /* synthetic */ fc(FrameLayout frameLayout, Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.b = frameLayout;
        this.e = obj;
        this.d = i;
        this.c = obj2;
    }
}
