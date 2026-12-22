package com.ellioxf.smoothcam;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentUris;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.ExifInterface;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.a00;
import defpackage.ad0;
import defpackage.ay;
import defpackage.az;
import defpackage.b00;
import defpackage.c00;
import defpackage.c20;
import defpackage.cd;
import defpackage.cy;
import defpackage.cz;
import defpackage.dz;
import defpackage.e00;
import defpackage.ec;
import defpackage.ez;
import defpackage.f60;
import defpackage.ft;
import defpackage.g00;
import defpackage.gz;
import defpackage.h00;
import defpackage.hy;
import defpackage.hz;
import defpackage.i10;
import defpackage.i3;
import defpackage.iz;
import defpackage.jc0;
import defpackage.jz;
import defpackage.kz;
import defpackage.lz;
import defpackage.m00;
import defpackage.m20;
import defpackage.mt;
import defpackage.mz;
import defpackage.ny;
import defpackage.nz;
import defpackage.oz;
import defpackage.px;
import defpackage.pz;
import defpackage.qh;
import defpackage.qx;
import defpackage.qy;
import defpackage.qz;
import defpackage.r7;
import defpackage.r71;
import defpackage.rf;
import defpackage.sy;
import defpackage.sz;
import defpackage.tx;
import defpackage.tz;
import defpackage.ux;
import defpackage.uz;
import defpackage.vx;
import defpackage.vz;
import defpackage.w1;
import defpackage.wx;
import defpackage.wz;
import defpackage.x1;
import defpackage.xx;
import defpackage.xy;
import defpackage.xz;
import defpackage.y1;
import defpackage.yh;
import defpackage.yy;
import defpackage.z1;
import defpackage.zx;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class GalleryActivity extends Activity {
    public static final int[] f4 = {2, 3, 5, 7};
    public static final Pattern g4 = Pattern.compile("MicroVideoOffset=\"(\\d+)\"");
    public static final Pattern h4 = Pattern.compile("Semantic=\"MotionPhoto\"[^>]*Length=\"(\\d+)\"");
    public LinearLayout A0;
    public TextView A1;
    public FrameLayout A2;
    public LinearLayout A3;
    public TextView B0;
    public TextView B1;
    public FrameLayout B2;
    public FrameLayout B3;
    public TextView C0;
    public LinearLayout C1;
    public g00 C2;
    public e00 C3;
    public LinearLayout D0;
    public LinearLayout D1;
    public e00 D2;
    public LiquidGlass$LiquidGlassPanel D3;
    public c00 E0;
    public LinearLayout E1;
    public FrameLayout E2;
    public LiquidGlass$LiquidGlassPanel E3;
    public c00 F0;
    public View F1;
    public TextView F2;
    public LiquidGlass$LiquidGlassPanel F3;
    public FrameLayout G0;
    public TextView G1;
    public TextView G2;
    public TextView G3;
    public LiquidGlass$LiquidGlassPanel H0;
    public TextView H1;
    public LiquidGlass$LiquidGlassPanel H2;
    public LinearLayout I0;
    public LiquidGlass$LiquidGlassPanel I2;
    public FrameLayout J;
    public xz J0;
    public FrameLayout J1;
    public LiquidGlass$LiquidGlassPanel J2;
    public FrameLayout K;
    public TextView K0;
    public LinearLayout K1;
    public TextView K2;
    public m00 L;
    public LinearLayout L0;
    public LinearLayout L1;
    public sz L2;
    public TextureView M;
    public LiquidGlass$LiquidGlassPanel M0;
    public LinearLayout M1;
    public LinearLayout M2;
    public View M3;
    public Surface N;
    public LinearLayout N0;
    public View N1;
    public sz N2;
    public MediaPlayer O;
    public LiquidGlass$LiquidGlassPanel O0;
    public View O1;
    public LinearLayout O2;
    public SimpleDateFormat O3;
    public vz P;
    public TextView P0;
    public c00 P1;
    public FrameLayout P2;
    public SimpleDateFormat P3;
    public ParcelFileDescriptor Q;
    public FrameLayout Q0;
    public TextView Q1;
    public LinearLayout Q2;
    public SimpleDateFormat Q3;
    public File R;
    public c00 R0;
    public TextView R1;
    public LiquidGlass$LiquidGlassPanel R2;
    public SimpleDateFormat R3;
    public String S;
    public LiquidGlass$LiquidGlassPanel S0;
    public TextView S1;
    public a00 S2;
    public SimpleDateFormat S3;
    public File T;
    public LinearLayout T0;
    public TextView T1;
    public a00 T2;
    public SimpleDateFormat T3;
    public c00 U0;
    public TextView U1;
    public View U2;
    public SimpleDateFormat U3;
    public TextView V0;
    public TextView V1;
    public LiquidGlass$LiquidGlassPanel V2;
    public SimpleDateFormat V3;
    public LiquidGlass$LiquidSlider W0;
    public TextView W1;
    public LiquidGlass$LiquidGlassPanel W2;
    public final Date W3;
    public TextView X0;
    public TextView X1;
    public TextView X2;
    public hz X3;
    public c00 Y0;
    public TextView Y1;
    public hz Y3;
    public TextView Z1;
    public int Z3;
    public TextView a2;
    public final lz a4;
    public LinearLayout b1;
    public TextView b2;
    public final lz b4;
    public HorizontalScrollView c1;
    public TextView c2;
    public ez c4;
    public LinearLayout d1;
    public LinearLayout d2;
    public int d4;
    public Drawable.ConstantState e4;
    public FrameLayout g1;
    public c00 h1;
    public FrameLayout h3;
    public LiquidGlass$LiquidGlassPanel i1;
    public e00 i3;
    public LinearLayout j1;
    public FrameLayout j2;
    public FrameLayout j3;
    public c00 k1;
    public LiquidGlass$LiquidGlassPanel k2;
    public sz k3;
    public c00 l1;
    public LinearLayout l2;
    public LinearLayout l3;
    public c00 m1;
    public LinearLayout m3;
    public pz n;
    public c00 n1;
    public c20 n2;
    public LinearLayout n3;
    public pz o;
    public FrameLayout o1;
    public wz o2;
    public LiquidGlass$LiquidGlassPanel o3;
    public pz p;
    public LinearLayout p1;
    public wz p2;
    public EditText p3;
    public FrameLayout q0;
    public ScrollView q1;
    public wz q2;
    public c00 q3;
    public EditText r1;
    public wz r2;
    public LiquidGlass$LiquidGlassPanel r3;
    public TextView s1;
    public wz s2;
    public TextView t1;
    public c00 t2;
    public TextView u1;
    public c00 u2;
    public FrameLayout u3;
    public TextView v1;
    public c00 v2;
    public sz v3;
    public LinearLayout w0;
    public TextView w1;
    public xz w2;
    public FrameLayout w3;
    public FrameLayout x0;
    public xz x1;
    public TextView x2;
    public ImageView x3;
    public c00 y0;
    public TextView y1;
    public TextView y2;
    public TextView y3;
    public LiquidGlass$LiquidGlassPanel z0;
    public TextView z1;
    public LinearLayout z2;
    public TextView z3;
    public final cd d = new cd(1);
    public final Handler e = new Handler(Looper.getMainLooper());
    public final ExecutorService f = Executors.newFixedThreadPool(2, new rf(1));
    public final ExecutorService g = Executors.newSingleThreadExecutor(new rf(2));
    public final jc0 h = new jc0();
    public final jc0 i = new jc0();
    public final jc0 j = new jc0();
    public int k = -16087809;
    public boolean l = false;
    public volatile boolean m = true;
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final LinkedHashMap s = new LinkedHashMap();
    public final Object t = new Object();
    public final HashSet u = new HashSet();
    public final Set v = Collections.synchronizedSet(new HashSet());
    public boolean w = false;
    public int x = 1;
    public int y = 0;
    public boolean z = true;
    public boolean A = false;
    public boolean B = false;
    public final lz C = new lz(this, 0);
    public int D = 0;
    public final ArrayList E = new ArrayList();
    public int F = 0;
    public int G = 0;
    public int H = 0;
    public int I = 0;
    public int U = 0;
    public int V = 0;
    public int W = 0;
    public boolean X = false;
    public boolean Y = false;
    public boolean Z = false;
    public boolean a0 = false;
    public boolean b0 = false;
    public int c0 = 0;
    public int d0 = 0;
    public int e0 = 0;
    public int f0 = 0;
    public int g0 = 0;
    public int h0 = 0;
    public float i0 = 0.0f;
    public long j0 = 0;
    public int k0 = -1;
    public int l0 = -1;
    public float m0 = -1.0f;
    public float n0 = -1.0f;
    public float o0 = -1.0f;
    public float p0 = -1.0f;
    public float r0 = 0.0f;
    public final Rect s0 = new Rect();
    public boolean t0 = false;
    public boolean u0 = false;
    public boolean v0 = false;
    public boolean Z0 = false;
    public long a1 = 0;
    public final HashMap e1 = new HashMap();
    public final HashMap f1 = new HashMap();
    public boolean I1 = false;
    public boolean e2 = false;
    public long f2 = 0;
    public Calendar g2 = Calendar.getInstance();
    public Calendar h2 = Calendar.getInstance();
    public TimeZone i2 = TimeZone.getDefault();
    public boolean m2 = false;
    public boolean Y2 = false;
    public final HashSet Z2 = new HashSet();
    public String a3 = "";
    public int b3 = 0;
    public boolean c3 = false;
    public int d3 = 2;
    public int e3 = -1;
    public boolean f3 = true;
    public final ArrayList g3 = new ArrayList();
    public boolean s3 = false;
    public final ArrayList t3 = new ArrayList();
    public boolean H3 = false;
    public String I3 = "";
    public int J3 = 0;
    public boolean K3 = false;
    public final Rect L3 = new Rect();
    public float N3 = 0.0f;

    public GalleryActivity() {
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        this.W3 = new Date();
        this.Z3 = 0;
        this.a4 = new lz(this, 1);
        this.b4 = new lz(this, 2);
        this.d4 = 0;
    }

    public static void B0(LiquidGlass$LiquidSlider liquidGlass$LiquidSlider, boolean z) {
        if (liquidGlass$LiquidSlider == null) {
            return;
        }
        liquidGlass$LiquidSlider.setTrackColors(z ? 1258291199 : 721420288, z ? 956301311 : 570425344);
        liquidGlass$LiquidSlider.setAccentColor(z ? -167772161 : -434891237);
    }

    public static GradientDrawable G(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(i3);
        if (i4 > 0) {
            gradientDrawable.setStroke(Math.max(1, i4), i2);
        }
        return gradientDrawable;
    }

    public static void a(GalleryActivity galleryActivity, int i, float f, float f2, boolean z) {
        int iMax;
        int i2;
        if (galleryActivity.M2 == null || galleryActivity.L2 == null || (iMax = Math.max(0, Math.min(3, i))) == galleryActivity.x) {
            return;
        }
        ArrayList<int[]> arrayList = galleryActivity.g3;
        if (!arrayList.isEmpty()) {
            int iRound = Math.round(f2) + galleryActivity.L2.getScrollY();
            i2 = ((int[]) r71.c(1, arrayList))[2];
            for (int[] iArr : arrayList) {
                if (iRound >= iArr[0] && iRound <= iArr[1]) {
                    i2 = iArr[2];
                    break;
                }
            }
        } else {
            i2 = -1;
        }
        galleryActivity.x = iMax;
        galleryActivity.getSharedPreferences("smoothcam_gallery", 0).edit().putInt("grid_col_tier_v1", galleryActivity.x).apply();
        yh.m(galleryActivity.L2, 1);
        galleryActivity.Y(false);
        galleryActivity.M2.setPivotX(f);
        galleryActivity.M2.setAlpha(0.72f);
        float f3 = z ? 1.12f : 0.88f;
        galleryActivity.M2.setScaleX(f3);
        galleryActivity.M2.setScaleY(f3);
        galleryActivity.L2.post(new ec(galleryActivity, i2, f2, 1));
    }

    public static View t(ViewGroup viewGroup, int i) {
        View viewT;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            Object tag = childAt.getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewT = t((ViewGroup) childAt, i)) != null) {
                return viewT;
            }
        }
        return null;
    }

    public static String v(long j) {
        long jMax = Math.max(0L, j / 1000);
        return String.format(Locale.US, "%d:%02d", Long.valueOf(jMax / 60), Long.valueOf(jMax % 60));
    }

    public final void A(String str, String str2) {
        this.f.execute(new y1(this, str, str2, 6));
    }

    public final void A0() {
        if (this.B) {
            this.B = false;
            this.e.removeCallbacks(this.C);
            k0(false);
        }
    }

    public final void B(h00 h00Var, ImageView imageView) {
        String string = h00Var.a.toString();
        Bitmap bitmap = (Bitmap) this.o.get(string);
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        imageView.setTag(string);
        this.f.execute(new px(this, h00Var, string, imageView, 0));
    }

    public final Bitmap C(Uri uri) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(this, uri);
            Bitmap scaledFrameAtTime = Build.VERSION.SDK_INT >= 27 ? mediaMetadataRetriever.getScaledFrameAtTime(0L, 2, 720, 720) : mediaMetadataRetriever.getFrameAtTime(0L, 2);
            if (scaledFrameAtTime != null) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
                return scaledFrameAtTime;
            }
        } catch (Throwable unused2) {
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Exception unused3) {
        }
        return yh.v(this, uri, true, 720);
    }

    public final void C0() {
        if (this.K1 == null) {
            return;
        }
        boolean z = this.z;
        int i = z ? -15461095 : -855305;
        int i2 = z ? -14802904 : -1;
        int i3 = z ? -657670 : -15460837;
        int i4 = z ? -1426063361 : -7434605;
        int i5 = z ? 587202559 : 402653184;
        int i6 = z ? -13947336 : -1512978;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(new float[]{q(26.0f), q(26.0f), q(26.0f), q(26.0f), 0.0f, 0.0f, 0.0f, 0.0f});
        this.K1.setBackground(gradientDrawable);
        LinearLayout linearLayout = this.L1;
        if (linearLayout != null) {
            linearLayout.setBackground(G(i2, 0, q(20.0f), 0));
        }
        LinearLayout linearLayout2 = this.M1;
        if (linearLayout2 != null) {
            linearLayout2.setBackground(G(i2, 0, q(20.0f), 0));
        }
        View view = this.N1;
        if (view != null) {
            view.setBackgroundColor(i5);
        }
        View view2 = this.O1;
        if (view2 != null) {
            view2.setBackgroundColor(i5);
        }
        c00 c00Var = this.P1;
        if (c00Var != null) {
            c00Var.a(this.z);
        }
        TextView textView = this.R1;
        if (textView != null) {
            textView.setTextColor(i3);
        }
        TextView textView2 = this.S1;
        if (textView2 != null) {
            textView2.setTextColor(i3);
        }
        TextView textView3 = this.T1;
        if (textView3 != null) {
            textView3.setTextColor(i3);
        }
        TextView textView4 = this.U1;
        if (textView4 != null) {
            textView4.setTextColor(i4);
        }
        TextView textView5 = this.V1;
        if (textView5 != null) {
            textView5.setTextColor(i4);
        }
        TextView textView6 = this.W1;
        if (textView6 != null) {
            textView6.setTextColor(i3);
        }
        TextView textView7 = this.X1;
        if (textView7 != null) {
            textView7.setTextColor(i3);
        }
        TextView textView8 = this.Y1;
        if (textView8 != null) {
            textView8.setTextColor(i3);
            this.Y1.setBackground(G(i6, 0, q(12.0f), 0));
        }
        TextView textView9 = this.Z1;
        if (textView9 != null) {
            textView9.setTextColor(i3);
        }
        TextView textView10 = this.a2;
        if (textView10 != null) {
            textView10.setTextColor(i4);
        }
        if (this.e2) {
            V();
        }
    }

    public final Bitmap D(String str) {
        if (str == null) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.n.get(str);
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmap2 = (Bitmap) this.o.get(str);
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        return bitmap2;
    }

    public final void D0() {
        if (this.p1 == null) {
            return;
        }
        boolean z = this.z;
        int i = z ? -15461095 : -1;
        int i2 = z ? -14539732 : -855049;
        int i3 = z ? -14802904 : -723463;
        int i4 = z ? -657670 : -15460837;
        int i5 = z ? -1426063361 : -9933706;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(new float[]{q(26.0f), q(26.0f), q(26.0f), q(26.0f), 0.0f, 0.0f, 0.0f, 0.0f});
        this.p1.setBackground(gradientDrawable);
        LinearLayout linearLayout = this.D1;
        if (linearLayout != null) {
            linearLayout.setBackground(G(i2, 0, q(22.0f), 0));
        }
        LinearLayout linearLayout2 = this.C1;
        if (linearLayout2 != null) {
            linearLayout2.setBackground(G(i3, 0, q(20.0f), 0));
        }
        LinearLayout linearLayout3 = this.E1;
        if (linearLayout3 != null) {
            linearLayout3.setBackground(G(i3, this.z ? 587202559 : 369098752, q(20.0f), q(0.7f)));
        }
        View view = this.F1;
        if (view != null) {
            view.setBackgroundColor(this.z ? 587202559 : 402653184);
        }
        EditText editText = this.r1;
        if (editText != null) {
            editText.setTextColor(i4);
            this.r1.setHintTextColor(i5);
        }
        TextView textView = this.s1;
        if (textView != null) {
            textView.setTextColor(i4);
        }
        TextView textView2 = this.u1;
        if (textView2 != null) {
            textView2.setTextColor(i5);
        }
        TextView textView3 = this.v1;
        if (textView3 != null) {
            textView3.setTextColor(i4);
        }
        TextView textView4 = this.w1;
        if (textView4 != null) {
            textView4.setTextColor(i4);
            this.w1.setBackground(G(this.z ? 687865855 : 402653184, 0, q(6.0f), 0));
        }
        xz xzVar = this.x1;
        if (xzVar != null) {
            xzVar.a(i4);
        }
        TextView textView5 = this.y1;
        if (textView5 != null) {
            textView5.setTextColor(i5);
        }
        TextView textView6 = this.z1;
        if (textView6 != null) {
            textView6.setTextColor(i5);
        }
        TextView textView7 = this.A1;
        if (textView7 != null) {
            textView7.setTextColor(i5);
        }
        TextView textView8 = this.B1;
        if (textView8 != null) {
            textView8.setTextColor(i5);
        }
        TextView textView9 = this.G1;
        if (textView9 != null) {
            textView9.setTextColor(i4);
        }
        TextView textView10 = this.H1;
        if (textView10 != null) {
            textView10.setTextColor(i5);
        }
    }

    public final LinearLayout E(String str, int i) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(q(18.0f), q(16.0f), q(18.0f), q(10.0f));
        TextView textView = new TextView(this);
        textView.setText(str + "  ›");
        textView.setTextColor(this.z ? -1 : -15460837);
        textView.setTextSize(20.0f);
        textView.setTypeface(ad0.m(700));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (i >= 0) {
            linearLayout.setClickable(true);
            linearLayout.setOnClickListener(new mt(this, str, i, 1));
        }
        return linearLayout;
    }

    public final void E0() {
        h00 h00VarO = o();
        if (h00VarO == null) {
            return;
        }
        String string = h00VarO.a.toString();
        HashSet hashSet = this.u;
        if (hashSet.contains(string)) {
            hashSet.remove(string);
        } else {
            hashSet.add(string);
        }
        getSharedPreferences("smoothcam_gallery", 0).edit().putStringSet("favorites_uris", new HashSet(hashSet)).apply();
        yh.m(this.k1, 1);
        this.k1.animate().cancel();
        this.k1.setScaleX(0.8f);
        this.k1.setScaleY(0.8f);
        this.k1.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(ad0.h).start();
        I0();
    }

    public final FrameLayout F(String str, String str2, h00 h00Var, int i, int i2, boolean z) {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new nz(this, 0));
        frameLayout.setBackgroundColor(-15065820);
        if (h00Var != null) {
            ImageView imageView = new ImageView(this);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            z(h00Var, imageView);
        }
        View view = new View(this);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-939524096, 855638016, 0}));
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, Math.round(i2 * 0.58f), 80));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(-1);
        boolean z2 = i < q(160.0f);
        textView.setTextSize(z2 ? 13.5f : 17.5f);
        textView.setTypeface(ad0.m(700));
        textView.setLineSpacing(0.0f, 0.96f);
        if (z2) {
            textView.setMaxLines(2);
        } else {
            textView.setSingleLine(true);
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView);
        if (str2 != null && !str2.isEmpty()) {
            TextView textView2 = new TextView(this);
            textView2.setText(str2);
            textView2.setTextColor(-855638017);
            textView2.setTextSize(11.5f);
            textView2.setTypeface(ad0.m(600));
            linearLayout.addView(textView2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 8388691);
        layoutParams.setMargins(q(14.0f), 0, z ? q(52.0f) : q(12.0f), q(12.0f));
        frameLayout.addView(linearLayout, layoutParams);
        if (z) {
            FrameLayout frameLayout2 = new FrameLayout(this);
            frameLayout2.setBackground(G(1728053247, 1157627903, q(18.0f), q(0.8f)));
            xz xzVar = new xz(this, 13);
            xzVar.a(-1);
            frameLayout2.addView(xzVar, new FrameLayout.LayoutParams(q(14.0f), q(14.0f), 17));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(q(34.0f), q(34.0f), 8388693);
            layoutParams2.setMargins(0, 0, q(12.0f), q(12.0f));
            frameLayout.addView(frameLayout2, layoutParams2);
        }
        return frameLayout;
    }

    public final void F0() {
        h00 h00VarO = o();
        if (h00VarO == null || !h00VarO.d) {
            return;
        }
        if (!this.Z) {
            vz vzVar = this.P;
            if (vzVar != null && this.X) {
                if (!vzVar.a()) {
                    LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = this.W0;
                    y0(h00VarO, liquidGlass$LiquidSlider != null ? liquidGlass$LiquidSlider.getProgress() : 0);
                    return;
                } else if (this.Y) {
                    this.P.j = true;
                    this.e.removeCallbacks(this.a4);
                    P0(false);
                    return;
                } else {
                    this.P.f();
                    P0(true);
                    this.e.removeCallbacks(this.a4);
                    this.e.post(this.a4);
                    return;
                }
            }
            MediaPlayer mediaPlayer = this.O;
            if (mediaPlayer == null || !this.X) {
                y0(h00VarO, 0);
                return;
            }
            try {
                if (this.Y) {
                    mediaPlayer.pause();
                    this.e.removeCallbacks(this.a4);
                    P0(false);
                } else {
                    mediaPlayer.start();
                    P0(true);
                    this.e.removeCallbacks(this.a4);
                    this.e.post(this.a4);
                }
                return;
            } catch (Exception unused) {
                y0(h00VarO, 0);
                return;
            }
        }
        this.Z = false;
        vz vzVar2 = this.P;
        if (vzVar2 != null && this.X && vzVar2.a()) {
            this.P.e(0L);
            this.P.f();
            LiquidGlass$LiquidSlider liquidGlass$LiquidSlider2 = this.W0;
            if (liquidGlass$LiquidSlider2 != null) {
                liquidGlass$LiquidSlider2.setProgress(0);
            }
            TextView textView = this.V0;
            if (textView != null) {
                textView.setText("0:00");
            }
            P0(true);
            this.e.removeCallbacks(this.a4);
            this.e.post(this.a4);
            return;
        }
        MediaPlayer mediaPlayer2 = this.O;
        if (mediaPlayer2 != null && this.X) {
            try {
                mediaPlayer2.seekTo(0L, 3);
                this.O.start();
                LiquidGlass$LiquidSlider liquidGlass$LiquidSlider3 = this.W0;
                if (liquidGlass$LiquidSlider3 != null) {
                    liquidGlass$LiquidSlider3.setProgress(0);
                }
                TextView textView2 = this.V0;
                if (textView2 != null) {
                    textView2.setText("0:00");
                }
                P0(true);
                this.e.removeCallbacks(this.a4);
                this.e.post(this.a4);
                return;
            } catch (Exception unused2) {
            }
        }
        y0(h00VarO, 0);
    }

    public final void G0(int i) {
        int i2;
        if (this.L == null) {
            return;
        }
        ArrayList arrayList = this.q;
        Bitmap bitmapD = (i <= 0 || (i2 = i + (-1)) >= arrayList.size()) ? null : D(((h00) arrayList.get(i2)).a.toString());
        int i3 = i + 1;
        Bitmap bitmapD2 = i3 < arrayList.size() ? D(((h00) arrayList.get(i3)).a.toString()) : null;
        m00 m00Var = this.L;
        m00Var.e = bitmapD;
        m00Var.f = bitmapD2;
        if (Math.abs(m00Var.p) > 0.5f) {
            m00Var.invalidate();
        }
    }

    public final void H(List list) {
        int i;
        if (list == null || list.isEmpty()) {
            return;
        }
        d0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.t) {
            try {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    h00 h00Var = (h00) it.next();
                    if (h00Var != null) {
                        String string = h00Var.a.toString();
                        if (!this.s.containsKey(string)) {
                            this.s.put(string, Long.valueOf(jCurrentTimeMillis));
                            this.r.add(h00Var);
                        }
                        this.u.remove(string);
                        this.Z2.remove(string);
                        this.n.remove(string);
                        this.o.remove(string);
                        this.q.remove(h00Var);
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        O();
        b0();
        if (i == 1) {
            Toast.makeText(this, m20.e("Moved to Recently Deleted (7 days)"), 0).show();
        } else if (i > 1) {
            Toast.makeText(this, m20.a("Moved %d items to Recently Deleted (7 days)", Integer.valueOf(i)), 0).show();
        }
    }

    public final void H0() {
        int i;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMM yyyy HH.mm.ss", m20.b());
        simpleDateFormat.setTimeZone(this.i2);
        TextView textView = this.U1;
        if (textView != null) {
            textView.setText(simpleDateFormat.format(new Date(this.f2)));
        }
        TextView textView2 = this.V1;
        if (textView2 != null) {
            textView2.setText(simpleDateFormat.format(this.g2.getTime()));
        }
        TextView textView3 = this.Y1;
        if (textView3 != null) {
            textView3.setText(String.format(Locale.US, "%02d.%02d", Integer.valueOf(this.g2.get(11)), Integer.valueOf(this.g2.get(12))));
        }
        if (this.a2 != null) {
            TimeZone timeZone = this.i2;
            String id = timeZone != null ? timeZone.getID() : "Asia/Jakarta";
            int iLastIndexOf = id.lastIndexOf(47);
            if (iLastIndexOf >= 0 && (i = iLastIndexOf + 1) < id.length()) {
                id = id.substring(i).replace('_', ' ');
            }
            this.a2.setText(id + " ›");
        }
    }

    public final void I(int i, int i2) {
        if (this.b3 != 0) {
            return;
        }
        int iMax = Math.max(0, i2 - i);
        if (!this.Y2 && this.d3 == 2 && i2 > q(40.0f)) {
            if (!this.c3 && iMax > q(42.0f)) {
                l0(true);
            } else if (this.c3 && iMax < q(12.0f)) {
                l0(false);
            }
        }
        if (this.G2 != null && this.D == 0 && this.e3 < 0 && this.a3.isEmpty() && this.d3 == 2) {
            ArrayList<int[]> arrayList = this.g3;
            if (arrayList.isEmpty()) {
                return;
            }
            int iQ = q(110.0f) + i + this.F;
            int i3 = ((int[]) r71.c(1, arrayList))[2];
            for (int[] iArr : arrayList) {
                if (iQ >= iArr[0] && iQ <= iArr[1]) {
                    i3 = iArr[2];
                    break;
                }
            }
            if (i3 >= 0) {
                ArrayList arrayList2 = this.q;
                if (i3 < arrayList2.size()) {
                    Date date = this.W3;
                    date.setTime(((h00) arrayList2.get(i3)).e);
                    this.G2.setText(this.S3.format(date));
                }
            }
        }
    }

    public final void I0() {
        h00 h00VarO = o();
        boolean z = false;
        boolean z2 = h00VarO != null && this.u.contains(h00VarO.a.toString());
        this.k1.d.b(z2 ? 5 : 4);
        if (z2) {
            this.k1.d.a(-50384);
            return;
        }
        c00 c00Var = this.k1;
        if (this.z || (!this.l && this.A)) {
            z = true;
        }
        c00Var.a(z);
    }

    public final void J(ArrayList arrayList) {
        boolean z;
        if (arrayList.isEmpty()) {
            return;
        }
        d0();
        synchronized (this.t) {
            try {
                Iterator it = arrayList.iterator();
                z = false;
                while (it.hasNext()) {
                    h00 h00Var = (h00) it.next();
                    String string = h00Var.a.toString();
                    if (this.s.remove(string) != null) {
                        z = true;
                    }
                    this.r.remove(h00Var);
                    this.u.remove(string);
                    this.Z2.remove(string);
                    this.n.remove(string);
                    this.o.remove(string);
                    this.q.remove(h00Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            O();
        }
        b0();
        Toast.makeText(this, m20.e("Dihapus"), 0).show();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    public final void J0(int i, boolean z) {
        HorizontalScrollView horizontalScrollView;
        float f;
        int iQ;
        int iQ2;
        float f2;
        int iQ3;
        hz hzVar;
        float f3;
        boolean z2 = getResources().getDisplayMetrics().widthPixels > getResources().getDisplayMetrics().heightPixels;
        HashMap map = this.e1;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            FrameLayout frameLayout = (FrameLayout) entry.getValue();
            boolean z3 = iIntValue == i;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            float f5 = 32.0f;
            if (z3) {
                if (z2) {
                    iQ = q(32.0f);
                } else {
                    f = 40.0f;
                }
                if (z3) {
                    if (!z2) {
                        f5 = 46.0f;
                    }
                } else if (z2) {
                    f5 = 30.0f;
                } else {
                    f5 = 42.0f;
                }
                iQ2 = q(f5);
                if (z3) {
                    if (z2) {
                        iQ3 = q(6.0f);
                    } else {
                        f2 = 9.0f;
                    }
                    if (layoutParams.width == iQ || layoutParams.height != iQ2 || layoutParams.leftMargin != iQ3) {
                        layoutParams.width = iQ;
                        layoutParams.height = iQ2;
                        layoutParams.setMargins(iQ3, 0, iQ3, 0);
                        frameLayout.setLayoutParams(layoutParams);
                    }
                    if (this.X3 == null) {
                        float fQ = q(6.0f);
                        float fQ2 = q(3.5f);
                        this.X3 = new hz(fQ, 0);
                        this.Y3 = new hz(fQ2, 1);
                    }
                    if (z3) {
                        hzVar = this.X3;
                    } else {
                        hzVar = this.Y3;
                    }
                    frameLayout.setOutlineProvider(hzVar);
                    if (z3) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.88f;
                    }
                    frameLayout.setAlpha(f3);
                } else {
                    f2 = 1.5f;
                }
                iQ3 = q(f2);
                if (layoutParams.width == iQ) {
                    layoutParams.width = iQ;
                    layoutParams.height = iQ2;
                    layoutParams.setMargins(iQ3, 0, iQ3, 0);
                    frameLayout.setLayoutParams(layoutParams);
                } else {
                    layoutParams.width = iQ;
                    layoutParams.height = iQ2;
                    layoutParams.setMargins(iQ3, 0, iQ3, 0);
                    frameLayout.setLayoutParams(layoutParams);
                }
                if (this.X3 == null) {
                    float fQ3 = q(6.0f);
                    float fQ4 = q(3.5f);
                    this.X3 = new hz(fQ3, 0);
                    this.Y3 = new hz(fQ4, 1);
                }
                if (z3) {
                    hzVar = this.X3;
                } else {
                    hzVar = this.Y3;
                }
                frameLayout.setOutlineProvider(hzVar);
                if (z3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.88f;
                }
                frameLayout.setAlpha(f3);
            } else {
                f = z2 ? 22.0f : 28.0f;
            }
            iQ = q(f);
            if (z3) {
                if (!z2) {
                    f5 = 46.0f;
                }
            } else if (z2) {
                f5 = 30.0f;
            } else {
                f5 = 42.0f;
            }
            iQ2 = q(f5);
            if (z3) {
                if (z2) {
                    iQ3 = q(6.0f);
                } else {
                    f2 = 9.0f;
                }
                if (layoutParams.width == iQ) {
                    layoutParams.width = iQ;
                    layoutParams.height = iQ2;
                    layoutParams.setMargins(iQ3, 0, iQ3, 0);
                    frameLayout.setLayoutParams(layoutParams);
                } else {
                    layoutParams.width = iQ;
                    layoutParams.height = iQ2;
                    layoutParams.setMargins(iQ3, 0, iQ3, 0);
                    frameLayout.setLayoutParams(layoutParams);
                }
                if (this.X3 == null) {
                    float fQ5 = q(6.0f);
                    float fQ6 = q(3.5f);
                    this.X3 = new hz(fQ5, 0);
                    this.Y3 = new hz(fQ6, 1);
                }
                if (z3) {
                    hzVar = this.X3;
                } else {
                    hzVar = this.Y3;
                }
                frameLayout.setOutlineProvider(hzVar);
                if (z3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.88f;
                }
                frameLayout.setAlpha(f3);
            } else {
                f2 = 1.5f;
            }
            iQ3 = q(f2);
            if (layoutParams.width == iQ) {
                layoutParams.width = iQ;
                layoutParams.height = iQ2;
                layoutParams.setMargins(iQ3, 0, iQ3, 0);
                frameLayout.setLayoutParams(layoutParams);
            } else {
                layoutParams.width = iQ;
                layoutParams.height = iQ2;
                layoutParams.setMargins(iQ3, 0, iQ3, 0);
                frameLayout.setLayoutParams(layoutParams);
            }
            if (this.X3 == null) {
                float fQ7 = q(6.0f);
                float fQ8 = q(3.5f);
                this.X3 = new hz(fQ7, 0);
                this.Y3 = new hz(fQ8, 1);
            }
            if (z3) {
                hzVar = this.X3;
            } else {
                hzVar = this.Y3;
            }
            frameLayout.setOutlineProvider(hzVar);
            if (z3) {
                f3 = 1.0f;
            } else {
                f3 = 0.88f;
            }
            frameLayout.setAlpha(f3);
        }
        FrameLayout frameLayout2 = (FrameLayout) map.get(Integer.valueOf(i));
        if (frameLayout2 == null || (horizontalScrollView = this.c1) == null) {
            return;
        }
        horizontalScrollView.post(new qx(this, frameLayout2, z, 0));
    }

    public final void K(View view, String str, int i) {
        y();
        this.M3 = view;
        int i2 = 2;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        Rect rect = this.L3;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || this.B2 == null) {
            rect.setEmpty();
        } else {
            view.getLocationInWindow(iArr);
            this.B2.getLocationInWindow(iArr2);
            int i3 = iArr[0] - iArr2[0];
            int i4 = iArr[1] - iArr2[1];
            rect.set(i3, i4, view.getWidth() + i3, view.getHeight() + i4);
        }
        if (this.s3) {
            r0(false);
        }
        if (this.b3 != 1) {
            m0(1, false);
        }
        this.I3 = str != null ? str.replace('\n', ' ').trim() : m20.e("Album");
        this.J3 = i;
        this.K3 = false;
        this.H3 = true;
        g00 g00Var = this.C2;
        if (g00Var != null) {
            g00Var.m = false;
        }
        FrameLayout frameLayout = this.E2;
        if (frameLayout != null) {
            frameLayout.animate().alpha(0.0f).setDuration(ad0.a(180L)).withEndAction(new ux(this, 18)).start();
        }
        W();
        this.u3.setVisibility(0);
        sz szVar = this.v3;
        if (szVar != null) {
            szVar.scrollTo(0, 0);
        }
        FrameLayout frameLayout2 = this.B2;
        int width = (frameLayout2 == null || frameLayout2.getWidth() <= 0) ? getResources().getDisplayMetrics().widthPixels : this.B2.getWidth();
        FrameLayout frameLayout3 = this.B2;
        int height = (frameLayout3 == null || frameLayout3.getHeight() <= 0) ? getResources().getDisplayMetrics().heightPixels : this.B2.getHeight();
        if (rect.isEmpty() || width <= 0 || height <= 0) {
            this.u3.setScaleX(0.92f);
            this.u3.setScaleY(0.92f);
            this.u3.setAlpha(0.0f);
            this.u3.setTranslationX(0.0f);
            this.u3.setTranslationY(0.0f);
            this.N3 = 0.0f;
            this.u3.invalidateOutline();
            this.u3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(420L)).setInterpolator(ad0.g).withEndAction(new ux(this, 19)).start();
            return;
        }
        float fMax = Math.max(0.18f, rect.width() / width);
        float fMax2 = Math.max(0.16f, rect.height() / height);
        float f = rect.left;
        float f2 = rect.top;
        this.u3.setPivotX(0.0f);
        this.u3.setPivotY(0.0f);
        this.u3.setScaleX(fMax);
        this.u3.setScaleY(fMax2);
        this.u3.setTranslationX(f);
        this.u3.setTranslationY(f2);
        this.u3.setAlpha(0.75f);
        this.N3 = 24.0f;
        this.u3.invalidateOutline();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(ad0.a(520L));
        valueAnimatorOfFloat.setInterpolator(ad0.g);
        valueAnimatorOfFloat.addUpdateListener(new zx(this, fMax, fMax2, f, f2, 0));
        valueAnimatorOfFloat.addListener(new kz(this, i2));
        valueAnimatorOfFloat.start();
    }

    public final void K0() {
        TextView textView = this.F2;
        if (textView == null || this.G2 == null) {
            return;
        }
        int iMax = 0;
        boolean z = this.b3 == 1;
        textView.setText(m20.e(z ? "Collections" : "Library"));
        LiquidGlass$LiquidGlassPanel[] liquidGlass$LiquidGlassPanelArr = {this.J2, this.I2};
        for (int i = 0; i < 2; i++) {
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = liquidGlass$LiquidGlassPanelArr[i];
            if (liquidGlass$LiquidGlassPanel != null) {
                liquidGlass$LiquidGlassPanel.animate().cancel();
                if (z) {
                    liquidGlass$LiquidGlassPanel.setClickable(false);
                    liquidGlass$LiquidGlassPanel.animate().alpha(0.0f).scaleX(0.86f).scaleY(0.86f).setDuration(ad0.a(160L)).withEndAction(new w1(11, this, liquidGlass$LiquidGlassPanel)).start();
                } else {
                    liquidGlass$LiquidGlassPanel.setVisibility(0);
                    liquidGlass$LiquidGlassPanel.setClickable(true);
                    z1.t(220L, liquidGlass$LiquidGlassPanel.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f));
                }
            }
        }
        if (z) {
            this.G2.setText(m20.a("SmoothCam • %d items", Integer.valueOf(this.q.size())));
            return;
        }
        sz szVar = this.L2;
        int scrollY = szVar != null ? szVar.getScrollY() : 0;
        LinearLayout linearLayout = this.M2;
        if (linearLayout != null && this.L2 != null) {
            iMax = Math.max(0, linearLayout.getHeight() - this.L2.getHeight());
        }
        I(scrollY, iMax);
    }

    public final void L(int i, FrameLayout frameLayout) {
        int i2 = 0;
        if (this.v0) {
            return;
        }
        y();
        this.t0 = true;
        this.u0 = this.H3;
        Rect rect = this.s0;
        rect.setEmpty();
        if (frameLayout != null && frameLayout.getWidth() > 0 && frameLayout.getHeight() > 0 && this.J != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            frameLayout.getLocationInWindow(iArr);
            this.J.getLocationInWindow(iArr2);
            int i3 = iArr[0] - iArr2[0];
            int i4 = iArr[1] - iArr2[1];
            rect.set(i3, i4, frameLayout.getWidth() + i3, frameLayout.getHeight() + i4);
        }
        if (this.s3) {
            r0(false);
        }
        this.l = false;
        u0(i, false);
        d();
        if (this.q0 == null || this.J == null || rect.isEmpty()) {
            this.A2.setVisibility(8);
            return;
        }
        this.v0 = true;
        this.q0.bringToFront();
        this.q0.setVisibility(0);
        LinearLayout linearLayout = this.w0;
        if (linearLayout != null) {
            linearLayout.setAlpha(0.0f);
        }
        LinearLayout linearLayout2 = this.b1;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(0.0f);
        }
        int iMax = Math.max(1, this.J.getWidth());
        int iMax2 = Math.max(1, this.J.getHeight());
        float fMax = Math.max(0.14f, rect.width() / iMax);
        float fMax2 = Math.max(0.1f, rect.height() / iMax2);
        float f = rect.left;
        float f2 = rect.top;
        this.q0.setPivotX(0.0f);
        this.q0.setPivotY(0.0f);
        this.q0.setScaleX(fMax);
        this.q0.setScaleY(fMax2);
        this.q0.setTranslationX(f);
        this.q0.setTranslationY(f2);
        this.q0.setAlpha(0.86f);
        this.r0 = 12.0f;
        this.q0.invalidateOutline();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(ad0.a(440L));
        valueAnimatorOfFloat.setInterpolator(ad0.g);
        valueAnimatorOfFloat.addUpdateListener(new zx(this, fMax, fMax2, f, f2, 1));
        valueAnimatorOfFloat.addListener(new kz(this, i2));
        valueAnimatorOfFloat.start();
    }

    public final void L0() {
        int iMax = Math.max(q(16.0f), q(8.0f) + this.H);
        int iMax2 = Math.max(q(16.0f), q(8.0f) + this.I);
        FrameLayout frameLayout = this.E2;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = this.E2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = q(94.0f) + this.F;
                this.E2.setLayoutParams(layoutParams);
            }
            if (this.E2.getChildCount() > 1) {
                this.E2.getChildAt(1).setPadding(iMax, q(8.0f) + this.F, iMax2, q(20.0f));
            }
        }
        LinearLayout linearLayout = this.Q2;
        if (linearLayout != null) {
            linearLayout.setPadding(Math.max(q(18.0f), q(8.0f) + this.H), q(6.0f), Math.max(q(18.0f), q(8.0f) + this.I), q(10.0f) + this.G);
        }
        LinearLayout linearLayout2 = this.M2;
        if (linearLayout2 != null) {
            linearLayout2.setPadding(this.H, q(80.0f) + this.F, this.I, q(74.0f) + this.G);
        }
        LinearLayout linearLayout3 = this.O2;
        if (linearLayout3 != null) {
            linearLayout3.setPadding(this.H, q(80.0f) + this.F, this.I, q(78.0f) + this.G);
        }
        LinearLayout linearLayout4 = this.A3;
        if (linearLayout4 != null) {
            linearLayout4.setPadding(this.H, 0, this.I, q(78.0f) + this.G);
        }
        FrameLayout frameLayout2 = this.B3;
        if (frameLayout2 != null) {
            frameLayout2.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams2 = this.B3.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = q(72.0f) + this.F;
                this.B3.setLayoutParams(layoutParams2);
            }
            if (this.B3.getChildCount() > 1) {
                this.B3.getChildAt(1).setPadding(iMax, q(8.0f) + this.F, iMax2, q(10.0f));
            }
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.W2;
        if (liquidGlass$LiquidGlassPanel != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) liquidGlass$LiquidGlassPanel.getLayoutParams();
            layoutParams3.bottomMargin = q(10.0f) + this.G;
            this.W2.setLayoutParams(layoutParams3);
        }
    }

    public final void M() {
        this.e.removeCallbacks(this.a4);
        if (this.b0) {
            z0();
            return;
        }
        vz vzVar = this.P;
        if (vzVar != null && this.X && this.Y) {
            vzVar.j = true;
            P0(false);
            return;
        }
        MediaPlayer mediaPlayer = this.O;
        if (mediaPlayer != null && this.X && this.Y) {
            try {
                mediaPlayer.pause();
            } catch (Exception unused) {
            }
            P0(false);
        }
    }

    public final void M0() {
        Locale localeB = m20.b();
        this.O3 = new SimpleDateFormat("MMM d, yyyy", localeB);
        this.P3 = new SimpleDateFormat("MMM d", localeB);
        this.Q3 = new SimpleDateFormat("HH.mm", localeB);
        this.R3 = new SimpleDateFormat("MMMM yyyy", localeB);
        this.S3 = new SimpleDateFormat("d MMM yyyy", localeB);
        this.T3 = new SimpleDateFormat("yyyy", localeB);
        this.U3 = new SimpleDateFormat("EEEE • d MMM yyyy • HH.mm", localeB);
        this.V3 = new SimpleDateFormat("MMMM yyyy d", localeB);
    }

    public final void N(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.E;
        if (i >= 30) {
            ArrayList arrayList2 = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((h00) it.next()).a);
            }
            try {
                arrayList.clear();
                arrayList.addAll(list);
                startIntentSenderForResult(MediaStore.createDeleteRequest(getContentResolver(), arrayList2).getIntentSender(), 9411, null, 0, 0, 0);
                return;
            } catch (Exception unused) {
                arrayList.clear();
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            h00 h00Var = (h00) it2.next();
            try {
                if (getContentResolver().delete(h00Var.a, null, null) > 0) {
                    arrayList3.add(h00Var);
                }
            } catch (SecurityException unused2) {
                if (Build.VERSION.SDK_INT < 30 || list.size() != 1) {
                    continue;
                } else {
                    try {
                        arrayList.clear();
                        arrayList.add(h00Var);
                        startIntentSenderForResult(MediaStore.createDeleteRequest(getContentResolver(), Collections.singletonList(h00Var.a)).getIntentSender(), 9411, null, 0, 0, 0);
                        return;
                    } catch (Exception unused3) {
                        arrayList.clear();
                    }
                }
            } catch (Exception unused4) {
            }
        }
        if (arrayList3.isEmpty()) {
            Toast.makeText(this, m20.e("Gagal menghapus file"), 0).show();
        } else {
            J(arrayList3);
        }
    }

    public final void N0(h00 h00Var) {
        int i;
        String str;
        if (h00Var == null) {
            return;
        }
        boolean z = h00Var.d;
        if (z) {
            this.J0.b(10);
            this.K0.setText((h00Var.c() ? "SLO-MO • " : "VIDEO • ").concat(v(h00Var.g)));
        } else if (h00Var.a()) {
            this.J0.b(9);
            this.K0.setText(this.b0 ? "LIVE ●" : "LIVE");
        } else {
            this.J0.b(11);
            this.K0.setText("PHOTO");
        }
        int i2 = (this.z || this.A) ? -1426063361 : -9933706;
        this.J0.a(this.b0 ? -2516224 : i2);
        TextView textView = this.K0;
        if (this.b0) {
            i2 = -2516224;
        }
        textView.setTextColor(i2);
        int i3 = h00Var.h;
        if (i3 <= 0 || (i = h00Var.i) <= 0) {
            this.P0.setVisibility(8);
            return;
        }
        if (z) {
            int iMax = Math.max(i3, i);
            if (iMax >= 3800) {
                str = "4K";
            } else if (iMax >= 2500) {
                str = "2K";
            } else {
                str = iMax >= 1800 ? "HD" : "720p";
            }
            this.P0.setText(str);
        } else {
            this.P0.setText(String.format(Locale.US, "%.0fMP", Float.valueOf(Math.max(1.0f, (i3 * i) / 1000000.0f))));
        }
        this.P0.setVisibility(0);
    }

    public final void O() {
        String strL;
        synchronized (this.t) {
            strL = f60.L(this.s);
        }
        getSharedPreferences("smoothcam_gallery", 0).edit().putString("trashed_map_v1", strL).apply();
    }

    public final void O0() {
        int i;
        int i2;
        int iQ;
        int i3;
        int iQ2;
        int iQ3;
        FrameLayout frameLayout = this.K;
        if (frameLayout == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i4 = getResources().getDisplayMetrics().widthPixels;
        int i5 = getResources().getDisplayMetrics().heightPixels;
        boolean z = i4 > i5;
        FrameLayout frameLayout2 = this.G0;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility((!z || this.I1) ? 0 : 8);
        }
        HorizontalScrollView horizontalScrollView = this.c1;
        if (horizontalScrollView != null && (horizontalScrollView.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.c1.getLayoutParams();
            int iQ4 = z ? q(34.0f) : q(52.0f);
            int iQ5 = z ? q(8.0f) : q(10.0f);
            if (layoutParams2.height != iQ4 || layoutParams2.bottomMargin != iQ5) {
                layoutParams2.height = iQ4;
                layoutParams2.bottomMargin = iQ5;
                this.c1.setLayoutParams(layoutParams2);
            }
        }
        FrameLayout frameLayout3 = this.g1;
        if (frameLayout3 != null && (frameLayout3.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.g1.getLayoutParams();
            int iQ6 = q(z ? 44.0f : 52.0f);
            if (layoutParams3.height != iQ6) {
                layoutParams3.height = iQ6;
                this.g1.setLayoutParams(layoutParams3);
            }
        }
        int iQ7 = z ? q(40.0f) : q(46.0f);
        View[] viewArr = {this.h1, this.i1, this.n1};
        for (int i6 = 0; i6 < 3; i6++) {
            View view = viewArr[i6];
            if (view != null && view.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4.height != iQ7 || (view != this.i1 && layoutParams4.width != iQ7)) {
                    layoutParams4.height = iQ7;
                    if (view != this.i1) {
                        layoutParams4.width = iQ7;
                    }
                    view.setLayoutParams(layoutParams4);
                }
            }
        }
        if (this.R0 != null) {
            int iQ8 = q(z ? 50.0f : 58.0f);
            ViewGroup.LayoutParams layoutParams5 = this.R0.getLayoutParams();
            if (layoutParams5 != null && (layoutParams5.width != iQ8 || layoutParams5.height != iQ8)) {
                layoutParams5.width = iQ8;
                layoutParams5.height = iQ8;
                this.R0.setLayoutParams(layoutParams5);
            }
            this.R0.setTranslationY((!z || this.A || this.I1) ? 0.0f : -q(30.0f));
        }
        LinearLayout linearLayout = this.b1;
        float f = 4.0f;
        if (linearLayout != null) {
            linearLayout.setPadding(this.H, z ? q(2.0f) : q(6.0f), this.I, this.G + (z ? q(4.0f) : q(12.0f)));
        }
        if (this.I1) {
            layoutParams.topMargin = q(10.0f) + this.F;
            layoutParams.bottomMargin = z1.e(i5, 0.56f, q(160.0f) + this.G);
            m00 m00Var = this.L;
            if (m00Var != null) {
                m00Var.e(0, 0);
            }
        } else if (z) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            m00 m00Var2 = this.L;
            if (m00Var2 != null) {
                m00Var2.e(0, 0);
            }
        } else {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            if (this.L != null) {
                if (this.A) {
                    i = this.F;
                } else {
                    i = this.F;
                    f = 104.0f;
                }
                int iQ9 = q(f) + i;
                if (this.A) {
                    i2 = this.G;
                    iQ = q(6.0f);
                } else {
                    i2 = this.G;
                    iQ = q(128.0f);
                }
                this.L.e(iQ9, iQ + i2);
            }
        }
        this.K.setLayoutParams(layoutParams);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.S0;
        if (liquidGlass$LiquidGlassPanel != null) {
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) liquidGlass$LiquidGlassPanel.getLayoutParams();
            int iQ10 = z ? q(40.0f) : q(46.0f);
            if (this.I1) {
                iQ3 = q(10.0f);
            } else {
                if (this.A) {
                    i3 = this.G;
                    iQ2 = q(z ? 14.0f : 20.0f);
                } else {
                    i3 = this.G;
                    iQ2 = q(z ? 100.0f : 138.0f);
                }
                iQ3 = i3 + iQ2;
            }
            if (layoutParams6.height != iQ10 || layoutParams6.bottomMargin != iQ3) {
                layoutParams6.height = iQ10;
                layoutParams6.bottomMargin = iQ3;
                this.S0.setLayoutParams(layoutParams6);
            }
        }
        J0(this.y, false);
        e();
    }

    public final void P(h00 h00Var) {
        int i;
        if (h00Var == null || this.s1 == null) {
            return;
        }
        Date date = this.W3;
        date.setTime(h00Var.e);
        this.s1.setText(this.U3.format(date));
        TextView textView = this.u1;
        String str = h00Var.b;
        if (str.isEmpty()) {
            str = "Smooth Camera Media";
        }
        textView.setText(str);
        String string = getSharedPreferences("smoothcam_gallery", 0).getString("cap_" + h00Var.a.toString(), "");
        EditText editText = this.r1;
        if (editText != null && !editText.getText().toString().equals(string)) {
            this.w = true;
            try {
                this.r1.setText(string);
                this.w = false;
            } catch (Throwable th) {
                this.w = false;
                throw th;
            }
        }
        xz xzVar = this.x1;
        if (h00Var.d) {
            i = 10;
        } else {
            i = h00Var.a() ? 9 : 11;
        }
        xzVar.b(i);
        this.f.execute(new cy(this, h00Var, 0));
    }

    public final void P0(boolean z) {
        this.Y = z;
        c00 c00Var = this.U0;
        if (c00Var != null) {
            c00Var.d.b(z ? 16 : 13);
        }
        c00 c00Var2 = this.R0;
        if (c00Var2 != null) {
            c00Var2.setVisibility(z ? 8 : 0);
            this.R0.d.b(13);
        }
    }

    public final void Q(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.q;
            if (i >= arrayList.size()) {
                return;
            }
            h00 h00Var = (h00) arrayList.get(i);
            String string = h00Var.a.toString();
            if (this.n.get(string) != null) {
                return;
            }
            boolean z = h00Var.d;
            Uri uri = h00Var.a;
            Bitmap bitmapC = z ? C(uri) : p(uri, 1440);
            if (bitmapC != null) {
                this.n.put(string, bitmapC);
            }
        }
    }

    public final long R(Uri uri) {
        int i;
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return 0L;
            }
            try {
                byte[] bArr = new byte[65536];
                int i2 = 0;
                while (i2 < 65536) {
                    int i3 = inputStreamOpenInputStream.read(bArr, i2, 65536 - i2);
                    if (i3 <= 0) {
                        break;
                    }
                    i2 += i3;
                }
                if (i2 < 64) {
                    inputStreamOpenInputStream.close();
                    return 0L;
                }
                String str = new String(bArr, 0, i2, StandardCharsets.ISO_8859_1);
                Matcher matcher = g4.matcher(str);
                if (matcher.find()) {
                    long j = Long.parseLong(matcher.group(1));
                    inputStreamOpenInputStream.close();
                    return j;
                }
                Matcher matcher2 = h4.matcher(str);
                if (matcher2.find()) {
                    long j2 = Long.parseLong(matcher2.group(1));
                    inputStreamOpenInputStream.close();
                    return j2;
                }
                inputStreamOpenInputStream.close();
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        return 0L;
                    }
                    try {
                        long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                        if (statSize < 16384) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return 0L;
                        }
                        int iMin = (int) Math.min(statSize, 16777216L);
                        byte[] bArr2 = new byte[65536];
                        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        long jMax = statSize - ((long) iMin);
                        try {
                            fileInputStream.getChannel().position(jMax);
                            while (jMax < statSize && (i = fileInputStream.read(bArr2)) > 0) {
                                for (int i4 = 4; i4 <= i - 4; i4++) {
                                    if (bArr2[i4] == 102 && bArr2[i4 + 1] == 116 && bArr2[i4 + 2] == 121 && bArr2[i4 + 3] == 112) {
                                        long j3 = (((long) i4) + jMax) - 4;
                                        if (j3 > 1024) {
                                            long j4 = statSize - j3;
                                            if (j4 > 4096) {
                                                fileInputStream.close();
                                                parcelFileDescriptorOpenFileDescriptor.close();
                                                return j4;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                jMax += (long) Math.max(1, i - 8);
                                fileInputStream.getChannel().position(jMax);
                            }
                            fileInputStream.close();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable unused) {
                }
                return 0L;
            } catch (Throwable th5) {
                try {
                    inputStreamOpenInputStream.close();
                    throw th5;
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                    throw th5;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final void S(Uri uri, boolean z, ArrayList arrayList, HashSet hashSet) throws Throwable {
        String[] strArr;
        String str;
        Cursor cursor;
        Throwable th;
        int columnIndex;
        String string;
        GalleryActivity galleryActivity = this;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("_id");
        arrayList2.add("_display_name");
        arrayList2.add("mime_type");
        arrayList2.add("date_added");
        arrayList2.add("datetaken");
        arrayList2.add("_size");
        arrayList2.add("width");
        arrayList2.add("height");
        if (z) {
            arrayList2.add("duration");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            strArr = new String[]{"DCIM/SmoothCam%", "Movies/SmoothCam%", "%Screenshot%", "Screenshot%"};
            str = "(relative_path LIKE ? OR relative_path LIKE ?) AND relative_path NOT LIKE ? AND _display_name NOT LIKE ? AND _size > 0 AND is_pending = 0";
        } else {
            strArr = new String[]{"%/DCIM/SmoothCam/%", "%/Movies/SmoothCam/%"};
            str = "(_data LIKE ? OR _data LIKE ?) AND _size > 0";
        }
        try {
            Cursor cursorQuery = getContentResolver().query(uri, (String[]) arrayList2.toArray(new String[0]), str, strArr, "date_added DESC");
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
            try {
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("_display_name");
                int columnIndex4 = cursorQuery.getColumnIndex("mime_type");
                int columnIndex5 = cursorQuery.getColumnIndex("date_added");
                int columnIndex6 = cursorQuery.getColumnIndex("datetaken");
                int columnIndex7 = cursorQuery.getColumnIndex("_size");
                int columnIndex8 = cursorQuery.getColumnIndex("width");
                int columnIndex9 = cursorQuery.getColumnIndex("height");
                if (z) {
                    try {
                        columnIndex = cursorQuery.getColumnIndex("duration");
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        try {
                            cursor.close();
                            throw th;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                } else {
                    columnIndex = -1;
                }
                int i = columnIndex;
                while (cursorQuery.moveToNext() && arrayList.size() < 1000) {
                    if (columnIndex2 >= 0) {
                        Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(columnIndex2));
                        if (!galleryActivity.v.contains(uriWithAppendedId.toString()) && hashSet.add(uriWithAppendedId.toString())) {
                            String string2 = columnIndex3 >= 0 ? cursorQuery.getString(columnIndex3) : "";
                            if (string2 == null || (!string2.startsWith(".trashed") && !string2.startsWith("Screenshot"))) {
                                if (columnIndex4 >= 0) {
                                    string = cursorQuery.getString(columnIndex4);
                                } else {
                                    string = z ? "video/mp4" : "image/jpeg";
                                }
                                long jCurrentTimeMillis = (columnIndex6 < 0 || cursorQuery.isNull(columnIndex6)) ? 0L : cursorQuery.getLong(columnIndex6);
                                long j = (columnIndex5 < 0 || cursorQuery.isNull(columnIndex5)) ? 0L : cursorQuery.getLong(columnIndex5);
                                if (jCurrentTimeMillis <= 100000000000L) {
                                    jCurrentTimeMillis = 1000 * j;
                                }
                                if (jCurrentTimeMillis <= 0) {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                }
                                long j2 = columnIndex7 >= 0 ? cursorQuery.getLong(columnIndex7) : 0L;
                                int i2 = columnIndex8 >= 0 ? cursorQuery.getInt(columnIndex8) : 0;
                                int i3 = columnIndex9 >= 0 ? cursorQuery.getInt(columnIndex9) : 0;
                                long j3 = (i < 0 || cursorQuery.isNull(i)) ? 0L : cursorQuery.getLong(i);
                                Cursor cursor2 = cursorQuery;
                                try {
                                    long j4 = galleryActivity.getSharedPreferences("smoothcam_gallery", 0).getLong("adj_date_" + uriWithAppendedId.toString(), -1L);
                                    if (j4 <= 0) {
                                        j4 = jCurrentTimeMillis;
                                    }
                                    String str2 = string;
                                    int i4 = columnIndex6;
                                    int i5 = columnIndex7;
                                    int i6 = columnIndex8;
                                    long j5 = j4;
                                    int i7 = columnIndex9;
                                    int i8 = i;
                                    long j6 = j2;
                                    int i9 = columnIndex4;
                                    int i10 = columnIndex5;
                                    int i11 = columnIndex3;
                                    cursor = cursor2;
                                    try {
                                        arrayList.add(new h00(uriWithAppendedId, string2, str2, z, j5, j6, j3, i2, i3));
                                        i = i8;
                                        columnIndex6 = i4;
                                        columnIndex7 = i5;
                                        columnIndex8 = i6;
                                        columnIndex4 = i9;
                                        columnIndex5 = i10;
                                        columnIndex3 = i11;
                                        cursorQuery = cursor;
                                        columnIndex9 = i7;
                                        columnIndex2 = columnIndex2;
                                        galleryActivity = this;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th = th;
                                        cursor.close();
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    cursor = cursor2;
                                }
                            }
                        }
                    }
                }
                cursorQuery.close();
            } catch (Throwable th6) {
                th = th6;
                cursor = cursorQuery;
            }
        } catch (Exception unused) {
        }
    }

    public final h00 T(Uri uri, boolean z, String str) {
        try {
            Cursor cursorQuery = getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("_display_name");
                        int columnIndex2 = cursorQuery.getColumnIndex("mime_type");
                        int columnIndex3 = cursorQuery.getColumnIndex("_size");
                        int columnIndex4 = cursorQuery.getColumnIndex("width");
                        int columnIndex5 = cursorQuery.getColumnIndex("height");
                        int columnIndex6 = cursorQuery.getColumnIndex("duration");
                        String string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : "";
                        String string2 = columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : str;
                        long j = columnIndex3 >= 0 ? cursorQuery.getLong(columnIndex3) : 0L;
                        int i = columnIndex4 >= 0 ? cursorQuery.getInt(columnIndex4) : 0;
                        int i2 = columnIndex5 >= 0 ? cursorQuery.getInt(columnIndex5) : 0;
                        long j2 = (columnIndex6 < 0 || cursorQuery.isNull(columnIndex6)) ? 0L : cursorQuery.getLong(columnIndex6);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j3 = getSharedPreferences("smoothcam_gallery", 0).getLong("adj_date_" + uri.toString(), -1L);
                        if (j3 > 0) {
                            jCurrentTimeMillis = j3;
                        }
                        h00 h00Var = new h00(uri, string, string2, z, jCurrentTimeMillis, j, j2, i, i2);
                        cursorQuery.close();
                        return h00Var;
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
        return new h00(uri, "", str, z, System.currentTimeMillis(), 0L, 0L, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #4 {all -> 0x00c8, blocks: (B:17:0x0047, B:19:0x0053, B:21:0x0059, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0095, B:36:0x009b, B:38:0x00a1, B:43:0x00b1, B:45:0x00b7, B:22:0x0061), top: B:69:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x006d A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #3 {all -> 0x0075, blocks: (B:24:0x006d, B:26:0x0077), top: B:67:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #3 {all -> 0x0075, blocks: (B:24:0x006d, B:26:0x0077), top: B:67:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0081 A[Catch: all -> 0x00c8, TryCatch #4 {all -> 0x00c8, blocks: (B:17:0x0047, B:19:0x0053, B:21:0x0059, B:28:0x007b, B:30:0x0081, B:32:0x008d, B:34:0x0095, B:36:0x009b, B:38:0x00a1, B:43:0x00b1, B:45:0x00b7, B:22:0x0061), top: B:69:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4 A[EXC_TOP_SPLITTER, PHI: r4 r5 r7 r8
  0x00c4: PHI (r4v7 int) = (r4v6 int), (r4v9 int) binds: [B:53:0x00cb, B:49:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x00c4: PHI (r5v7 int) = (r5v6 int), (r5v9 int) binds: [B:53:0x00cb, B:49:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x00c4: PHI (r7v4 int) = (r7v1 int), (r7v9 int) binds: [B:53:0x00cb, B:49:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x00c4: PHI (r8v3 android.os.ParcelFileDescriptor) = (r8v2 android.os.ParcelFileDescriptor), (r8v6 android.os.ParcelFileDescriptor) binds: [B:53:0x00cb, B:49:0x00c2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final int[] U(Uri uri) {
        int integer;
        MediaExtractor mediaExtractor;
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        String string;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        int i = 1920;
        int i2 = 1080;
        try {
            try {
                mediaMetadataRetriever.setDataSource(this, uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                i = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 1920;
                i2 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 1080;
                integer = strExtractMetadata3 != null ? Integer.parseInt(strExtractMetadata3) : 0;
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
            } catch (Throwable unused2) {
                mediaMetadataRetriever.release();
                integer = 0;
                mediaExtractor = new MediaExtractor();
                parcelFileDescriptor = null;
                if ("file".equals(uri.getScheme())) {
                    parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                    try {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            mediaExtractor.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        } else {
                            mediaExtractor.setDataSource(this, uri, (Map<String, String>) null);
                        }
                        parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                    } catch (Throwable unused3) {
                        parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                        try {
                            mediaExtractor.release();
                        } catch (Exception unused4) {
                        }
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (Exception unused5) {
                            }
                        }
                    }
                } else {
                    parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        mediaExtractor.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    } else {
                        mediaExtractor.setDataSource(this, uri, (Map<String, String>) null);
                    }
                    parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                }
                for (int i3 = 0; i3 < mediaExtractor.getTrackCount(); i3++) {
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i3);
                    string = trackFormat.getString("mime");
                    if (string == null) {
                    }
                }
                try {
                    mediaExtractor.release();
                } catch (Exception unused6) {
                }
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
                return new int[]{i, i2, ((integer % 360) + 360) % 360};
            }
        } catch (Exception unused7) {
            integer = 0;
        }
        mediaExtractor = new MediaExtractor();
        parcelFileDescriptor = null;
        try {
            if ("file".equals(uri.getScheme()) || uri.getPath() == null) {
                parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    mediaExtractor.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                } else {
                    mediaExtractor.setDataSource(this, uri, (Map<String, String>) null);
                }
                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
            } else {
                mediaExtractor.setDataSource(uri.getPath());
            }
            while (i3 < mediaExtractor.getTrackCount()) {
                MediaFormat trackFormat2 = mediaExtractor.getTrackFormat(i3);
                string = trackFormat2.getString("mime");
                if (string == null && string.startsWith("video/")) {
                    if (trackFormat2.containsKey("width") && trackFormat2.containsKey("height")) {
                        int integer2 = trackFormat2.getInteger("width");
                        int integer3 = trackFormat2.getInteger("height");
                        if (integer2 > 0 && integer3 > 0) {
                            i2 = integer3;
                            i = integer2;
                        }
                    }
                    if (integer != 0 || !trackFormat2.containsKey("rotation-degrees")) {
                        break;
                        break;
                    }
                    integer = trackFormat2.getInteger("rotation-degrees");
                    break;
                }
                mediaExtractor.release();
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
                return new int[]{i, i2, ((integer % 360) + 360) % 360};
            }
            mediaExtractor.release();
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (Throwable unused8) {
        }
        return new int[]{i, i2, ((integer % 360) + 360) % 360};
    }

    /* JADX WARN: Code duplicated, block: B:44:0x012f  */
    /* JADX WARN: Code duplicated, block: B:47:0x013f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0147  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x015e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0161  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0170  */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:64:0x0191  */
    public final void V() {
        int i;
        int i2;
        boolean z;
        TextView textView;
        final GalleryActivity galleryActivity;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        GalleryActivity galleryActivity2 = this;
        LinearLayout linearLayout = galleryActivity2.d2;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM yyyy", m20.b());
        simpleDateFormat.setTimeZone(galleryActivity2.i2);
        TextView textView2 = galleryActivity2.W1;
        if (textView2 != null) {
            textView2.setText(simpleDateFormat.format(galleryActivity2.h2.getTime()) + " ›");
        }
        Calendar calendar = (Calendar) galleryActivity2.h2.clone();
        calendar.set(5, 1);
        final int i9 = calendar.get(1);
        final int i10 = calendar.get(2);
        int i11 = calendar.get(7) - 1;
        int actualMaximum = calendar.getActualMaximum(5);
        int i12 = galleryActivity2.g2.get(1);
        int i13 = galleryActivity2.g2.get(2);
        int i14 = galleryActivity2.g2.get(5);
        Calendar calendar2 = Calendar.getInstance(galleryActivity2.i2);
        int i15 = calendar2.get(1);
        int i16 = calendar2.get(2);
        int i17 = calendar2.get(5);
        int iQ = galleryActivity2.q(38.0f);
        int i18 = galleryActivity2.z ? -657670 : -15460837;
        final int i19 = 1;
        int i20 = 0;
        while (i20 < 6 && i19 <= actualMaximum) {
            LinearLayout linearLayout2 = new LinearLayout(galleryActivity2);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            int i21 = i18;
            int i22 = i17;
            int i23 = 0;
            linearLayout2.setPadding(0, galleryActivity2.q(2.0f), 0, galleryActivity2.q(2.0f));
            i19 = i19;
            while (i23 < 7) {
                FrameLayout frameLayout = new FrameLayout(galleryActivity2);
                int i24 = i16;
                i15 = i15;
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, iQ, 1.0f);
                if ((i20 != 0 || i23 >= i11) && i19 <= actualMaximum) {
                    int i25 = i19 + 1;
                    boolean z2 = i9 == i12 && i10 == i13 && i19 == i14;
                    if (i9 == i15 && i10 == i24) {
                        i = i22;
                        if (i19 == i) {
                            i2 = i;
                            z = true;
                        }
                        galleryActivity = this;
                        textView = new TextView(galleryActivity);
                        textView.setText(String.valueOf(i19));
                        textView.setTextSize(17.0f);
                        if (!z2 || z) {
                            i3 = 700;
                        } else {
                            i3 = 500;
                        }
                        textView.setTypeface(ad0.m(i3));
                        textView.setGravity(17);
                        if (z2) {
                            if (galleryActivity.z) {
                                i7 = -16777216;
                            } else {
                                i7 = -1;
                            }
                            textView.setTextColor(i7);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            i4 = i12;
                            gradientDrawable.setShape(1);
                            if (galleryActivity.z) {
                                i8 = -1;
                            } else {
                                i8 = -16777216;
                            }
                            gradientDrawable.setColor(i8);
                            textView.setBackground(gradientDrawable);
                        } else {
                            i4 = i12;
                            if (z) {
                                textView.setTextColor(-16745729);
                                GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setShape(1);
                                if (galleryActivity.z) {
                                    i6 = -14994604;
                                } else {
                                    i6 = -1707521;
                                }
                                gradientDrawable2.setColor(i6);
                                textView.setBackground(gradientDrawable2);
                            } else {
                                i5 = i21;
                                textView.setTextColor(i5);
                            }
                            i21 = i5;
                            frameLayout.addView(textView, new FrameLayout.LayoutParams(iQ, iQ, 17));
                            frameLayout.setClickable(true);
                            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: yx
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int[] iArr = GalleryActivity.f4;
                                    GalleryActivity galleryActivity3 = this.a;
                                    galleryActivity3.getClass();
                                    yh.m(view, 0);
                                    galleryActivity3.g2.set(1, i9);
                                    galleryActivity3.g2.set(2, i10);
                                    galleryActivity3.g2.set(5, i19);
                                    galleryActivity3.V();
                                    galleryActivity3.H0();
                                }
                            });
                            linearLayout2.addView(frameLayout, layoutParams);
                            i19 = i25;
                        }
                        i5 = i21;
                        i21 = i5;
                        frameLayout.addView(textView, new FrameLayout.LayoutParams(iQ, iQ, 17));
                        frameLayout.setClickable(true);
                        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: yx
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int[] iArr = GalleryActivity.f4;
                                GalleryActivity galleryActivity3 = this.a;
                                galleryActivity3.getClass();
                                yh.m(view, 0);
                                galleryActivity3.g2.set(1, i9);
                                galleryActivity3.g2.set(2, i10);
                                galleryActivity3.g2.set(5, i19);
                                galleryActivity3.V();
                                galleryActivity3.H0();
                            }
                        });
                        linearLayout2.addView(frameLayout, layoutParams);
                        i19 = i25;
                    } else {
                        i = i22;
                    }
                    i2 = i;
                    z = false;
                    galleryActivity = this;
                    textView = new TextView(galleryActivity);
                    textView.setText(String.valueOf(i19));
                    textView.setTextSize(17.0f);
                    if (z2) {
                        i3 = 700;
                    } else {
                        i3 = 700;
                    }
                    textView.setTypeface(ad0.m(i3));
                    textView.setGravity(17);
                    if (z2) {
                        if (galleryActivity.z) {
                            i7 = -16777216;
                        } else {
                            i7 = -1;
                        }
                        textView.setTextColor(i7);
                        GradientDrawable gradientDrawable3 = new GradientDrawable();
                        i4 = i12;
                        gradientDrawable3.setShape(1);
                        if (galleryActivity.z) {
                            i8 = -1;
                        } else {
                            i8 = -16777216;
                        }
                        gradientDrawable3.setColor(i8);
                        textView.setBackground(gradientDrawable3);
                    } else {
                        i4 = i12;
                        if (z) {
                            textView.setTextColor(-16745729);
                            GradientDrawable gradientDrawable4 = new GradientDrawable();
                            gradientDrawable4.setShape(1);
                            if (galleryActivity.z) {
                                i6 = -14994604;
                            } else {
                                i6 = -1707521;
                            }
                            gradientDrawable4.setColor(i6);
                            textView.setBackground(gradientDrawable4);
                        } else {
                            i5 = i21;
                            textView.setTextColor(i5);
                        }
                        i21 = i5;
                        frameLayout.addView(textView, new FrameLayout.LayoutParams(iQ, iQ, 17));
                        frameLayout.setClickable(true);
                        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: yx
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int[] iArr = GalleryActivity.f4;
                                GalleryActivity galleryActivity3 = this.a;
                                galleryActivity3.getClass();
                                yh.m(view, 0);
                                galleryActivity3.g2.set(1, i9);
                                galleryActivity3.g2.set(2, i10);
                                galleryActivity3.g2.set(5, i19);
                                galleryActivity3.V();
                                galleryActivity3.H0();
                            }
                        });
                        linearLayout2.addView(frameLayout, layoutParams);
                        i19 = i25;
                    }
                    i5 = i21;
                    i21 = i5;
                    frameLayout.addView(textView, new FrameLayout.LayoutParams(iQ, iQ, 17));
                    frameLayout.setClickable(true);
                    frameLayout.setOnClickListener(new View.OnClickListener() { // from class: yx
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int[] iArr = GalleryActivity.f4;
                            GalleryActivity galleryActivity3 = this.a;
                            galleryActivity3.getClass();
                            yh.m(view, 0);
                            galleryActivity3.g2.set(1, i9);
                            galleryActivity3.g2.set(2, i10);
                            galleryActivity3.g2.set(5, i19);
                            galleryActivity3.V();
                            galleryActivity3.H0();
                        }
                    });
                    linearLayout2.addView(frameLayout, layoutParams);
                    i19 = i25;
                } else {
                    linearLayout2.addView(frameLayout, layoutParams);
                    galleryActivity = this;
                    i4 = i12;
                    i2 = i22;
                    i15 = i15;
                }
                i23++;
                galleryActivity2 = galleryActivity;
                i16 = i24;
                actualMaximum = actualMaximum;
                i22 = i2;
                i11 = i11;
                i12 = i4;
            }
            int i26 = i16;
            GalleryActivity galleryActivity3 = galleryActivity2;
            galleryActivity3.d2.addView(linearLayout2);
            i20++;
            galleryActivity2 = galleryActivity3;
            i16 = i26;
            i18 = i21;
            actualMaximum = actualMaximum;
            i17 = i22;
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x03cb  */
    public final void W() {
        final ArrayList arrayList;
        char c;
        FrameLayout frameLayout;
        long jLongValue;
        LinearLayout linearLayout = this.A3;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        int i = this.J3;
        int i2 = 0;
        if (i != -3) {
            ArrayList arrayListX = x("", i, -1);
            ArrayList arrayList2 = new ArrayList(arrayListX.size());
            if (this.J3 == -2) {
                arrayList2.addAll(arrayListX);
            } else {
                for (int size = arrayListX.size() - 1; size >= 0; size--) {
                    arrayList2.add((Integer) arrayListX.get(size));
                }
            }
            TextView textView = this.y3;
            if (textView != null) {
                textView.setText(this.I3);
            }
            TextView textView2 = this.z3;
            if (textView2 != null) {
                textView2.setText(arrayList2.size() == 1 ? m20.a("%d Item", 1) : m20.a("%d items", Integer.valueOf(arrayList2.size())));
            }
            if (this.x3 != null) {
                if (arrayList2.isEmpty()) {
                    this.x3.setImageDrawable(null);
                } else {
                    z((h00) this.q.get(((Integer) arrayList2.get(0)).intValue()), this.x3);
                }
            }
            if (arrayList2.isEmpty()) {
                TextView textView3 = new TextView(this);
                textView3.setText(m20.a("No media in category %s yet.", this.I3));
                textView3.setTextColor(this.z ? -1711276033 : -9933706);
                textView3.setTextSize(15.0f);
                textView3.setTypeface(ad0.m(500));
                textView3.setGravity(17);
                textView3.setPadding(q(24.0f), q(48.0f), q(24.0f), q(48.0f));
                this.A3.addView(textView3);
                return;
            }
            int i3 = this.K3 ? 5 : 3;
            int i4 = (getResources().getDisplayMetrics().widthPixels - this.H) - this.I;
            int iQ = q(2.0f);
            int i5 = i3 - 1;
            int i6 = (i4 - (iQ * i5)) / i3;
            for (int i7 = 0; i7 < arrayList2.size(); i7 += i3) {
                LinearLayout linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(0);
                for (int i8 = 0; i8 < i3; i8++) {
                    int i9 = i7 + i8;
                    FrameLayout frameLayoutL = i9 < arrayList2.size() ? l(((Integer) arrayList2.get(i9)).intValue(), (h00) this.q.get(((Integer) arrayList2.get(i9)).intValue()), true) : new FrameLayout(this);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i6, i6);
                    if (i8 < i5) {
                        layoutParams.rightMargin = iQ;
                    }
                    layoutParams.bottomMargin = iQ;
                    linearLayout2.addView(frameLayoutL, layoutParams);
                }
                this.A3.addView(linearLayout2);
            }
            return;
        }
        synchronized (this.t) {
            try {
                arrayList = new ArrayList(this.r.size());
                for (int size2 = this.r.size() - 1; size2 >= 0; size2--) {
                    arrayList.add((h00) this.r.get(size2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        TextView textView4 = this.y3;
        if (textView4 != null) {
            textView4.setText(this.I3);
        }
        TextView textView5 = this.z3;
        if (textView5 != null) {
            textView5.setText(arrayList.size() == 1 ? m20.a("%d Item", 1) : m20.a("%d items", Integer.valueOf(arrayList.size())));
        }
        if (this.x3 != null) {
            if (arrayList.isEmpty()) {
                this.x3.setImageDrawable(null);
            } else {
                z((h00) arrayList.get(0), this.x3);
            }
        }
        TextView textView6 = new TextView(this);
        textView6.setText(m20.e("Items in Recently Deleted are permanently deleted after 7 days."));
        textView6.setTextColor(this.z ? -1711276033 : -9933706);
        textView6.setTextSize(12.5f);
        textView6.setTypeface(ad0.m(500));
        textView6.setPadding(q(16.0f), q(12.0f), q(16.0f), q(8.0f));
        this.A3.addView(textView6);
        if (arrayList.isEmpty()) {
            TextView textView7 = new TextView(this);
            textView7.setText(m20.a("No media in category %s yet.", this.I3));
            textView7.setTextColor(this.z ? -1711276033 : -9933706);
            textView7.setTextSize(15.0f);
            textView7.setTypeface(ad0.m(500));
            textView7.setGravity(17);
            textView7.setPadding(q(24.0f), q(36.0f), q(24.0f), q(48.0f));
            this.A3.addView(textView7);
            return;
        }
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setPadding(q(16.0f), q(2.0f), q(16.0f), q(12.0f));
        TextView textView8 = new TextView(this);
        textView8.setText(m20.e("Restore All"));
        textView8.setTextColor(-1);
        textView8.setTextSize(13.0f);
        textView8.setTypeface(ad0.m(600));
        textView8.setGravity(17);
        char c2 = 0;
        textView8.setPadding(q(14.0f), q(9.0f), q(14.0f), q(9.0f));
        textView8.setBackground(G(-16087809, 822083583, q(16.0f), q(0.8f)));
        final int i10 = 0;
        g(textView8, new Runnable(this) { // from class: bz
            public final /* synthetic */ GalleryActivity e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList3 = arrayList;
                GalleryActivity galleryActivity = this.e;
                switch (i10) {
                    case 0:
                        int[] iArr = GalleryActivity.f4;
                        galleryActivity.getClass();
                        galleryActivity.e0(new ArrayList(arrayList3));
                        break;
                    default:
                        int[] iArr2 = GalleryActivity.f4;
                        galleryActivity.getClass();
                        new AlertDialog.Builder(galleryActivity).setTitle(m20.a("Permanently delete %d items?", Integer.valueOf(arrayList3.size()))).setNegativeButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setPositiveButton(m20.e("Hapus"), new oy(galleryActivity, arrayList3, 2)).show();
                        break;
                }
            }
        }, true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.rightMargin = q(8.0f);
        linearLayout3.addView(textView8, layoutParams2);
        TextView textView9 = new TextView(this);
        textView9.setText(m20.e("Delete All"));
        textView9.setTextColor(-1);
        textView9.setTextSize(13.0f);
        textView9.setTypeface(ad0.m(600));
        textView9.setGravity(17);
        textView9.setPadding(q(14.0f), q(9.0f), q(14.0f), q(9.0f));
        textView9.setBackground(G(-855688400, 822083583, q(16.0f), q(0.8f)));
        final int i11 = 1;
        g(textView9, new Runnable(this) { // from class: bz
            public final /* synthetic */ GalleryActivity e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList3 = arrayList;
                GalleryActivity galleryActivity = this.e;
                switch (i11) {
                    case 0:
                        int[] iArr = GalleryActivity.f4;
                        galleryActivity.getClass();
                        galleryActivity.e0(new ArrayList(arrayList3));
                        break;
                    default:
                        int[] iArr2 = GalleryActivity.f4;
                        galleryActivity.getClass();
                        new AlertDialog.Builder(galleryActivity).setTitle(m20.a("Permanently delete %d items?", Integer.valueOf(arrayList3.size()))).setNegativeButton(m20.e("Batal"), (DialogInterface.OnClickListener) null).setPositiveButton(m20.e("Hapus"), new oy(galleryActivity, arrayList3, 2)).show();
                        break;
                }
            }
        }, true);
        linearLayout3.addView(textView9, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.A3.addView(linearLayout3);
        int i12 = this.K3 ? 5 : 3;
        int iMax = Math.max(q(120.0f), (getResources().getDisplayMetrics().widthPixels - this.H) - this.I);
        int iQ2 = q(2.0f);
        int i13 = i12 - 1;
        int i14 = (iMax - (iQ2 * i13)) / i12;
        int i15 = 0;
        while (i15 < arrayList.size()) {
            LinearLayout linearLayout4 = new LinearLayout(this);
            linearLayout4.setOrientation(i2);
            int i16 = i2;
            while (i16 < i12) {
                int i17 = i15 + i16;
                if (i17 < arrayList.size()) {
                    h00 h00Var = (h00) arrayList.get(i17);
                    frameLayout = new FrameLayout(this);
                    ImageView imageView = new ImageView(this);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    imageView.setBackgroundColor(-15460837);
                    frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                    B(h00Var, imageView);
                    synchronized (this.t) {
                        try {
                            Long l = (Long) this.s.get(h00Var.a.toString());
                            jLongValue = l != null ? l.longValue() : 0L;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    int iMax2 = Math.max(1, Math.min(7, (int) Math.ceil(Math.max(0L, 604800000 - Math.max(0L, System.currentTimeMillis() - jLongValue)) / 8.64E7d)));
                    TextView textView10 = new TextView(this);
                    textView10.setText(m20.a("%dd left", Integer.valueOf(iMax2)));
                    textView10.setTextSize(10.0f);
                    textView10.setTextColor(-1);
                    textView10.setTypeface(ad0.m(700));
                    textView10.setPadding(q(6.0f), q(2.0f), q(6.0f), q(2.0f));
                    textView10.setBackground(G(-1442840576, 872415231, q(8.0f), q(0.6f)));
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388691);
                    layoutParams3.setMargins(q(5.0f), 0, 0, q(5.0f));
                    frameLayout.addView(textView10, layoutParams3);
                    if (this.Y2) {
                        boolean zContains = this.Z2.contains(h00Var.a.toString());
                        View view = new View(this);
                        view.setBackground(G(zContains ? -16087809 : 1426063360, -1, q(12.0f), q(1.5f)));
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(q(22.0f), q(22.0f), 8388661);
                        layoutParams4.setMargins(0, q(6.0f), q(6.0f), 0);
                        frameLayout.addView(view, layoutParams4);
                        if (zContains) {
                            xz xzVar = new xz(this, 22);
                            xzVar.a(-1);
                            c = 0;
                            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(q(14.0f), q(14.0f), 8388661);
                            layoutParams5.setMargins(0, q(10.0f), q(10.0f), 0);
                            frameLayout.addView(xzVar, layoutParams5);
                        } else {
                            c = 0;
                        }
                    } else {
                        c = 0;
                    }
                    frameLayout.setClickable(true);
                    frameLayout.setOnClickListener(new mt(this, h00Var, iMax2, 2));
                } else {
                    c = c2;
                    frameLayout = new FrameLayout(this);
                }
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(i14, i14);
                if (i16 < i13) {
                    layoutParams6.rightMargin = iQ2;
                }
                layoutParams6.bottomMargin = iQ2;
                linearLayout4.addView(frameLayout, layoutParams6);
                i16++;
                c2 = c;
                i12 = i12;
                arrayList = arrayList;
            }
            this.A3.addView(linearLayout4);
            i15 += i12;
            arrayList = arrayList;
            i2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x021b A[PHI: r5
  0x021b: PHI (r5v1 android.widget.LinearLayout) = (r5v0 android.widget.LinearLayout), (r5v26 android.widget.LinearLayout) binds: [B:23:0x00bb, B:29:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    public final void X() {
        LinearLayout linearLayout;
        int i;
        h00 h00Var;
        int size;
        h00 h00Var2;
        LinearLayout linearLayout2 = this.O2;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.removeAllViews();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (h00 h00Var3 : this.q) {
            if (h00Var3.d) {
                arrayList2.add(h00Var3);
                if (h00Var3.c()) {
                    arrayList5.add(h00Var3);
                }
            } else {
                arrayList.add(h00Var3);
                if (h00Var3.a()) {
                    arrayList3.add(h00Var3);
                }
                if (h00Var3.b()) {
                    arrayList6.add(h00Var3);
                }
            }
            if (this.u.contains(h00Var3.a.toString())) {
                arrayList4.add(h00Var3);
            }
        }
        this.O2.addView(E(m20.e("Memories"), 0));
        b00 b00Var = new b00(this);
        qy qyVar = new qy(this, 8);
        qy qyVar2 = new qy(this, 9);
        b00Var.g = qyVar;
        b00Var.h = qyVar2;
        b00Var.setPadding(q(18.0f), 0, q(18.0f), q(6.0f));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        if (this.q.isEmpty()) {
            linearLayout = linearLayout3;
        } else {
            h00 h00Var4 = (h00) r71.c(1, this.q);
            this.W3.setTime(h00Var4.e);
            String str = this.T3.format(this.W3);
            final FrameLayout frameLayoutF = F(m20.e("Recent Highlights"), str + " • " + m20.a("%d items", Integer.valueOf(this.q.size())), h00Var4, q(220.0f), q(264.0f), true);
            final int i2 = 1;
            g(frameLayoutF, new Runnable(this) { // from class: zy
                public final /* synthetic */ GalleryActivity e;

                {
                    this.e = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout frameLayout = frameLayoutF;
                    GalleryActivity galleryActivity = this.e;
                    switch (i2) {
                        case 0:
                            int[] iArr = GalleryActivity.f4;
                            galleryActivity.getClass();
                            galleryActivity.K(frameLayout, m20.e("Recently Deleted"), -3);
                            break;
                        case 1:
                            int[] iArr2 = GalleryActivity.f4;
                            galleryActivity.getClass();
                            galleryActivity.K(frameLayout, m20.e("Recent Highlights"), 0);
                            break;
                        case 2:
                            int[] iArr3 = GalleryActivity.f4;
                            galleryActivity.getClass();
                            galleryActivity.K(frameLayout, m20.e("Cinema & Motion"), 2);
                            break;
                        default:
                            int[] iArr4 = GalleryActivity.f4;
                            galleryActivity.getClass();
                            galleryActivity.K(frameLayout, m20.e("Live Moments"), 3);
                            break;
                    }
                }
            }, false);
            float f = 220.0f;
            float f2 = 264.0f;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(q(220.0f), q(264.0f));
            layoutParams.rightMargin = q(12.0f);
            linearLayout3.addView(frameLayoutF, layoutParams);
            if (arrayList2.isEmpty()) {
                linearLayout3 = linearLayout3;
            } else {
                h00 h00Var5 = (h00) r71.c(1, arrayList2);
                final FrameLayout frameLayoutF2 = F(m20.e("Cinema & Motion"), "SMOOTH CAM • " + arrayList2.size(), h00Var5, q(220.0f), q(264.0f), true);
                final int i3 = 2;
                g(frameLayoutF2, new Runnable(this) { // from class: zy
                    public final /* synthetic */ GalleryActivity e;

                    {
                        this.e = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout = frameLayoutF2;
                        GalleryActivity galleryActivity = this.e;
                        switch (i3) {
                            case 0:
                                int[] iArr = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Recently Deleted"), -3);
                                break;
                            case 1:
                                int[] iArr2 = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Recent Highlights"), 0);
                                break;
                            case 2:
                                int[] iArr3 = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Cinema & Motion"), 2);
                                break;
                            default:
                                int[] iArr4 = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Live Moments"), 3);
                                break;
                        }
                    }
                }, false);
                f = 220.0f;
                f2 = 264.0f;
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(q(220.0f), q(264.0f));
                layoutParams2.rightMargin = q(12.0f);
                linearLayout3 = linearLayout3;
                linearLayout3.addView(frameLayoutF2, layoutParams2);
            }
            if (arrayList3.isEmpty()) {
                linearLayout = linearLayout3;
            } else {
                h00 h00Var6 = (h00) r71.c(1, arrayList3);
                final FrameLayout frameLayoutF3 = F(m20.e("Live Moments"), arrayList3.size() + " MOTION PHOTOS", h00Var6, q(f), q(f2), true);
                final int i4 = 3;
                g(frameLayoutF3, new Runnable(this) { // from class: zy
                    public final /* synthetic */ GalleryActivity e;

                    {
                        this.e = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout = frameLayoutF3;
                        GalleryActivity galleryActivity = this.e;
                        switch (i4) {
                            case 0:
                                int[] iArr = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Recently Deleted"), -3);
                                break;
                            case 1:
                                int[] iArr2 = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Recent Highlights"), 0);
                                break;
                            case 2:
                                int[] iArr3 = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Cinema & Motion"), 2);
                                break;
                            default:
                                int[] iArr4 = GalleryActivity.f4;
                                galleryActivity.getClass();
                                galleryActivity.K(frameLayout, m20.e("Live Moments"), 3);
                                break;
                        }
                    }
                }, false);
                linearLayout = linearLayout3;
                linearLayout.addView(frameLayoutF3, new LinearLayout.LayoutParams(q(220.0f), q(264.0f)));
            }
        }
        b00Var.addView(linearLayout);
        this.O2.addView(b00Var);
        this.O2.addView(E(m20.e("Pinned"), -1));
        b00 b00Var2 = new b00(this);
        qy qyVar3 = new qy(this, 10);
        qy qyVar4 = new qy(this, 11);
        b00Var2.g = qyVar3;
        b00Var2.h = qyVar4;
        b00Var2.setPadding(q(18.0f), 0, q(18.0f), q(6.0f));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        String[] strArr = {m20.e("Favourites"), m20.e("Recently Saved"), m20.e("Videos"), m20.e("Live Photos")};
        int[] iArr = {4, 0, 2, 3};
        if (arrayList4.isEmpty()) {
            h00Var = null;
            i = 1;
        } else {
            i = 1;
            h00Var = (h00) r71.c(1, arrayList4);
        }
        h00[] h00VarArr = {h00Var, this.q.isEmpty() ? null : (h00) r71.c(i, this.q), arrayList2.isEmpty() ? null : (h00) r71.c(i, arrayList2), arrayList3.isEmpty() ? null : (h00) r71.c(i, arrayList3)};
        int[] iArr2 = {arrayList4.size(), this.q.size(), arrayList2.size(), arrayList3.size()};
        int i5 = 0;
        for (int i6 = 4; i5 < i6; i6 = 4) {
            int i7 = iArr[i5];
            String str2 = strArr[i5];
            LinearLayout linearLayout5 = linearLayout4;
            b00 b00Var3 = b00Var2;
            FrameLayout frameLayoutF4 = F(str2, z1.o(new StringBuilder(), iArr2[i5], ""), h00VarArr[i5], q(124.0f), q(124.0f), false);
            if (i5 == 0) {
                xz xzVar = new xz(this, 5);
                xzVar.a(-1);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(q(16.0f), q(16.0f), 8388661);
                layoutParams3.setMargins(0, q(10.0f), q(10.0f), 0);
                frameLayoutF4.addView(xzVar, layoutParams3);
            }
            g(frameLayoutF4, new yy(this, frameLayoutF4, str2, i7, 1), false);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(q(124.0f), q(124.0f));
            if (i5 < 3) {
                layoutParams4.rightMargin = q(10.0f);
            }
            linearLayout5.addView(frameLayoutF4, layoutParams4);
            i5++;
            linearLayout4 = linearLayout5;
            b00Var2 = b00Var3;
        }
        ViewGroup viewGroup = b00Var2;
        viewGroup.addView(linearLayout4);
        this.O2.addView(viewGroup);
        this.O2.addView(E(m20.e("Albums"), 0));
        b00 b00Var4 = new b00(this);
        qy qyVar5 = new qy(this, 12);
        qy qyVar6 = new qy(this, 13);
        b00Var4.g = qyVar5;
        b00Var4.h = qyVar6;
        b00Var4.setPadding(q(18.0f), 0, q(18.0f), q(14.0f));
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        String[] strArr2 = {"SmoothCam", m20.e("Photos"), m20.e("Slow-Motion"), "RAW / DNG"};
        int[] iArr3 = {0, 1, 5, 6};
        h00[] h00VarArr2 = {this.q.isEmpty() ? null : (h00) r71.c(1, this.q), arrayList.isEmpty() ? null : (h00) r71.c(1, arrayList), arrayList5.isEmpty() ? null : (h00) r71.c(1, arrayList5), arrayList6.isEmpty() ? null : (h00) r71.c(1, arrayList6)};
        int[] iArr4 = {this.q.size(), arrayList.size(), arrayList5.size(), arrayList6.size()};
        int i8 = 0;
        for (int i9 = 4; i8 < i9; i9 = 4) {
            int i10 = iArr3[i8];
            String str3 = strArr2[i8];
            LinearLayout linearLayout7 = linearLayout6;
            FrameLayout frameLayoutF5 = F(str3, m20.a("%d items", Integer.valueOf(iArr4[i8])), h00VarArr2[i8], q(118.0f), q(148.0f), false);
            g(frameLayoutF5, new yy(this, frameLayoutF5, str3, i10, 0), false);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(q(118.0f), q(148.0f));
            if (i8 < 3) {
                layoutParams5.rightMargin = q(10.0f);
            }
            linearLayout7.addView(frameLayoutF5, layoutParams5);
            i8++;
            linearLayout6 = linearLayout7;
        }
        b00Var4.addView(linearLayout6);
        this.O2.addView(b00Var4);
        synchronized (this.t) {
            try {
                size = this.r.size();
                h00Var2 = size > 0 ? (h00) this.r.get(size - 1) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        final FrameLayout frameLayoutF6 = F(m20.e("Recently Deleted"), m20.a("%d items", Integer.valueOf(size)), h00Var2, Math.max(q(240.0f), getResources().getDisplayMetrics().widthPixels - q(36.0f)), q(96.0f), false);
        xz xzVar2 = new xz(this, 8);
        xzVar2.a(-385875969);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(q(20.0f), q(20.0f), 8388661);
        layoutParams6.setMargins(0, q(14.0f), q(14.0f), 0);
        frameLayoutF6.addView(xzVar2, layoutParams6);
        final int i11 = 0;
        g(frameLayoutF6, new Runnable(this) { // from class: zy
            public final /* synthetic */ GalleryActivity e;

            {
                this.e = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout = frameLayoutF6;
                GalleryActivity galleryActivity = this.e;
                switch (i11) {
                    case 0:
                        int[] iArr5 = GalleryActivity.f4;
                        galleryActivity.getClass();
                        galleryActivity.K(frameLayout, m20.e("Recently Deleted"), -3);
                        break;
                    case 1:
                        int[] iArr6 = GalleryActivity.f4;
                        galleryActivity.getClass();
                        galleryActivity.K(frameLayout, m20.e("Recent Highlights"), 0);
                        break;
                    case 2:
                        int[] iArr7 = GalleryActivity.f4;
                        galleryActivity.getClass();
                        galleryActivity.K(frameLayout, m20.e("Cinema & Motion"), 2);
                        break;
                    default:
                        int[] iArr8 = GalleryActivity.f4;
                        galleryActivity.getClass();
                        galleryActivity.K(frameLayout, m20.e("Live Moments"), 3);
                        break;
                }
            }
        }, false);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, q(96.0f));
        layoutParams7.setMargins(q(18.0f), q(8.0f), q(18.0f), q(28.0f));
        this.O2.addView(frameLayoutF6, layoutParams7);
        if (this.H3) {
            W();
        }
    }

    public final void Y(boolean z) {
        FrameLayout frameLayout;
        String str;
        this.M2.removeAllViews();
        ArrayList arrayList = this.g3;
        arrayList.clear();
        ArrayList<Integer> arrayListX = x(this.a3, this.D, this.e3);
        String str2 = new String[]{"SmoothCam", m20.e("Photos"), m20.e("Videos"), m20.e("Live Photos"), m20.e("Favorites"), m20.e("Slow-Motion"), "RAW"}[Math.max(0, Math.min(6, this.D))];
        TextView textView = this.G2;
        Date date = this.W3;
        ArrayList arrayList2 = this.q;
        if (textView != null) {
            if (this.D != 0 || this.e3 >= 0 || !this.a3.isEmpty() || arrayListX.isEmpty()) {
                this.G2.setText(str2 + (this.e3 >= 0 ? " • " + this.e3 : "") + " • " + m20.a("%d items (Tap reset)", Integer.valueOf(arrayListX.size())));
            } else {
                date.setTime(((h00) arrayList2.get(((Integer) r71.c(1, arrayListX)).intValue())).e);
                this.G2.setText(this.S3.format(date));
            }
        }
        int i = getResources().getDisplayMetrics().widthPixels;
        int iQ = q(2.0f);
        int i2 = this.d3;
        int i3 = -1;
        float f = 16.0f;
        if (i2 == 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Calendar calendar = Calendar.getInstance();
            for (Integer num : arrayListX) {
                calendar.setTimeInMillis(((h00) arrayList2.get(num.intValue())).e);
                ((List) linkedHashMap.computeIfAbsent(Integer.valueOf(calendar.get(1)), new az())).add(num);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                List list = (List) entry.getValue();
                FrameLayout frameLayoutF = F(String.valueOf(iIntValue), m20.a("%d items", Integer.valueOf(list.size())), (h00) arrayList2.get(((Integer) list.get(list.size() - 1)).intValue()), i - q(32.0f), q(210.0f), false);
                g(frameLayoutF, new ny(iIntValue, 1, this), true);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, q(210.0f));
                layoutParams.setMargins(q(16.0f), q(8.0f), q(16.0f), q(10.0f));
                this.M2.addView(frameLayoutF, layoutParams);
            }
            if (z) {
                h0(false);
                return;
            }
            return;
        }
        if (i2 != 1) {
            int i4 = getResources().getDisplayMetrics().heightPixels;
            int i5 = f4[Math.max(0, Math.min(3, this.x))];
            if (i > i4) {
                i5 += 2;
            }
            int i6 = i5 - 1;
            int i7 = (((i - this.H) - this.I) - (iQ * i6)) / i5;
            int paddingTop = this.M2.getPaddingTop();
            for (int i8 = 0; i8 < arrayListX.size(); i8 += i5) {
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(0);
                arrayList.add(new int[]{paddingTop, paddingTop + i7 + iQ, ((Integer) arrayListX.get(i8)).intValue()});
                paddingTop += i7 + iQ;
                for (int i9 = 0; i9 < i5; i9++) {
                    int i10 = i8 + i9;
                    if (i10 < arrayListX.size()) {
                        int iIntValue2 = ((Integer) arrayListX.get(i10)).intValue();
                        frameLayout = l(iIntValue2, (h00) arrayList2.get(iIntValue2), true);
                    } else {
                        frameLayout = new FrameLayout(this);
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i7, i7);
                    if (i9 < i6) {
                        layoutParams2.rightMargin = iQ;
                    }
                    layoutParams2.bottomMargin = iQ;
                    linearLayout.addView(frameLayout, layoutParams2);
                }
                this.M2.addView(linearLayout);
            }
            if (z || this.f3) {
                this.f3 = false;
                h0(false);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        int i11 = (((i - this.H) - this.I) - (iQ * 3)) / 4;
        int i12 = 0;
        String str3 = null;
        while (i12 <= arrayListX.size()) {
            if (i12 < arrayListX.size()) {
                date.setTime(((h00) arrayList2.get(((Integer) arrayListX.get(i12)).intValue())).e);
                str = this.R3.format(date);
            } else {
                str = null;
            }
            if (((str3 != null && !str3.equals(str)) || i12 == arrayListX.size()) && !arrayList3.isEmpty()) {
                TextView textView2 = new TextView(this);
                textView2.setText(str3);
                textView2.setTextColor(this.z ? i3 : -15460834);
                textView2.setTextSize(19.0f);
                textView2.setTypeface(ad0.m(700));
                textView2.setPadding(q(14.0f), q(f), q(14.0f), q(8.0f));
                this.M2.addView(textView2);
                for (int i13 = 0; i13 < arrayList3.size(); i13 += 4) {
                    LinearLayout linearLayout2 = new LinearLayout(this);
                    linearLayout2.setOrientation(0);
                    int i14 = 0;
                    for (int i15 = 4; i14 < i15; i15 = 4) {
                        int i16 = i13 + i14;
                        FrameLayout frameLayoutL = i16 < arrayList3.size() ? l(((Integer) arrayList3.get(i16)).intValue(), (h00) arrayList2.get(((Integer) arrayList3.get(i16)).intValue()), false) : new FrameLayout(this);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i11, i11);
                        if (i14 < 3) {
                            layoutParams3.rightMargin = iQ;
                        }
                        layoutParams3.bottomMargin = iQ;
                        linearLayout2.addView(frameLayoutL, layoutParams3);
                        i14++;
                    }
                    this.M2.addView(linearLayout2);
                }
                arrayList3.clear();
            }
            if (i12 < arrayListX.size()) {
                arrayList3.add((Integer) arrayListX.get(i12));
                str3 = str;
            }
            i12++;
            i3 = -1;
            f = 16.0f;
        }
        if (z) {
            h0(false);
        }
    }

    public final void Z() {
        int i = 12;
        LinearLayout linearLayout = this.l2;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        boolean z = this.z;
        int i2 = z ? -657670 : -15460837;
        int i3 = z ? 687865855 : 436207616;
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(q(8.0f), q(8.0f), q(8.0f), q(10.0f));
        String[] strArr = {m20.e("Copy"), m20.e("Duplicate"), m20.e("Hide")};
        int[] iArr = {24, 25, 26};
        Runnable[] runnableArr = {new dz(this, 7), new dz(this, 8), new dz(this, 9)};
        int i4 = 0;
        for (int i5 = 3; i4 < i5; i5 = 3) {
            LinearLayout linearLayout3 = new LinearLayout(this);
            linearLayout3.setOrientation(1);
            linearLayout3.setGravity(17);
            linearLayout3.setPadding(q(4.0f), q(6.0f), q(4.0f), q(6.0f));
            xz xzVar = new xz(this, iArr[i4]);
            xzVar.a(i2);
            linearLayout3.addView(xzVar, new LinearLayout.LayoutParams(q(20.0f), q(20.0f)));
            TextView textView = new TextView(this);
            textView.setText(strArr[i4]);
            textView.setTextSize(11.5f);
            textView.setTypeface(ad0.m(600));
            textView.setTextColor(i2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = q(5.0f);
            linearLayout3.addView(textView, layoutParams);
            g(linearLayout3, new w1(i, this, runnableArr[i4]), true);
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            i4++;
        }
        this.l2.addView(linearLayout2);
        b(i3);
        c(27, m20.e(this.B ? "Stop Slideshow" : "Start Slideshow"), false, i2, new dz(this, 10));
        b(i3);
        c(28, m20.e("Add To"), true, i2, new dz(this, 11));
        c(6, m20.e("Adjust Info"), true, i2, new dz(this, i));
    }

    public final void a0() {
        h00 h00Var;
        LinearLayout linearLayout = this.l3;
        if (linearLayout == null || this.m3 == null) {
            return;
        }
        linearLayout.removeAllViews();
        this.m3.removeAllViews();
        ArrayList arrayList = this.t3;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.q;
        h00 h00Var2 = null;
        if (zIsEmpty) {
            h00Var = null;
            break;
        }
        String str = (String) arrayList.get(0);
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                h00Var = null;
                break;
            }
            h00Var = (h00) it.next();
        } while (!str.equals(h00Var.a.toString()));
        if (h00Var == null && !arrayList2.isEmpty()) {
            h00Var = (h00) r71.c(1, arrayList2);
        }
        h00 h00Var3 = null;
        h00 h00Var4 = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            h00 h00Var5 = (h00) arrayList2.get(size);
            if (h00Var2 == null && h00Var5.d) {
                h00Var2 = h00Var5;
            }
            if (h00Var3 == null && h00Var5.a()) {
                h00Var3 = h00Var5;
            }
            if (h00Var4 == null && this.u.contains(h00Var5.a.toString())) {
                h00Var4 = h00Var5;
            }
        }
        String[] strArr = {m20.e("Recently\nViewed"), m20.e("Videos") + "\n", m20.e("Live\nPhotos"), m20.e("Saved\nFavs")};
        String[] strArr2 = {m20.e("Recently Viewed"), m20.e("Videos"), m20.e("Live Photos"), m20.e("Favourites")};
        int[] iArr = {-2, 2, 3, 4};
        if (h00Var4 == null) {
            h00Var4 = h00Var;
        }
        h00[] h00VarArr = {h00Var, h00Var2, h00Var3, h00Var4};
        int iMax = Math.max(q(102.0f), (getResources().getDisplayMetrics().widthPixels - q(56.0f)) / 3);
        int i = 0;
        for (int i2 = 4; i < i2; i2 = 4) {
            int i3 = iArr[i];
            String str2 = strArr2[i];
            int i4 = i;
            int i5 = iMax;
            FrameLayout frameLayoutF = F(strArr[i], "", h00VarArr[i], iMax, iMax, false);
            g(frameLayoutF, new yy(this, frameLayoutF, str2, i3, 2), false);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i5, i5);
            if (i4 < 3) {
                layoutParams.rightMargin = q(10.0f);
            }
            this.l3.addView(frameLayoutF, layoutParams);
            i = i4 + 1;
            iMax = i5;
        }
        EditText editText = this.p3;
        String strTrim = (editText == null || editText.getText() == null) ? "" : this.p3.getText().toString().trim();
        if (strTrim.isEmpty()) {
            return;
        }
        ArrayList arrayListX = x(strTrim, 0, -1);
        TextView textView = new TextView(this);
        textView.setText(arrayListX.isEmpty() ? m20.a("No results for \"%s\"", strTrim) : m20.a("%d Results", Integer.valueOf(arrayListX.size())));
        textView.setTextColor(this.z ? -1426063361 : -9933706);
        textView.setTextSize(13.0f);
        textView.setTypeface(ad0.m(600));
        textView.setPadding(q(18.0f), q(4.0f), q(18.0f), q(10.0f));
        this.m3.addView(textView);
        int i6 = (getResources().getDisplayMetrics().widthPixels - this.H) - this.I;
        int iQ = q(2.0f);
        int i7 = (i6 - (iQ * 2)) / 3;
        for (int i8 = 0; i8 < arrayListX.size(); i8 += 3) {
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            for (int i9 = 0; i9 < 3; i9++) {
                int i10 = i8 + i9;
                FrameLayout frameLayoutL = i10 < arrayListX.size() ? l(((Integer) arrayListX.get(i10)).intValue(), (h00) arrayList2.get(((Integer) arrayListX.get(i10)).intValue()), false) : new FrameLayout(this);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i7, i7);
                if (i9 < 2) {
                    layoutParams2.rightMargin = iQ;
                }
                layoutParams2.bottomMargin = iQ;
                linearLayout2.addView(frameLayoutL, layoutParams2);
            }
            this.m3.addView(linearLayout2);
        }
    }

    public final void b(int i) {
        View view = new View(this);
        view.setBackgroundColor(i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, q(0.6f)));
        layoutParams.setMargins(q(16.0f), q(2.0f), q(16.0f), q(2.0f));
        this.l2.addView(view, layoutParams);
    }

    public final void b0() {
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty()) {
            this.z2.setVisibility(0);
            this.K.setVisibility(8);
            this.b1.setVisibility(8);
            this.G0.setVisibility(8);
            this.B0.setText("Smooth Camera");
            this.C0.setText(m20.a("%d items", 0));
        } else {
            this.z2.setVisibility(8);
            this.K.setVisibility(0);
            this.b1.setVisibility(0);
            this.G0.setVisibility(0);
            i();
            if (!this.l) {
                u0(Math.min(this.y, arrayList.size() - 1), false);
            }
        }
        if (this.l) {
            Y(false);
            X();
            if (this.H3) {
                W();
            }
        }
    }

    public final void c(int i, String str, boolean z, int i2, Runnable runnable) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(q(18.0f), q(12.0f), q(18.0f), q(12.0f));
        xz xzVar = new xz(this, i);
        xzVar.a(i2);
        linearLayout.addView(xzVar, new LinearLayout.LayoutParams(q(19.0f), q(19.0f)));
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(15.5f);
        textView.setTypeface(ad0.m(500));
        textView.setTextColor(i2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = q(14.0f);
        linearLayout.addView(textView, layoutParams);
        if (z) {
            xz xzVar2 = new xz(this, 29);
            xzVar2.a(this.z ? -1996488705 : -7433573);
            linearLayout.addView(xzVar2, new LinearLayout.LayoutParams(q(13.0f), q(13.0f)));
        }
        g(linearLayout, runnable, true);
        this.l2.addView(linearLayout);
    }

    public final void c0(boolean z) {
        if (this.q0 == null || this.K == null || this.l) {
            return;
        }
        jc0 jc0Var = this.i;
        if (jc0Var.F == LiquidGlass$GlassMode.f) {
            return;
        }
        jc0Var.b(z);
    }

    public final void d() {
        boolean z = this.z;
        boolean z2 = z || this.A;
        boolean z3 = z || (!this.l && this.A);
        this.i.j(!z3);
        this.h.j(!this.z);
        this.j.j(!this.z);
        int i = z3 ? -16777216 : -1;
        int i2 = z3 ? -167772161 : -15460837;
        int i3 = z3 ? -1426063361 : -10854810;
        int i4 = z3 ? 907747112 : -755763976;
        int i5 = z3 ? -2030043137 : -50331649;
        boolean z4 = this.z;
        int i6 = z4 ? -16777216 : -1;
        int i7 = z4 ? -1 : -15460837;
        int i8 = z4 ? -520093697 : -9933706;
        int i9 = z4 ? 840703524 : -856427272;
        int i10 = z4 ? -2097152001 : -50331649;
        this.J.setBackgroundColor(i);
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(z2 ? -16777216 : -1);
        }
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController insetsController = window.getInsetsController();
                if (insetsController != null) {
                    insetsController.setSystemBarsAppearance(z3 ? 0 : 24, 24);
                }
            } else {
                int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
                window.getDecorView().setSystemUiVisibility(!z3 ? systemUiVisibility | 8208 : systemUiVisibility & (-8209));
            }
        }
        this.y0.a(z3);
        c00 c00Var = this.E0;
        if (c00Var != null) {
            c00Var.a(z3);
        }
        this.F0.a(z3);
        this.h1.a(z3);
        this.n1.a(z3);
        this.k1.a(z3);
        this.l1.a(z3);
        c00 c00Var2 = this.l1;
        boolean z5 = this.I1;
        int i11 = this.k;
        c00Var2.g = z5;
        if (z5) {
            c00Var2.d.a(-1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(i11);
            c00Var2.setBackground(gradientDrawable);
        } else if (c00Var2.f) {
            c00Var2.setBackground(null);
        }
        this.m1.a(z3);
        this.R0.a(true);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.z0;
        if (liquidGlass$LiquidGlassPanel != null) {
            liquidGlass$LiquidGlassPanel.setTintColor(i4);
            this.z0.setRimHighlightColor(i5);
        }
        this.B0.setTextColor(i2);
        this.C0.setTextColor(i3);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = this.i1;
        if (liquidGlass$LiquidGlassPanel2 != null) {
            liquidGlass$LiquidGlassPanel2.setTintColor(i4);
            this.i1.setRimHighlightColor(i5);
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = this.H0;
        if (liquidGlass$LiquidGlassPanel3 != null) {
            liquidGlass$LiquidGlassPanel3.setTintColor(i4);
            this.H0.setRimHighlightColor(i5);
        }
        this.J0.a(this.b0 ? -2516224 : i3);
        this.K0.setTextColor(this.b0 ? -2516224 : i3);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel4 = this.M0;
        if (liquidGlass$LiquidGlassPanel4 != null) {
            liquidGlass$LiquidGlassPanel4.setTintColor(i4);
            this.M0.setRimHighlightColor(i5);
        }
        if (this.N0.getTag() instanceof Object[]) {
            Object[] objArr = (Object[]) this.N0.getTag();
            ((xz) objArr[0]).a(i3);
            ((TextView) objArr[1]).setTextColor(i3);
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel5 = this.O0;
        if (liquidGlass$LiquidGlassPanel5 != null) {
            liquidGlass$LiquidGlassPanel5.setTintColor(i4);
            this.O0.setRimHighlightColor(i5);
        }
        this.P0.setTextColor(i3);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel6 = this.S0;
        if (liquidGlass$LiquidGlassPanel6 != null) {
            liquidGlass$LiquidGlassPanel6.setTintColor(z3 ? 1109205291 : -856493065);
            this.S0.setRimHighlightColor(z3 ? -2030043137 : -50331649);
        }
        B0(this.W0, z3);
        c00 c00Var3 = this.U0;
        if (c00Var3 != null) {
            c00Var3.d.a(z3 ? -1 : -15460837);
        }
        this.Y0.d.a(z3 ? -1 : -15460837);
        this.V0.setTextColor(z3 ? -654311425 : -871098853);
        this.X0.setTextColor(z3 ? -1426063361 : -1726736869);
        I0();
        D0();
        C0();
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel7 = this.k2;
        if (liquidGlass$LiquidGlassPanel7 != null) {
            liquidGlass$LiquidGlassPanel7.setTintColor(this.z ? 1276845606 : -755435012);
            this.k2.setRimHighlightColor(this.z ? -2030043137 : -167772161);
        }
        if (this.m2) {
            Z();
        }
        FrameLayout frameLayout2 = this.A2;
        if (frameLayout2 != null) {
            frameLayout2.setBackgroundColor(i6);
        }
        FrameLayout frameLayout3 = this.B2;
        if (frameLayout3 != null) {
            frameLayout3.setBackgroundColor(i6);
        }
        FrameLayout frameLayout4 = this.u3;
        if (frameLayout4 != null) {
            frameLayout4.setBackgroundColor(i6);
        }
        FrameLayout frameLayout5 = this.h3;
        if (frameLayout5 != null) {
            frameLayout5.setBackgroundColor(i6);
        }
        e00 e00Var = this.D2;
        if (e00Var != null) {
            e00Var.b(this.z);
        }
        e00 e00Var2 = this.C3;
        if (e00Var2 != null) {
            e00Var2.b(this.z);
        }
        e00 e00Var3 = this.i3;
        if (e00Var3 != null) {
            e00Var3.b(this.z);
        }
        TextView textView = this.F2;
        if (textView != null) {
            textView.setTextColor(i7);
            this.F2.setShadowLayer(this.z ? r(6.0f) : 0.0f, 0.0f, this.z ? r(1.5f) : 0.0f, -2013265920);
        }
        TextView textView2 = this.G2;
        if (textView2 != null) {
            textView2.setTextColor(i8);
            this.G2.setShadowLayer(this.z ? r(5.0f) : 0.0f, 0.0f, this.z ? r(1.0f) : 0.0f, -2013265920);
        }
        TextView textView3 = this.K2;
        if (textView3 != null && !this.Y2) {
            textView3.setTextColor(i7);
        }
        TextView textView4 = this.G3;
        if (textView4 != null && !this.Y2) {
            textView4.setTextColor(i7);
        }
        wz wzVar = this.s2;
        if (wzVar != null) {
            wzVar.d.a(i7);
        }
        c00 c00Var4 = this.t2;
        if (c00Var4 != null) {
            c00Var4.d.a(i7);
        }
        c00 c00Var5 = this.u2;
        if (c00Var5 != null) {
            c00Var5.d.a(i7);
        }
        TextView textView5 = this.x2;
        if (textView5 != null) {
            textView5.setTextColor(i7);
        }
        TextView textView6 = this.y2;
        if (textView6 != null) {
            textView6.setTextColor(i7);
        }
        EditText editText = this.p3;
        if (editText != null) {
            editText.setTextColor(i7);
            this.p3.setHintTextColor(this.z ? -1996488705 : 1997805083);
        }
        xz xzVar = this.w2;
        if (xzVar != null) {
            xzVar.a(this.z ? -1426063361 : -2011949541);
        }
        wz wzVar2 = this.o2;
        if (wzVar2 != null) {
            wzVar2.d.a(i7);
        }
        wz wzVar3 = this.p2;
        if (wzVar3 != null) {
            wzVar3.d.a(i7);
        }
        wz wzVar4 = this.q2;
        if (wzVar4 != null) {
            wzVar4.d.a(i7);
        }
        wz wzVar5 = this.r2;
        if (wzVar5 != null) {
            wzVar5.d.a(i7);
        }
        c00 c00Var6 = this.v2;
        if (c00Var6 != null) {
            c00Var6.d.a(i7);
        }
        TextView textView7 = this.X2;
        if (textView7 != null) {
            textView7.setTextColor(i7);
        }
        LiquidGlass$LiquidGlassPanel[] liquidGlass$LiquidGlassPanelArr = {this.H2, this.I2, this.J2, this.R2, this.V2, this.W2, this.o3, this.r3, this.D3, this.E3, this.F3};
        for (int i12 = 0; i12 < 11; i12++) {
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel8 = liquidGlass$LiquidGlassPanelArr[i12];
            if (liquidGlass$LiquidGlassPanel8 != null && ((liquidGlass$LiquidGlassPanel8 != this.J2 || !this.Y2) && (liquidGlass$LiquidGlassPanel8 != this.F3 || !this.Y2))) {
                liquidGlass$LiquidGlassPanel8.setTintColor(i9);
                liquidGlass$LiquidGlassPanel8.setRimHighlightColor(i10);
            }
        }
        a00 a00Var = this.S2;
        if (a00Var != null) {
            a00Var.e(this.z);
            a00 a00Var2 = this.S2;
            a00Var2.t = this.k;
            a00Var2.k.invalidate();
        }
        a00 a00Var3 = this.T2;
        if (a00Var3 != null) {
            a00Var3.e(this.z);
            a00 a00Var4 = this.T2;
            a00Var4.t = this.z ? -1 : -15460837;
            a00Var4.k.invalidate();
        }
        c0(true);
    }

    public final void d0() {
        Handler handler = this.e;
        handler.removeCallbacks(this.a4);
        handler.removeCallbacks(this.b4);
        this.X = false;
        this.Y = false;
        this.Z = false;
        m00 m00Var = this.L;
        if (m00Var != null && !m00Var.w) {
            m00Var.w = true;
            m00Var.invalidate();
        }
        vz vzVar = this.P;
        this.P = null;
        if (vzVar != null) {
            vzVar.d();
        }
        MediaPlayer mediaPlayer = this.O;
        this.O = null;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Exception unused) {
            }
            try {
                mediaPlayer.setSurface(null);
            } catch (Exception unused2) {
            }
            try {
                mediaPlayer.release();
            } catch (Exception unused3) {
            }
        }
        ParcelFileDescriptor parcelFileDescriptor = this.Q;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception unused4) {
            }
            this.Q = null;
        }
        try {
            AudioManager audioManager = (AudioManager) getSystemService("audio");
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
        } catch (Throwable unused5) {
        }
    }

    public final void e() {
        int i;
        int i2;
        float fQ;
        float fQ2;
        int i3;
        float f;
        int i4;
        float f2;
        int width = this.M.getWidth();
        int height = this.M.getHeight();
        if (width <= 0 || height <= 0 || (i = this.c0) <= 0 || (i2 = this.d0) <= 0) {
            return;
        }
        int i5 = this.e0;
        boolean z = i5 == 90 || i5 == 270;
        float f3 = z ? i2 : i;
        float f5 = z ? i : i2;
        boolean z2 = width > height;
        if (this.I1 || z2) {
            fQ = 0.0f;
        } else {
            if (this.A) {
                i4 = this.F;
                f2 = 4.0f;
            } else {
                i4 = this.F;
                f2 = 104.0f;
            }
            fQ = q(f2) + i4;
        }
        if (this.I1 || z2) {
            fQ2 = 0.0f;
        } else {
            if (this.A) {
                i3 = this.G;
                f = 6.0f;
            } else {
                i3 = this.G;
                f = 128.0f;
            }
            fQ2 = q(f) + i3;
        }
        if (width != this.k0 || height != this.l0 || Math.abs(f3 - this.m0) > 0.5f || Math.abs(f5 - this.n0) > 0.5f || Math.abs(fQ - this.o0) > 0.5f || Math.abs(fQ2 - this.p0) > 0.5f) {
            this.k0 = width;
            this.l0 = height;
            this.m0 = f3;
            this.n0 = f5;
            this.o0 = fQ;
            this.p0 = fQ2;
            float f6 = height;
            float fMax = Math.max(1.0f, (f6 - fQ) - fQ2);
            float f7 = width;
            float fMin = Math.min(f7 / Math.max(1.0f, f3), fMax / Math.max(1.0f, f5));
            float f8 = (f5 * fMin) / f6;
            float f9 = f6 * 0.5f;
            float f10 = ((fMax * 0.5f) + fQ) - f9;
            Matrix matrix = new Matrix();
            matrix.setScale((f3 * fMin) / f7, f8, f7 * 0.5f, f9);
            matrix.postTranslate(0.0f, f10);
            this.M.setTransform(matrix);
        }
        f();
    }

    public final void e0(List list) {
        int i;
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (this.t) {
            try {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    h00 h00Var = (h00) it.next();
                    if (h00Var != null) {
                        String string = h00Var.a.toString();
                        this.s.remove(string);
                        this.r.remove(h00Var);
                        this.Z2.remove(string);
                        if (!this.q.contains(h00Var)) {
                            this.q.add(h00Var);
                        }
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(this.q, new i3(4));
        O();
        b0();
        if (i == 1) {
            Toast.makeText(this, m20.e("Restored"), 0).show();
        } else if (i > 1) {
            Toast.makeText(this, m20.a("Restored %d items", Integer.valueOf(i)), 0).show();
        }
    }

    public final void f() {
        TextureView textureView = this.M;
        if (textureView == null) {
            return;
        }
        int width = textureView.getWidth();
        int height = this.M.getHeight();
        if (width <= 0 || height <= 0) {
            this.M.setScaleX(1.0f);
            this.M.setScaleY(1.0f);
            this.M.setTranslationX(this.i0);
            this.M.setTranslationY(0.0f);
            return;
        }
        m00 m00Var = this.L;
        float f = m00Var != null ? m00Var.m : 1.0f;
        float f2 = m00Var != null ? m00Var.n : 0.0f;
        float f3 = m00Var != null ? m00Var.o : 0.0f;
        this.M.setPivotX(width * 0.5f);
        this.M.setPivotY(height * 0.5f);
        this.M.setScaleX(f);
        this.M.setScaleY(f);
        this.M.setTranslationX(f2 + this.i0);
        this.M.setTranslationY(f3);
    }

    public final void f0() {
        View viewT;
        int i = 1;
        if (this.v0) {
            return;
        }
        y();
        M();
        boolean z = false;
        s0(false);
        this.l = true;
        d();
        if (!this.u0 || this.u3 == null) {
            g00 g00Var = this.C2;
            if (g00Var != null) {
                g00Var.m = true;
            }
        } else {
            this.H3 = true;
            this.b3 = 1;
            FrameLayout frameLayout = this.E2;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            this.u3.setVisibility(0);
            g00 g00Var2 = this.C2;
            if (g00Var2 != null) {
                g00Var2.b(1, false);
                this.C2.m = false;
            }
            a00 a00Var = this.S2;
            if (a00Var != null) {
                a00Var.d(1, false);
            }
        }
        this.A2.setAlpha(1.0f);
        this.A2.setVisibility(0);
        FrameLayout frameLayout2 = this.q0;
        if (frameLayout2 == null || this.J == null) {
            this.A2.bringToFront();
            FrameLayout frameLayout3 = this.h3;
            if (frameLayout3 != null) {
                frameLayout3.bringToFront();
            }
            g0(true);
            return;
        }
        this.v0 = true;
        frameLayout2.bringToFront();
        g0(true);
        Rect rect = new Rect();
        int i2 = this.y;
        if (this.J != null) {
            LinearLayout linearLayout = this.u0 ? this.A3 : this.M2;
            if (linearLayout != null && (viewT = t(linearLayout, i2)) != null && viewT.getWidth() > 0 && viewT.getHeight() > 0 && viewT.getGlobalVisibleRect(new Rect())) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                viewT.getLocationInWindow(iArr);
                this.J.getLocationInWindow(iArr2);
                int i3 = iArr[0] - iArr2[0];
                int i4 = iArr[1] - iArr2[1];
                rect.set(i3, i4, viewT.getWidth() + i3, viewT.getHeight() + i4);
                z = !rect.isEmpty();
            }
        }
        if (!z) {
            Rect rect2 = this.s0;
            if (!rect2.isEmpty()) {
                rect.set(rect2);
            }
        }
        int iMax = Math.max(1, this.J.getWidth());
        int iMax2 = Math.max(1, this.J.getHeight());
        if (rect.isEmpty()) {
            this.q0.animate().scaleX(0.86f).scaleY(0.86f).alpha(0.0f).setDuration(ad0.a(260L)).setInterpolator(ad0.j).withEndAction(new qy(this, 6)).start();
            return;
        }
        float fMax = Math.max(0.14f, rect.width() / iMax);
        float fMax2 = Math.max(0.1f, rect.height() / iMax2);
        float f = rect.left;
        float f2 = rect.top;
        this.q0.setPivotX(0.0f);
        this.q0.setPivotY(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(ad0.a(410L));
        valueAnimatorOfFloat.setInterpolator(ad0.i);
        valueAnimatorOfFloat.addUpdateListener(new zx(this, fMax, fMax2, f, f2, 2));
        valueAnimatorOfFloat.addListener(new kz(this, i));
        valueAnimatorOfFloat.start();
    }

    public final void g(View view, Runnable runnable, boolean z) {
        view.setClickable(true);
        view.setOnTouchListener(new oz(this, z, runnable));
    }

    public final void g0(boolean z) {
        FrameLayout frameLayout;
        if (!this.l || this.h.F == LiquidGlass$GlassMode.f) {
            return;
        }
        this.m = true;
        if (!z) {
            FrameLayout frameLayout2 = this.A2;
            if (frameLayout2 != null) {
                frameLayout2.postInvalidateOnAnimation();
            }
            if (!this.s3 || (frameLayout = this.h3) == null) {
                return;
            }
            frameLayout.postInvalidateOnAnimation();
            return;
        }
        if (this.h.b(true)) {
            this.m = false;
            e00 e00Var = this.D2;
            if (e00Var != null) {
                e00Var.a();
            }
            e00 e00Var2 = this.C3;
            if (e00Var2 != null && this.H3) {
                e00Var2.a();
            }
            e00 e00Var3 = this.i3;
            if (e00Var3 == null || !this.s3) {
                return;
            }
            e00Var3.a();
        }
    }

    public final void h() {
        FrameLayout frameLayout = new FrameLayout(this);
        this.J1 = frameLayout;
        frameLayout.setVisibility(8);
        this.J1.setClickable(true);
        this.J1.setBackgroundColor(1375731712);
        this.J1.setOnClickListener(new tx(this, 0));
        LinearLayout linearLayout = new LinearLayout(this);
        this.K1 = linearLayout;
        linearLayout.setOrientation(1);
        this.K1.setClickable(true);
        this.K1.setPadding(q(16.0f), q(14.0f), q(16.0f), Math.max(q(24.0f), q(18.0f) + this.G));
        FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setPadding(0, q(2.0f), 0, q(16.0f));
        c00 c00Var = new c00(this, this.i, 23, 16);
        this.P1 = c00Var;
        c00Var.setOnClickListener(new tx(this, 1));
        frameLayout2.addView(this.P1, new FrameLayout.LayoutParams(q(40.0f), q(40.0f), 8388627));
        TextView textView = new TextView(this);
        this.R1 = textView;
        textView.setText(m20.e("Adjust Date & Time"));
        this.R1.setTextSize(16.5f);
        this.R1.setTypeface(ad0.m(700));
        frameLayout2.addView(this.R1, new FrameLayout.LayoutParams(-2, -2, 17));
        TextView textView2 = new TextView(this);
        this.Q1 = textView2;
        textView2.setText(m20.e("Adjust"));
        this.Q1.setTextSize(14.5f);
        this.Q1.setTypeface(ad0.m(600));
        this.Q1.setTextColor(-1);
        this.Q1.setGravity(17);
        this.Q1.setPadding(q(16.0f), q(7.0f), q(16.0f), q(7.0f));
        this.Q1.setBackground(G(-16745729, 0, q(18.0f), 0));
        g(this.Q1, new ux(this, 0), true);
        frameLayout2.addView(this.Q1, new FrameLayout.LayoutParams(-2, -2, 8388629));
        this.K1.addView(frameLayout2, new LinearLayout.LayoutParams(-1, -2));
        ScrollView scrollView = new ScrollView(this);
        scrollView.setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        this.L1 = linearLayout3;
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(q(16.0f), q(13.0f), q(16.0f), q(13.0f));
        TextView textView3 = new TextView(this);
        this.S1 = textView3;
        textView3.setText(m20.e("Original"));
        this.S1.setTextSize(15.0f);
        this.S1.setTypeface(ad0.m(500));
        linearLayout4.addView(this.S1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this);
        this.U1 = textView4;
        textView4.setTextSize(14.5f);
        this.U1.setTypeface(ad0.m(500));
        linearLayout4.addView(this.U1);
        linearLayout3.addView(linearLayout4);
        this.N1 = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, q(0.6f)));
        layoutParams.setMargins(q(16.0f), 0, 0, 0);
        linearLayout3.addView(this.N1, layoutParams);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.setPadding(q(16.0f), q(13.0f), q(16.0f), q(13.0f));
        TextView textView5 = new TextView(this);
        this.T1 = textView5;
        textView5.setText(m20.e("Adjusted"));
        this.T1.setTextSize(15.0f);
        this.T1.setTypeface(ad0.m(500));
        linearLayout5.addView(this.T1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView6 = new TextView(this);
        this.V1 = textView6;
        textView6.setTextSize(14.5f);
        this.V1.setTypeface(ad0.m(500));
        linearLayout5.addView(this.V1);
        linearLayout3.addView(linearLayout5);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = q(16.0f);
        linearLayout2.addView(linearLayout3, layoutParams2);
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(1);
        linearLayout6.setPadding(q(16.0f), q(16.0f), q(16.0f), q(14.0f));
        this.M1 = linearLayout6;
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setGravity(16);
        linearLayout7.setPadding(q(4.0f), 0, q(4.0f), q(12.0f));
        TextView textView7 = new TextView(this);
        this.W1 = textView7;
        textView7.setText("December 2026 ›");
        this.W1.setTextSize(16.5f);
        this.W1.setTypeface(ad0.m(700));
        g(this.W1, new ux(this, 1), true);
        linearLayout7.addView(this.W1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView8 = new TextView(this);
        this.b2 = textView8;
        textView8.setText("‹");
        this.b2.setTextSize(22.0f);
        this.b2.setTypeface(ad0.m(600));
        this.b2.setTextColor(-16745729);
        this.b2.setPadding(q(12.0f), q(2.0f), q(12.0f), q(2.0f));
        g(this.b2, new ux(this, 2), true);
        linearLayout7.addView(this.b2);
        TextView textView9 = new TextView(this);
        this.c2 = textView9;
        textView9.setText("›");
        this.c2.setTextSize(22.0f);
        this.c2.setTypeface(ad0.m(600));
        this.c2.setTextColor(-16745729);
        this.c2.setPadding(q(12.0f), q(2.0f), q(4.0f), q(2.0f));
        g(this.c2, new ux(this, 4), true);
        linearLayout7.addView(this.c2);
        linearLayout6.addView(linearLayout7);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(0);
        linearLayout8.setPadding(0, q(2.0f), 0, q(8.0f));
        String[] strArr = {"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"};
        for (int i = 0; i < 7; i++) {
            String str = strArr[i];
            TextView textView10 = new TextView(this);
            textView10.setText(str);
            textView10.setTextSize(11.0f);
            textView10.setTypeface(ad0.m(700));
            textView10.setTextColor(-7434605);
            textView10.setGravity(17);
            linearLayout8.addView(textView10, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        linearLayout6.addView(linearLayout8);
        LinearLayout linearLayout9 = new LinearLayout(this);
        this.d2 = linearLayout9;
        linearLayout9.setOrientation(1);
        linearLayout6.addView(this.d2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setOrientation(0);
        linearLayout10.setGravity(16);
        linearLayout10.setPadding(q(4.0f), q(14.0f), q(4.0f), q(14.0f));
        TextView textView11 = new TextView(this);
        this.X1 = textView11;
        textView11.setText(m20.e("Time"));
        this.X1.setTextSize(15.5f);
        this.X1.setTypeface(ad0.m(600));
        linearLayout10.addView(this.X1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView12 = new TextView(this);
        this.Y1 = textView12;
        textView12.setText("09.14");
        this.Y1.setTextSize(15.0f);
        this.Y1.setTypeface(ad0.m(600));
        this.Y1.setGravity(17);
        this.Y1.setPadding(q(14.0f), q(6.0f), q(14.0f), q(6.0f));
        g(this.Y1, new ux(this, 5), true);
        linearLayout10.addView(this.Y1);
        linearLayout6.addView(linearLayout10);
        View view = new View(this);
        this.O1 = view;
        linearLayout6.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, q(0.6f))));
        LinearLayout linearLayout11 = new LinearLayout(this);
        linearLayout11.setOrientation(0);
        linearLayout11.setGravity(16);
        linearLayout11.setPadding(q(4.0f), q(14.0f), q(4.0f), q(4.0f));
        TextView textView13 = new TextView(this);
        this.Z1 = textView13;
        textView13.setText(m20.e("Time Zone"));
        this.Z1.setTextSize(15.5f);
        this.Z1.setTypeface(ad0.m(600));
        linearLayout11.addView(this.Z1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView14 = new TextView(this);
        this.a2 = textView14;
        textView14.setText("Jakarta ›");
        this.a2.setTextSize(15.0f);
        this.a2.setTypeface(ad0.m(500));
        g(linearLayout11, new ux(this, 6), true);
        linearLayout11.addView(this.a2);
        linearLayout6.addView(linearLayout11);
        linearLayout2.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
        scrollView.addView(linearLayout2);
        this.K1.addView(scrollView, new LinearLayout.LayoutParams(-1, -2));
        this.J1.addView(this.K1, new FrameLayout.LayoutParams(-1, -2, 80));
        C0();
    }

    public final void h0(boolean z) {
        sz szVar = this.L2;
        if (szVar == null) {
            return;
        }
        szVar.post(new xx(0, this, z));
    }

    public final void i() {
        this.d1.removeAllViews();
        HashMap map = this.e1;
        map.clear();
        HashMap map2 = this.f1;
        map2.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.q;
            if (i >= arrayList.size()) {
                return;
            }
            h00 h00Var = (h00) arrayList.get(i);
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setClipToOutline(true);
            frameLayout.setClickable(true);
            frameLayout.setOnClickListener(new ft(this, i));
            ImageView imageView = new ImageView(this);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setBackgroundColor(-14539476);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            if (h00Var.d) {
                TextView textView = new TextView(this);
                textView.setText(v(h00Var.g));
                textView.setTextSize(8.0f);
                textView.setTextColor(-1);
                textView.setTypeface(ad0.m(700));
                textView.setShadowLayer(r(2.0f), 0.0f, r(1.0f), -872415232);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
                layoutParams.bottomMargin = q(2.0f);
                frameLayout.addView(textView, layoutParams);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(q(28.0f), q(42.0f));
            layoutParams2.setMargins(q(1.5f), 0, q(1.5f), 0);
            this.d1.addView(frameLayout, layoutParams2);
            map.put(Integer.valueOf(i), frameLayout);
            map2.put(Integer.valueOf(i), imageView);
            B(h00Var, imageView);
            i++;
        }
    }

    public final void i0(int i) {
        if (this.X) {
            this.Z = false;
            int iMax = Math.max(0, i);
            TextView textView = this.V0;
            if (textView != null) {
                textView.setText(v(iMax));
            }
            vz vzVar = this.P;
            Handler handler = this.e;
            if (vzVar != null) {
                if (vzVar.a()) {
                    this.P.e(iMax);
                    handler.postDelayed(new ux(this, 7), 60L);
                    return;
                }
                h00 h00VarO = o();
                if (h00VarO == null || !h00VarO.d) {
                    return;
                }
                y0(h00VarO, iMax);
                return;
            }
            MediaPlayer mediaPlayer = this.O;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.seekTo(iMax, 3);
                    handler.postDelayed(new ux(this, 8), 60L);
                } catch (Exception unused) {
                    h00 h00VarO2 = o();
                    if (h00VarO2 == null || !h00VarO2.d) {
                        return;
                    }
                    y0(h00VarO2, iMax);
                }
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j() {
        FrameLayout frameLayout = new FrameLayout(this);
        this.A2 = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.A2.setVisibility(8);
        this.A2.setClickable(true);
        this.A2.setClipChildren(false);
        this.A2.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(this);
        this.B2 = frameLayout2;
        frameLayout2.setBackgroundColor(-16777216);
        FrameLayout frameLayout3 = this.B2;
        vx vxVar = new vx(this, 0);
        jc0 jc0Var = this.h;
        jc0Var.m = frameLayout3;
        jc0Var.n = vxVar;
        jc0Var.o = null;
        jc0Var.l = null;
        sz szVar = new sz(this);
        this.L2 = szVar;
        szVar.setClipToPadding(false);
        this.L2.setVerticalScrollBarEnabled(false);
        sz szVar2 = this.L2;
        vx vxVar2 = new vx(this, 1);
        ux uxVar = new ux(this, 13);
        szVar2.d = vxVar2;
        szVar2.e = uxVar;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(this, new mz(this, new float[]{1.0f}, new boolean[]{false}, new float[]{0.0f, 0.0f}, szVar2));
        vx vxVar3 = new vx(this, 3);
        szVar2.f = scaleGestureDetector;
        szVar2.g = vxVar3;
        LinearLayout linearLayout = new LinearLayout(this);
        this.M2 = linearLayout;
        linearLayout.setOrientation(1);
        this.M2.setClipToPadding(false);
        this.M2.setPadding(0, q(74.0f) + this.F, 0, q(74.0f) + this.G);
        this.L2.addView(this.M2, new FrameLayout.LayoutParams(-1, -2));
        sz szVar3 = new sz(this);
        this.N2 = szVar3;
        szVar3.setClipToPadding(false);
        this.N2.setVerticalScrollBarEnabled(false);
        sz szVar4 = this.N2;
        vx vxVar4 = new vx(this, 2);
        ux uxVar2 = new ux(this, 14);
        szVar4.d = vxVar4;
        szVar4.e = uxVar2;
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.O2 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.O2.setClipToPadding(false);
        this.O2.setPadding(0, q(78.0f) + this.F, 0, q(78.0f) + this.G);
        this.N2.addView(this.O2, new FrameLayout.LayoutParams(-1, -2));
        g00 g00Var = new g00(this, this.L2, this.N2);
        this.C2 = g00Var;
        g00Var.g = new gz(this, 2);
        this.B2.addView(g00Var, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout4 = new FrameLayout(this);
        this.u3 = frameLayout4;
        frameLayout4.setBackgroundColor(-16777216);
        this.u3.setVisibility(8);
        this.u3.setClickable(true);
        this.u3.setClipToOutline(true);
        this.u3.setOutlineProvider(new nz(this, 1));
        sz szVar5 = new sz(this);
        this.v3 = szVar5;
        szVar5.setVerticalScrollBarEnabled(false);
        sz szVar6 = this.v3;
        vx vxVar5 = new vx(this, 4);
        ux uxVar3 = new ux(this, 25);
        szVar6.d = vxVar5;
        szVar6.e = uxVar3;
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        int iRound = Math.round(getResources().getDisplayMetrics().widthPixels * 0.94f);
        FrameLayout frameLayout5 = new FrameLayout(this);
        this.w3 = frameLayout5;
        frameLayout5.setBackgroundColor(-15460837);
        ImageView imageView = new ImageView(this);
        this.x3 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.w3.addView(this.x3, new FrameLayout.LayoutParams(-1, -1));
        View view = new View(this);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1879048192, 0}));
        this.w3.addView(view, new FrameLayout.LayoutParams(-1, q(96.0f) + this.F, 48));
        View view2 = new View(this);
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-16777216, -1728053248, 0}));
        this.w3.addView(view2, new FrameLayout.LayoutParams(-1, Math.round(iRound * 0.48f), 80));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        TextView textView = new TextView(this);
        this.y3 = textView;
        textView.setTextColor(-1);
        this.y3.setTextSize(30.0f);
        this.y3.setTypeface(ad0.m(700));
        this.y3.setLetterSpacing(-0.02f);
        this.y3.setShadowLayer(r(6.0f), 0.0f, r(1.5f), -2013265920);
        linearLayout4.addView(this.y3);
        TextView textView2 = new TextView(this);
        this.z3 = textView2;
        textView2.setTextColor(-520093697);
        this.z3.setTextSize(14.0f);
        this.z3.setTypeface(ad0.m(600));
        this.z3.setShadowLayer(r(4.0f), 0.0f, r(1.0f), -2013265920);
        linearLayout4.addView(this.z3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 8388691);
        layoutParams.setMargins(q(18.0f), 0, q(110.0f), q(14.0f));
        this.w3.addView(linearLayout4, layoutParams);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        c00 c00Var = new c00(this, null, 12, 16);
        c00Var.setBackground(G(-2010896850, 1442840575, q(18.0f), q(0.8f)));
        c00Var.d.a(-1);
        g(c00Var, new ux(this, 26), true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(q(36.0f), q(36.0f));
        layoutParams2.rightMargin = q(8.0f);
        linearLayout5.addView(c00Var, layoutParams2);
        c00 c00Var2 = new c00(this, null, 13, 15);
        c00Var2.setBackground(G(-2010896850, 1442840575, q(18.0f), q(0.8f)));
        c00Var2.d.a(-1);
        g(c00Var2, new ux(this, 27), true);
        linearLayout5.addView(c00Var2, new LinearLayout.LayoutParams(q(36.0f), q(36.0f)));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388693);
        layoutParams3.setMargins(0, 0, q(18.0f), q(16.0f));
        this.w3.addView(linearLayout5, layoutParams3);
        linearLayout3.addView(this.w3, new LinearLayout.LayoutParams(-1, iRound));
        LinearLayout linearLayout6 = new LinearLayout(this);
        this.A3 = linearLayout6;
        linearLayout6.setOrientation(1);
        this.A3.setPadding(0, 0, 0, q(88.0f) + this.G);
        linearLayout3.addView(this.A3, new LinearLayout.LayoutParams(-1, -2));
        this.v3.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
        this.u3.addView(this.v3, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout6 = new FrameLayout(this);
        this.B3 = frameLayout6;
        frameLayout6.setClipChildren(false);
        this.B3.setClipToPadding(false);
        e00 e00Var = new e00(this, jc0Var);
        this.C3 = e00Var;
        this.B3.addView(e00Var, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setGravity(16);
        linearLayout7.setClipChildren(false);
        linearLayout7.setClipToPadding(false);
        linearLayout7.setPadding(q(16.0f), q(8.0f) + this.F, q(16.0f), q(12.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.D3 = liquidGlass$LiquidGlassPanel;
        liquidGlass$LiquidGlassPanel.setPill(true);
        this.D3.setTintColor(1377574436);
        this.D3.setRimHighlightColor(2030043135);
        wz wzVar = new wz(this, 1, 17, -1);
        this.s2 = wzVar;
        this.D3.addView(wzVar, new FrameLayout.LayoutParams(-1, -1, 17));
        g(this.D3, new ux(this, 28), true);
        linearLayout7.addView(this.D3, new LinearLayout.LayoutParams(q(40.0f), q(40.0f)));
        linearLayout7.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.E3 = liquidGlass$LiquidGlassPanel2;
        liquidGlass$LiquidGlassPanel2.setPill(true);
        this.E3.setTintColor(1377574436);
        this.E3.setRimHighlightColor(2030043135);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(0);
        linearLayout8.setGravity(16);
        linearLayout8.setPadding(q(6.0f), 0, q(6.0f), 0);
        c00 c00Var3 = new c00(this, null, 18, 15);
        this.t2 = c00Var3;
        c00Var3.b();
        this.t2.d.a(-1);
        g(this.t2, new ux(this, 29), true);
        linearLayout8.addView(this.t2, new LinearLayout.LayoutParams(q(32.0f), q(36.0f)));
        c00 c00Var4 = new c00(this, null, 2, 16);
        this.u2 = c00Var4;
        c00Var4.b();
        this.u2.d.a(-1);
        g(this.u2, new ux(this, 16), true);
        linearLayout8.addView(this.u2, new LinearLayout.LayoutParams(q(32.0f), q(36.0f)));
        this.E3.addView(linearLayout8, new FrameLayout.LayoutParams(-2, -1));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, q(40.0f));
        layoutParams4.rightMargin = q(8.0f);
        linearLayout7.addView(this.E3, layoutParams4);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.F3 = liquidGlass$LiquidGlassPanel3;
        liquidGlass$LiquidGlassPanel3.setPill(true);
        this.F3.setTintColor(1377574436);
        this.F3.setRimHighlightColor(2030043135);
        TextView textView3 = new TextView(this);
        this.G3 = textView3;
        textView3.setText(m20.e("Select"));
        this.G3.setTextSize(13.5f);
        this.G3.setTypeface(ad0.m(600));
        this.G3.setTextColor(-1);
        this.G3.setGravity(17);
        this.G3.setPadding(q(16.0f), 0, q(16.0f), 0);
        this.F3.addView(this.G3, new FrameLayout.LayoutParams(-2, -1, 17));
        g(this.F3, new qy(this, 0), true);
        linearLayout7.addView(this.F3, new LinearLayout.LayoutParams(-2, q(40.0f)));
        this.B3.addView(linearLayout7, new FrameLayout.LayoutParams(-1, -2, 80));
        this.u3.addView(this.B3, new FrameLayout.LayoutParams(-1, q(72.0f) + this.F, 48));
        this.B2.addView(this.u3, new FrameLayout.LayoutParams(-1, -1));
        this.A2.addView(this.B2, new FrameLayout.LayoutParams(-1, -1));
        this.A2.getViewTreeObserver().addOnPreDrawListener(new wx(this, 0));
        FrameLayout frameLayout7 = new FrameLayout(this);
        this.E2 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.E2.setClipToPadding(false);
        e00 e00Var2 = new e00(this, jc0Var);
        this.D2 = e00Var2;
        this.E2.addView(e00Var2, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout9 = new LinearLayout(this);
        linearLayout9.setOrientation(0);
        linearLayout9.setGravity(16);
        linearLayout9.setClipChildren(false);
        linearLayout9.setClipToPadding(false);
        LinearLayout linearLayout10 = new LinearLayout(this);
        linearLayout10.setOrientation(1);
        TextView textView4 = new TextView(this);
        this.F2 = textView4;
        textView4.setText(m20.e("Library"));
        this.F2.setTextSize(30.0f);
        this.F2.setTypeface(ad0.m(700));
        this.F2.setLetterSpacing(-0.02f);
        this.F2.setTextColor(-1);
        this.F2.setShadowLayer(r(6.0f), 0.0f, r(1.5f), -2013265920);
        linearLayout10.addView(this.F2);
        TextView textView5 = new TextView(this);
        this.G2 = textView5;
        textView5.setText(m20.a("SmoothCam • %d items", 0));
        this.G2.setTextSize(13.0f);
        this.G2.setTypeface(ad0.m(600));
        this.G2.setTextColor(-385875969);
        this.G2.setShadowLayer(r(5.0f), 0.0f, r(1.0f), -2013265920);
        this.G2.setOnClickListener(new tx(this, 2));
        linearLayout10.addView(this.G2);
        linearLayout9.addView(linearLayout10, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel4 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.H2 = liquidGlass$LiquidGlassPanel4;
        liquidGlass$LiquidGlassPanel4.setPill(true);
        this.H2.setTintColor(1377574436);
        this.H2.setRimHighlightColor(1728053247);
        wz wzVar2 = new wz(this, 17, 17, -1);
        this.o2 = wzVar2;
        this.H2.addView(wzVar2, new FrameLayout.LayoutParams(-1, -1, 17));
        g(this.H2, new ux(this, 15), true);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(q(40.0f), q(40.0f));
        layoutParams5.rightMargin = q(8.0f);
        linearLayout9.addView(this.H2, layoutParams5);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel5 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.I2 = liquidGlass$LiquidGlassPanel5;
        liquidGlass$LiquidGlassPanel5.setPill(true);
        this.I2.setTintColor(1377574436);
        this.I2.setRimHighlightColor(1728053247);
        wz wzVar3 = new wz(this, 18, 16, -1);
        this.p2 = wzVar3;
        this.I2.addView(wzVar3, new FrameLayout.LayoutParams(-1, -1, 17));
        g(this.I2, new ux(this, 16), true);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(q(40.0f), q(40.0f));
        layoutParams6.rightMargin = q(8.0f);
        linearLayout9.addView(this.I2, layoutParams6);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel6 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.J2 = liquidGlass$LiquidGlassPanel6;
        liquidGlass$LiquidGlassPanel6.setPill(true);
        this.J2.setTintColor(1377574436);
        this.J2.setRimHighlightColor(1728053247);
        TextView textView6 = new TextView(this);
        this.K2 = textView6;
        textView6.setText(m20.e("Select"));
        this.K2.setTextSize(13.5f);
        this.K2.setTypeface(ad0.m(600));
        this.K2.setTextColor(-1);
        this.K2.setGravity(17);
        this.K2.setPadding(q(16.0f), 0, q(16.0f), 0);
        this.J2.addView(this.K2, new FrameLayout.LayoutParams(-2, -1, 17));
        g(this.J2, new ux(this, 17), true);
        linearLayout9.addView(this.J2, new LinearLayout.LayoutParams(-2, q(40.0f)));
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2, 80);
        linearLayout9.setPadding(q(16.0f), q(8.0f) + this.F, q(16.0f), q(20.0f));
        this.E2.setPadding(0, 0, 0, 0);
        this.E2.addView(linearLayout9, layoutParams7);
        this.A2.addView(this.E2, new FrameLayout.LayoutParams(-1, q(94.0f) + this.F, 48));
        FrameLayout frameLayout8 = new FrameLayout(this);
        this.P2 = frameLayout8;
        frameLayout8.setClipChildren(false);
        this.P2.setClipToPadding(false);
        LinearLayout linearLayout11 = new LinearLayout(this);
        this.Q2 = linearLayout11;
        linearLayout11.setOrientation(0);
        this.Q2.setGravity(16);
        this.Q2.setClipChildren(false);
        this.Q2.setClipToPadding(false);
        this.Q2.setPadding(q(18.0f), q(6.0f), q(18.0f), q(10.0f) + this.G);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel7 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.R2 = liquidGlass$LiquidGlassPanel7;
        liquidGlass$LiquidGlassPanel7.setPill(true);
        this.R2.setTintColor(1377574436);
        this.R2.setRimHighlightColor(2030043135);
        this.R2.setVisibility(8);
        this.R2.addView(new wz(this, 19, 18, -13058568), new FrameLayout.LayoutParams(-1, -1, 17));
        g(this.R2, new ux(this, 9), true);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(q(44.0f), q(44.0f));
        layoutParams8.rightMargin = q(8.0f);
        this.Q2.addView(this.R2, layoutParams8);
        a00 a00Var = new a00(this, this.h, new String[]{m20.e("Library"), m20.e("Collections")}, new int[]{19, 20}, true);
        this.S2 = a00Var;
        a00Var.t = -16087809;
        a00Var.k.invalidate();
        this.S2.x = new gz(this, 3);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(q(194.0f), q(50.0f));
        layoutParams9.rightMargin = q(8.0f);
        this.Q2.addView(this.S2, layoutParams9);
        View view3 = new View(this);
        this.U2 = view3;
        this.Q2.addView(view3, new LinearLayout.LayoutParams(0, 1, 1.0f));
        a00 a00Var2 = new a00(this, this.h, new String[]{m20.e("Years"), m20.e("Months"), m20.e("All")}, null, false);
        this.T2 = a00Var2;
        a00Var2.t = -1;
        a00Var2.k.invalidate();
        this.T2.d(this.d3, false);
        this.T2.setVisibility(8);
        this.T2.x = new gz(this, 4);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, q(44.0f), 1.0f);
        layoutParams10.rightMargin = q(8.0f);
        this.Q2.addView(this.T2, layoutParams10);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel8 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.V2 = liquidGlass$LiquidGlassPanel8;
        liquidGlass$LiquidGlassPanel8.setPill(true);
        this.V2.setTintColor(1377574436);
        this.V2.setRimHighlightColor(2030043135);
        wz wzVar4 = new wz(this, 21, 19, -1);
        this.q2 = wzVar4;
        this.V2.addView(wzVar4, new FrameLayout.LayoutParams(-1, -1, 17));
        g(this.V2, new ux(this, 10), true);
        this.Q2.addView(this.V2, new LinearLayout.LayoutParams(q(50.0f), q(50.0f)));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel9 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.W2 = liquidGlass$LiquidGlassPanel9;
        liquidGlass$LiquidGlassPanel9.setPill(true);
        this.W2.setTintColor(1713118756);
        this.W2.setRimHighlightColor(1728053247);
        this.W2.setVisibility(8);
        LinearLayout linearLayout12 = new LinearLayout(this);
        linearLayout12.setOrientation(0);
        linearLayout12.setGravity(16);
        linearLayout12.setPadding(q(16.0f), q(6.0f), q(16.0f), q(6.0f));
        c00 c00Var5 = new c00(this, null, 3, 18);
        this.v2 = c00Var5;
        c00Var5.b();
        this.v2.d.a(-1);
        g(this.v2, new ux(this, 11), true);
        linearLayout12.addView(this.v2, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
        TextView textView7 = new TextView(this);
        this.X2 = textView7;
        textView7.setText(m20.a("%d Selected", 0));
        this.X2.setTextColor(-1);
        this.X2.setTextSize(14.0f);
        this.X2.setTypeface(ad0.m(600));
        this.X2.setGravity(17);
        linearLayout12.addView(this.X2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        c00 c00Var6 = new c00(this, null, 8, 18);
        c00Var6.b();
        c00Var6.d.a(-47814);
        g(c00Var6, new ux(this, 12), true);
        linearLayout12.addView(c00Var6, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
        this.W2.addView(linearLayout12, new FrameLayout.LayoutParams(-1, -1));
        this.P2.addView(this.Q2, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(-1, q(54.0f), 80);
        layoutParams11.setMargins(q(18.0f), q(8.0f), q(18.0f), q(14.0f) + this.G);
        this.P2.addView(this.W2, layoutParams11);
        this.A2.addView(this.P2, new FrameLayout.LayoutParams(-1, -2, 80));
        this.J.addView(this.A2, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void j0(boolean z) {
        if (this.e2 == z || this.J1 == null) {
            return;
        }
        h00 h00VarO = o();
        if (z && h00VarO == null) {
            return;
        }
        this.e2 = z;
        if (!z) {
            LinearLayout linearLayout = this.b1;
            if (linearLayout != null && !this.A) {
                linearLayout.setVisibility(0);
                z1.t(220L, this.b1.animate().alpha(1.0f));
            }
            z1.t(220L, this.J1.animate().alpha(0.0f));
            this.K1.animate().translationY(q(560.0f)).setDuration(ad0.a(340L)).setInterpolator(ad0.i).withEndAction(new qy(this, 17)).start();
            return;
        }
        if (this.m2) {
            q0(false);
        }
        LinearLayout linearLayout2 = this.b1;
        if (linearLayout2 != null) {
            linearLayout2.animate().alpha(0.0f).setDuration(ad0.a(160L)).withEndAction(new qy(this, 16)).start();
        }
        this.f2 = h00VarO.e;
        TimeZone timeZone = TimeZone.getTimeZone(getSharedPreferences("smoothcam_gallery", 0).getString("adj_tz_" + h00VarO.a.toString(), TimeZone.getDefault().getID()));
        this.i2 = timeZone;
        Calendar calendar = Calendar.getInstance(timeZone);
        this.g2 = calendar;
        calendar.setTimeInMillis(h00VarO.e);
        Calendar calendar2 = (Calendar) this.g2.clone();
        this.h2 = calendar2;
        calendar2.set(5, 1);
        C0();
        H0();
        V();
        this.J1.setVisibility(0);
        this.J1.setAlpha(0.0f);
        z1.t(260L, this.J1.animate().alpha(1.0f));
        this.K1.setTranslationY(q(560.0f));
        this.K1.animate().translationY(0.0f).setDuration(ad0.a(480L)).setInterpolator(ad0.g).start();
    }

    public final void k() {
        FrameLayout frameLayout = new FrameLayout(this);
        this.o1 = frameLayout;
        frameLayout.setVisibility(8);
        this.o1.setClickable(true);
        this.o1.setOnClickListener(new tx(this, 4));
        LinearLayout linearLayout = new LinearLayout(this);
        this.p1 = linearLayout;
        linearLayout.setOrientation(1);
        this.p1.setClickable(true);
        this.p1.setPadding(0, q(10.0f), 0, q(78.0f) + this.G);
        View view = new View(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(1150193299);
        gradientDrawable.setCornerRadius(q(3.0f));
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(q(38.0f), q(4.5f));
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = q(8.0f);
        this.p1.addView(view, layoutParams);
        view.setOnTouchListener(new iz(this));
        ScrollView scrollView = new ScrollView(this);
        this.q1 = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(q(16.0f), q(4.0f), q(16.0f), q(24.0f));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setPadding(q(16.0f), q(4.0f), q(16.0f), q(4.0f));
        this.D1 = linearLayout3;
        EditText editText = new EditText(this);
        this.r1 = editText;
        editText.setHint(m20.e("Add a Caption"));
        this.r1.setTextSize(15.0f);
        this.r1.setTypeface(ad0.m(500));
        this.r1.setBackground(null);
        this.r1.setSingleLine(true);
        this.r1.setPadding(0, q(9.0f), 0, q(9.0f));
        this.r1.addTextChangedListener(new jz(this, 0));
        linearLayout3.addView(this.r1, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = q(12.0f);
        linearLayout2.addView(linearLayout3, layoutParams2);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(q(16.0f), q(14.0f), q(16.0f), q(12.0f));
        this.C1 = linearLayout4;
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        TextView textView = new TextView(this);
        this.s1 = textView;
        textView.setTextSize(15.0f);
        this.s1.setTypeface(ad0.m(700));
        linearLayout5.addView(this.s1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(this);
        this.t1 = textView2;
        textView2.setText(m20.e("Adjust"));
        this.t1.setTextSize(14.5f);
        this.t1.setTypeface(ad0.m(600));
        this.t1.setTextColor(-16087809);
        g(this.t1, new ux(this, 21), true);
        linearLayout5.addView(this.t1);
        linearLayout4.addView(linearLayout5);
        TextView textView3 = new TextView(this);
        this.u1 = textView3;
        textView3.setTextSize(13.0f);
        this.u1.setTypeface(ad0.m(500));
        this.u1.setPadding(0, q(3.0f), 0, q(10.0f));
        linearLayout4.addView(this.u1);
        View view2 = new View(this);
        this.F1 = view2;
        linearLayout4.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, q(0.6f))));
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        linearLayout6.setPadding(0, q(10.0f), 0, q(6.0f));
        TextView textView4 = new TextView(this);
        this.v1 = textView4;
        textView4.setTextSize(14.5f);
        this.v1.setTypeface(ad0.m(700));
        linearLayout6.addView(this.v1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView5 = new TextView(this);
        this.w1 = textView5;
        textView5.setTextSize(11.0f);
        this.w1.setTypeface(ad0.m(700));
        this.w1.setPadding(q(7.0f), q(2.0f), q(7.0f), q(2.0f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.rightMargin = q(6.0f);
        linearLayout6.addView(this.w1, layoutParams3);
        xz xzVar = new xz(this, 10);
        this.x1 = xzVar;
        linearLayout6.addView(xzVar, new LinearLayout.LayoutParams(q(16.0f), q(16.0f)));
        linearLayout4.addView(linearLayout6);
        TextView textView6 = new TextView(this);
        this.y1 = textView6;
        textView6.setTextSize(13.0f);
        this.y1.setTypeface(ad0.m(500));
        linearLayout4.addView(this.y1);
        TextView textView7 = new TextView(this);
        this.z1 = textView7;
        textView7.setTextSize(13.0f);
        this.z1.setTypeface(ad0.m(500));
        this.z1.setPadding(0, q(2.0f), 0, q(10.0f));
        linearLayout4.addView(this.z1);
        LinearLayout linearLayout7 = new LinearLayout(this);
        linearLayout7.setOrientation(0);
        linearLayout7.setGravity(16);
        linearLayout7.setPadding(0, q(8.0f), 0, q(2.0f));
        TextView textView8 = new TextView(this);
        this.A1 = textView8;
        textView8.setTextSize(13.5f);
        this.A1.setTypeface(ad0.m(600));
        this.A1.setGravity(17);
        linearLayout7.addView(this.A1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView9 = new TextView(this);
        this.B1 = textView9;
        textView9.setTextSize(13.5f);
        this.B1.setTypeface(ad0.m(600));
        this.B1.setGravity(17);
        linearLayout7.addView(this.B1, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.addView(linearLayout7);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = q(12.0f);
        linearLayout2.addView(linearLayout4, layoutParams4);
        LinearLayout linearLayout8 = new LinearLayout(this);
        linearLayout8.setOrientation(1);
        linearLayout8.setPadding(q(16.0f), q(14.0f), q(16.0f), q(16.0f));
        this.E1 = linearLayout8;
        TextView textView10 = new TextView(this);
        this.G1 = textView10;
        textView10.setTextSize(14.0f);
        this.G1.setTypeface(ad0.m(700));
        linearLayout8.addView(this.G1);
        TextView textView11 = new TextView(this);
        this.H1 = textView11;
        textView11.setTextSize(12.5f);
        this.H1.setTypeface(ad0.m(500));
        this.H1.setPadding(0, q(3.0f), 0, 0);
        linearLayout8.addView(this.H1);
        linearLayout2.addView(linearLayout8, new LinearLayout.LayoutParams(-1, q(88.0f)));
        this.q1.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
        this.p1.addView(this.q1, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.o1.addView(this.p1, new FrameLayout.LayoutParams(-1, Math.round(getResources().getDisplayMetrics().heightPixels * 0.56f), 80));
        D0();
    }

    public final void k0(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        O0();
        d();
        float f = z ? 0.0f : 1.0f;
        LinearLayout linearLayout = this.w0;
        if (linearLayout != null) {
            linearLayout.animate().cancel();
            if (!z) {
                this.w0.setVisibility(0);
            }
            this.w0.animate().alpha(f).setDuration(200L).setUpdateListener(new cz(this, 0)).withEndAction(new qy(this, 18)).start();
        }
        LinearLayout linearLayout2 = this.b1;
        if (linearLayout2 != null) {
            linearLayout2.animate().cancel();
            if (!z) {
                this.b1.setVisibility(0);
            }
            this.b1.animate().alpha(f).setDuration(200L).withEndAction(new qy(this, 19)).start();
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.S0;
        if (liquidGlass$LiquidGlassPanel != null) {
            liquidGlass$LiquidGlassPanel.animate().cancel();
            if (!z) {
                this.S0.setVisibility(0);
            }
            this.S0.animate().alpha(f).setDuration(200L).withEndAction(new qy(this, 20)).start();
        }
        if (z) {
            return;
        }
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            frameLayout.post(new qy(this, 21));
        }
        Handler handler = this.e;
        handler.postDelayed(new qy(this, 22), 45L);
        handler.postDelayed(new qy(this, 23), 220L);
    }

    public final FrameLayout l(final int i, final h00 h00Var, final boolean z) {
        final FrameLayout frameLayout = new FrameLayout(this);
        ImageView imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setBackgroundColor(-15460837);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        B(h00Var, imageView);
        if (h00Var.d) {
            View view = new View(this);
            if (this.e4 == null) {
                this.e4 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-2013265920, 0}).getConstantState();
            }
            Drawable.ConstantState constantState = this.e4;
            view.setBackground(constantState != null ? constantState.newDrawable() : new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-2013265920, 0}));
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, q(28.0f), 80));
            TextView textView = new TextView(this);
            textView.setText(v(h00Var.g));
            textView.setTextSize(11.0f);
            textView.setTextColor(-1);
            textView.setTypeface(ad0.m(700));
            textView.setShadowLayer(r(2.0f), 0.0f, r(1.0f), -872415232);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
            layoutParams.setMargins(0, 0, q(6.0f), q(4.0f));
            frameLayout.addView(textView, layoutParams);
        } else if (h00Var.a()) {
            xz xzVar = new xz(this, 9);
            xzVar.a(-1);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(q(15.0f), q(15.0f), 8388659);
            layoutParams2.setMargins(q(5.0f), q(5.0f), 0, 0);
            frameLayout.addView(xzVar, layoutParams2);
        }
        HashSet hashSet = this.u;
        Uri uri = h00Var.a;
        if (hashSet.contains(uri.toString())) {
            xz xzVar2 = new xz(this, 5);
            xzVar2.a(-1);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(q(13.0f), q(13.0f), 8388691);
            layoutParams3.setMargins(q(5.0f), 0, 0, q(5.0f));
            frameLayout.addView(xzVar2, layoutParams3);
        }
        if (z && this.Y2) {
            boolean zContains = this.Z2.contains(uri.toString());
            View view2 = new View(this);
            view2.setBackground(G(zContains ? -16087809 : 1426063360, -1, q(12.0f), q(1.5f)));
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(q(22.0f), q(22.0f), 8388661);
            layoutParams4.setMargins(0, q(6.0f), q(6.0f), 0);
            frameLayout.addView(view2, layoutParams4);
            if (zContains) {
                xz xzVar3 = new xz(this, 22);
                xzVar3.a(-1);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(q(14.0f), q(14.0f), 8388661);
                layoutParams5.setMargins(0, q(10.0f), q(10.0f), 0);
                frameLayout.addView(xzVar3, layoutParams5);
            }
        }
        frameLayout.setTag(Integer.valueOf(i));
        frameLayout.setClickable(true);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: sx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                boolean z2 = z;
                GalleryActivity galleryActivity = this.a;
                if (!z2) {
                    int[] iArr = GalleryActivity.f4;
                } else if (galleryActivity.Y2) {
                    String string = h00Var.a.toString();
                    HashSet hashSet2 = galleryActivity.Z2;
                    if (!hashSet2.add(string)) {
                        hashSet2.remove(string);
                    }
                    TextView textView2 = galleryActivity.X2;
                    if (textView2 != null) {
                        textView2.setText(hashSet2.isEmpty() ? m20.e("Select Items") : m20.a("%d Selected", Integer.valueOf(hashSet2.size())));
                    }
                    if (galleryActivity.H3) {
                        galleryActivity.W();
                        return;
                    } else {
                        galleryActivity.Y(false);
                        return;
                    }
                }
                galleryActivity.L(i, frameLayout);
            }
        });
        return frameLayout;
    }

    public final void l0(boolean z) {
        if (this.c3 == z) {
            return;
        }
        this.c3 = z;
        if (this.Q2 == null || this.R2 == null || this.S2 == null || this.T2 == null) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds().setDuration(ad0.a(360L)).setInterpolator(ad0.g));
        transitionSet.addTransition(new Fade().setDuration(ad0.a(200L)));
        TransitionManager.beginDelayedTransition(this.Q2, transitionSet);
        this.R2.setVisibility(z ? 0 : 8);
        this.S2.setVisibility(z ? 8 : 0);
        View view = this.U2;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
        this.T2.setVisibility(z ? 0 : 8);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.V2;
        if (liquidGlass$LiquidGlassPanel != null) {
            ViewGroup.LayoutParams layoutParams = liquidGlass$LiquidGlassPanel.getLayoutParams();
            int iQ = q(z ? 44.0f : 50.0f);
            if (layoutParams != null && (layoutParams.width != iQ || layoutParams.height != iQ)) {
                layoutParams.width = iQ;
                layoutParams.height = iQ;
                this.V2.setLayoutParams(layoutParams);
            }
        }
        if (z) {
            this.T2.g();
            this.T2.d(this.d3, false);
        } else {
            this.S2.g();
            this.S2.d(this.b3, false);
        }
        this.e.postDelayed(new qy(this, 5), 50L);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m() {
        FrameLayout frameLayout = new FrameLayout(this);
        this.h3 = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.h3.setVisibility(8);
        this.h3.setClickable(true);
        sz szVar = new sz(this);
        this.k3 = szVar;
        szVar.setVerticalScrollBarEnabled(false);
        sz szVar2 = this.k3;
        vx vxVar = new vx(this, 7);
        dz dzVar = new dz(this, 2);
        szVar2.d = vxVar;
        szVar2.e = dzVar;
        this.h3.getViewTreeObserver().addOnPreDrawListener(new wx(this, 1));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, q(72.0f) + this.F, 0, q(90.0f) + this.G);
        TextView textView = new TextView(this);
        this.y2 = textView;
        textView.setText(m20.e("Recents"));
        this.y2.setTextColor(this.z ? -1 : -15460837);
        this.y2.setTextSize(19.0f);
        this.y2.setTypeface(ad0.m(700));
        this.y2.setPadding(q(18.0f), q(8.0f), q(18.0f), q(10.0f));
        linearLayout.addView(this.y2);
        b00 b00Var = new b00(this);
        dz dzVar2 = new dz(this, 3);
        dz dzVar3 = new dz(this, 4);
        b00Var.g = dzVar2;
        b00Var.h = dzVar3;
        b00Var.setPadding(q(18.0f), 0, q(18.0f), q(16.0f));
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.l3 = linearLayout2;
        linearLayout2.setOrientation(0);
        b00Var.addView(this.l3);
        linearLayout.addView(b00Var);
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.m3 = linearLayout3;
        linearLayout3.setOrientation(1);
        linearLayout.addView(this.m3);
        this.k3.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        this.h3.addView(this.k3, new FrameLayout.LayoutParams(-1, -1));
        this.j3 = new FrameLayout(this);
        jc0 jc0Var = this.h;
        e00 e00Var = new e00(this, jc0Var);
        this.i3 = e00Var;
        this.j3.addView(e00Var, new FrameLayout.LayoutParams(-1, -1));
        TextView textView2 = new TextView(this);
        this.x2 = textView2;
        textView2.setText(m20.e("Search"));
        this.x2.setTextColor(this.z ? -1 : -15460837);
        this.x2.setTextSize(30.0f);
        this.x2.setTypeface(ad0.m(700));
        this.x2.setLetterSpacing(-0.02f);
        this.x2.setPadding(q(18.0f), q(10.0f) + this.F, q(18.0f), q(12.0f));
        this.j3.setPadding(0, 0, 0, 0);
        this.j3.addView(this.x2, new FrameLayout.LayoutParams(-2, -2, 80));
        this.h3.addView(this.j3, new FrameLayout.LayoutParams(-1, q(74.0f) + this.F, 48));
        LinearLayout linearLayout4 = new LinearLayout(this);
        this.n3 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.n3.setGravity(16);
        this.n3.setPadding(q(16.0f), q(8.0f), q(16.0f), 0);
        this.n3.setClipChildren(false);
        this.n3.setClipToPadding(false);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.o3 = liquidGlass$LiquidGlassPanel;
        liquidGlass$LiquidGlassPanel.setPill(true);
        this.o3.setTintColor(1881154090);
        this.o3.setRimHighlightColor(-1996488705);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.setPadding(q(14.0f), 0, q(10.0f), 0);
        xz xzVar = new xz(this, 21);
        this.w2 = xzVar;
        xzVar.a(-1426063361);
        linearLayout5.addView(this.w2, new LinearLayout.LayoutParams(q(18.0f), q(18.0f)));
        EditText editText = new EditText(this);
        this.p3 = editText;
        editText.setHint(m20.e("Search your library..."));
        this.p3.setHintTextColor(-1996488705);
        this.p3.setTextColor(-1);
        this.p3.setTextSize(15.0f);
        this.p3.setTypeface(ad0.m(500));
        this.p3.setBackground(null);
        this.p3.setSingleLine(true);
        this.p3.setImeOptions(3);
        this.p3.setPadding(q(10.0f), 0, q(8.0f), 0);
        this.p3.addTextChangedListener(new jz(this, 1));
        linearLayout5.addView(this.p3, new LinearLayout.LayoutParams(0, -1, 1.0f));
        c00 c00Var = new c00(this, null, 23, 13);
        this.q3 = c00Var;
        c00Var.b();
        this.q3.d.a(-855638017);
        this.q3.setVisibility(8);
        g(this.q3, new dz(this, 5), true);
        linearLayout5.addView(this.q3, new LinearLayout.LayoutParams(q(30.0f), q(30.0f)));
        this.o3.addView(linearLayout5, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, q(48.0f), 1.0f);
        layoutParams.rightMargin = q(10.0f);
        this.n3.addView(this.o3, layoutParams);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
        this.r3 = liquidGlass$LiquidGlassPanel2;
        liquidGlass$LiquidGlassPanel2.setPill(true);
        this.r3.setTintColor(1881154090);
        this.r3.setRimHighlightColor(-1996488705);
        wz wzVar = new wz(this, 23, 17, -1);
        this.r2 = wzVar;
        this.r3.addView(wzVar, new FrameLayout.LayoutParams(-1, -1, 17));
        g(this.r3, new dz(this, 6), true);
        this.n3.addView(this.r3, new LinearLayout.LayoutParams(q(48.0f), q(48.0f)));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams2.bottomMargin = q(12.0f) + this.G;
        this.h3.addView(this.n3, layoutParams2);
        this.J.addView(this.h3, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void m0(int i, boolean z) {
        int iMax = Math.max(0, Math.min(1, i));
        this.b3 = iMax;
        if (this.H3 && iMax == 0) {
            n(false);
        }
        if (iMax == 1 && this.c3) {
            l0(false);
        }
        a00 a00Var = this.S2;
        if (a00Var != null && !a00Var.c(iMax)) {
            this.S2.d(iMax, false);
        }
        g00 g00Var = this.C2;
        if (g00Var != null) {
            g00Var.b(iMax, z);
        }
        K0();
        g0(!z);
    }

    public final void n(boolean z) {
        int i = 3;
        if (this.H3) {
            this.H3 = false;
            if (this.Y2) {
                s0(false);
            }
            g00 g00Var = this.C2;
            if (g00Var != null) {
                g00Var.m = true;
            }
            FrameLayout frameLayout = this.E2;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                if (z) {
                    this.E2.setAlpha(0.0f);
                    z1.t(340L, this.E2.animate().alpha(1.0f));
                } else {
                    this.E2.setAlpha(1.0f);
                }
            }
            if (!z || this.u3 == null) {
                FrameLayout frameLayout2 = this.u3;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                    this.u3.setScaleX(1.0f);
                    this.u3.setScaleY(1.0f);
                    this.u3.setTranslationX(0.0f);
                    this.u3.setTranslationY(0.0f);
                    this.u3.setAlpha(1.0f);
                    this.N3 = 0.0f;
                    this.u3.invalidateOutline();
                }
                g0(true);
                return;
            }
            View view = this.M3;
            Rect rect = this.L3;
            if (view != null && view.isAttachedToWindow() && this.M3.getWidth() > 0 && this.B2 != null) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                this.M3.getLocationInWindow(iArr);
                this.B2.getLocationInWindow(iArr2);
                int i2 = iArr[0] - iArr2[0];
                int i3 = iArr[1] - iArr2[1];
                if (this.M3.getWidth() + i2 > 0 && i2 < this.B2.getWidth()) {
                    rect.set(i2, i3, this.M3.getWidth() + i2, this.M3.getHeight() + i3);
                }
            }
            FrameLayout frameLayout3 = this.B2;
            int width = (frameLayout3 == null || frameLayout3.getWidth() <= 0) ? getResources().getDisplayMetrics().widthPixels : this.B2.getWidth();
            FrameLayout frameLayout4 = this.B2;
            int height = (frameLayout4 == null || frameLayout4.getHeight() <= 0) ? getResources().getDisplayMetrics().heightPixels : this.B2.getHeight();
            if (rect.isEmpty() || width <= 0 || height <= 0) {
                this.u3.animate().alpha(0.0f).scaleX(0.9f).scaleY(0.9f).setDuration(ad0.a(340L)).setInterpolator(ad0.j).withEndAction(new ux(this, i)).start();
                return;
            }
            float fMax = Math.max(0.18f, rect.width() / width);
            float fMax2 = Math.max(0.16f, rect.height() / height);
            float f = rect.left;
            float f2 = rect.top;
            this.u3.setPivotX(0.0f);
            this.u3.setPivotY(0.0f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(ad0.a(480L));
            valueAnimatorOfFloat.setInterpolator(ad0.i);
            valueAnimatorOfFloat.addUpdateListener(new zx(this, fMax, fMax2, f, f2, 3));
            valueAnimatorOfFloat.addListener(new kz(this, i));
            valueAnimatorOfFloat.start();
        }
    }

    public final void n0() {
        this.l = true;
        d();
        y();
        M();
        s0(false);
        this.t0 = false;
        this.u0 = false;
        if (this.H3) {
            this.H3 = false;
            FrameLayout frameLayout = this.u3;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.E2;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
                this.E2.setAlpha(1.0f);
            }
        }
        if (this.b3 != 0) {
            m0(0, false);
        }
        l0(false);
        this.d3 = 2;
        a00 a00Var = this.T2;
        if (a00Var != null) {
            a00Var.d(2, false);
        }
        a00 a00Var2 = this.S2;
        if (a00Var2 != null) {
            a00Var2.d(0, false);
        }
        g00 g00Var = this.C2;
        if (g00Var != null) {
            g00Var.m = true;
        }
        this.f3 = true;
        Y(true);
        X();
        K0();
        this.A2.setVisibility(0);
        this.A2.bringToFront();
        FrameLayout frameLayout3 = this.h3;
        if (frameLayout3 != null) {
            frameLayout3.bringToFront();
        }
        a00 a00Var3 = this.S2;
        if (a00Var3 != null) {
            a00Var3.post(new qy(this, 24));
        }
        this.A2.setAlpha(0.0f);
        this.A2.animate().alpha(1.0f).setDuration(ad0.a(240L)).withEndAction(new qy(this, 25)).start();
        this.e.postDelayed(new qy(this, 26), 60L);
    }

    public final h00 o() {
        int i;
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty() || (i = this.y) < 0 || i >= arrayList.size()) {
            return null;
        }
        return (h00) arrayList.get(this.y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [ez, java.lang.Runnable] */
    public final void o0(int i, boolean z) {
        LinearLayout linearLayout;
        boolean z2 = false;
        final int iMax = Math.max(0, Math.min(2, i));
        this.d3 = iMax;
        if (iMax == 2) {
            this.e3 = -1;
        }
        a00 a00Var = this.T2;
        if (a00Var != null && !a00Var.c(iMax)) {
            this.T2.d(iMax, false);
        }
        ez ezVar = this.c4;
        Handler handler = this.e;
        if (ezVar != null) {
            handler.removeCallbacks(ezVar);
            this.c4 = null;
        }
        final int i2 = this.d4 + 1;
        this.d4 = i2;
        if (!z || (linearLayout = this.M2) == null) {
            if (iMax == 2 && !this.c3) {
                z2 = true;
            }
            Y(z2);
            g0(true);
            return;
        }
        linearLayout.animate().cancel();
        this.M2.animate().alpha(0.0f).setDuration(ad0.a(70L)).start();
        ?? r7 = new Runnable() { // from class: ez
            @Override // java.lang.Runnable
            public final void run() {
                GalleryActivity galleryActivity = this.d;
                if (i2 != galleryActivity.d4 || galleryActivity.isFinishing() || galleryActivity.isDestroyed() || galleryActivity.M2 == null) {
                    return;
                }
                galleryActivity.Y(iMax == 2 && !galleryActivity.c3);
                galleryActivity.M2.setAlpha(0.0f);
                galleryActivity.M2.animate().alpha(1.0f).setDuration(ad0.a(130L)).withEndAction(new ux(galleryActivity, 23)).start();
            }
        };
        this.c4 = r7;
        handler.postDelayed(r7, 65L);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 9411) {
            ArrayList arrayList = this.E;
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            if (i2 != -1 || arrayList2.isEmpty()) {
                return;
            }
            J(arrayList2);
            if (this.Y2) {
                s0(false);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        c20 c20Var = this.n2;
        if (c20Var != null && c20Var.z) {
            if (c20Var.y) {
                c20Var.N(false);
                return;
            } else {
                c20Var.o(true);
                return;
            }
        }
        if (this.m2) {
            q0(false);
            return;
        }
        if (this.e2) {
            j0(false);
            return;
        }
        if (this.I1) {
            p0(false);
            return;
        }
        if (this.B) {
            A0();
            return;
        }
        if (this.s3) {
            r0(false);
            return;
        }
        if (this.Y2) {
            s0(false);
            return;
        }
        if (this.H3) {
            n(true);
            return;
        }
        if (this.l) {
            if (this.b3 != 0) {
                m0(0, true);
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        if (this.A) {
            k0(false);
            return;
        }
        if (this.t0) {
            f0();
        } else if (this.q.isEmpty()) {
            super.onBackPressed();
        } else {
            n0();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ViewGroup.LayoutParams layoutParams;
        super.onConfigurationChanged(configuration);
        int i = getResources().getDisplayMetrics().widthPixels;
        int i2 = getResources().getDisplayMetrics().heightPixels;
        int iMax = Math.max(q(120.0f), i - q(216.0f));
        TextView textView = this.B0;
        if (textView != null) {
            textView.setMaxWidth(iMax);
        }
        TextView textView2 = this.C0;
        if (textView2 != null) {
            textView2.setMaxWidth(iMax);
        }
        if (this.c1 != null) {
            int iMax2 = Math.max(q(48.0f), (i / 2) - q(26.0f));
            this.c1.setPadding(iMax2, q(2.0f), iMax2, q(2.0f));
            J0(this.y, false);
        }
        LinearLayout linearLayout = this.p1;
        if (linearLayout != null && (layoutParams = linearLayout.getLayoutParams()) != null) {
            layoutParams.height = i > i2 ? z1.e(i2, 0.72f, q(240.0f)) : Math.round(i2 * 0.56f);
            this.p1.setLayoutParams(layoutParams);
        }
        FrameLayout frameLayout = this.J;
        if (frameLayout != null) {
            frameLayout.requestApplyInsets();
            this.J.post(new qy(this, 7));
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ad0.h(this);
        if (yh.verifyBuildSeal(this, true)) {
            int iMaxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
            this.n = new pz(Math.max(8192, Math.min(36864, iMaxMemory / 8)), 0);
            this.o = new pz(Math.max(4096, Math.min(20480, iMaxMemory / 12)), 1);
            this.p = new pz(Math.max(4096, Math.min(24576, iMaxMemory / 10)), 2);
            SharedPreferences sharedPreferences = getSharedPreferences("smoothcam_gallery", 0);
            Set<String> stringSet = sharedPreferences.getStringSet("favorites_uris", null);
            if (stringSet != null) {
                this.u.addAll(stringSet);
            }
            Set<String> stringSet2 = sharedPreferences.getStringSet("hidden_uris", null);
            if (stringSet2 != null) {
                this.v.addAll(stringSet2);
            }
            this.x = Math.max(0, Math.min(3, sharedPreferences.getInt("grid_col_tier_v1", 1)));
            synchronized (this.t) {
                this.s.clear();
                LinkedHashMap linkedHashMap = this.s;
                String string = sharedPreferences.getString("trashed_map_v1", null);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (string != null && string.length() != 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            long jOptLong = jSONObject.optLong(next, 0L);
                            if (next != null && next.length() != 0 && jOptLong > 0) {
                                linkedHashMap2.put(next, Long.valueOf(jOptLong));
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                linkedHashMap.putAll(linkedHashMap2);
            }
            y();
            Window window = getWindow();
            if (window != null) {
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                if (Build.VERSION.SDK_INT >= 30) {
                    window.setDecorFitsSystemWindows(false);
                } else {
                    window.getDecorView().setSystemUiVisibility(1792);
                }
            }
            try {
                int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
                if (identifier > 0) {
                    this.F = Math.max(q(28.0f), getResources().getDimensionPixelSize(identifier));
                } else {
                    this.F = q(32.0f);
                }
            } catch (Throwable unused2) {
                this.F = q(32.0f);
            }
            FrameLayout frameLayout = new FrameLayout(this);
            this.J = frameLayout;
            frameLayout.setBackgroundColor(-1);
            this.J.setClipChildren(false);
            this.J.setClipToPadding(false);
            FrameLayout frameLayout2 = new FrameLayout(this);
            this.q0 = frameLayout2;
            frameLayout2.setBackgroundColor(-1);
            this.q0.setClipChildren(true);
            this.q0.setClipToOutline(true);
            this.q0.setOutlineProvider(new nz(this, 2));
            this.J.addView(this.q0, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayout3 = new FrameLayout(this);
            this.K = frameLayout3;
            frameLayout3.setBackgroundColor(0);
            FrameLayout frameLayout4 = this.q0;
            vx vxVar = new vx(this, 5);
            TextureView textureView = this.M;
            jc0 jc0Var = this.i;
            jc0Var.m = frameLayout4;
            jc0Var.n = vxVar;
            jc0Var.o = textureView;
            jc0Var.l = null;
            m00 m00Var = new m00(this);
            this.L = m00Var;
            m00Var.D = new gz(this, 5);
            this.K.addView(m00Var, new FrameLayout.LayoutParams(-1, -1));
            TextureView textureView2 = new TextureView(this);
            this.M = textureView2;
            jc0Var.o = textureView2;
            textureView2.setVisibility(0);
            this.M.setAlpha(0.0f);
            this.M.setClickable(false);
            this.M.setEnabled(false);
            this.M.setSurfaceTextureListener(new qz(this, 0));
            this.K.addView(this.M, new FrameLayout.LayoutParams(-1, -1, 17));
            FrameLayout frameLayout5 = new FrameLayout(this);
            this.Q0 = frameLayout5;
            frameLayout5.setVisibility(8);
            this.Q0.setClipChildren(false);
            this.Q0.setClipToPadding(false);
            c00 c00Var = new c00(this, jc0Var, 13, 24);
            this.R0 = c00Var;
            c00Var.setVisibility(8);
            this.R0.setOnClickListener(new tx(this, 10));
            this.Q0.addView(this.R0, new FrameLayout.LayoutParams(q(58.0f), q(58.0f), 17));
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.S0 = liquidGlass$LiquidGlassPanel;
            liquidGlass$LiquidGlassPanel.setPill(true);
            this.S0.setOnTouchListener(new xy(0));
            LinearLayout linearLayout = new LinearLayout(this);
            this.T0 = linearLayout;
            linearLayout.setOrientation(0);
            this.T0.setGravity(16);
            this.T0.setPadding(q(10.0f), q(2.0f), q(10.0f), q(2.0f));
            c00 c00Var2 = new c00(this, null, 16, 16);
            this.U0 = c00Var2;
            c00Var2.b();
            this.U0.setOnClickListener(new tx(this, 11));
            this.T0.addView(this.U0, new LinearLayout.LayoutParams(q(34.0f), q(34.0f)));
            TextView textView = new TextView(this);
            this.V0 = textView;
            textView.setText("0:00");
            this.V0.setTextSize(10.0f);
            this.V0.setTypeface(ad0.m(600));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = q(2.0f);
            this.T0.addView(this.V0, layoutParams);
            LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = new LiquidGlass$LiquidSlider(this);
            this.W0 = liquidGlass$LiquidSlider;
            B0(liquidGlass$LiquidSlider, false);
            this.W0.setOnTrackingListener(new gz(this, 0));
            this.W0.setOnChangeListener(new vx(this, 6));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, q(38.0f), 1.0f);
            layoutParams2.leftMargin = q(4.0f);
            layoutParams2.rightMargin = q(4.0f);
            this.T0.addView(this.W0, layoutParams2);
            TextView textView2 = new TextView(this);
            this.X0 = textView2;
            textView2.setText("0:00");
            this.X0.setTextSize(10.5f);
            this.X0.setTypeface(ad0.m(600));
            this.T0.addView(this.X0, new LinearLayout.LayoutParams(-2, -2));
            c00 c00Var3 = new c00(this, null, 14, 16);
            this.Y0 = c00Var3;
            c00Var3.b();
            this.Y0.setOnClickListener(new tx(this, 12));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(q(34.0f), q(34.0f));
            layoutParams3.leftMargin = q(4.0f);
            this.T0.addView(this.Y0, layoutParams3);
            this.S0.addView(this.T0, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, q(46.0f), 80);
            layoutParams4.setMargins(q(18.0f), 0, q(18.0f), q(10.0f));
            this.Q0.addView(this.S0, layoutParams4);
            this.K.addView(this.Q0, new FrameLayout.LayoutParams(-1, -1));
            this.q0.addView(this.K, new FrameLayout.LayoutParams(-1, -1));
            k();
            this.q0.addView(this.o1, new FrameLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout2 = new LinearLayout(this);
            this.z2 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.z2.setGravity(17);
            this.z2.setVisibility(8);
            TextView textView3 = new TextView(this);
            textView3.setText(m20.e("Belum ada foto atau video"));
            textView3.setTextSize(17.0f);
            textView3.setTypeface(ad0.m(600));
            textView3.setTextColor(-14539734);
            TextView textView4 = new TextView(this);
            textView4.setText(m20.e("Foto, Live Photo, dan Video SmoothCam akan muncul di sini."));
            textView4.setTextSize(13.0f);
            textView4.setTextColor(-8749432);
            textView4.setPadding(q(28.0f), q(6.0f), q(28.0f), 0);
            textView4.setGravity(17);
            this.z2.addView(textView3);
            this.z2.addView(textView4);
            this.J.addView(this.z2, new FrameLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout3 = new LinearLayout(this);
            this.w0 = linearLayout3;
            linearLayout3.setOrientation(1);
            this.w0.setClipChildren(false);
            this.w0.setClipToPadding(false);
            this.w0.setPadding(q(16.0f), q(12.0f), q(16.0f), q(8.0f));
            FrameLayout frameLayout6 = new FrameLayout(this);
            this.x0 = frameLayout6;
            frameLayout6.setClipChildren(false);
            this.x0.setClipToPadding(false);
            c00 c00Var4 = new c00(this, jc0Var, 1, 18);
            this.y0 = c00Var4;
            c00Var4.setOnClickListener(new tx(this, 13));
            this.x0.addView(this.y0, new FrameLayout.LayoutParams(q(42.0f), q(42.0f), 8388627));
            int iMax = Math.max(q(120.0f), getResources().getDisplayMetrics().widthPixels - q(216.0f));
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.z0 = liquidGlass$LiquidGlassPanel2;
            liquidGlass$LiquidGlassPanel2.setPill(true);
            LinearLayout linearLayout4 = new LinearLayout(this);
            this.A0 = linearLayout4;
            linearLayout4.setOrientation(1);
            this.A0.setGravity(17);
            this.A0.setPadding(q(22.0f), q(5.0f), q(22.0f), q(5.0f));
            TextView textView5 = new TextView(this);
            this.B0 = textView5;
            textView5.setText(m20.e("Today"));
            this.B0.setTextSize(13.5f);
            this.B0.setTypeface(ad0.m(700));
            this.B0.setGravity(17);
            this.B0.setSingleLine(true);
            this.B0.setEllipsize(TextUtils.TruncateAt.END);
            this.B0.setMaxWidth(iMax);
            TextView textView6 = new TextView(this);
            this.C0 = textView6;
            textView6.setText("");
            this.C0.setTextSize(10.5f);
            this.C0.setTypeface(ad0.m(500));
            this.C0.setGravity(17);
            this.C0.setSingleLine(true);
            this.C0.setMaxWidth(iMax);
            this.A0.addView(this.B0, new LinearLayout.LayoutParams(-2, -2));
            this.A0.addView(this.C0, new LinearLayout.LayoutParams(-2, -2));
            this.z0.addView(this.A0, new FrameLayout.LayoutParams(-2, -2));
            g(this.z0, new qy(this, 4), true);
            this.x0.addView(this.z0, new FrameLayout.LayoutParams(-2, -2, 17));
            LinearLayout linearLayout5 = new LinearLayout(this);
            this.D0 = linearLayout5;
            linearLayout5.setOrientation(0);
            this.D0.setGravity(16);
            this.D0.setClipChildren(false);
            this.D0.setClipToPadding(false);
            c00 c00Var5 = new c00(this, jc0Var, 12, 17);
            this.E0 = c00Var5;
            c00Var5.setOnClickListener(new tx(this, 14));
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(q(42.0f), q(42.0f));
            layoutParams5.rightMargin = q(8.0f);
            this.D0.addView(this.E0, layoutParams5);
            c00 c00Var6 = new c00(this, jc0Var, 2, 18);
            this.F0 = c00Var6;
            c00Var6.setOnClickListener(new tx(this, 3));
            this.D0.addView(this.F0, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
            this.x0.addView(this.D0, new FrameLayout.LayoutParams(-2, -2, 8388629));
            this.w0.addView(this.x0, new LinearLayout.LayoutParams(-1, q(48.0f)));
            FrameLayout frameLayout7 = new FrameLayout(this);
            this.G0 = frameLayout7;
            frameLayout7.setClipChildren(false);
            this.G0.setClipToPadding(false);
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.H0 = liquidGlass$LiquidGlassPanel3;
            liquidGlass$LiquidGlassPanel3.setPill(true);
            LinearLayout linearLayout6 = new LinearLayout(this);
            this.I0 = linearLayout6;
            linearLayout6.setOrientation(0);
            this.I0.setGravity(16);
            this.I0.setPadding(q(10.0f), q(4.0f), q(11.0f), q(4.0f));
            g(this.H0, new ux(this, 20), true);
            xz xzVar = new xz(this, 9);
            this.J0 = xzVar;
            this.I0.addView(xzVar, new LinearLayout.LayoutParams(q(14.0f), q(14.0f)));
            TextView textView7 = new TextView(this);
            this.K0 = textView7;
            textView7.setText("PHOTO");
            this.K0.setTextSize(10.5f);
            this.K0.setTypeface(ad0.m(700));
            this.K0.setLetterSpacing(0.05f);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams6.leftMargin = q(5.0f);
            this.I0.addView(this.K0, layoutParams6);
            this.H0.addView(this.I0, new FrameLayout.LayoutParams(-2, -1));
            this.G0.addView(this.H0, new FrameLayout.LayoutParams(-2, q(26.0f), 8388627));
            LinearLayout linearLayout7 = new LinearLayout(this);
            this.L0 = linearLayout7;
            linearLayout7.setOrientation(0);
            this.L0.setGravity(16);
            this.L0.setClipChildren(false);
            this.L0.setClipToPadding(false);
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel4 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.M0 = liquidGlass$LiquidGlassPanel4;
            liquidGlass$LiquidGlassPanel4.setPill(true);
            LinearLayout linearLayout8 = new LinearLayout(this);
            this.N0 = linearLayout8;
            linearLayout8.setOrientation(0);
            this.N0.setGravity(17);
            this.N0.setPadding(q(10.0f), q(4.0f), q(10.0f), q(4.0f));
            g(this.M0, new ux(this, 22), true);
            xz xzVar2 = new xz(this, 12);
            this.N0.addView(xzVar2, new LinearLayout.LayoutParams(q(13.0f), q(13.0f)));
            TextView textView8 = new TextView(this);
            textView8.setText(" " + m20.e("All"));
            textView8.setTextSize(10.5f);
            textView8.setTypeface(ad0.m(600));
            this.N0.addView(textView8);
            this.N0.setTag(new Object[]{xzVar2, textView8});
            this.M0.addView(this.N0, new FrameLayout.LayoutParams(-2, -1));
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, q(26.0f));
            layoutParams7.rightMargin = q(6.0f);
            this.L0.addView(this.M0, layoutParams7);
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel5 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.O0 = liquidGlass$LiquidGlassPanel5;
            liquidGlass$LiquidGlassPanel5.setPill(true);
            TextView textView9 = new TextView(this);
            this.P0 = textView9;
            textView9.setText("12MP");
            this.P0.setTextSize(10.0f);
            this.P0.setTypeface(ad0.m(700));
            this.P0.setGravity(17);
            this.P0.setPadding(q(10.0f), q(4.0f), q(10.0f), q(4.0f));
            this.O0.addView(this.P0, new FrameLayout.LayoutParams(-2, -1));
            g(this.O0, new ux(this, 24), true);
            this.L0.addView(this.O0, new LinearLayout.LayoutParams(-2, q(26.0f)));
            this.G0.addView(this.L0, new FrameLayout.LayoutParams(-2, q(28.0f), 8388629));
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, q(28.0f));
            layoutParams8.topMargin = q(10.0f);
            this.w0.addView(this.G0, layoutParams8);
            this.q0.addView(this.w0, new FrameLayout.LayoutParams(-1, -2, 48));
            LinearLayout linearLayout9 = new LinearLayout(this);
            this.b1 = linearLayout9;
            linearLayout9.setOrientation(1);
            this.b1.setClipChildren(false);
            this.b1.setClipToPadding(false);
            this.b1.setPadding(0, q(8.0f), 0, q(14.0f));
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
            this.c1 = horizontalScrollView;
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            this.c1.setClipChildren(false);
            this.c1.setClipToPadding(false);
            int iMax2 = Math.max(q(48.0f), (getResources().getDisplayMetrics().widthPixels / 2) - q(26.0f));
            this.c1.setPadding(iMax2, q(2.0f), iMax2, q(2.0f));
            LinearLayout linearLayout10 = new LinearLayout(this);
            this.d1 = linearLayout10;
            linearLayout10.setOrientation(0);
            this.d1.setGravity(16);
            this.c1.addView(this.d1, new FrameLayout.LayoutParams(-2, -1));
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, q(52.0f));
            layoutParams9.bottomMargin = q(10.0f);
            this.b1.addView(this.c1, layoutParams9);
            FrameLayout frameLayout8 = new FrameLayout(this);
            this.g1 = frameLayout8;
            frameLayout8.setClipChildren(false);
            this.g1.setClipToPadding(false);
            this.g1.setPadding(q(22.0f), 0, q(22.0f), 0);
            c00 c00Var7 = new c00(this, jc0Var, 3, 20);
            this.h1 = c00Var7;
            c00Var7.setOnClickListener(new tx(this, 5));
            this.g1.addView(this.h1, new FrameLayout.LayoutParams(q(46.0f), q(46.0f), 8388627));
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel6 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.i1 = liquidGlass$LiquidGlassPanel6;
            liquidGlass$LiquidGlassPanel6.setPill(true);
            LinearLayout linearLayout11 = new LinearLayout(this);
            this.j1 = linearLayout11;
            linearLayout11.setOrientation(0);
            this.j1.setGravity(17);
            this.j1.setPadding(q(8.0f), 0, q(8.0f), 0);
            c00 c00Var8 = new c00(this, null, 4, 20);
            this.k1 = c00Var8;
            c00Var8.b();
            this.k1.setOnClickListener(new tx(this, 6));
            c00 c00Var9 = new c00(this, null, 6, 20);
            this.l1 = c00Var9;
            c00Var9.b();
            this.l1.setOnClickListener(new tx(this, 7));
            c00 c00Var10 = new c00(this, null, 7, 20);
            this.m1 = c00Var10;
            c00Var10.b();
            this.m1.setOnClickListener(new tx(this, 8));
            this.j1.addView(this.k1, new LinearLayout.LayoutParams(q(46.0f), q(44.0f)));
            this.j1.addView(this.l1, new LinearLayout.LayoutParams(q(46.0f), q(44.0f)));
            this.j1.addView(this.m1, new LinearLayout.LayoutParams(q(46.0f), q(44.0f)));
            this.i1.addView(this.j1, new FrameLayout.LayoutParams(-2, -1));
            this.g1.addView(this.i1, new FrameLayout.LayoutParams(-2, q(46.0f), 17));
            c00 c00Var11 = new c00(this, jc0Var, 8, 20);
            this.n1 = c00Var11;
            c00Var11.setOnClickListener(new tx(this, 9));
            this.g1.addView(this.n1, new FrameLayout.LayoutParams(q(46.0f), q(46.0f), 8388629));
            this.b1.addView(this.g1, new LinearLayout.LayoutParams(-1, q(52.0f)));
            this.q0.addView(this.b1, new FrameLayout.LayoutParams(-1, -2, 80));
            FrameLayout frameLayout9 = new FrameLayout(this);
            this.j2 = frameLayout9;
            frameLayout9.setBackgroundColor(0);
            this.j2.setVisibility(8);
            this.j2.setClickable(true);
            this.j2.setOnClickListener(new tx(this, 15));
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel7 = new LiquidGlass$LiquidGlassPanel(this, jc0Var);
            this.k2 = liquidGlass$LiquidGlassPanel7;
            liquidGlass$LiquidGlassPanel7.setCornerRadiusDp(26.0f);
            this.k2.setClickable(true);
            LinearLayout linearLayout12 = new LinearLayout(this);
            this.l2 = linearLayout12;
            linearLayout12.setOrientation(1);
            this.l2.setPadding(0, q(6.0f), 0, q(8.0f));
            this.k2.addView(this.l2, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(q(256.0f), -2, 8388661);
            layoutParams10.topMargin = q(58.0f) + this.F;
            layoutParams10.rightMargin = q(16.0f);
            this.j2.addView(this.k2, layoutParams10);
            this.q0.addView(this.j2, new FrameLayout.LayoutParams(-1, -1));
            h();
            this.J1.setElevation(r(28.0f));
            this.q0.addView(this.J1, new FrameLayout.LayoutParams(-1, -1));
            j();
            m();
            c20 c20Var = new c20(this, this.j, this.f, new gz(this, 1));
            this.n2 = c20Var;
            c20Var.setElevation(r(60.0f));
            this.J.addView(this.n2, new FrameLayout.LayoutParams(-1, -1));
            this.J.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: wy
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    int safeInsetLeft;
                    int safeInsetRight;
                    int[] iArr = GalleryActivity.f4;
                    GalleryActivity galleryActivity = this.a;
                    galleryActivity.getClass();
                    int[] iArrG = yh.g(windowInsets);
                    boolean z = galleryActivity.getResources().getDisplayMetrics().widthPixels > galleryActivity.getResources().getDisplayMetrics().heightPixels;
                    int iQ = z ? galleryActivity.q(10.0f) : galleryActivity.q(32.0f);
                    if (!z) {
                        try {
                            int identifier2 = galleryActivity.getResources().getIdentifier("status_bar_height", "dimen", "android");
                            if (identifier2 > 0) {
                                iQ = Math.max(galleryActivity.q(28.0f), galleryActivity.getResources().getDimensionPixelSize(identifier2));
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    galleryActivity.F = Math.max(iArrG[0], iQ);
                    galleryActivity.G = Math.max(iArrG[1], z ? galleryActivity.q(10.0f) : galleryActivity.q(14.0f));
                    int i = Build.VERSION.SDK_INT;
                    if (i < 28 || windowInsets.getDisplayCutout() == null) {
                        safeInsetLeft = 0;
                        safeInsetRight = 0;
                    } else {
                        safeInsetLeft = windowInsets.getDisplayCutout().getSafeInsetLeft();
                        safeInsetRight = windowInsets.getDisplayCutout().getSafeInsetRight();
                    }
                    galleryActivity.H = safeInsetLeft;
                    galleryActivity.I = safeInsetRight;
                    int iMax3 = i >= 30 ? Math.max(0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom - galleryActivity.G) : 0;
                    int iMax4 = Math.max(galleryActivity.q(16.0f), galleryActivity.q(8.0f) + galleryActivity.H);
                    int iMax5 = Math.max(galleryActivity.q(16.0f), galleryActivity.q(8.0f) + galleryActivity.I);
                    galleryActivity.w0.setPadding(iMax4, galleryActivity.F + (z ? galleryActivity.q(4.0f) : galleryActivity.q(10.0f)), iMax5, galleryActivity.q(8.0f));
                    galleryActivity.b1.setPadding(galleryActivity.H, galleryActivity.q(6.0f), galleryActivity.I, galleryActivity.G + (z ? galleryActivity.q(6.0f) : galleryActivity.q(12.0f)));
                    if (galleryActivity.A2 != null) {
                        galleryActivity.L0();
                    }
                    LinearLayout linearLayout13 = galleryActivity.n3;
                    if (linearLayout13 != null) {
                        FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) linearLayout13.getLayoutParams();
                        layoutParams11.bottomMargin = galleryActivity.q(12.0f) + galleryActivity.G + iMax3;
                        layoutParams11.leftMargin = Math.max(galleryActivity.q(18.0f), galleryActivity.q(8.0f) + galleryActivity.H);
                        layoutParams11.rightMargin = Math.max(galleryActivity.q(18.0f), galleryActivity.q(8.0f) + galleryActivity.I);
                        galleryActivity.n3.setLayoutParams(layoutParams11);
                    }
                    FrameLayout frameLayout10 = galleryActivity.j3;
                    if (frameLayout10 != null) {
                        ViewGroup.LayoutParams layoutParams12 = frameLayout10.getLayoutParams();
                        layoutParams12.height = galleryActivity.q(74.0f) + galleryActivity.F;
                        galleryActivity.j3.setLayoutParams(layoutParams12);
                        if (galleryActivity.j3.getChildCount() > 1) {
                            galleryActivity.j3.getChildAt(1).setPadding(iMax4, galleryActivity.q(10.0f) + galleryActivity.F, iMax5, galleryActivity.q(12.0f));
                        }
                    }
                    sz szVar = galleryActivity.k3;
                    if (szVar != null && szVar.getChildCount() > 0) {
                        galleryActivity.k3.getChildAt(0).setPadding(galleryActivity.H, galleryActivity.q(72.0f) + galleryActivity.F, galleryActivity.I, galleryActivity.q(90.0f) + galleryActivity.G + iMax3);
                    }
                    LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel8 = galleryActivity.k2;
                    if (liquidGlass$LiquidGlassPanel8 != null) {
                        FrameLayout.LayoutParams layoutParams13 = (FrameLayout.LayoutParams) liquidGlass$LiquidGlassPanel8.getLayoutParams();
                        layoutParams13.topMargin = galleryActivity.q(58.0f) + galleryActivity.F;
                        layoutParams13.rightMargin = Math.max(galleryActivity.q(16.0f), galleryActivity.q(8.0f) + galleryActivity.I);
                        galleryActivity.k2.setLayoutParams(layoutParams13);
                    }
                    LinearLayout linearLayout14 = galleryActivity.p1;
                    if (linearLayout14 != null) {
                        linearLayout14.setPadding(galleryActivity.H, galleryActivity.q(10.0f), galleryActivity.I, galleryActivity.q(78.0f) + galleryActivity.G);
                    }
                    c20 c20Var2 = galleryActivity.n2;
                    if (c20Var2 != null) {
                        c20Var2.M(galleryActivity.F, galleryActivity.G);
                    }
                    galleryActivity.O0();
                    return windowInsets;
                }
            });
            ad0.d(this.J);
            setContentView(this.J);
            this.J.requestApplyInsets();
            d();
            String stringExtra = getIntent() != null ? getIntent().getStringExtra("initial_uri") : null;
            String stringExtra2 = getIntent() != null ? getIntent().getStringExtra("initial_mime") : null;
            ArrayList arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT >= 33) {
                if (checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
            } else if (checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    requestPermissions((String[]) arrayList.toArray(new String[0]), 901);
                } catch (Exception unused3) {
                }
            }
            A(stringExtra, stringExtra2);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.e.removeCallbacksAndMessages(null);
        c20 c20Var = this.n2;
        if (c20Var != null) {
            try {
                c20Var.o(false);
            } catch (Exception unused) {
            }
        }
        d0();
        File file = this.R;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused2) {
            }
            this.R = null;
        }
        this.S = null;
        File file2 = this.T;
        if (file2 != null) {
            try {
                file2.delete();
            } catch (Exception unused3) {
            }
            this.T = null;
        }
        this.f.shutdownNow();
        this.g.shutdownNow();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        M();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 901) {
            A(getIntent() != null ? getIntent().getStringExtra("initial_uri") : null, getIntent() != null ? getIntent().getStringExtra("initial_mime") : null);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        y();
        d();
        e00 e00Var = this.D2;
        if (e00Var != null) {
            e00Var.invalidate();
        }
        e00 e00Var2 = this.i3;
        if (e00Var2 != null) {
            e00Var2.invalidate();
        }
        if (this.l) {
            g0(true);
        } else {
            c0(true);
        }
    }

    public final Bitmap p(Uri uri, int i) {
        int i2;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int attributeInt = 1;
            options.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return null;
            }
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                inputStreamOpenInputStream.close();
                int i3 = options.outWidth;
                if (i3 > 0 && (i2 = options.outHeight) > 0) {
                    int iMax = Math.max(i3, i2);
                    int i4 = 1;
                    while (true) {
                        int i5 = i4 * 2;
                        if (iMax / i5 < i) {
                            break;
                        }
                        i4 = i5;
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i4;
                    options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    InputStream inputStreamOpenInputStream2 = getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream2 == null) {
                        if (inputStreamOpenInputStream2 != null) {
                            inputStreamOpenInputStream2.close();
                        }
                        return null;
                    }
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                        inputStreamOpenInputStream2.close();
                        if (bitmapDecodeStream == null) {
                            return yh.v(this, uri, false, i);
                        }
                        try {
                            InputStream inputStreamOpenInputStream3 = getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream3 != null) {
                                try {
                                    attributeInt = new ExifInterface(inputStreamOpenInputStream3).getAttributeInt("Orientation", 1);
                                } catch (Throwable th) {
                                    try {
                                        inputStreamOpenInputStream3.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            }
                            if (inputStreamOpenInputStream3 != null) {
                                inputStreamOpenInputStream3.close();
                            }
                        } catch (Exception unused) {
                        }
                        Matrix matrix = new Matrix();
                        switch (attributeInt) {
                            case 2:
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                matrix.postRotate(180.0f);
                                break;
                            case 4:
                                matrix.postScale(1.0f, -1.0f);
                                break;
                            case 5:
                                matrix.postRotate(90.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 6:
                                matrix.postRotate(90.0f);
                                break;
                            case 7:
                                matrix.postRotate(270.0f);
                                matrix.postScale(-1.0f, 1.0f);
                                break;
                            case 8:
                                matrix.postRotate(270.0f);
                                break;
                            default:
                                return bitmapDecodeStream;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                        if (bitmapCreateBitmap != bitmapDecodeStream) {
                            bitmapDecodeStream.recycle();
                        }
                        return bitmapCreateBitmap;
                    } catch (Throwable th3) {
                        try {
                            inputStreamOpenInputStream2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                return yh.v(this, uri, false, i);
            } catch (Throwable th5) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
                throw th5;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void p0(boolean z) {
        EditText editText;
        if (this.I1 == z || this.o1 == null) {
            return;
        }
        this.I1 = z;
        if (this.m2 && z) {
            q0(false);
        }
        if (this.A && z) {
            this.A = false;
            this.w0.setVisibility(0);
            this.w0.setAlpha(1.0f);
            this.b1.setVisibility(0);
            this.b1.setAlpha(1.0f);
        }
        d();
        int iE = z1.e(getResources().getDisplayMetrics().heightPixels, 0.56f, q(360.0f));
        long jA = ad0.a(z ? 580L : 460L);
        if (this.K != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new ChangeBounds().setDuration(jA).setInterpolator(ad0.g));
            TransitionManager.beginDelayedTransition(this.q0, transitionSet);
            O0();
        }
        HorizontalScrollView horizontalScrollView = this.c1;
        if (horizontalScrollView != null) {
            horizontalScrollView.animate().alpha(z ? 0.0f : 1.0f).setDuration(ad0.a(220L)).withEndAction(new xx(1, this, z)).start();
            if (!z) {
                this.c1.setVisibility(0);
            }
        }
        if (z) {
            P(o());
            this.o1.setVisibility(0);
            this.p1.setTranslationY(iE);
            this.p1.setAlpha(0.75f);
            this.p1.animate().translationY(0.0f).alpha(1.0f).setDuration(jA).setInterpolator(ad0.g).setUpdateListener(new cz(this, 1)).withEndAction(new dz(this, 0)).start();
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null && (editText = this.r1) != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
        this.p1.animate().translationY(iE).alpha(0.0f).setDuration(jA).setInterpolator(ad0.i).setUpdateListener(new cz(this, 2)).withEndAction(new dz(this, 1)).start();
    }

    public final int q(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    public final void q0(boolean z) {
        if (this.m2 == z || this.j2 == null) {
            return;
        }
        this.m2 = z;
        if (!z) {
            this.k2.animate().scaleX(0.38f).scaleY(0.38f).translationY(-q(8.0f)).alpha(0.0f).setDuration(ad0.a(220L)).setInterpolator(ad0.j).withEndAction(new qy(this, 15)).start();
            return;
        }
        if (this.I1) {
            p0(false);
        }
        Z();
        this.j2.setVisibility(0);
        this.k2.setPivotX(q(230.0f));
        this.k2.setPivotY(0.0f);
        this.k2.setScaleX(0.32f);
        this.k2.setScaleY(0.32f);
        this.k2.setTranslationY(-q(12.0f));
        this.k2.setAlpha(0.0f);
        this.k2.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).alpha(1.0f).setDuration(ad0.a(400L)).setInterpolator(ad0.h).withEndAction(new qy(this, 14)).start();
    }

    public final float r(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final void r0(boolean z) {
        EditText editText;
        if (this.s3 == z) {
            return;
        }
        this.s3 = z;
        jc0 jc0Var = this.h;
        if (!z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (inputMethodManager != null && (editText = this.p3) != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.o3;
            if (liquidGlass$LiquidGlassPanel != null) {
                int width = liquidGlass$LiquidGlassPanel.getWidth();
                if (width > 0) {
                    this.o3.setPivotX(width);
                }
                this.o3.animate().scaleX(0.18f).alpha(0.0f).setDuration(ad0.a(170L)).setInterpolator(ad0.j).start();
            }
            jc0Var.m = this.B2;
            jc0Var.n = null;
            jc0Var.o = null;
            jc0Var.l = null;
            this.h3.animate().alpha(0.0f).translationY(q(16.0f)).setDuration(ad0.a(190L)).withEndAction(new qy(this, 29)).start();
            return;
        }
        y();
        jc0Var.m = this.k3;
        jc0Var.n = null;
        jc0Var.o = null;
        jc0Var.l = null;
        a0();
        this.h3.setVisibility(0);
        this.h3.setAlpha(0.0f);
        this.h3.setTranslationY(q(18.0f));
        this.h3.animate().alpha(1.0f).translationY(0.0f).setDuration(ad0.a(280L)).setInterpolator(ad0.i).start();
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = this.o3;
        if (liquidGlass$LiquidGlassPanel2 != null) {
            int width2 = liquidGlass$LiquidGlassPanel2.getWidth();
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = this.o3;
            if (width2 <= 0) {
                width2 = getResources().getDisplayMetrics().widthPixels - q(90.0f);
            }
            liquidGlass$LiquidGlassPanel3.setPivotX(width2);
            this.o3.setPivotY(q(24.0f));
            this.o3.setScaleX(0.16f);
            this.o3.setScaleY(0.88f);
            this.o3.setTranslationX(q(44.0f));
            this.o3.setAlpha(0.0f);
            this.o3.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).alpha(1.0f).setDuration(ad0.a(380L)).setInterpolator(ad0.g).start();
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel4 = this.r3;
        if (liquidGlass$LiquidGlassPanel4 != null) {
            liquidGlass$LiquidGlassPanel4.setScaleX(0.35f);
            this.r3.setScaleY(0.35f);
            this.r3.setAlpha(0.0f);
            this.r3.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ad0.a(340L)).setInterpolator(ad0.g).start();
        }
        Handler handler = this.e;
        handler.post(new qy(this, 27));
        handler.postDelayed(new qy(this, 28), 90L);
    }

    public final File s(Uri uri, long j) {
        int i;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                if (statSize > j && j >= 1024) {
                    long j2 = statSize - j;
                    File file = new File(getCacheDir(), "live_play_" + System.currentTimeMillis() + ".mp4");
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileInputStream.getChannel().position(j2);
                            byte[] bArr = new byte[65536];
                            while (j > 0 && (i = fileInputStream.read(bArr, 0, (int) Math.min(65536, j))) > 0) {
                                fileOutputStream.write(bArr, 0, i);
                                j -= (long) i;
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            fileInputStream.close();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return file;
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            } catch (Throwable th5) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
                throw th5;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void s0(boolean z) {
        this.Y2 = z;
        this.Z2.clear();
        boolean z2 = this.z;
        int i = z2 ? 1377574436 : -1191642628;
        int i2 = z2 ? -1 : -15460837;
        TextView textView = this.K2;
        if (textView != null && this.J2 != null) {
            textView.setText(z ? m20.e("Cancel") : m20.e("Select"));
            this.K2.setTextColor(z ? -1 : i2);
            this.J2.setTintColor(z ? -871725825 : i);
        }
        TextView textView2 = this.G3;
        if (textView2 != null && this.F3 != null) {
            textView2.setText(z ? m20.e("Cancel") : m20.e("Select"));
            this.G3.setTextColor(z ? -1 : i2);
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.F3;
            if (z) {
                i = -871725825;
            }
            liquidGlass$LiquidGlassPanel.setTintColor(i);
        }
        LinearLayout linearLayout = this.Q2;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 8 : 0);
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = this.W2;
        if (liquidGlass$LiquidGlassPanel2 != null) {
            liquidGlass$LiquidGlassPanel2.setVisibility(z ? 0 : 8);
        }
        TextView textView3 = this.X2;
        if (textView3 != null) {
            textView3.setText(m20.e("Select Items"));
        }
        g00 g00Var = this.C2;
        if (g00Var != null) {
            g00Var.m = (this.H3 || z) ? false : true;
        }
        if (this.l) {
            Y(false);
        }
        if (this.H3) {
            W();
        }
    }

    public final void t0() {
        ArrayList<h00> arrayList = this.q;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (h00 h00Var : arrayList) {
            if (h00Var.d) {
                i2++;
                if (h00Var.c()) {
                    i5++;
                }
            } else {
                i++;
                if (h00Var.a()) {
                    i3++;
                }
                if (h00Var.b()) {
                    i6++;
                }
            }
            if (this.u.contains(h00Var.a.toString())) {
                i4++;
            }
        }
        new AlertDialog.Builder(this).setTitle(m20.e("SmoothCam Collections")).setItems(new String[]{m20.e("All SmoothCam") + " (" + size + ")", m20.e("Photos") + " (" + i + ")", m20.e("Videos") + " (" + i2 + ")", m20.e("Live Photos") + " (" + i3 + ")", m20.e("Favorites") + " (" + i4 + ")", m20.e("Slow-Motion") + " (" + i5 + ")", z1.m("RAW / DNG (", i6, ")")}, new qh(1, this)).show();
    }

    public final void u() {
        this.v0 = false;
        this.t0 = false;
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            frameLayout.setScaleX(1.0f);
            this.q0.setScaleY(1.0f);
            this.q0.setTranslationX(0.0f);
            this.q0.setTranslationY(0.0f);
            this.q0.setAlpha(1.0f);
            this.r0 = 0.0f;
            this.q0.invalidateOutline();
        }
        LinearLayout linearLayout = this.w0;
        if (linearLayout != null) {
            linearLayout.setAlpha(1.0f);
        }
        LinearLayout linearLayout2 = this.b1;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(1.0f);
        }
        this.A2.bringToFront();
        FrameLayout frameLayout2 = this.h3;
        if (frameLayout2 != null) {
            frameLayout2.bringToFront();
        }
        g0(true);
    }

    public final void u0(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.q;
            if (i >= arrayList.size()) {
                return;
            }
            this.y = i;
            int i2 = this.Z3 + 1;
            this.Z3 = i2;
            h00 h00Var = (h00) arrayList.get(i);
            d0();
            this.S = null;
            File file = this.T;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                this.T = null;
            }
            this.b0 = false;
            this.M.animate().cancel();
            this.M.setTranslationX(0.0f);
            this.M.setAlpha(0.0f);
            this.M.setScaleX(1.0f);
            this.M.setScaleY(1.0f);
            this.M.setClickable(false);
            this.M.setEnabled(false);
            this.L.setVisibility(0);
            this.L.setAlpha(1.0f);
            m00 m00Var = this.L;
            if (!m00Var.w) {
                m00Var.w = true;
                m00Var.invalidate();
            }
            m00 m00Var2 = this.L;
            ValueAnimator valueAnimator = m00Var2.q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                m00Var2.q = null;
            }
            ValueAnimator valueAnimator2 = m00Var2.r;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                m00Var2.r = null;
            }
            m00Var2.m = 1.0f;
            m00Var2.n = 0.0f;
            m00Var2.o = 0.0f;
            m00Var2.p = 0.0f;
            m00Var2.s = false;
            m00Var2.t = false;
            m00Var2.invalidate();
            m00 m00Var3 = this.L;
            boolean z2 = i > 0;
            boolean z3 = i < arrayList.size() - 1;
            m00Var3.g = z2;
            m00Var3.h = z3;
            this.i0 = 0.0f;
            this.k0 = -1;
            f();
            String string = h00Var.a.toString();
            ArrayList arrayList2 = this.t3;
            arrayList2.remove(string);
            arrayList2.add(0, string);
            if (arrayList2.size() > 16) {
                arrayList2.remove(arrayList2.size() - 1);
            }
            Date date = new Date(h00Var.e);
            this.B0.setText(w(h00Var.e));
            this.C0.setText(this.Q3.format(date));
            this.A0.requestLayout();
            I0();
            N0(h00Var);
            J0(i, z);
            boolean z4 = h00Var.d;
            if (z4) {
                this.Q0.setVisibility(0);
                this.R0.setVisibility(8);
                c00 c00Var = this.U0;
                if (c00Var != null) {
                    c00Var.d.b(16);
                }
                this.V0.setText("0:00");
                TextView textView = this.X0;
                long j = h00Var.g;
                textView.setText(v(j));
                this.W0.setProgress(0);
                this.W0.setMax(Math.max(1, (int) j));
            } else {
                this.Q0.setVisibility(8);
            }
            m00 m00Var4 = this.L;
            m00Var4.d = D(string);
            m00Var4.c();
            m00Var4.invalidate();
            G0(i);
            this.g.execute(new hy(this, string, h00Var, i2, i));
            if (z4) {
                y0(h00Var, 0);
            }
        }
    }

    public final void v0(Uri uri, final int i, final boolean z, final int i2) {
        boolean z2 = false;
        if (i != this.Z3 || this.N == null || uri == null || isFinishing() || isDestroyed()) {
            if (z) {
                z0();
                return;
            } else {
                Toast.makeText(this, m20.e("Tidak bisa memutar video ini"), 0).show();
                return;
            }
        }
        Surface surface = this.N;
        if (!z && this.a0) {
            z2 = true;
        }
        vz vzVar = new vz(this, uri, surface, z2, i2, new uz() { // from class: ry
            @Override // defpackage.uz
            public final void a(final int i3, final int i4, final int i5, final long j) {
                final GalleryActivity galleryActivity = this.a;
                Handler handler = galleryActivity.e;
                final boolean z3 = z;
                final int i6 = i2;
                final int i7 = i;
                handler.post(new Runnable() { // from class: vy
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i8;
                        GalleryActivity galleryActivity2 = galleryActivity;
                        if (i7 == galleryActivity2.Z3) {
                            boolean z4 = z3;
                            if ((z4 && !galleryActivity2.b0) || galleryActivity2.isFinishing() || galleryActivity2.isDestroyed()) {
                                return;
                            }
                            int i9 = i3;
                            if (i9 > 0 && (i8 = i4) > 0) {
                                galleryActivity2.c0 = i9;
                                galleryActivity2.d0 = i8;
                                int i10 = i5;
                                if (i10 == 0) {
                                    i10 = galleryActivity2.h0;
                                }
                                galleryActivity2.e0 = i10;
                                galleryActivity2.e();
                            }
                            galleryActivity2.X = true;
                            galleryActivity2.Y = true;
                            galleryActivity2.Z = false;
                            galleryActivity2.M.animate().cancel();
                            Handler handler2 = galleryActivity2.e;
                            if (z4) {
                                galleryActivity2.M.setScaleX(1.03f);
                                galleryActivity2.M.setScaleY(1.03f);
                                z1.t(150L, galleryActivity2.M.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f));
                                m00 m00Var = galleryActivity2.L;
                                if (m00Var != null) {
                                    m00Var.animate().cancel();
                                    z1.t(120L, galleryActivity2.L.animate().alpha(0.0f));
                                }
                                lz lzVar = galleryActivity2.b4;
                                handler2.removeCallbacks(lzVar);
                                handler2.post(lzVar);
                                return;
                            }
                            LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = galleryActivity2.W0;
                            long j2 = j;
                            int i11 = (int) j2;
                            liquidGlass$LiquidSlider.setMax(Math.max(1, i11));
                            galleryActivity2.X0.setText(GalleryActivity.v(j2));
                            int i12 = i6;
                            if (i12 > 0) {
                                galleryActivity2.W0.setProgress(Math.min(i11, i12));
                                galleryActivity2.V0.setText(GalleryActivity.v(i12));
                            }
                            galleryActivity2.P0(true);
                            galleryActivity2.M.animate().alpha(1.0f).setDuration(ad0.a(140L)).withEndAction(new qy(galleryActivity2, 3)).start();
                            lz lzVar2 = galleryActivity2.a4;
                            handler2.removeCallbacks(lzVar2);
                            handler2.post(lzVar2);
                        }
                    }
                });
            }
        }, new sy(this, i, z, 0), new tz() { // from class: ty
            @Override // defpackage.tz
            public final void b() {
                GalleryActivity galleryActivity = this;
                galleryActivity.e.post(new sy(galleryActivity, i, z, 2));
            }
        });
        this.P = vzVar;
        Thread thread = new Thread(new x1(12, vzVar), "SmoothCamCodecVideo");
        vzVar.w = thread;
        thread.start();
    }

    public final String w(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
            return m20.e("Today");
        }
        calendar2.add(6, -1);
        if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
            return m20.e("Yesterday");
        }
        return calendar.get(1) == Calendar.getInstance().get(1) ? this.P3.format(new Date(j)) : this.O3.format(new Date(j));
    }

    public final void w0(h00 h00Var) {
        File file;
        if (h00Var.d) {
            return;
        }
        d0();
        this.b0 = true;
        yh.m(this.K, 1);
        N0(h00Var);
        this.M.animate().cancel();
        this.M.setVisibility(0);
        this.M.setTranslationX(0.0f);
        this.M.setAlpha(0.0f);
        this.m0 = -1.0f;
        this.n0 = -1.0f;
        int i = this.Z3;
        String string = h00Var.a.toString();
        File file2 = (string.equals(this.S) && (file = this.T) != null && file.exists()) ? this.T : null;
        if (file2 == null) {
            this.g.execute(new ay(this, i, string, h00Var, 3));
            return;
        }
        int i2 = this.U;
        if (i2 <= 0) {
            i2 = h00Var.h;
        }
        this.f0 = i2;
        int i3 = this.V;
        if (i3 <= 0) {
            i3 = h00Var.i;
        }
        this.g0 = i3;
        int i4 = this.W;
        this.h0 = i4;
        this.c0 = i2;
        this.d0 = i3;
        this.e0 = i4;
        e();
        x0(null, file2, i, true, 0);
    }

    public final ArrayList x(String str, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.q;
        if (i == -2) {
            for (String str2 : this.t3) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (str2.equals(((h00) arrayList2.get(i3)).a.toString()) && !arrayList.contains(Integer.valueOf(i3))) {
                        arrayList.add(Integer.valueOf(i3));
                        break;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                for (int iMax = Math.max(0, arrayList2.size() - 24); iMax < arrayList2.size(); iMax++) {
                    arrayList.add(Integer.valueOf(iMax));
                }
            }
            return arrayList;
        }
        String lowerCase = str != null ? str.trim().toLowerCase(m20.b()) : "";
        Calendar calendar = Calendar.getInstance();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            h00 h00Var = (h00) arrayList2.get(i4);
            HashSet hashSet = this.u;
            boolean z = true;
            boolean z2 = i == 0 || (i == 1 && !h00Var.d) || ((i == 2 && h00Var.d) || ((i == 3 && h00Var.a()) || ((i == 4 && hashSet.contains(h00Var.a.toString())) || ((i == 5 && h00Var.c()) || (i == 6 && h00Var.b())))));
            if (z2 && i2 >= 0) {
                calendar.setTimeInMillis(h00Var.e);
                z2 = calendar.get(1) == i2;
            }
            if (z2 && !lowerCase.isEmpty()) {
                Date date = this.W3;
                date.setTime(h00Var.e);
                String lowerCase2 = this.V3.format(date).toLowerCase(m20.b());
                String strW = w(h00Var.e);
                Locale locale = Locale.US;
                String lowerCase3 = strW.toLowerCase(locale);
                if (!h00Var.b.toLowerCase(locale).contains(lowerCase) && !lowerCase2.contains(lowerCase) && !lowerCase3.contains(lowerCase)) {
                    boolean zContains = "video".contains(lowerCase);
                    boolean z3 = h00Var.d;
                    if ((!zContains || !z3) && ((!"live".contains(lowerCase) || !h00Var.a()) && ((!"photo".contains(lowerCase) || z3) && ((!"foto".contains(lowerCase) || z3) && ((!"slow".contains(lowerCase) || !h00Var.c()) && ((!"raw".contains(lowerCase) || !h00Var.b()) && (!"fav".contains(lowerCase) || !hashSet.contains(h00Var.a.toString())))))))) {
                        z = false;
                    }
                }
                z2 = z;
            }
            if (z2) {
                arrayList.add(Integer.valueOf(i4));
            }
        }
        return arrayList;
    }

    public final void x0(final Uri uri, final File file, final int i, final boolean z, final int i2) {
        MediaPlayer mediaPlayer = null;
        try {
            AudioManager audioManager = (AudioManager) getSystemService("audio");
            if (audioManager != null) {
                audioManager.requestAudioFocus(null, 3, 3);
            }
        } catch (Throwable unused) {
        }
        try {
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            try {
                mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setContentType(3).setUsage(1).build());
                mediaPlayer2.setVideoScalingMode(1);
                if (file != null) {
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
                        this.Q = parcelFileDescriptorOpen;
                        mediaPlayer2.setDataSource(parcelFileDescriptorOpen.getFileDescriptor());
                    } catch (Exception unused2) {
                        ParcelFileDescriptor parcelFileDescriptor = this.Q;
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (Exception unused3) {
                            }
                            this.Q = null;
                        }
                        mediaPlayer2.setDataSource(file.getAbsolutePath());
                    }
                } else {
                    try {
                        mediaPlayer2.setDataSource(this, uri);
                    } catch (Exception e) {
                        this.Q = getContentResolver().openFileDescriptor(uri, "r");
                        if (this.Q == null) {
                            throw e;
                        }
                        mediaPlayer2.setDataSource(this.Q.getFileDescriptor());
                    }
                }
                Surface surface = this.N;
                if (surface != null) {
                    mediaPlayer2.setSurface(surface);
                }
                float f = (z || !this.a0) ? 1.0f : 0.0f;
                mediaPlayer2.setVolume(f, f);
                mediaPlayer2.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: iy
                    /* JADX WARN: Code duplicated, block: B:22:0x002b  */
                    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                    public final void onVideoSizeChanged(MediaPlayer mediaPlayer3, int i3, int i4) {
                        int i5;
                        int i6;
                        int i7;
                        int[] iArr = GalleryActivity.f4;
                        GalleryActivity galleryActivity = this.a;
                        galleryActivity.getClass();
                        if (i3 <= 0 || i4 <= 0) {
                            return;
                        }
                        int i8 = galleryActivity.f0;
                        if (i8 <= 0 || (i6 = galleryActivity.g0) <= 0) {
                            i5 = galleryActivity.h0;
                        } else {
                            i5 = 0;
                            if ((i8 > i6) == (i3 > i4) || ((i7 = galleryActivity.h0) != 90 && i7 != 270)) {
                                i5 = galleryActivity.h0;
                            }
                        }
                        galleryActivity.e0 = i5;
                        galleryActivity.c0 = i3;
                        galleryActivity.d0 = i4;
                        galleryActivity.e();
                    }
                });
                mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: jy
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer3) {
                        boolean z2;
                        GalleryActivity galleryActivity = this.a;
                        if (i != galleryActivity.Z3 || ((z2 = z) && !galleryActivity.b0)) {
                            galleryActivity.d0();
                            return;
                        }
                        galleryActivity.X = true;
                        galleryActivity.Z = false;
                        galleryActivity.e();
                        if (z2) {
                            galleryActivity.Y = true;
                        } else {
                            int iMax = Math.max(1, mediaPlayer3.getDuration());
                            galleryActivity.W0.setMax(iMax);
                            galleryActivity.X0.setText(GalleryActivity.v(iMax));
                            int i3 = i2;
                            if (i3 > 0 && i3 < iMax) {
                                long j = i3;
                                try {
                                    mediaPlayer3.seekTo(j, 3);
                                    galleryActivity.W0.setProgress(i3);
                                    galleryActivity.V0.setText(GalleryActivity.v(j));
                                } catch (Exception unused4) {
                                }
                            }
                            galleryActivity.P0(true);
                        }
                        Surface surface2 = galleryActivity.N;
                        if (surface2 != null) {
                            mediaPlayer3.setSurface(surface2);
                        }
                        mediaPlayer3.start();
                        Handler handler = galleryActivity.e;
                        if (!z2) {
                            galleryActivity.M.animate().alpha(1.0f).setDuration(ad0.a(140L)).withEndAction(new qy(galleryActivity, 1)).start();
                            lz lzVar = galleryActivity.a4;
                            handler.removeCallbacks(lzVar);
                            handler.post(lzVar);
                            return;
                        }
                        galleryActivity.M.setScaleX(1.03f);
                        galleryActivity.M.setScaleY(1.03f);
                        z1.t(150L, galleryActivity.M.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f));
                        m00 m00Var = galleryActivity.L;
                        if (m00Var != null) {
                            m00Var.animate().cancel();
                            z1.t(120L, galleryActivity.L.animate().alpha(0.0f));
                        }
                        lz lzVar2 = galleryActivity.b4;
                        handler.removeCallbacks(lzVar2);
                        handler.post(lzVar2);
                    }
                });
                mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: ky
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer3) {
                        boolean z2 = z;
                        GalleryActivity galleryActivity = this.a;
                        if (z2) {
                            int[] iArr = GalleryActivity.f4;
                            galleryActivity.z0();
                            return;
                        }
                        galleryActivity.Z = true;
                        galleryActivity.e.removeCallbacks(galleryActivity.a4);
                        int iMax = 0;
                        galleryActivity.P0(false);
                        try {
                            iMax = Math.max(0, mediaPlayer3.getDuration());
                        } catch (Exception unused4) {
                        }
                        if (iMax > 0) {
                            galleryActivity.W0.setProgress(iMax);
                            galleryActivity.V0.setText(GalleryActivity.v(iMax));
                        }
                    }
                });
                mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: ly
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer3, int i3, int i4) {
                        GalleryActivity galleryActivity = this.a;
                        int i5 = galleryActivity.Z3;
                        int i6 = i;
                        if (i6 != i5) {
                            return true;
                        }
                        galleryActivity.d0();
                        File file2 = file;
                        galleryActivity.v0(file2 != null ? Uri.fromFile(file2) : uri, i6, z, i2);
                        return true;
                    }
                });
                this.O = mediaPlayer2;
                mediaPlayer2.prepareAsync();
            } catch (Exception unused4) {
                mediaPlayer = mediaPlayer2;
                if (mediaPlayer != null && this.O != mediaPlayer) {
                    try {
                        mediaPlayer.release();
                    } catch (Exception unused5) {
                    }
                }
                d0();
                if (file != null) {
                    uri = Uri.fromFile(file);
                }
                v0(uri, i, z, i2);
            }
        } catch (Exception unused6) {
        }
    }

    public final void y() {
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel;
        float f;
        try {
            String str = r7.a;
            r7.e = getApplicationContext();
            r7.o(getSharedPreferences("smoothcam_prefs", 0).getString("app_lang", "auto"));
            M0();
            SharedPreferences sharedPreferences = getSharedPreferences("smoothcam_prefs", 0);
            ad0.f = sharedPreferences.getBoolean("pref_use_system_font", false);
            LiquidGlass$GlassMode liquidGlass$GlassMode = LiquidGlass$GlassMode.d;
            int i = sharedPreferences.getInt("glass_mode", 0);
            LiquidGlass$GlassMode[] liquidGlass$GlassModeArrValues = LiquidGlass$GlassMode.values();
            if (i >= 0 && i < liquidGlass$GlassModeArrValues.length) {
                liquidGlass$GlassMode = liquidGlass$GlassModeArrValues[i];
            }
            int i2 = sharedPreferences.getInt("glass_quality", 100);
            int i3 = sharedPreferences.getInt("blur_strength", 16);
            int i4 = sharedPreferences.getInt("refraction_strength", 40);
            int i5 = sharedPreferences.getInt("glass_tint_pct", 10);
            int iMax = Math.max(0, Math.min(100, sharedPreferences.getInt("highlight_strength", 25)));
            jc0[] jc0VarArr = {this.h, this.i, this.j};
            for (int i6 = 0; i6 < 3; i6++) {
                jc0 jc0Var = jc0VarArr[i6];
                jc0Var.h(liquidGlass$GlassMode);
                jc0Var.k(i2);
                jc0Var.g(i3);
                jc0Var.l(i4);
                jc0Var.m(i5);
                jc0Var.i(iMax);
            }
            this.z = sharedPreferences.getBoolean("gallery_dark_theme", true);
            this.k = sharedPreferences.getInt("accent_color", -16087809);
            int iMax2 = Math.max(0, Math.min(100, sharedPreferences.getInt("anim_speed_pct", 62)));
            ad0.l = iMax2 <= 50 ? z1.B(iMax2, 50.0f, 0.5f, 0.5f) : (((iMax2 - 50.0f) / 50.0f) * 1.0f) + 1.0f;
            ad0.j(sharedPreferences.getInt("ui_bounciness_pct", 45));
            float f2 = liquidGlass$GlassMode == LiquidGlass$GlassMode.f ? 0.58f : 1.0f;
            LiquidGlass$LiquidGlassPanel[] liquidGlass$LiquidGlassPanelArr = {this.H2, this.I2, this.J2, this.R2, this.V2, this.W2, this.o3, this.r3, this.D3, this.E3, this.F3, this.z0, this.H0, this.M0, this.O0, this.S0, this.i1, this.k2};
            int i7 = 0;
            while (i7 < 18) {
                LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = liquidGlass$LiquidGlassPanelArr[i7];
                if (liquidGlass$LiquidGlassPanel2 != null) {
                    f = f2;
                    liquidGlass$LiquidGlassPanel2.setGlassBackgroundAlpha(f);
                } else {
                    f = f2;
                }
                i7++;
                f2 = f;
            }
            float f3 = f2;
            c00[] c00VarArr = {this.y0, this.E0, this.F0, this.h1, this.n1, this.R0};
            for (int i8 = 0; i8 < 6; i8++) {
                c00 c00Var = c00VarArr[i8];
                if (c00Var != null && (liquidGlass$LiquidGlassPanel = c00Var.e) != null) {
                    liquidGlass$LiquidGlassPanel.setGlassBackgroundAlpha(f3);
                }
            }
            a00 a00Var = this.S2;
            if (a00Var != null) {
                a00Var.i.setGlassBackgroundAlpha(f3);
                a00Var.j.setGlassBackgroundAlpha(f3);
            }
            a00 a00Var2 = this.T2;
            if (a00Var2 != null) {
                a00Var2.i.setGlassBackgroundAlpha(f3);
                a00Var2.j.setGlassBackgroundAlpha(f3);
            }
            c20 c20Var = this.n2;
            if (c20Var == null || !c20Var.z) {
                return;
            }
            c20Var.f(this.k, this.z);
        } catch (Exception unused) {
        }
    }

    public final void y0(h00 h00Var, int i) {
        d0();
        this.b0 = false;
        this.Z = false;
        this.M.setVisibility(0);
        this.M.setClickable(false);
        this.M.setEnabled(false);
        this.M.setAlpha(0.0f);
        P0(true);
        this.f.execute(new i10(this.Z3, i, h00Var, this));
    }

    public final void z(h00 h00Var, ImageView imageView) {
        if (h00Var == null || imageView == null) {
            return;
        }
        String string = h00Var.a.toString();
        pz pzVar = this.p;
        Bitmap bitmap = pzVar != null ? (Bitmap) pzVar.get(string) : null;
        if (bitmap == null || bitmap.isRecycled()) {
            pz pzVar2 = this.n;
            bitmap = pzVar2 != null ? (Bitmap) pzVar2.get(string) : null;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        pz pzVar3 = this.o;
        Bitmap bitmap2 = pzVar3 != null ? (Bitmap) pzVar3.get(string) : null;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            imageView.setImageBitmap(bitmap2);
        }
        imageView.setTag(string);
        this.f.execute(new px(this, h00Var, string, imageView, 1));
    }

    public final void z0() {
        if (this.b0) {
            this.b0 = false;
            d0();
            m00 m00Var = this.L;
            if (m00Var != null) {
                m00Var.animate().cancel();
                z1.t(140L, this.L.animate().alpha(1.0f));
            }
            this.M.animate().cancel();
            this.M.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(160L)).start();
            N0(o());
        }
    }
}
