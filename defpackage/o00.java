package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o00 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ c20 e;

    public /* synthetic */ o00(c20 c20Var, int i) {
        this.d = i;
        this.e = c20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        Object obj = null;
        switch (this.d) {
            case 0:
                c20 c20Var = this.e;
                wq.f = c20Var.p.a();
                c20Var.N(false);
                Toast.makeText(c20Var.d, m20.e("Edits copied"), 0).show();
                break;
            case 1:
                c20 c20Var2 = this.e;
                c20Var2.getClass();
                Object obj2 = wq.f;
                if (obj2 != null && v10.class.isInstance(obj2)) {
                    obj = obj2;
                }
                v10 v10Var = (v10) obj;
                if (v10Var != null) {
                    c20Var2.x();
                    v10 v10Var2 = c20Var2.p;
                    long j = v10Var2.s;
                    long j2 = v10Var2.t;
                    long j3 = v10Var2.v;
                    boolean z = v10Var2.u;
                    v10 v10VarA = v10Var.a();
                    c20Var2.p = v10VarA;
                    if (c20Var2.A || c20Var2.B) {
                        v10VarA.s = j;
                        v10VarA.t = j2;
                        v10VarA.v = j3;
                        v10VarA.u = z;
                    }
                    c20Var2.v();
                    c20Var2.W();
                    c20Var2.N(false);
                }
                break;
            case 2:
                c20 c20Var3 = this.e;
                c20Var3.N(false);
                if (!c20Var3.A) {
                    c20Var3.H(true);
                } else {
                    c20Var3.I(true);
                }
                break;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                c20 c20Var4 = this.e;
                boolean z2 = !c20Var4.i;
                c20Var4.f(c20Var4.l, z2);
                gz gzVar = c20Var4.h;
                if (gzVar != null) {
                    GalleryActivity galleryActivity = gzVar.e;
                    galleryActivity.z = z2;
                    galleryActivity.getSharedPreferences("smoothcam_prefs", 0).edit().putBoolean("gallery_dark_theme", z2).apply();
                    galleryActivity.d();
                }
                break;
            case 4:
                c20 c20Var5 = this.e;
                boolean z3 = c20Var5.w;
                c20Var5.w = !z3;
                c20Var5.R0.setVisibility(z3 ? 8 : 0);
                c20Var5.N(false);
                break;
            case 5:
                c20 c20Var6 = this.e;
                c20Var6.N(false);
                gz gzVar2 = c20Var6.h;
                if (gzVar2 != null && (uri = c20Var6.m) != null) {
                    String str = c20Var6.n;
                    int[] iArr = GalleryActivity.f4;
                    GalleryActivity galleryActivity2 = gzVar2.e;
                    galleryActivity2.getClass();
                    try {
                        Intent intent = new Intent("android.intent.action.EDIT");
                        if (str == null) {
                            str = "*/*";
                        }
                        intent.setDataAndType(uri, str);
                        intent.addFlags(3);
                        galleryActivity2.startActivity(Intent.createChooser(intent, m20.e("Edit dengan editor pihak ke-3")));
                    } catch (Exception unused) {
                        Toast.makeText(galleryActivity2, m20.e("Tidak ada aplikasi editor ditemukan"), 0).show();
                        return;
                    }
                    break;
                }
                break;
            case 6:
                c20 c20Var7 = this.e;
                c20Var7.w();
                c20Var7.N(false);
                break;
            case 7:
                c20 c20Var8 = this.e;
                v10 v10Var3 = (v10) c20Var8.q.c(c20Var8.p.a());
                if (v10Var3 != null) {
                    c20Var8.p = v10Var3;
                    c20Var8.S();
                    c20Var8.v();
                    c20Var8.W();
                    if (!c20Var8.A && c20Var8.s == 5) {
                        c20Var8.C();
                    }
                }
                c20Var8.N(false);
                break;
            case 8:
                c20 c20Var9 = this.e;
                c20Var9.v = !c20Var9.v;
                c20Var9.A();
                break;
            case 9:
                c20 c20Var10 = this.e;
                c20Var10.x();
                v10 v10Var4 = c20Var10.p;
                v10Var4.q = !v10Var4.q;
                c20Var10.v();
                c20Var10.A();
                break;
            case 10:
                c20 c20Var11 = this.e;
                c20Var11.u = 0;
                c20Var11.B();
                c20Var11.W();
                break;
            case 11:
                c20 c20Var12 = this.e;
                if (c20Var12.p.w) {
                    c20Var12.x();
                    c20Var12.p.w = false;
                    c20Var12.v();
                    c20Var12.C();
                }
                break;
            case 12:
                c20 c20Var13 = this.e;
                c20Var13.x();
                v10 v10Var5 = c20Var13.p;
                v10Var5.B = 100;
                v10Var5.C = 91;
                v10Var5.D = 100;
                v10Var5.A = "Indonesia";
                v10Var5.y = false;
                v10Var5.z = "";
                c20Var13.v();
                c20Var13.C();
                break;
            case 13:
                c20 c20Var14 = this.e;
                c20Var14.x();
                v10 v10Var6 = c20Var14.p;
                v10Var6.r = !v10Var6.r;
                c20Var14.v();
                break;
            case 14:
                c20 c20Var15 = this.e;
                c20Var15.x();
                v10 v10Var7 = c20Var15.p;
                v10Var7.u = !v10Var7.u;
                c20Var15.v();
                break;
            case 15:
                c20 c20Var16 = this.e;
                c20Var16.N(!c20Var16.y);
                break;
            case 16:
                c20 c20Var17 = this.e;
                c20Var17.w = false;
                c20Var17.R0.setVisibility(8);
                break;
            case 17:
                this.e.X();
                break;
            case 18:
                c20 c20Var18 = this.e;
                if (c20Var18.B && c20Var18.p.u) {
                    c20Var18.x();
                    c20Var18.p.v = c20Var18.F;
                    Bitmap bitmap = c20Var18.I;
                    if (bitmap == null || bitmap.isRecycled()) {
                        File file = c20Var18.G;
                        if (file != null && file.exists()) {
                            c20Var18.f.execute(new g10(c20Var18, c20Var18.F, c20Var18.b0, 0));
                        }
                    } else {
                        c20Var18.o = c20Var18.I;
                        c20Var18.I = null;
                    }
                    y10 y10Var = c20Var18.f1;
                    if (y10Var != null) {
                        y10Var.d(c20Var18.p.v);
                    }
                    yh.m(c20Var18, 2);
                    c20Var18.a0(0.0f, false);
                    c20Var18.v();
                    Toast.makeText(c20Var18.d, m20.e("Key Photo updated"), 0).show();
                    break;
                }
                break;
            case 19:
                this.e.o(true);
                break;
            case 20:
                c20 c20Var19 = this.e;
                if (!c20Var19.A) {
                    c20Var19.H(false);
                } else {
                    c20Var19.I(false);
                }
                break;
            case 21:
                c20 c20Var20 = this.e;
                c20Var20.x();
                v10 v10Var8 = c20Var20.p;
                v10Var8.i = !v10Var8.i;
                c20Var20.v();
                break;
            case 22:
                c20 c20Var21 = this.e;
                c20Var21.x();
                v10 v10Var9 = c20Var21.p;
                v10Var9.h = (v10Var9.h + 3) % 4;
                c20Var21.v();
                break;
            case 23:
                this.e.w();
                break;
            case 24:
                c20 c20Var22 = this.e;
                c20Var22.N(!c20Var22.y);
                break;
            case 25:
                c20 c20Var23 = this.e;
                c20Var23.x();
                v10 v10Var10 = c20Var23.p;
                v10Var10.r = !v10Var10.r;
                c20Var23.h();
                c20Var23.v();
                break;
            case 26:
                c20 c20Var24 = this.e;
                c20Var24.N(!c20Var24.y);
                break;
            case 27:
                TextView textView = this.e.g1;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                break;
            case 28:
                FrameLayout frameLayout = this.e.a1;
                if (frameLayout != null) {
                    frameLayout.setVisibility(4);
                }
                break;
            default:
                c20 c20Var25 = this.e;
                TextView textView2 = c20Var25.g1;
                if (textView2 != null) {
                    textView2.animate().alpha(0.0f).setDuration(220L).withEndAction(new o00(c20Var25, 27)).start();
                }
                break;
        }
    }
}
