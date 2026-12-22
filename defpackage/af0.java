package defpackage;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.hardware.camera2.CaptureResult;
import android.os.Handler;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.LiquidGlass$GlassButton;
import com.ellioxf.smoothcam.MainActivity;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class af0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ af0(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String string;
        ArrayList arrayList;
        int i = 2;
        int i2 = 3;
        switch (this.a) {
            case 0:
                CaptureResult.Key key = MainActivity.Gb;
                this.b.y2(5);
                return;
            case 1:
                CaptureResult.Key key2 = MainActivity.Gb;
                this.b.y2(4);
                return;
            case 2:
                CaptureResult.Key key3 = MainActivity.Gb;
                this.b.y2(4);
                return;
            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                CaptureResult.Key key4 = MainActivity.Gb;
                this.b.y2(6);
                return;
            case 4:
                CaptureResult.Key key5 = MainActivity.Gb;
                this.b.y2(13);
                return;
            case 5:
                CaptureResult.Key key6 = MainActivity.Gb;
                MainActivity mainActivity = this.b;
                if (mainActivity.z1()) {
                    mainActivity.m1();
                    mainActivity.R3(true);
                    return;
                }
                return;
            case 6:
                MainActivity mainActivity2 = this.b;
                if (mainActivity2.q2) {
                    return;
                }
                mainActivity2.m1();
                if (!mainActivity2.z1()) {
                    mainActivity2.y9 = 1;
                }
                mainActivity2.E3(true);
                return;
            case 7:
                CaptureResult.Key key7 = MainActivity.Gb;
                this.b.y2(10);
                return;
            case 8:
                CaptureResult.Key key8 = MainActivity.Gb;
                this.b.E4();
                return;
            case 9:
                CaptureResult.Key key9 = MainActivity.Gb;
                MainActivity mainActivity3 = this.b;
                if (mainActivity3.y1() || mainActivity3.q2) {
                    return;
                }
                if (mainActivity3.J8) {
                    mainActivity3.y2(4);
                    return;
                } else {
                    mainActivity3.N3(!mainActivity3.u4);
                    mainActivity3.e3();
                    return;
                }
            case 10:
                CaptureResult.Key key10 = MainActivity.Gb;
                this.b.y2(8);
                return;
            case 11:
                CaptureResult.Key key11 = MainActivity.Gb;
                this.b.y2(9);
                return;
            case 12:
                CaptureResult.Key key12 = MainActivity.Gb;
                this.b.y2(5);
                return;
            case 13:
                CaptureResult.Key key13 = MainActivity.Gb;
                MainActivity mainActivity4 = this.b;
                if (mainActivity4.y1()) {
                    return;
                }
                if (mainActivity4.S7 != 0) {
                    mainActivity4.m1();
                    return;
                } else {
                    mainActivity4.y2(1);
                    return;
                }
            case 14:
                MainActivity mainActivity5 = this.b;
                if (mainActivity5.D7) {
                    return;
                }
                mainActivity5.D7 = true;
                mainActivity5.C7 = new ArrayList(mainActivity5.W0());
                TextView textView = mainActivity5.F7;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                LiquidGlass$GlassButton liquidGlass$GlassButton = mainActivity5.K7;
                if (liquidGlass$GlassButton != null) {
                    liquidGlass$GlassButton.setVisibility(8);
                }
                LiquidGlass$GlassButton liquidGlass$GlassButton2 = mainActivity5.L7;
                if (liquidGlass$GlassButton2 != null) {
                    ad0.c(liquidGlass$GlassButton2, true, -ad0.f(mainActivity5, 8.0f));
                }
                LiquidGlass$GlassButton liquidGlass$GlassButton3 = mainActivity5.M7;
                if (liquidGlass$GlassButton3 != null) {
                    ad0.c(liquidGlass$GlassButton3, true, -ad0.f(mainActivity5, 8.0f));
                }
                mainActivity5.e3();
                mainActivity5.y2(15);
                return;
            case 15:
                CaptureResult.Key key14 = MainActivity.Gb;
                this.b.L0(false);
                return;
            case 16:
                CaptureResult.Key key15 = MainActivity.Gb;
                this.b.L0(true);
                return;
            case 17:
                CaptureResult.Key key16 = MainActivity.Gb;
                MainActivity mainActivity6 = this.b;
                mainActivity6.U();
                mainActivity6.s3();
                return;
            case 18:
                CaptureResult.Key key17 = MainActivity.Gb;
                MainActivity mainActivity7 = this.b;
                mainActivity7.getClass();
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.setOrdering(0);
                transitionSet.addTransition(new ChangeBounds().setDuration(ad0.a(360L)).setInterpolator(ad0.g));
                transitionSet.addTransition(new Fade(1).setDuration(ad0.a(220L)));
                transitionSet.addTransition(new Fade(2).setDuration(ad0.a(120L)));
                TransitionManager.beginDelayedTransition(mainActivity7.k7, transitionSet);
                mainActivity7.r8 = !mainActivity7.r8;
                mainActivity7.t4();
                return;
            case 19:
                CaptureResult.Key key18 = MainActivity.Gb;
                this.b.K3(true);
                return;
            case 20:
                CaptureResult.Key key19 = MainActivity.Gb;
                this.b.K3(false);
                return;
            case 21:
                MainActivity mainActivity8 = this.b;
                mainActivity8.p2.d(Math.max(450L, mainActivity8.n2));
                return;
            case 22:
                MainActivity mainActivity9 = this.b;
                CaptureResult.Key key20 = MainActivity.Gb;
                mainActivity9.m1();
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : mainActivity9.J6.entrySet()) {
                    sb.append((String) entry.getKey());
                    sb.append(": ");
                    for (si0 si0Var : (List) entry.getValue()) {
                        sb.append(si0Var.b);
                        sb.append("(");
                        sb.append(si0Var.c.getWidth());
                        sb.append("x");
                        sb.append(si0Var.c.getHeight());
                        sb.append(")");
                        sb.append(si0Var.d);
                        sb.append(" ");
                    }
                    sb.append("\n");
                }
                try {
                    str = mainActivity9.getPackageManager().getPackageInfo(mainActivity9.getPackageName(), 0).versionName;
                    break;
                } catch (Exception unused) {
                    str = "6.0 Alpha";
                }
                StringBuilder sb2 = new StringBuilder("Smooth Camera v");
                sb2.append(str);
                sb2.append("\n");
                sb2.append(mainActivity9.R6);
                sb2.append("\n--- PRO CAPABILITIES ---\nISO=");
                sb2.append(mainActivity9.q6);
                sb2.append("..");
                sb2.append(mainActivity9.r6);
                sb2.append(" SS=");
                sb2.append(MainActivity.V0(mainActivity9.s6));
                sb2.append("..");
                sb2.append(MainActivity.V0(mainActivity9.t6));
                sb2.append(" EV=");
                sb2.append(mainActivity9.v6);
                sb2.append("..");
                sb2.append(mainActivity9.w6);
                sb2.append(" (step=");
                sb2.append(mainActivity9.x6);
                sb2.append(") minFocusDist=");
                sb2.append(mainActivity9.y6);
                sb2.append("\n\n--- VIDEO SUPPORT (ID=");
                sb2.append(mainActivity9.e0 != null ? mainActivity9.e0.a : "-");
                sb2.append(") ---\n");
                sb2.append((Object) sb);
                sb2.append("\n--- STATUS ---\naktif=");
                sb2.append(mainActivity9.e0 != null ? mainActivity9.e0.a : "null");
                sb2.append(" prev=");
                sb2.append(mainActivity9.P6);
                sb2.append("x");
                sb2.append(mainActivity9.Q6);
                sb2.append(" rot=");
                sb2.append(mainActivity9.Q);
                sb2.append("° zoom=");
                sb2.append(mainActivity9.k2);
                sb2.append(" eisMode=");
                sb2.append(mainActivity9.t2);
                sb2.append("\nEIS std=[");
                sb2.append(mainActivity9.X6);
                sb2.append("] OIS=[");
                sb2.append(mainActivity9.Y6);
                sb2.append("]\nstabMode(app)=");
                sb2.append(mainActivity9.q3);
                sb2.append(" vendorEisKeys=");
                sb2.append(mainActivity9.y3);
                sb2.append("\nsoftEIS: ");
                r61 r61Var = mainActivity9.F3;
                sb2.append(r61Var != null ? r61Var.E() : "off");
                sb2.append("\nslow-mo opts=");
                ArrayList<qi0> arrayList2 = mainActivity9.U3;
                if (arrayList2.isEmpty()) {
                    string = "tidak didukung";
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    for (qi0 qi0Var : arrayList2) {
                        sb3.append(qi0Var.a);
                        sb3.append("fps@");
                        sb3.append(qi0Var.b);
                        sb3.append(' ');
                    }
                    string = sb3.toString();
                }
                sb2.append(string);
                sb2.append("\nvendorChars: ");
                sb2.append(mainActivity9.C3);
                sb2.append(" mtkEisVal=");
                sb2.append(mainActivity9.D3);
                sb2.append("\nvendor dicoba: ");
                sb2.append(mainActivity9.S6);
                sb2.append("\nhasil HAL: stab=");
                sb2.append(mainActivity9.T6);
                sb2.append(" ois=");
                sb2.append(mainActivity9.U6);
                sb2.append(" ");
                sb2.append(mainActivity9.V6);
                sb2.append("\nvendor avail: ");
                sb2.append(mainActivity9.W6);
                sb2.append("\neisLimits=");
                sb2.append(mainActivity9.E0());
                sb2.append(" xiaomiRecordKeys=");
                sb2.append(mainActivity9.z3);
                sb2.append("\nlastDiag=");
                sb2.append(mainActivity9.v1);
                sb2.append("\ngl=");
                sb2.append(sv0.d4);
                sb2.append(" pipeErr=");
                String strP = z1.p(sb2, sv0.e4, "\n");
                TextView textView2 = new TextView(mainActivity9);
                textView2.setText(strP);
                textView2.setTextIsSelectable(true);
                textView2.setTextSize(10.0f);
                textView2.setTypeface(Typeface.MONOSPACE);
                textView2.setPadding(ad0.f(mainActivity9, 14.0f), ad0.f(mainActivity9, 14.0f), ad0.f(mainActivity9, 14.0f), ad0.f(mainActivity9, 14.0f));
                ScrollView scrollView = new ScrollView(mainActivity9);
                scrollView.addView(textView2);
                new AlertDialog.Builder(mainActivity9).setTitle("Camera Report").setView(scrollView).setPositiveButton("Copy", new bg0(i, mainActivity9, strP)).setNegativeButton("Dump EIS", new yf0(mainActivity9, 1)).setNeutralButton("Share", new bg0(i2, mainActivity9, strP)).show();
                return;
            case 23:
                MainActivity mainActivity10 = this.b;
                CaptureResult.Key key21 = MainActivity.Gb;
                mainActivity10.m1();
                Context applicationContext = mainActivity10.getApplicationContext();
                Object obj = new Object();
                Handler handler = hm.q;
                if (handler != null && hm.w) {
                    boolean[] zArr = {false};
                    handler.post(new y1(applicationContext, obj, zArr, 14));
                    synchronized (obj) {
                        long jCurrentTimeMillis = System.currentTimeMillis() + 600;
                        while (!zArr[0]) {
                            long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                            if (jCurrentTimeMillis2 > 0) {
                                try {
                                    obj.wait(jCurrentTimeMillis2);
                                } catch (InterruptedException unused2) {
                                }
                            }
                        }
                        break;
                    }
                }
                File[] fileArrListFiles = hm.N(applicationContext).listFiles(new w21(0));
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    arrayList = new ArrayList();
                } else {
                    Arrays.sort(fileArrListFiles, new i3(12));
                    arrayList = new ArrayList();
                    for (int i3 = 0; i3 < Math.min(3, fileArrListFiles.length); i3++) {
                        arrayList.add(fileArrListFiles[i3]);
                    }
                }
                if (arrayList.isEmpty()) {
                    Toast.makeText(mainActivity10, r7.c("share_log_empty"), 0).show();
                    return;
                }
                String[] strArr = new String[arrayList.size()];
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    File file = (File) arrayList.get(i4);
                    strArr[i4] = file.getName() + "\n" + simpleDateFormat.format(new Date(file.lastModified())) + " · " + Math.max(1L, file.length() / 1024) + " KB";
                }
                new AlertDialog.Builder(mainActivity10, R.style.Theme.DeviceDefault.Dialog.Alert).setTitle(r7.c("share_log_title") + "\n" + r7.c("share_log_hint")).setItems(strArr, new dy(mainActivity10, arrayList, 3)).setNegativeButton(r7.c("cancel"), (DialogInterface.OnClickListener) null).show();
                return;
            case 24:
                CaptureResult.Key key22 = MainActivity.Gb;
                this.b.y2(20);
                return;
            case 25:
                MainActivity mainActivity11 = this.b;
                mainActivity11.H3(!mainActivity11.c2);
                return;
            case 26:
                CaptureResult.Key key23 = MainActivity.Gb;
                MainActivity mainActivity12 = this.b;
                if (mainActivity12.y1()) {
                    return;
                }
                yh.m(view, 1);
                mainActivity12.oa = !mainActivity12.oa;
                mainActivity12.q3();
                mainActivity12.c3();
                mainActivity12.s3();
                mainActivity12.g4(r7.c(mainActivity12.oa ? "isp_clean" : "isp_std"), mainActivity12.oa, 850L);
                return;
            case 27:
                MainActivity mainActivity13 = this.b;
                CaptureResult.Key key24 = MainActivity.Gb;
                if (mainActivity13.y1()) {
                    return;
                }
                if (!mainActivity13.u || mainActivity13.t) {
                    Toast.makeText(mainActivity13, r7.c("raw_not_supported"), 0).show();
                    return;
                }
                yh.m(view, 1);
                mainActivity13.pa = !mainActivity13.pa;
                mainActivity13.q3();
                mainActivity13.c3();
                boolean z = mainActivity13.pa;
                mainActivity13.g4(z ? "RAW+DNG" : "JPG", z, 850L);
                mainActivity13.m4();
                return;
            case 28:
                MainActivity mainActivity14 = this.b;
                int i5 = mainActivity14.p6;
                if (i5 == 0) {
                    mainActivity14.B6 = null;
                } else if (i5 == 1) {
                    mainActivity14.C6 = null;
                } else if (i5 == 2) {
                    mainActivity14.D6 = 0;
                } else if (i5 == 3) {
                    mainActivity14.E6 = 1;
                    mainActivity14.F6 = null;
                } else if (i5 == 4) {
                    mainActivity14.I6 = null;
                }
                mainActivity14.c3();
                mainActivity14.s3();
                return;
            default:
                CaptureResult.Key key25 = MainActivity.Gb;
                this.b.y2(17);
                return;
        }
    }
}
