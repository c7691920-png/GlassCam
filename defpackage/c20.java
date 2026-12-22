package defpackage;

import android.graphics.Bitmap;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioAttributes;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.media.MediaPlayer;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ellioxf.smoothcam.GalleryActivity;
import com.ellioxf.smoothcam.LiquidGlass$GlassMode;
import com.ellioxf.smoothcam.LiquidGlass$LiquidGlassPanel;
import com.ellioxf.smoothcam.LiquidGlass$LiquidSlider;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes.dex */
public final class c20 extends FrameLayout {
    public static final /* synthetic */ int u1 = 0;
    public boolean A;
    public final TextView A0;
    public boolean B;
    public final TextView B0;
    public long C;
    public final TextView C0;
    public long D;
    public final TextView D0;
    public long E;
    public final x10 E0;
    public long F;
    public final x10 F0;
    public File G;
    public final x10 G0;
    public Bitmap H;
    public final x10 H0;
    public Bitmap I;
    public final x10 I0;
    public Bitmap J;
    public final x10 J0;
    public volatile int K;
    public final x10 K0;
    public volatile int L;
    public final x10 L0;
    public String M;
    public final x10 M0;
    public String N;
    public final LinearLayout N0;
    public String O;
    public final LinearLayout O0;
    public String P;
    public final HorizontalScrollView P0;
    public String Q;
    public final LinearLayout Q0;
    public long R;
    public final LinearLayout R0;
    public int S;
    public final LinearLayout S0;
    public int T;
    public final LinearLayout T0;
    public int U;
    public final LinearLayout U0;
    public int V;
    public final HorizontalScrollView V0;
    public int W;
    public final LinearLayout W0;
    public final LinearLayout X0;
    public final ScrollView Y0;
    public final FrameLayout Z0;
    public int a0;
    public final FrameLayout a1;
    public int b0;
    public final TextView b1;
    public final TextureView c0;
    public final r10 c1;
    public final GalleryActivity d;
    public Surface d0;
    public final x10 d1;
    public final jc0 e;
    public MediaPlayer e0;
    public final b20 e1;
    public final ExecutorService f;
    public vz f0;
    public final y10 f1;
    public final Handler g;
    public ParcelFileDescriptor g0;
    public final TextView g1;
    public final gz h;
    public boolean h0;
    public final a20 h1;
    public boolean i;
    public boolean i0;
    public final TextView i1;
    public int j;
    public boolean j0;
    public final LiquidGlass$LiquidGlassPanel j1;
    public int k;
    public long k0;
    public final LinearLayout[] k1;
    public int l;
    public final FrameLayout l0;
    public final x10[] l1;
    public Uri m;
    public final w10 m0;
    public final TextView[] m1;
    public String n;
    public final LinearLayout n0;
    public final View[] n1;
    public Bitmap o;
    public final LinearLayout o0;
    public final FrameLayout o1;
    public v10 p;
    public final LinearLayout p0;
    public final LiquidGlass$LiquidGlassPanel p1;
    public final wq q;
    public final LinearLayout q0;
    public final LinearLayout q1;
    public final ArrayList r;
    public final LiquidGlass$LiquidGlassPanel r0;
    public final h3 r1;
    public int s;
    public final LiquidGlass$LiquidGlassPanel s0;
    public final o00 s1;
    public int t;
    public final LiquidGlass$LiquidGlassPanel t0;
    public volatile boolean t1;
    public int u;
    public final LiquidGlass$LiquidGlassPanel u0;
    public boolean v;
    public final LiquidGlass$LiquidGlassPanel v0;
    public boolean w;
    public final LiquidGlass$LiquidGlassPanel w0;
    public int x;
    public final LiquidGlass$LiquidGlassPanel x0;
    public boolean y;
    public final LiquidGlass$LiquidGlassPanel y0;
    public boolean z;
    public final FrameLayout z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
    public c20(GalleryActivity galleryActivity, jc0 jc0Var, ExecutorService executorService, gz gzVar) {
        super(galleryActivity);
        int i = 16;
        this.g = new Handler(Looper.getMainLooper());
        final int i2 = 0;
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.l = -16087809;
        this.n = "image/jpeg";
        this.p = new v10();
        this.q = new wq();
        this.r = new ArrayList();
        this.s = 2;
        this.t = 0;
        this.u = 0;
        this.v = false;
        this.w = false;
        this.x = -50384;
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = false;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = 0;
        this.L = 0;
        this.M = wg1.p();
        this.N = "";
        this.O = "";
        this.P = wg1.n();
        this.Q = wg1.m();
        this.R = 0L;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.h0 = false;
        this.i0 = false;
        this.j0 = false;
        this.k0 = 0L;
        this.k1 = new LinearLayout[6];
        this.l1 = new x10[6];
        this.m1 = new TextView[6];
        this.n1 = new View[6];
        this.r1 = new h3(this, 2);
        this.s1 = new o00(this, 29);
        this.t1 = false;
        this.d = galleryActivity;
        this.e = jc0Var;
        this.f = executorService;
        this.h = gzVar;
        setVisibility(8);
        setClickable(true);
        this.l0 = new FrameLayout(galleryActivity);
        TextureView textureView = new TextureView(galleryActivity);
        this.c0 = textureView;
        textureView.setOpaque(false);
        this.c0.setVisibility(8);
        this.c0.setSurfaceTextureListener(new qz(this, 1));
        this.c0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: v00
            public final /* synthetic */ c20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                switch (i2) {
                    case 0:
                        c20 c20Var = this.b;
                        c20Var.getClass();
                        if (i5 - i3 != i9 - i7 || i6 - i4 != i10 - i8) {
                            c20Var.b0();
                        }
                        break;
                    case 1:
                        int i11 = i6 - i4;
                        int i12 = i10 - i8;
                        c20 c20Var2 = this.b;
                        if (i11 == i12) {
                            c20Var2.getClass();
                        } else {
                            c20Var2.Q();
                        }
                        break;
                    default:
                        int i13 = i6 - i4;
                        int i14 = i10 - i8;
                        c20 c20Var3 = this.b;
                        if (i13 == i14) {
                            c20Var3.getClass();
                        } else {
                            c20Var3.Q();
                        }
                        break;
                }
            }
        });
        this.l0.addView(this.c0, new FrameLayout.LayoutParams(-1, -1));
        w10 w10Var = new w10(this, galleryActivity);
        this.m0 = w10Var;
        this.l0.addView(w10Var, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = q(98.0f) + this.j;
        layoutParams.bottomMargin = q(202.0f) + this.k;
        addView(this.l0, layoutParams);
        if (jc0Var != null) {
            FrameLayout frameLayout = this.l0;
            w00 w00Var = new w00(this);
            TextureView textureView2 = this.c0;
            jc0Var.m = frameLayout;
            jc0Var.n = w00Var;
            jc0Var.o = textureView2;
            jc0Var.l = null;
        }
        LinearLayout linearLayout = new LinearLayout(galleryActivity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(1);
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        this.n0.setPadding(q(16.0f), q(8.0f) + this.j, q(16.0f), q(6.0f));
        LinearLayout linearLayout2 = new LinearLayout(galleryActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.r0 = liquidGlass$LiquidGlassPanel;
        liquidGlass$LiquidGlassPanel.setPill(true);
        TextView textView = new TextView(galleryActivity);
        this.A0 = textView;
        textView.setText(m20.e("Cancel"));
        this.A0.setTextSize(14.0f);
        this.A0.setTypeface(ad0.m(600));
        this.A0.setGravity(17);
        this.A0.setPadding(q(16.0f), 0, q(16.0f), 0);
        this.r0.addView(this.A0, new FrameLayout.LayoutParams(-2, -1));
        k(this.r0, new o00(this, 19));
        linearLayout2.addView(this.r0, new LinearLayout.LayoutParams(-2, q(38.0f)));
        linearLayout2.addView(new View(galleryActivity), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.s0 = liquidGlass$LiquidGlassPanel2;
        liquidGlass$LiquidGlassPanel2.setPill(true);
        TextView textView2 = new TextView(galleryActivity);
        this.B0 = textView2;
        textView2.setText(m20.e("Done"));
        this.B0.setTextSize(14.0f);
        this.B0.setTypeface(ad0.m(600));
        this.B0.setGravity(17);
        this.B0.setPadding(q(18.0f), 0, q(18.0f), 0);
        this.s0.addView(this.B0, new FrameLayout.LayoutParams(-2, -1));
        k(this.s0, new o00(this, 20));
        linearLayout2.addView(this.s0, new LinearLayout.LayoutParams(-2, q(38.0f)));
        this.n0.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = new LinearLayout(galleryActivity);
        this.o0 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.o0.setGravity(16);
        this.o0.setClipChildren(false);
        this.o0.setClipToPadding(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = q(8.0f);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel3 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.t0 = liquidGlass$LiquidGlassPanel3;
        liquidGlass$LiquidGlassPanel3.setPill(true);
        LinearLayout linearLayout4 = new LinearLayout(galleryActivity);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(q(6.0f), 0, q(6.0f), 0);
        x10 x10Var = new x10(galleryActivity, 1);
        this.E0 = x10Var;
        FrameLayout frameLayoutD0 = d0(x10Var, 18);
        k(frameLayoutD0, new o00(this, 21));
        linearLayout4.addView(frameLayoutD0, new LinearLayout.LayoutParams(q(38.0f), q(38.0f)));
        x10 x10Var2 = new x10(galleryActivity, 2);
        this.F0 = x10Var2;
        FrameLayout frameLayoutD1 = d0(x10Var2, 18);
        k(frameLayoutD1, new o00(this, 22));
        linearLayout4.addView(frameLayoutD1, new LinearLayout.LayoutParams(q(38.0f), q(38.0f)));
        this.t0.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        this.o0.addView(this.t0, new LinearLayout.LayoutParams(-2, q(40.0f)));
        this.o0.addView(new View(galleryActivity), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel4 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.u0 = liquidGlass$LiquidGlassPanel4;
        liquidGlass$LiquidGlassPanel4.setPill(true);
        LinearLayout linearLayout5 = new LinearLayout(galleryActivity);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.setPadding(q(6.0f), 0, q(6.0f), 0);
        x10 x10Var3 = new x10(galleryActivity, 3);
        this.G0 = x10Var3;
        FrameLayout frameLayoutD2 = d0(x10Var3, 17);
        k(frameLayoutD2, new o00(this, 23));
        linearLayout5.addView(frameLayoutD2, new LinearLayout.LayoutParams(q(36.0f), q(38.0f)));
        x10 x10Var4 = new x10(galleryActivity, 4);
        this.H0 = x10Var4;
        FrameLayout frameLayoutD3 = d0(x10Var4, 18);
        k(frameLayoutD3, new o00(this, 24));
        linearLayout5.addView(frameLayoutD3, new LinearLayout.LayoutParams(q(36.0f), q(38.0f)));
        this.u0.addView(linearLayout5, new FrameLayout.LayoutParams(-2, -1));
        this.o0.addView(this.u0, new LinearLayout.LayoutParams(-2, q(40.0f)));
        this.n0.addView(this.o0, layoutParams2);
        LinearLayout linearLayout6 = new LinearLayout(galleryActivity);
        this.p0 = linearLayout6;
        linearLayout6.setOrientation(0);
        this.p0.setGravity(16);
        this.p0.setClipChildren(false);
        this.p0.setClipToPadding(false);
        this.p0.setVisibility(8);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = q(8.0f);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel5 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.v0 = liquidGlass$LiquidGlassPanel5;
        liquidGlass$LiquidGlassPanel5.setPill(true);
        x10 x10Var5 = new x10(galleryActivity, 26);
        this.I0 = x10Var5;
        this.v0.addView(d0(x10Var5, 19), new FrameLayout.LayoutParams(-1, -1));
        k(this.v0, new o00(this, 25));
        this.p0.addView(this.v0, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
        TextView textView3 = new TextView(galleryActivity);
        this.C0 = textView3;
        textView3.setText(m20.e("VIDEO"));
        this.C0.setTextSize(12.5f);
        this.C0.setTypeface(ad0.m(600));
        this.C0.setLetterSpacing(0.06f);
        this.C0.setGravity(17);
        this.p0.addView(this.C0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel6 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.w0 = liquidGlass$LiquidGlassPanel6;
        liquidGlass$LiquidGlassPanel6.setPill(true);
        x10 x10Var6 = new x10(galleryActivity, 4);
        this.J0 = x10Var6;
        this.w0.addView(d0(x10Var6, 19), new FrameLayout.LayoutParams(-1, -1));
        k(this.w0, new o00(this, 26));
        this.p0.addView(this.w0, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
        this.n0.addView(this.p0, layoutParams3);
        LinearLayout linearLayout7 = new LinearLayout(galleryActivity);
        this.q0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.q0.setGravity(16);
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        this.q0.setVisibility(8);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = q(8.0f);
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel7 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.x0 = liquidGlass$LiquidGlassPanel7;
        liquidGlass$LiquidGlassPanel7.setPill(true);
        x10 x10Var7 = new x10(galleryActivity, 26);
        this.K0 = x10Var7;
        this.x0.addView(d0(x10Var7, 19), new FrameLayout.LayoutParams(-1, -1));
        k(this.x0, new o00(this, 13));
        this.q0.addView(this.x0, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
        this.q0.addView(new View(galleryActivity), new LinearLayout.LayoutParams(0, 1, 1.0f));
        this.z0 = new FrameLayout(galleryActivity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(q(9.0f));
        gradientDrawable.setColor(-10742);
        this.z0.setBackground(gradientDrawable);
        LinearLayout linearLayout8 = new LinearLayout(galleryActivity);
        linearLayout8.setOrientation(0);
        linearLayout8.setGravity(16);
        linearLayout8.setPadding(q(11.0f), 0, q(12.0f), 0);
        x10 x10Var8 = new x10(galleryActivity, 30);
        this.L0 = x10Var8;
        x10Var8.a(-15460837);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(q(15.0f), q(15.0f));
        layoutParams5.rightMargin = q(5.0f);
        linearLayout8.addView(this.L0, layoutParams5);
        TextView textView4 = new TextView(galleryActivity);
        this.D0 = textView4;
        textView4.setText(m20.e("LIVE"));
        this.D0.setTextSize(12.5f);
        this.D0.setTypeface(ad0.m(700));
        this.D0.setLetterSpacing(0.05f);
        this.D0.setTextColor(-15460837);
        linearLayout8.addView(this.D0, new LinearLayout.LayoutParams(-2, -2));
        this.z0.addView(linearLayout8, new FrameLayout.LayoutParams(-2, -1));
        k(this.z0, new o00(this, 14));
        this.q0.addView(this.z0, new LinearLayout.LayoutParams(-2, q(30.0f)));
        this.q0.addView(new View(galleryActivity), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel8 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.y0 = liquidGlass$LiquidGlassPanel8;
        liquidGlass$LiquidGlassPanel8.setPill(true);
        x10 x10Var9 = new x10(galleryActivity, 4);
        this.M0 = x10Var9;
        this.y0.addView(d0(x10Var9, 19), new FrameLayout.LayoutParams(-1, -1));
        k(this.y0, new o00(this, 15));
        this.q0.addView(this.y0, new LinearLayout.LayoutParams(q(42.0f), q(42.0f)));
        this.n0.addView(this.q0, layoutParams4);
        addView(this.n0, new FrameLayout.LayoutParams(-1, -2, 48));
        LinearLayout linearLayout9 = new LinearLayout(galleryActivity);
        this.N0 = linearLayout9;
        linearLayout9.setOrientation(1);
        this.N0.setGravity(1);
        this.N0.setClipChildren(false);
        this.N0.setClipToPadding(false);
        this.N0.setPadding(0, q(6.0f), 0, q(12.0f) + this.k);
        LinearLayout linearLayout10 = new LinearLayout(galleryActivity);
        this.R0 = linearLayout10;
        linearLayout10.setOrientation(0);
        this.R0.setGravity(17);
        this.R0.setVisibility(8);
        float f = 4.0f;
        this.R0.setPadding(q(12.0f), q(4.0f), q(12.0f), q(6.0f));
        int[] iArr = {-50384, -13312, -16087809, -13318311, -1, -15460837};
        int i3 = 0;
        for (int i4 = 6; i3 < i4; i4 = 6) {
            int i5 = iArr[i3];
            View view = new View(galleryActivity);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(i5);
            gradientDrawable2.setStroke(q(1.5f), -2003923309);
            view.setBackground(gradientDrawable2);
            k(view, new ao(this, i5, view, 2));
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(q(26.0f), q(26.0f));
            layoutParams6.setMargins(q(6.0f), 0, q(6.0f), 0);
            this.R0.addView(view, layoutParams6);
            i3++;
        }
        TextView textView5 = new TextView(galleryActivity);
        textView5.setText(m20.e("Done Draw"));
        textView5.setTextColor(-16087809);
        textView5.setTextSize(12.5f);
        textView5.setTypeface(ad0.m(600));
        textView5.setPadding(q(10.0f), q(4.0f), q(6.0f), q(4.0f));
        k(textView5, new o00(this, i));
        this.R0.addView(textView5);
        this.N0.addView(this.R0);
        LinearLayout linearLayout11 = new LinearLayout(galleryActivity);
        this.O0 = linearLayout11;
        linearLayout11.setOrientation(0);
        this.O0.setGravity(17);
        this.O0.setClipChildren(false);
        this.O0.setClipToPadding(false);
        this.N0.addView(this.O0, new LinearLayout.LayoutParams(-1, -2));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(galleryActivity);
        this.P0 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        this.P0.setVisibility(8);
        LinearLayout linearLayout12 = new LinearLayout(galleryActivity);
        this.Q0 = linearLayout12;
        linearLayout12.setOrientation(0);
        this.Q0.setGravity(16);
        this.Q0.setPadding(q(18.0f), q(2.0f), q(18.0f), q(2.0f));
        this.P0.addView(this.Q0);
        this.N0.addView(this.P0, new LinearLayout.LayoutParams(-1, -2));
        TextView textView6 = new TextView(galleryActivity);
        this.i1 = textView6;
        textView6.setTextSize(10.5f);
        this.i1.setTypeface(ad0.m(600));
        this.i1.setGravity(17);
        this.i1.setPadding(0, q(2.0f), 0, 0);
        this.N0.addView(this.i1);
        a20 a20Var = new a20(galleryActivity);
        this.h1 = a20Var;
        a20Var.k = new q10(this);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, q(42.0f));
        layoutParams7.setMargins(q(16.0f), q(2.0f), q(16.0f), q(8.0f));
        this.N0.addView(this.h1, layoutParams7);
        LinearLayout linearLayout13 = new LinearLayout(galleryActivity);
        this.S0 = linearLayout13;
        linearLayout13.setOrientation(1);
        this.S0.setGravity(1);
        this.S0.setVisibility(8);
        TextView textView7 = new TextView(galleryActivity);
        this.g1 = textView7;
        textView7.setText("0:00");
        this.g1.setTextSize(10.5f);
        this.g1.setTypeface(ad0.m(600));
        this.g1.setGravity(17);
        this.g1.setPadding(0, 0, 0, q(4.0f));
        this.g1.setVisibility(8);
        this.S0.addView(this.g1);
        LinearLayout linearLayout14 = new LinearLayout(galleryActivity);
        linearLayout14.setOrientation(0);
        linearLayout14.setGravity(16);
        linearLayout14.setPadding(q(16.0f), q(2.0f), q(16.0f), q(20.0f));
        this.Z0 = new FrameLayout(galleryActivity);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(q(10.0f));
        gradientDrawable3.setColor(-4933956);
        this.Z0.setBackground(gradientDrawable3);
        x10 x10Var10 = new x10(galleryActivity, 28);
        this.d1 = x10Var10;
        this.Z0.addView(x10Var10, new FrameLayout.LayoutParams(q(18.0f), q(18.0f), 17));
        k(this.Z0, new o00(this, 17));
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(q(44.0f), q(44.0f));
        layoutParams8.rightMargin = q(6.0f);
        linearLayout14.addView(this.Z0, layoutParams8);
        b20 b20Var = new b20(galleryActivity);
        this.e1 = b20Var;
        b20Var.j = new q10(this);
        linearLayout14.addView(b20Var, new LinearLayout.LayoutParams(0, q(44.0f), 1.0f));
        this.S0.addView(linearLayout14, new LinearLayout.LayoutParams(-1, -2));
        this.N0.addView(this.S0, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout15 = new LinearLayout(galleryActivity);
        this.T0 = linearLayout15;
        linearLayout15.setOrientation(1);
        this.T0.setGravity(8388611);
        this.T0.setClipChildren(false);
        this.T0.setClipToPadding(false);
        this.T0.setPadding(q(16.0f), q(2.0f), q(16.0f), q(18.0f));
        this.T0.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(galleryActivity);
        this.a1 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.a1.setClipToPadding(false);
        this.a1.setVisibility(4);
        LinearLayout linearLayout16 = new LinearLayout(galleryActivity);
        linearLayout16.setOrientation(1);
        linearLayout16.setGravity(1);
        TextView textView8 = new TextView(galleryActivity);
        this.b1 = textView8;
        textView8.setText(m20.e("Make Key Photo"));
        this.b1.setTextSize(14.0f);
        this.b1.setTypeface(ad0.m(600));
        this.b1.setTextColor(-15460837);
        this.b1.setSingleLine(true);
        this.b1.setMinWidth(0);
        GradientDrawable gradientDrawableJ = z1.j(this.b1, q(16.0f), q(8.0f), q(16.0f), q(8.0f));
        gradientDrawableJ.setCornerRadius(q(14.0f));
        gradientDrawableJ.setColor(-168429832);
        this.b1.setBackground(gradientDrawableJ);
        this.b1.setElevation(r(6.0f));
        linearLayout16.addView(this.b1, new LinearLayout.LayoutParams(-2, -2));
        r10 r10Var = new r10(galleryActivity);
        this.c1 = r10Var;
        linearLayout16.addView(r10Var, new LinearLayout.LayoutParams(q(14.0f), q(7.0f)));
        this.a1.addView(linearLayout16, new FrameLayout.LayoutParams(-2, -2));
        k(this.a1, new o00(this, 18));
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.bottomMargin = q(2.0f);
        this.T0.addView(this.a1, layoutParams9);
        y10 y10Var = new y10(galleryActivity);
        this.f1 = y10Var;
        y10Var.n = new q10(this);
        this.T0.addView(y10Var, new LinearLayout.LayoutParams(-1, q(52.0f)));
        this.N0.addView(this.T0, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout17 = new LinearLayout(galleryActivity);
        this.U0 = linearLayout17;
        linearLayout17.setOrientation(1);
        this.U0.setPadding(0, q(2.0f), 0, q(8.0f));
        this.U0.setVisibility(8);
        HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(galleryActivity);
        this.V0 = horizontalScrollView2;
        horizontalScrollView2.setHorizontalScrollBarEnabled(false);
        this.V0.setOverScrollMode(2);
        LinearLayout linearLayout18 = new LinearLayout(galleryActivity);
        this.W0 = linearLayout18;
        linearLayout18.setOrientation(0);
        this.W0.setPadding(q(14.0f), q(2.0f), q(14.0f), q(6.0f));
        this.V0.addView(this.W0, new FrameLayout.LayoutParams(-2, -2));
        this.U0.addView(this.V0, new LinearLayout.LayoutParams(-1, -2));
        ScrollView scrollView = new ScrollView(galleryActivity);
        this.Y0 = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.Y0.setOverScrollMode(2);
        LinearLayout linearLayout19 = new LinearLayout(galleryActivity);
        this.X0 = linearLayout19;
        linearLayout19.setOrientation(1);
        this.X0.setPadding(q(16.0f), q(2.0f), q(16.0f), q(4.0f));
        this.Y0.addView(this.X0, new FrameLayout.LayoutParams(-1, -2));
        this.U0.addView(this.Y0, new LinearLayout.LayoutParams(-1, q(100.0f)));
        this.N0.addView(this.U0, new LinearLayout.LayoutParams(-1, -2));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel9 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.j1 = liquidGlass$LiquidGlassPanel9;
        liquidGlass$LiquidGlassPanel9.setPill(true);
        LinearLayout linearLayout20 = new LinearLayout(galleryActivity);
        linearLayout20.setOrientation(0);
        linearLayout20.setGravity(17);
        linearLayout20.setPadding(q(6.0f), q(5.0f), q(6.0f), q(5.0f));
        int[] iArr2 = {4, 3, 0, 1, 2, 5};
        String[] strArr = {m20.e("Adjust"), m20.e("Filters"), m20.e("Crop"), m20.e("Video"), m20.e("Live"), m20.e("Mark")};
        int[] iArr3 = {8, 9, 10, 25, 30, 31};
        int i6 = 0;
        for (int i7 = 6; i6 < i7; i7 = 6) {
            int i8 = iArr2[i6];
            LinearLayout linearLayout21 = new LinearLayout(galleryActivity);
            linearLayout21.setOrientation(1);
            linearLayout21.setGravity(17);
            linearLayout21.setPadding(q(f), q(f), q(f), q(f));
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            gradientDrawable4.setCornerRadius(q(25.0f));
            gradientDrawable4.setColor(i2);
            linearLayout21.setBackground(gradientDrawable4);
            View view2 = new View(galleryActivity);
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            gradientDrawable5.setShape(1);
            gradientDrawable5.setColor(-2051072);
            view2.setBackground(gradientDrawable5);
            view2.setVisibility(4);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(q(f), q(f));
            layoutParams10.bottomMargin = q(2.0f);
            linearLayout21.addView(view2, layoutParams10);
            x10 x10Var11 = new x10(galleryActivity, iArr3[i8]);
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(q(20.0f), q(20.0f));
            layoutParams11.gravity = 1;
            layoutParams11.bottomMargin = q(2.0f);
            linearLayout21.addView(x10Var11, layoutParams11);
            TextView textView9 = new TextView(galleryActivity);
            textView9.setText(strArr[i8]);
            textView9.setTextSize(10.0f);
            textView9.setTypeface(ad0.m(600));
            textView9.setGravity(17);
            textView9.setIncludeFontPadding(false);
            textView9.setSingleLine(true);
            textView9.setMaxLines(1);
            textView9.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout21.addView(textView9, new LinearLayout.LayoutParams(-1, -2));
            k(linearLayout21, new p00(this, i8, 3));
            this.k1[i8] = linearLayout21;
            this.l1[i8] = x10Var11;
            this.m1[i8] = textView9;
            this.n1[i8] = view2;
            linearLayout20.addView(linearLayout21, new LinearLayout.LayoutParams(q(70.0f), -1));
            i6++;
            f = 4.0f;
            i2 = 0;
        }
        this.k1[3].setVisibility(8);
        this.k1[4].setVisibility(8);
        this.k1[5].setVisibility(8);
        this.j1.addView(linearLayout20, new FrameLayout.LayoutParams(-2, -1));
        this.N0.addView(this.j1, new LinearLayout.LayoutParams(-2, q(60.0f)));
        final int i9 = 1;
        this.N0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: v00
            public final /* synthetic */ c20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                switch (i9) {
                    case 0:
                        c20 c20Var = this.b;
                        c20Var.getClass();
                        if (i12 - i10 != i16 - i14 || i13 - i11 != i17 - i15) {
                            c20Var.b0();
                        }
                        break;
                    case 1:
                        int i18 = i13 - i11;
                        int i19 = i17 - i15;
                        c20 c20Var2 = this.b;
                        if (i18 == i19) {
                            c20Var2.getClass();
                        } else {
                            c20Var2.Q();
                        }
                        break;
                    default:
                        int i110 = i13 - i11;
                        int i111 = i17 - i15;
                        c20 c20Var3 = this.b;
                        if (i110 == i111) {
                            c20Var3.getClass();
                        } else {
                            c20Var3.Q();
                        }
                        break;
                }
            }
        });
        final int i10 = 2;
        this.n0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: v00
            public final /* synthetic */ c20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                switch (i10) {
                    case 0:
                        c20 c20Var = this.b;
                        c20Var.getClass();
                        if (i13 - i11 != i17 - i15 || i14 - i12 != i18 - i16) {
                            c20Var.b0();
                        }
                        break;
                    case 1:
                        int i19 = i14 - i12;
                        int i110 = i18 - i16;
                        c20 c20Var2 = this.b;
                        if (i19 == i110) {
                            c20Var2.getClass();
                        } else {
                            c20Var2.Q();
                        }
                        break;
                    default:
                        int i111 = i14 - i12;
                        int i112 = i18 - i16;
                        c20 c20Var3 = this.b;
                        if (i111 == i112) {
                            c20Var3.getClass();
                        } else {
                            c20Var3.Q();
                        }
                        break;
                }
            }
        });
        addView(this.N0, new FrameLayout.LayoutParams(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(galleryActivity);
        this.o1 = frameLayout3;
        frameLayout3.setBackgroundColor(0);
        this.o1.setVisibility(8);
        this.o1.setClickable(true);
        this.o1.setOnClickListener(new gc(2, this));
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel10 = new LiquidGlass$LiquidGlassPanel(galleryActivity, jc0Var);
        this.p1 = liquidGlass$LiquidGlassPanel10;
        liquidGlass$LiquidGlassPanel10.setCornerRadiusDp(26.0f);
        this.p1.setClickable(true);
        ScrollView scrollView2 = new ScrollView(galleryActivity);
        scrollView2.setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout22 = new LinearLayout(galleryActivity);
        this.q1 = linearLayout22;
        linearLayout22.setOrientation(1);
        this.q1.setPadding(0, q(8.0f), 0, q(8.0f));
        scrollView2.addView(this.q1, new FrameLayout.LayoutParams(-1, -2));
        this.p1.addView(scrollView2, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(q(248.0f), -2, 8388661);
        layoutParams12.topMargin = q(52.0f) + this.j;
        layoutParams12.rightMargin = q(16.0f);
        layoutParams12.bottomMargin = q(16.0f);
        this.o1.addView(this.p1, layoutParams12);
        addView(this.o1, new FrameLayout.LayoutParams(-1, -1));
    }

    public static Bitmap G(Bitmap bitmap, v10 v10Var, ArrayList arrayList, vg1 vg1Var) {
        Bitmap bitmap2;
        try {
            Matrix matrix = new Matrix();
            if (v10Var.i) {
                matrix.postScale(-1.0f, 1.0f, bitmap.getWidth() * 0.5f, bitmap.getHeight() * 0.5f);
            }
            int i = v10Var.h;
            if (i != 0) {
                matrix.postRotate(i * 90.0f, bitmap.getWidth() * 0.5f, bitmap.getHeight() * 0.5f);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            int width = bitmapCreateBitmap.getWidth();
            int height = bitmapCreateBitmap.getHeight();
            float f = width;
            int iMax = Math.max(0, Math.min(width - 2, Math.round(v10Var.m * f)));
            float f2 = height;
            int iMax2 = Math.max(0, Math.min(height - 2, Math.round(v10Var.n * f2)));
            int iMax3 = Math.max(2, Math.min(width - iMax, Math.round((v10Var.o - v10Var.m) * f)));
            int iMax4 = Math.max(2, Math.min(height - iMax2, Math.round((v10Var.p - v10Var.n) * f2)));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMax3, iMax4, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint(3);
            paint.setColorFilter(new ColorMatrixColorFilter(l(v10Var)));
            canvas.save();
            canvas.translate(-iMax, -iMax2);
            int i2 = iMax2;
            int i3 = 2;
            g(canvas, f, f2, v10Var.j, v10Var.k, v10Var.l);
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
            canvas.restore();
            if (!arrayList.isEmpty()) {
                Paint paint2 = new Paint(1);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStrokeJoin(Paint.Join.ROUND);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    z10 z10Var = (z10) it.next();
                    if (z10Var.c.size() >= i3) {
                        paint2.setColor(z10Var.a);
                        paint2.setStrokeWidth(Math.max(3.0f, z10Var.b * Math.min(iMax3, iMax4)));
                        Path path = new Path();
                        ArrayList arrayList2 = z10Var.c;
                        PointF pointF = (PointF) arrayList2.get(0);
                        float f3 = iMax;
                        int i4 = i2;
                        float f4 = i4;
                        path.moveTo((pointF.x * f) - f3, (pointF.y * f2) - f4);
                        int i5 = 1;
                        while (i5 < arrayList2.size()) {
                            PointF pointF2 = (PointF) arrayList2.get(i5);
                            path.lineTo((pointF2.x * f) - f3, (pointF2.y * f2) - f4);
                            i5++;
                            iMax3 = iMax3;
                        }
                        canvas.drawPath(path, paint2);
                        i2 = i4;
                        iMax3 = iMax3;
                        i3 = 2;
                    }
                }
            }
            if (bitmapCreateBitmap != bitmap) {
                bitmapCreateBitmap.recycle();
            }
            if (vg1Var == null) {
                bitmap2 = bitmapCreateBitmap2;
            } else if (vg1Var.a()) {
                bitmap2 = bitmapCreateBitmap2;
                Bitmap bitmapA = wg1.a(bitmap2, vg1Var);
                if (bitmapA != null && bitmapA != bitmap2) {
                    bitmap2.recycle();
                    return bitmapA;
                }
            } else {
                bitmap2 = bitmapCreateBitmap2;
                wg1.i(bitmap2, vg1Var);
            }
            return bitmap2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void g(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (Math.abs(f3) >= 0.05f || Math.abs(f4) >= 0.05f || Math.abs(f5) >= 0.05f) {
            float f6 = f * 0.5f;
            float f7 = f2 * 0.5f;
            float fAbs = ((Math.abs(f5) + Math.abs(f4)) * 0.008f) + (Math.abs(f3) * 0.012f) + 1.0f;
            Camera camera = new Camera();
            camera.save();
            camera.rotateX(f4);
            camera.rotateY(f5);
            Matrix matrix = new Matrix();
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f6, -f7);
            matrix.postTranslate(f6, f7);
            matrix.postRotate(f3, f6, f7);
            matrix.postScale(fAbs, fAbs, f6, f7);
            canvas.concat(matrix);
        }
    }

    public static void k(View view, Runnable runnable) {
        view.setClickable(true);
        view.setOnTouchListener(new u10(runnable));
    }

    public static ColorMatrix l(v10 v10Var) {
        float f;
        ColorMatrix colorMatrix = new ColorMatrix();
        if (v10Var.f != 0) {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            float f2 = v10Var.g;
            switch (v10Var.f) {
                case 1:
                    colorMatrix2.setSaturation((f2 * 0.45f) + 1.0f);
                    break;
                case 2:
                    colorMatrix2.setScale((0.14f * f2) + 1.0f, (0.04f * f2) + 1.0f, 1.0f - (f2 * 0.12f), 1.0f);
                    break;
                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                    colorMatrix2.setScale(1.0f - (0.1f * f2), (0.02f * f2) + 1.0f, (f2 * 0.15f) + 1.0f, 1.0f);
                    break;
                case 4:
                    colorMatrix2.setSaturation(1.0f - f2);
                    break;
                case 5:
                    colorMatrix2.setSaturation(1.0f - f2);
                    ColorMatrix colorMatrix3 = new ColorMatrix();
                    float f3 = (0.35f * f2) + 1.0f;
                    float f4 = f2 * (-40.0f);
                    colorMatrix3.set(new float[]{f3, 0.0f, 0.0f, 0.0f, f4, 0.0f, f3, 0.0f, 0.0f, f4, 0.0f, 0.0f, f3, 0.0f, f4, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    colorMatrix2.postConcat(colorMatrix3);
                    break;
                case 6:
                    colorMatrix2.setSaturation(1.0f - (0.25f * f2));
                    ColorMatrix colorMatrix4 = new ColorMatrix();
                    float f5 = (0.28f * f2) + 1.0f;
                    float f6 = f2 * (-22.0f);
                    colorMatrix4.set(new float[]{f5, 0.0f, 0.0f, 0.0f, f6, 0.0f, f5, 0.0f, 0.0f, f6, 0.0f, 0.0f, f5, 0.0f, f6, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                    colorMatrix2.postConcat(colorMatrix4);
                    break;
            }
            colorMatrix.postConcat(colorMatrix2);
        }
        if (Math.abs(v10Var.c) > 0.01f) {
            ColorMatrix colorMatrix5 = new ColorMatrix();
            f = 1.0f;
            colorMatrix5.setSaturation(Math.max(0.0f, v10Var.c + 1.0f));
            colorMatrix.postConcat(colorMatrix5);
        } else {
            f = 1.0f;
        }
        float f7 = (v10Var.b * 0.65f) + f;
        float fMax = Math.max(0.2f, ((v10Var.d * 0.55f) + f) * f7);
        float fA = z1.a(f, f7, 128.0f, v10Var.a * 90.0f);
        float f8 = v10Var.e;
        colorMatrix.postConcat(new ColorMatrix(new float[]{(((f8 * 0.18f) + f) - (v10Var.q ? 0.06f : 0.0f)) * fMax, 0.0f, 0.0f, 0.0f, fA, 0.0f, fMax, 0.0f, 0.0f, fA, 0.0f, 0.0f, (f - (f8 * 0.18f)) * fMax, 0.0f, fA, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        return colorMatrix;
    }

    public static int p() {
        int iGlCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(iGlCreateShader, "attribute vec2 aPos;\nattribute vec2 aTex;\nuniform mat4 uMvp;\nuniform mat4 uStMat;\nvarying vec2 vTex;\nvoid main() {\n  gl_Position = uMvp * vec4(aPos, 0.0, 1.0);\n  vTex = (uStMat * vec4(aTex, 0.0, 1.0)).xy;\n}\n");
        GLES20.glCompileShader(iGlCreateShader);
        int iGlCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(iGlCreateShader2, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTex;\nuniform mat4 uCMat;\nuniform vec4 uCOff;\nvarying vec2 vTex;\nvoid main() {\n  vec4 col = texture2D(sTex, vTex);\n  gl_FragColor = clamp(uCMat * col + uCOff, 0.0, 1.0);\n}\n");
        GLES20.glCompileShader(iGlCreateShader2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
        GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glDeleteShader(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader2);
        return iGlCreateProgram;
    }

    public static Bitmap s(File file, long j) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(Math.max(0L, j) * 1000, 3);
                if (frameAtTime == null) {
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime(Math.max(0L, j) * 1000, 2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
                return frameAtTime;
            } catch (Throwable unused2) {
                mediaMetadataRetriever.release();
                return null;
            }
        } catch (Exception unused3) {
            return null;
        }
    }

    public static String t(long j) {
        long jMax = Math.max(0L, j / 1000);
        return String.format(Locale.US, "%d:%02d", Long.valueOf(jMax / 60), Long.valueOf(jMax % 60));
    }

    public static byte[] y(File file) {
        if (file != null && file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.max(4096L, file.length()));
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                fileInputStream.close();
                                return byteArray;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                            try {
                                fileInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    fileInputStream.close();
                    throw th4;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final void A() {
        this.q1.removeAllViews();
        boolean zU = u();
        boolean z = wq.f != null;
        c(16, m20.e("Copy Edits"), zU, false, null, new o00(this, 0));
        c(17, m20.e("Paste Edits"), z, false, null, new o00(this, 1));
        c(18, m20.e("Save as Duplicate"), zU || this.o != null || this.A, false, null, new o00(this, 2));
        b();
        c(19, m20.e("Appearance"), true, false, m20.e(this.i ? "Dark ›" : "Light ›"), new o00(this, 3));
        if (!this.A) {
            c(20, m20.e("Markup"), true, this.w, null, new o00(this, 4));
        }
        c(21, m20.e("Edit di Editor Pihak Ke-3"), true, false, "↗", new o00(this, 5));
        b();
        c(3, m20.e("Undo"), !this.q.b.isEmpty(), false, null, new o00(this, 6));
        c(22, m20.e("Redo"), !this.q.c.isEmpty(), false, null, new o00(this, 7));
        b();
        String strE = m20.e("Lock Aspect Ratio");
        boolean z2 = this.v;
        c(23, strE, true, z2, z2 ? m20.e("On") : null, new o00(this, 8));
        if (this.A) {
            return;
        }
        String strE2 = m20.e("Red-Eye");
        boolean z3 = this.p.q;
        c(24, strE2, true, z3, z3 ? m20.e("On") : null, new o00(this, 9));
    }

    public final void B() {
        int i;
        int i2;
        Bitmap bitmap;
        this.O0.removeAllViews();
        this.Q0.removeAllViews();
        boolean z = this.A;
        boolean z2 = z && this.s == 3;
        boolean z3 = !z && this.B && this.s == 4;
        boolean z4 = !z && this.s == 5;
        if (this.B && !z3 && (bitmap = this.o) != null && !bitmap.isRecycled() && this.m0 != null) {
            this.F = this.p.v;
            a0(0.0f, false);
            this.m0.a(this.o);
            Bitmap bitmap2 = this.I;
            if (bitmap2 != null && bitmap2 != this.o && bitmap2 != this.H && !bitmap2.isRecycled()) {
                this.I.recycle();
            }
            this.I = null;
            this.K++;
            y10 y10Var = this.f1;
            if (y10Var != null) {
                y10Var.d(this.p.v);
            }
            if (this.p.w) {
                J();
            }
        }
        LinearLayout linearLayout = this.p0;
        if (linearLayout != null) {
            linearLayout.setVisibility(z2 ? 0 : 8);
        }
        LinearLayout linearLayout2 = this.q0;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(z3 ? 0 : 8);
        }
        LinearLayout linearLayout3 = this.o0;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility((z2 || z3) ? 8 : 0);
        }
        LinearLayout linearLayout4 = this.S0;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(z2 ? 0 : 8);
        }
        LinearLayout linearLayout5 = this.T0;
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(z3 ? 0 : 8);
        }
        LinearLayout linearLayout6 = this.U0;
        if (linearLayout6 != null) {
            linearLayout6.setVisibility(z4 ? 0 : 8);
        }
        if (z2 || z3) {
            this.O0.setVisibility(8);
            this.P0.setVisibility(8);
            a20 a20Var = this.h1;
            if (a20Var != null) {
                a20Var.setVisibility(8);
            }
            TextView textView = this.i1;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (z4) {
            this.O0.setVisibility(8);
            this.P0.setVisibility(8);
            a20 a20Var2 = this.h1;
            if (a20Var2 != null) {
                a20Var2.setVisibility(8);
            }
            TextView textView2 = this.i1;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            C();
            return;
        }
        a20 a20Var3 = this.h1;
        if (a20Var3 != null) {
            a20Var3.setVisibility(0);
        }
        TextView textView3 = this.i1;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        if (this.s != 1) {
            this.P0.setVisibility(8);
            this.O0.setVisibility(0);
            if (this.s == 0) {
                int[] iArr = {11, 12, 13, 14, 15};
                int i3 = 0;
                while (i3 < 5) {
                    a(iArr[i3], this.t == i3, new p00(this, i3, 1));
                    i3++;
                }
                return;
            }
            if (this.A) {
                this.u = 0;
                v10 v10Var = this.p;
                v10Var.k = 0.0f;
                v10Var.l = 0.0f;
                a(5, true, new o00(this, 10));
                return;
            }
            int[] iArr2 = {5, 6, 7};
            int i4 = 0;
            while (i4 < 3) {
                a(iArr2[i4], this.u == i4, new p00(this, i4, 2));
                i4++;
            }
            return;
        }
        this.O0.setVisibility(8);
        this.P0.setVisibility(0);
        String[] strArr = {m20.e("Original"), m20.e("Vivid"), m20.e("Warm"), m20.e("Cool"), m20.e("Mono"), m20.e("Noir"), m20.e("Dramatic")};
        int i5 = 0;
        while (i5 < 7) {
            boolean z5 = this.p.f == i5;
            TextView textView4 = new TextView(this.d);
            textView4.setText(strArr[i5]);
            textView4.setTextSize(12.5f);
            textView4.setTypeface(ad0.m(z5 ? 700 : 500));
            if (z5) {
                i = -1;
            } else {
                i = this.i ? -520093697 : -14934492;
            }
            textView4.setTextColor(i);
            GradientDrawable gradientDrawableJ = z1.j(textView4, q(14.0f), q(8.0f), q(14.0f), q(8.0f));
            gradientDrawableJ.setCornerRadius(q(18.0f));
            if (z5) {
                i2 = this.l;
            } else {
                i2 = this.i ? 872415231 : 369098752;
            }
            gradientDrawableJ.setColor(i2);
            textView4.setBackground(gradientDrawableJ);
            k(textView4, new p00(this, i5, 0));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = q(8.0f);
            this.Q0.addView(textView4, layoutParams);
            i5++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        String strP;
        int i;
        String str;
        int i2 = 16;
        int i3 = 11;
        LinearLayout linearLayout = this.X0;
        int i4 = 1;
        ViewGroup viewGroup = this.W0;
        if (viewGroup == null || linearLayout == null) {
            return;
        }
        viewGroup.removeAllViews();
        linearLayout.removeAllViews();
        boolean z = this.i;
        int i5 = z ? -657670 : -15460837;
        int i6 = z ? -1711276033 : -9736069;
        v10 v10Var = this.p;
        if (!v10Var.y || (str = v10Var.z) == null || str.trim().isEmpty()) {
            strP = this.M;
            if (strP == null) {
                strP = wg1.p();
            }
        } else {
            strP = this.p.z.trim();
        }
        String str2 = strP;
        int iQ = q(82.0f);
        int iQ2 = q(52.0f);
        GalleryActivity galleryActivity = this.d;
        LinearLayout linearLayout2 = new LinearLayout(galleryActivity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.addView(new s10(this, galleryActivity, i6), new LinearLayout.LayoutParams(iQ, iQ2));
        TextView textView = new TextView(galleryActivity);
        textView.setText(m20.e("Off"));
        textView.setTextSize(10.0f);
        textView.setTypeface(ad0.m(!this.p.w ? 700 : 500));
        textView.setTextColor(!this.p.w ? this.l : i6);
        textView.setPadding(0, q(3.0f), 0, 0);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        k(linearLayout2, new o00(this, i3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = q(8.0f);
        viewGroup.addView(linearLayout2, layoutParams);
        int[] iArr = {3, 4, 14, 5, 6, 7, 8, 15, 9, 10, 11, 12, 13, 0, 1, 2};
        int i7 = 0;
        while (i7 < i2) {
            int i8 = iArr[i7];
            v10 v10Var2 = this.p;
            int i9 = (v10Var2.w && v10Var2.x == i8) ? i4 : 0;
            LinearLayout linearLayout3 = new LinearLayout(galleryActivity);
            linearLayout3.setOrientation(i4);
            linearLayout3.setGravity(i4);
            int i10 = i7;
            int i11 = iQ2;
            int i12 = iQ;
            int i13 = i6;
            ViewGroup viewGroup2 = viewGroup;
            linearLayout3.addView(new t10(this, this.d, i8, str2, (boolean) i9), new LinearLayout.LayoutParams(i12, i11));
            TextView textView2 = new TextView(galleryActivity);
            textView2.setText(wg1.t(i8));
            textView2.setTextColor(i9 != 0 ? this.l : i13);
            textView2.setTextSize(10.0f);
            textView2.setTypeface(ad0.m(i9 != 0 ? 700 : 500));
            textView2.setSingleLine(true);
            textView2.setPadding(0, q(3.0f), 0, 0);
            linearLayout3.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
            k(linearLayout3, new ao(this, linearLayout3, i8, 1));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.rightMargin = q(8.0f);
            viewGroup2.addView(linearLayout3, layoutParams2);
            viewGroup = viewGroup2;
            iQ = i12;
            i6 = i13;
            i2 = 16;
            iQ2 = i11;
            i4 = 1;
            i7 = i10 + 1;
        }
        int i14 = i6;
        if (this.p.w) {
            LinearLayout linearLayout4 = new LinearLayout(galleryActivity);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(16);
            linearLayout4.setPadding(0, q(4.0f), 0, q(4.0f));
            TextView textView3 = new TextView(galleryActivity);
            textView3.setText(m20.e("Device Name"));
            textView3.setTextSize(11.5f);
            textView3.setTypeface(ad0.m(600));
            textView3.setTextColor(i14);
            linearLayout4.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            String[] strArr = {m20.e("Auto"), m20.e("Custom")};
            int i15 = 0;
            while (i15 < 2) {
                boolean z2 = i15 == 1;
                boolean z3 = this.p.y == z2;
                TextView textView4 = new TextView(galleryActivity);
                textView4.setText(strArr[i15]);
                textView4.setTextSize(11.5f);
                textView4.setTypeface(ad0.m(z3 ? 700 : 500));
                textView4.setTextColor(z3 ? -1 : i5);
                GradientDrawable gradientDrawableJ = z1.j(textView4, q(12.0f), q(5.0f), q(12.0f), q(5.0f));
                gradientDrawableJ.setCornerRadius(q(14.0f));
                if (z3) {
                    i = this.l;
                } else {
                    i = this.i ? 754974719 : 369098752;
                }
                gradientDrawableJ.setColor(i);
                textView4.setBackground(gradientDrawableJ);
                k(textView4, new q00(this, z2, 0));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.leftMargin = q(6.0f);
                linearLayout4.addView(textView4, layoutParams3);
                i15++;
            }
            TextView textView5 = new TextView(galleryActivity);
            textView5.setText(m20.e("Reset"));
            textView5.setTextSize(11.5f);
            textView5.setTypeface(ad0.m(600));
            textView5.setTextColor(i14);
            textView5.setPadding(q(10.0f), q(5.0f), q(10.0f), q(5.0f));
            k(textView5, new o00(this, 12));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.leftMargin = q(4.0f);
            linearLayout4.addView(textView5, layoutParams4);
            linearLayout.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
            if (this.p.y) {
                String strE = m20.e("Device Name");
                String str3 = this.p.z;
                String strP2 = this.M;
                if (strP2 == null) {
                    strP2 = wg1.p();
                }
                final int i16 = 0;
                e(strE, str3, strP2, new Consumer(this) { // from class: r00
                    public final /* synthetic */ c20 b;

                    {
                        this.b = this;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        String str4 = (String) obj;
                        switch (i16) {
                            case 0:
                                c20 c20Var = this.b;
                                c20Var.x();
                                c20Var.p.z = str4;
                                c20Var.v();
                                c20Var.C();
                                break;
                            default:
                                c20 c20Var2 = this.b;
                                c20Var2.x();
                                v10 v10Var3 = c20Var2.p;
                                if (str4.isEmpty()) {
                                    str4 = "Indonesia";
                                }
                                v10Var3.A = str4;
                                c20Var2.v();
                                c20Var2.C();
                                break;
                        }
                    }
                });
            }
            int i17 = this.p.x;
            SimpleDateFormat simpleDateFormat = wg1.a;
            if (i17 == 7 || i17 == 8 || i17 == 15) {
                final int i18 = 1;
                e(m20.e("Location"), this.p.A, "Indonesia", new Consumer(this) { // from class: r00
                    public final /* synthetic */ c20 b;

                    {
                        this.b = this;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        String str4 = (String) obj;
                        switch (i18) {
                            case 0:
                                c20 c20Var = this.b;
                                c20Var.x();
                                c20Var.p.z = str4;
                                c20Var.v();
                                c20Var.C();
                                break;
                            default:
                                c20 c20Var2 = this.b;
                                c20Var2.x();
                                v10 v10Var3 = c20Var2.p;
                                if (str4.isEmpty()) {
                                    str4 = "Indonesia";
                                }
                                v10Var3.A = str4;
                                c20Var2.v();
                                c20Var2.C();
                                break;
                        }
                    }
                });
            }
            final int i19 = 0;
            d(m20.e("Size"), 60, 160, this.p.B, new IntConsumer(this) { // from class: s00
                public final /* synthetic */ c20 b;

                {
                    this.b = this;
                }

                @Override // java.util.function.IntConsumer
                public final void accept(int i20) {
                    switch (i19) {
                        case 0:
                            c20 c20Var = this.b;
                            c20Var.p.B = i20;
                            c20Var.v();
                            break;
                        case 1:
                            c20 c20Var2 = this.b;
                            c20Var2.p.C = i20;
                            c20Var2.v();
                            break;
                        default:
                            c20 c20Var3 = this.b;
                            c20Var3.p.D = i20;
                            c20Var3.v();
                            break;
                    }
                }
            });
            if (this.p.x == 0) {
                final int i20 = 1;
                d(m20.e("Width"), 50, 100, this.p.C, new IntConsumer(this) { // from class: s00
                    public final /* synthetic */ c20 b;

                    {
                        this.b = this;
                    }

                    @Override // java.util.function.IntConsumer
                    public final void accept(int i21) {
                        switch (i20) {
                            case 0:
                                c20 c20Var = this.b;
                                c20Var.p.B = i21;
                                c20Var.v();
                                break;
                            case 1:
                                c20 c20Var2 = this.b;
                                c20Var2.p.C = i21;
                                c20Var2.v();
                                break;
                            default:
                                c20 c20Var3 = this.b;
                                c20Var3.p.D = i21;
                                c20Var3.v();
                                break;
                        }
                    }
                });
                final int i21 = 2;
                d(m20.e("Corner Radius"), 0, 100, this.p.D, new IntConsumer(this) { // from class: s00
                    public final /* synthetic */ c20 b;

                    {
                        this.b = this;
                    }

                    @Override // java.util.function.IntConsumer
                    public final void accept(int i22) {
                        switch (i21) {
                            case 0:
                                c20 c20Var = this.b;
                                c20Var.p.B = i22;
                                c20Var.v();
                                break;
                            case 1:
                                c20 c20Var2 = this.b;
                                c20Var2.p.C = i22;
                                c20Var2.v();
                                break;
                            default:
                                c20 c20Var3 = this.b;
                                c20Var3.p.D = i22;
                                c20Var3.v();
                                break;
                        }
                    }
                });
            }
        }
    }

    public final void D() {
        jc0 jc0Var;
        if (!this.z || (jc0Var = this.e) == null || jc0Var.F == LiquidGlass$GlassMode.f) {
            return;
        }
        jc0Var.b(true);
        LiquidGlass$LiquidGlassPanel[] liquidGlass$LiquidGlassPanelArr = {this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.j1, this.p1};
        for (int i = 0; i < 10; i++) {
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = liquidGlass$LiquidGlassPanelArr[i];
            if (liquidGlass$LiquidGlassPanel != null) {
                liquidGlass$LiquidGlassPanel.invalidate();
            }
        }
        if (this.O0 != null) {
            for (int i2 = 0; i2 < this.O0.getChildCount(); i2++) {
                this.O0.getChildAt(i2).invalidate();
            }
        }
    }

    public final void E() {
        int i;
        int i2;
        int i3 = 0;
        while (i3 < 6) {
            LinearLayout[] linearLayoutArr = this.k1;
            LinearLayout linearLayout = linearLayoutArr[i3];
            if (linearLayout != null) {
                boolean z = i3 == this.s;
                if (z) {
                    i = this.i ? -1 : -15460837;
                } else {
                    i = this.i ? -1996488705 : -8749432;
                }
                if (linearLayout.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) linearLayoutArr[i3].getBackground();
                    if (z) {
                        i2 = this.i ? 754974719 : 369098752;
                    } else {
                        i2 = 0;
                    }
                    gradientDrawable.setColor(i2);
                }
                this.l1[i3].a(i);
                TextView[] textViewArr = this.m1;
                textViewArr[i3].setTextColor(i);
                textViewArr[i3].setTypeface(ad0.m(z ? 700 : 500));
                this.n1[i3].setVisibility(z ? 0 : 4);
            }
            i3++;
        }
    }

    public final void F() {
        this.g.removeCallbacks(this.r1);
        this.h0 = false;
        this.i0 = false;
        this.j0 = false;
        vz vzVar = this.f0;
        if (vzVar != null) {
            try {
                vzVar.d();
            } catch (Exception unused) {
            }
            this.f0 = null;
        }
        MediaPlayer mediaPlayer = this.e0;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Exception unused2) {
            }
            try {
                this.e0.release();
            } catch (Exception unused3) {
            }
            this.e0 = null;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.g0;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Exception unused4) {
            }
            this.g0 = null;
        }
        V();
    }

    public final void H(final boolean z) {
        File file;
        if (this.t1) {
            return;
        }
        Bitmap bitmap = this.o;
        if (bitmap == null || bitmap.isRecycled()) {
            c20 c20Var = this;
            c20Var.o(true);
            return;
        }
        if (!z && !u()) {
            o(true);
            return;
        }
        this.t1 = true;
        Toast.makeText(this.d, m20.e("Menyimpan hasil edit..."), 0).show();
        final v10 v10VarA = this.p.a();
        final ArrayList arrayList = new ArrayList(this.r);
        final Bitmap bitmap2 = this.o;
        final boolean z2 = this.B && v10VarA.u && (file = this.G) != null && file.exists();
        final Uri uri = this.m;
        final long j = this.C;
        final long j2 = this.D;
        final long j3 = this.E;
        final File file2 = this.G;
        final vg1 vg1VarM = m(v10VarA);
        this.f.execute(new Runnable() { // from class: y00
            /* JADX WARN: Code duplicated, block: B:101:0x0144 A[EXC_TOP_SPLITTER, PHI: r2 r16
  0x0144: PHI (r2v1 java.io.File) = (r2v2 java.io.File), (r2v6 java.io.File) binds: [B:83:0x014e, B:78:0x0142] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r16v1 android.net.Uri) = (r16v0 android.net.Uri), (r16v4 android.net.Uri) binds: [B:83:0x014e, B:78:0x0142] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:25:0x005c A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:4:0x001c, B:12:0x0038, B:14:0x0040, B:16:0x0046, B:25:0x005c, B:27:0x0062, B:33:0x0072, B:39:0x007f, B:42:0x0089, B:45:0x0090, B:48:0x0098, B:50:0x009e, B:52:0x00a3, B:55:0x00b9, B:59:0x00c1), top: B:99:0x001c }] */
            /* JADX WARN: Code duplicated, block: B:35:0x0077  */
            /* JADX WARN: Code duplicated, block: B:38:0x007d A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:39:0x007f A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #1 {all -> 0x004d, blocks: (B:4:0x001c, B:12:0x0038, B:14:0x0040, B:16:0x0046, B:25:0x005c, B:27:0x0062, B:33:0x0072, B:39:0x007f, B:42:0x0089, B:45:0x0090, B:48:0x0098, B:50:0x009e, B:52:0x00a3, B:55:0x00b9, B:59:0x00c1), top: B:99:0x001c }] */
            /* JADX WARN: Code duplicated, block: B:40:0x0086  */
            /* JADX WARN: Code duplicated, block: B:42:0x0089 A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:4:0x001c, B:12:0x0038, B:14:0x0040, B:16:0x0046, B:25:0x005c, B:27:0x0062, B:33:0x0072, B:39:0x007f, B:42:0x0089, B:45:0x0090, B:48:0x0098, B:50:0x009e, B:52:0x00a3, B:55:0x00b9, B:59:0x00c1), top: B:99:0x001c }] */
            /* JADX WARN: Code duplicated, block: B:44:0x008f  */
            /* JADX WARN: Code duplicated, block: B:47:0x0096 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:52:0x00a3 A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:4:0x001c, B:12:0x0038, B:14:0x0040, B:16:0x0046, B:25:0x005c, B:27:0x0062, B:33:0x0072, B:39:0x007f, B:42:0x0089, B:45:0x0090, B:48:0x0098, B:50:0x009e, B:52:0x00a3, B:55:0x00b9, B:59:0x00c1), top: B:99:0x001c }] */
            /* JADX WARN: Code duplicated, block: B:55:0x00b9 A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:4:0x001c, B:12:0x0038, B:14:0x0040, B:16:0x0046, B:25:0x005c, B:27:0x0062, B:33:0x0072, B:39:0x007f, B:42:0x0089, B:45:0x0090, B:48:0x0098, B:50:0x009e, B:52:0x00a3, B:55:0x00b9, B:59:0x00c1), top: B:99:0x001c }] */
            /* JADX WARN: Code duplicated, block: B:59:0x00c1 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #1 {all -> 0x004d, blocks: (B:4:0x001c, B:12:0x0038, B:14:0x0040, B:16:0x0046, B:25:0x005c, B:27:0x0062, B:33:0x0072, B:39:0x007f, B:42:0x0089, B:45:0x0090, B:48:0x0098, B:50:0x009e, B:52:0x00a3, B:55:0x00b9, B:59:0x00c1), top: B:99:0x001c }] */
            /* JADX WARN: Code duplicated, block: B:62:0x00f1 A[Catch: all -> 0x0148, TryCatch #0 {all -> 0x0148, blocks: (B:66:0x00fc, B:69:0x0104, B:71:0x0109, B:75:0x0122, B:60:0x00e1, B:62:0x00f1), top: B:97:0x00e1 }] */
            /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
            /* JADX WARN: Code duplicated, block: B:68:0x0102 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:73:0x011d  */
            /* JADX WARN: Code duplicated, block: B:74:0x0120  */
            /* JADX WARN: Code duplicated, block: B:77:0x013e  */
            /* JADX WARN: Instruction removed from duplicated block: B:59:0x00c1, please report this as an issue */
            @Override // java.lang.Runnable
            public final void run() {
                File file3;
                long j4;
                boolean z3;
                byte[] byteArray;
                File file4;
                byte[] bArr;
                byte[] bArrY;
                String str;
                Bitmap bitmapS;
                Bitmap bitmapG;
                Uri uri2;
                long j5 = j3;
                c20 c20Var2 = this.d;
                GalleryActivity galleryActivity = c20Var2.d;
                v10 v10Var = v10VarA;
                ArrayList arrayList2 = arrayList;
                boolean z4 = z2;
                Bitmap bitmap3 = bitmap2;
                vg1 vg1Var = vg1VarM;
                boolean z5 = z;
                Uri uriY = null;
                if (z4) {
                    try {
                        boolean z6 = Math.abs(v10Var.v - j5) > 60;
                        long j6 = j2;
                        if (j6 > 0) {
                            j4 = j6;
                            if (v10Var.s <= 120) {
                                long j7 = v10Var.t;
                                if (j7 <= 0 || j7 >= j4 - 120) {
                                }
                                if (!z6 || v10Var.b() || !arrayList2.isEmpty() || (uri2 = uri) == null) {
                                    byteArray = null;
                                } else {
                                    long j8 = j;
                                    if (j8 > 1024) {
                                        byteArray = c20Var2.z(uri2, j8);
                                    } else {
                                        byteArray = null;
                                    }
                                }
                                file4 = file2;
                                if (byteArray == null) {
                                    if (z6) {
                                        bitmapS = c20.s(file4, v10Var.v);
                                    } else {
                                        bitmapS = bitmap3;
                                    }
                                    if (bitmapS != null || bitmapS.isRecycled()) {
                                        bitmapS = bitmap3;
                                    }
                                    bitmapG = c20.G(bitmapS, v10Var, arrayList2, vg1Var);
                                    if (bitmapS != bitmap3 && bitmapS != bitmapG && !bitmapS.isRecycled()) {
                                        bitmapS.recycle();
                                    }
                                    if (bitmapG != null) {
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        bitmapG.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
                                        bitmapG.recycle();
                                        byteArray = byteArrayOutputStream.toByteArray();
                                    }
                                }
                                bArr = byteArray;
                                if (!z3 || v10Var.r) {
                                    file3 = new File(galleryActivity.getCacheDir(), "live_trim_" + System.currentTimeMillis() + ".mp4");
                                    try {
                                        if (c20Var2.Z(Uri.fromFile(file4), file3, v10Var, j4) || file3.length() <= 1024) {
                                            file4 = file4;
                                        } else {
                                            file4 = file3;
                                        }
                                    } catch (Throwable unused) {
                                        if (file3 != null && file3.exists()) {
                                            try {
                                                file3.delete();
                                            } catch (Exception unused2) {
                                            }
                                        }
                                    }
                                } else {
                                    file3 = null;
                                }
                                bArrY = c20.y(file4);
                                if (bArr != null && bArrY != null && bArrY.length > 1024) {
                                    byte[] bArrQ = fk0.q(bArr, bArrY, Math.max(0L, (v10Var.v - v10Var.s) * 1000));
                                    if (z5) {
                                        str = "DUP_MVIMG_";
                                    } else {
                                        str = "MVIMG_";
                                    }
                                    uriY = yh.y(galleryActivity, str + System.currentTimeMillis() + ".jpg", bArrQ);
                                }
                                if (file3 != null && file3.exists()) {
                                    file3.delete();
                                }
                            }
                            z3 = true;
                            if (z6) {
                                byteArray = null;
                            } else {
                                byteArray = null;
                            }
                            file4 = file2;
                            if (byteArray == null) {
                                if (z6) {
                                    bitmapS = c20.s(file4, v10Var.v);
                                } else {
                                    bitmapS = bitmap3;
                                }
                                if (bitmapS != null) {
                                    bitmapS = bitmap3;
                                } else {
                                    bitmapS = bitmap3;
                                }
                                bitmapG = c20.G(bitmapS, v10Var, arrayList2, vg1Var);
                                if (bitmapS != bitmap3) {
                                    bitmapS.recycle();
                                }
                                if (bitmapG != null) {
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    bitmapG.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream2);
                                    bitmapG.recycle();
                                    byteArray = byteArrayOutputStream2.toByteArray();
                                }
                            }
                            bArr = byteArray;
                            if (z3) {
                                file3 = new File(galleryActivity.getCacheDir(), "live_trim_" + System.currentTimeMillis() + ".mp4");
                                if (c20Var2.Z(Uri.fromFile(file4), file3, v10Var, j4)) {
                                    file4 = file4;
                                } else {
                                    file4 = file4;
                                }
                                bArrY = c20.y(file4);
                                if (bArr != null) {
                                    byte[] bArrQ2 = fk0.q(bArr, bArrY, Math.max(0L, (v10Var.v - v10Var.s) * 1000));
                                    if (z5) {
                                        str = "DUP_MVIMG_";
                                    } else {
                                        str = "MVIMG_";
                                    }
                                    uriY = yh.y(galleryActivity, str + System.currentTimeMillis() + ".jpg", bArrQ2);
                                }
                                if (file3 != null) {
                                    file3.delete();
                                }
                            } else {
                                file3 = new File(galleryActivity.getCacheDir(), "live_trim_" + System.currentTimeMillis() + ".mp4");
                                if (c20Var2.Z(Uri.fromFile(file4), file3, v10Var, j4)) {
                                    file4 = file4;
                                } else {
                                    file4 = file4;
                                }
                                bArrY = c20.y(file4);
                                if (bArr != null) {
                                    byte[] bArrQ3 = fk0.q(bArr, bArrY, Math.max(0L, (v10Var.v - v10Var.s) * 1000));
                                    if (z5) {
                                        str = "DUP_MVIMG_";
                                    } else {
                                        str = "MVIMG_";
                                    }
                                    uriY = yh.y(galleryActivity, str + System.currentTimeMillis() + ".jpg", bArrQ3);
                                }
                                if (file3 != null) {
                                    file3.delete();
                                }
                            }
                        } else {
                            j4 = j6;
                        }
                        z3 = false;
                        if (z6) {
                            byteArray = null;
                        } else {
                            byteArray = null;
                        }
                        file4 = file2;
                        if (byteArray == null) {
                            if (z6) {
                                bitmapS = c20.s(file4, v10Var.v);
                            } else {
                                bitmapS = bitmap3;
                            }
                            if (bitmapS != null) {
                                bitmapS = bitmap3;
                            } else {
                                bitmapS = bitmap3;
                            }
                            bitmapG = c20.G(bitmapS, v10Var, arrayList2, vg1Var);
                            if (bitmapS != bitmap3) {
                                bitmapS.recycle();
                            }
                            if (bitmapG != null) {
                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                bitmapG.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream3);
                                bitmapG.recycle();
                                byteArray = byteArrayOutputStream3.toByteArray();
                            }
                        }
                        bArr = byteArray;
                        if (z3) {
                            file3 = new File(galleryActivity.getCacheDir(), "live_trim_" + System.currentTimeMillis() + ".mp4");
                            if (c20Var2.Z(Uri.fromFile(file4), file3, v10Var, j4)) {
                                file4 = file4;
                            } else {
                                file4 = file4;
                            }
                            bArrY = c20.y(file4);
                            if (bArr != null) {
                                byte[] bArrQ4 = fk0.q(bArr, bArrY, Math.max(0L, (v10Var.v - v10Var.s) * 1000));
                                if (z5) {
                                    str = "DUP_MVIMG_";
                                } else {
                                    str = "MVIMG_";
                                }
                                uriY = yh.y(galleryActivity, str + System.currentTimeMillis() + ".jpg", bArrQ4);
                            }
                            if (file3 != null) {
                                file3.delete();
                            }
                        } else {
                            file3 = new File(galleryActivity.getCacheDir(), "live_trim_" + System.currentTimeMillis() + ".mp4");
                            if (c20Var2.Z(Uri.fromFile(file4), file3, v10Var, j4)) {
                                file4 = file4;
                            } else {
                                file4 = file4;
                            }
                            bArrY = c20.y(file4);
                            if (bArr != null) {
                                byte[] bArrQ5 = fk0.q(bArr, bArrY, Math.max(0L, (v10Var.v - v10Var.s) * 1000));
                                if (z5) {
                                    str = "DUP_MVIMG_";
                                } else {
                                    str = "MVIMG_";
                                }
                                uriY = yh.y(galleryActivity, str + System.currentTimeMillis() + ".jpg", bArrQ5);
                            }
                            if (file3 != null) {
                                file3.delete();
                            }
                        }
                    } catch (Throwable unused3) {
                        file3 = null;
                    }
                } else {
                    Bitmap bitmapG2 = c20.G(bitmap3, v10Var, arrayList2, vg1Var);
                    if (bitmapG2 != null) {
                        ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                        bitmapG2.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream4);
                        bitmapG2.recycle();
                        uriY = yh.y(galleryActivity, (z5 ? "DUP_" : "EDIT_") + System.currentTimeMillis() + ".jpg", byteArrayOutputStream4.toByteArray());
                    }
                }
                c20Var2.g.post(new qx(c20Var2, uriY, z4, 1));
            }
        });
    }

    public final void I(final boolean z) {
        if (this.t1) {
            return;
        }
        if (this.m == null) {
            o(true);
            return;
        }
        if (!z && !this.p.c(this.R)) {
            o(true);
            return;
        }
        this.t1 = true;
        if (this.i0) {
            X();
        }
        Toast.makeText(this.d, m20.e("Menyimpan video..."), 0).show();
        final v10 v10VarA = this.p.a();
        final Uri uri = this.m;
        final long j = this.R;
        this.f.execute(new Runnable() { // from class: u00
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                boolean zY;
                Uri uriW;
                v10 v10Var = v10VarA;
                c20 c20Var = this.d;
                c20Var.getClass();
                GalleryActivity galleryActivity = c20Var.d;
                File file = new File(galleryActivity.getCacheDir(), "smoothcam_vid_edit_" + System.currentTimeMillis() + ".mp4");
                try {
                    boolean zB = v10Var.b();
                    Uri uri2 = uri;
                    long j2 = j;
                    if (zB) {
                        zY = c20Var.Y(uri2, file, v10Var, j2);
                        if (!zY) {
                            zY = c20Var.Z(uri2, file, v10Var, j2);
                        }
                    } else {
                        zY = c20Var.Z(uri2, file, v10Var, j2);
                    }
                } catch (Exception unused) {
                    zY = false;
                }
                if (zY && file.exists() && file.length() > 4096) {
                    uriW = yh.w(galleryActivity, file, (z ? "DUP_VID_" : "EDIT_VID_") + System.currentTimeMillis() + ".mp4");
                } else {
                    if (file.exists()) {
                        try {
                            file.delete();
                        } catch (Exception unused2) {
                        }
                    }
                    uriW = null;
                }
                c20Var.g.post(new w1(14, c20Var, uriW));
            }
        });
    }

    public final void J() {
        Bitmap bitmap;
        if (this.A || this.m0 == null) {
            return;
        }
        final Bitmap bitmap2 = (!this.B || this.s != 4 || (bitmap = this.I) == null || bitmap.isRecycled()) ? this.o : this.I;
        if (!this.p.w || bitmap2 == null || bitmap2.isRecycled()) {
            w10 w10Var = this.m0;
            w10Var.f = null;
            w10Var.invalidate();
            return;
        }
        final int i = this.L + 1;
        this.L = i;
        final int i2 = this.b0;
        final v10 v10VarA = this.p.a();
        final ArrayList arrayList = new ArrayList(this.r);
        final vg1 vg1VarM = m(v10VarA);
        this.f.execute(new Runnable() { // from class: x00
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapCreateScaledBitmap;
                c20 c20Var = this.d;
                int i3 = i;
                int i4 = i2;
                Bitmap bitmap3 = bitmap2;
                v10 v10Var = v10VarA;
                ArrayList arrayList2 = arrayList;
                vg1 vg1Var = vg1VarM;
                if (i3 == c20Var.L && i4 == c20Var.b0 && !bitmap3.isRecycled()) {
                    int iMax = Math.max(bitmap3.getWidth(), bitmap3.getHeight());
                    if (iMax > 1080) {
                        float f = 1080.0f / iMax;
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap3, z1.e(bitmap3.getWidth(), f, 2), z1.e(bitmap3.getHeight(), f, 2), true);
                    } else {
                        bitmapCreateScaledBitmap = bitmap3;
                    }
                    Bitmap bitmapG = c20.G(bitmapCreateScaledBitmap, v10Var, arrayList2, vg1Var);
                    if (bitmapCreateScaledBitmap != bitmap3 && !bitmapCreateScaledBitmap.isRecycled()) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    if (bitmapG != null) {
                        c20Var.g.post(new i10(c20Var, i3, i4, bitmapG, 0));
                    }
                }
            }
        });
    }

    public final void K(long j) {
        File file = this.G;
        if (file == null || !file.exists()) {
            return;
        }
        int i = this.K + 1;
        this.K = i;
        int i2 = this.b0;
        v10 v10Var = this.p;
        boolean z = v10Var.w;
        v10 v10VarA = z ? v10Var.a() : null;
        this.f.execute(new t00(this, i, i2, file, j, z, z ? m(v10VarA) : null, v10VarA, z ? new ArrayList(this.r) : null));
    }

    public final void L(long j) {
        if (this.A) {
            long j2 = this.R;
            if (j2 > 0) {
                j = Math.min(j2, j);
            }
            long jMax = Math.max(0L, j);
            b20 b20Var = this.e1;
            if (b20Var != null) {
                long j3 = b20Var.e;
                b20Var.h = Math.max(0L, j3 > 0 ? Math.min(j3, jMax) : jMax);
                b20Var.invalidate();
            }
            vz vzVar = this.f0;
            Handler handler = this.g;
            if (vzVar != null && this.h0) {
                if (vzVar.a()) {
                    this.f0.e(jMax);
                    handler.postDelayed(new k10(this, 0), 60L);
                    return;
                } else {
                    v10 v10Var = this.p;
                    v10Var.s = Math.min(v10Var.s, jMax);
                    O(this.m, this.b0);
                    return;
                }
            }
            MediaPlayer mediaPlayer = this.e0;
            if (mediaPlayer != null && this.h0) {
                try {
                    mediaPlayer.seekTo(jMax, 3);
                    handler.postDelayed(new k10(this, 0), 60L);
                    return;
                } catch (Exception unused) {
                }
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.m == null || jUptimeMillis - this.k0 < 130) {
                return;
            }
            this.k0 = jUptimeMillis;
            this.f.execute(new g10(this, jMax, this.b0, 1));
        }
    }

    public final void M(int i, int i2) {
        this.j = i;
        this.k = i2;
        LinearLayout linearLayout = this.n0;
        if (linearLayout != null) {
            linearLayout.setPadding(q(16.0f), q(8.0f) + this.j, q(16.0f), q(6.0f));
        }
        LinearLayout linearLayout2 = this.N0;
        if (linearLayout2 != null) {
            linearLayout2.setPadding(0, q(6.0f), 0, q(12.0f) + this.k);
        }
        Q();
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.p1;
        if (liquidGlass$LiquidGlassPanel != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) liquidGlass$LiquidGlassPanel.getLayoutParams();
            layoutParams.topMargin = q(52.0f) + this.j;
            this.p1.setLayoutParams(layoutParams);
        }
    }

    public final void N(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        if (!z) {
            this.p1.animate().scaleX(0.38f).scaleY(0.38f).translationY(-q(8.0f)).alpha(0.0f).setDuration(ad0.a(240L)).setInterpolator(ad0.j).withEndAction(new k10(this, 1)).start();
            return;
        }
        A();
        this.o1.setVisibility(0);
        this.p1.setPivotX(q(224.0f));
        this.p1.setPivotY(0.0f);
        this.p1.setScaleX(0.32f);
        this.p1.setScaleY(0.32f);
        this.p1.setTranslationY(-q(12.0f));
        this.p1.setAlpha(0.0f);
        this.p1.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).alpha(1.0f).setDuration(ad0.a(420L)).setInterpolator(ad0.h).withEndAction(new k10(this, 0)).start();
    }

    public final void O(Uri uri, int i) {
        TextureView textureView;
        if (i == this.b0 && this.A && this.z && uri != null) {
            if (this.d0 == null && (textureView = this.c0) != null && textureView.isAvailable()) {
                this.d0 = new Surface(this.c0.getSurfaceTexture());
            }
            Surface surface = this.d0;
            if (surface == null) {
                this.g.postDelayed(new z00(this, i, uri), 60L);
                return;
            }
            v10 v10Var = this.p;
            vz vzVar = new vz(this.d, uri, surface, v10Var.r, v10Var.s, new f10(this, i), new p00(this, i, 4), new f10(this, i));
            this.f0 = vzVar;
            Thread thread = new Thread(new x1(12, vzVar), "SmoothCamCodecVideo");
            vzVar.w = thread;
            thread.start();
        }
    }

    public final void P(final Uri uri, final int i) {
        TextureView textureView;
        GalleryActivity galleryActivity = this.d;
        F();
        if (this.d0 == null && (textureView = this.c0) != null && textureView.isAvailable()) {
            this.d0 = new Surface(this.c0.getSurfaceTexture());
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(3).setUsage(1).build());
            mediaPlayer.setVideoScalingMode(1);
            try {
                mediaPlayer.setDataSource(galleryActivity, uri);
            } catch (Exception e) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = galleryActivity.getContentResolver().openFileDescriptor(uri, "r");
                this.g0 = parcelFileDescriptorOpenFileDescriptor;
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    throw e;
                }
                mediaPlayer.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            }
            Surface surface = this.d0;
            if (surface != null) {
                mediaPlayer.setSurface(surface);
            }
            float f = this.p.r ? 0.0f : 1.0f;
            mediaPlayer.setVolume(f, f);
            mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: a10
                /* JADX WARN: Code duplicated, block: B:26:0x0031  */
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i2, int i3) {
                    int i4;
                    int i5;
                    int i6;
                    c20 c20Var = this.a;
                    if (i != c20Var.b0 || !c20Var.A || i2 <= 0 || i3 <= 0) {
                        return;
                    }
                    int i7 = c20Var.V;
                    if (i7 <= 0 || (i5 = c20Var.W) <= 0) {
                        i4 = c20Var.a0;
                    } else {
                        i4 = 0;
                        if ((i7 > i5) == (i2 > i3) || ((i6 = c20Var.a0) != 90 && i6 != 270)) {
                            i4 = c20Var.a0;
                        }
                    }
                    c20Var.U = i4;
                    c20Var.S = i2;
                    c20Var.T = i3;
                    c20Var.i();
                    c20Var.b0();
                }
            });
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: b10
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    c20 c20Var = this.a;
                    if (i != c20Var.b0 || !c20Var.A || !c20Var.z) {
                        c20Var.F();
                        return;
                    }
                    c20Var.h0 = true;
                    if (c20Var.R <= 0) {
                        long jMax = Math.max(0L, mediaPlayer2.getDuration());
                        c20Var.R = jMax;
                        c20Var.p.t = jMax;
                        b20 b20Var = c20Var.e1;
                        if (b20Var != null) {
                            b20Var.b(jMax);
                        }
                    }
                    Surface surface2 = c20Var.d0;
                    if (surface2 != null) {
                        mediaPlayer2.setSurface(surface2);
                    }
                    long j = c20Var.p.s;
                    if (j > 0) {
                        mediaPlayer2.seekTo(j, 3);
                    }
                    mediaPlayer2.start();
                    c20Var.i0 = true;
                    c20Var.V();
                    c20Var.j();
                    c20Var.b0();
                    Handler handler = c20Var.g;
                    h3 h3Var = c20Var.r1;
                    handler.removeCallbacks(h3Var);
                    handler.post(h3Var);
                    handler.postDelayed(new k10(c20Var, 0), 70L);
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: c10
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    c20 c20Var = this.a;
                    if (c20Var.A) {
                        if (i != c20Var.b0) {
                            return;
                        }
                        c20Var.i0 = false;
                        c20Var.g.removeCallbacks(c20Var.r1);
                        c20Var.V();
                        c20Var.L(c20Var.p.s);
                    }
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: d10
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                    c20 c20Var = this.a;
                    int i4 = c20Var.b0;
                    int i5 = i;
                    if (i5 != i4) {
                        return true;
                    }
                    c20Var.F();
                    c20Var.O(uri, i5);
                    return true;
                }
            });
            this.e0 = mediaPlayer;
            mediaPlayer.prepareAsync();
        } catch (Exception unused) {
            F();
            O(uri, i);
        }
    }

    public final void Q() {
        int bottom;
        int iQ;
        int height;
        int iQ2;
        FrameLayout frameLayout = this.l0;
        if (frameLayout == null || !(frameLayout.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l0.getLayoutParams();
        LinearLayout linearLayout = this.n0;
        if (linearLayout == null || linearLayout.getHeight() <= 0) {
            bottom = this.j;
            iQ = q(98.0f);
        } else {
            bottom = this.n0.getBottom();
            iQ = q(4.0f);
        }
        int i = iQ + bottom;
        LinearLayout linearLayout2 = this.N0;
        if (linearLayout2 == null || linearLayout2.getHeight() <= 0) {
            height = this.k;
            iQ2 = q(202.0f);
        } else {
            height = this.N0.getHeight();
            iQ2 = q(6.0f);
        }
        int i2 = iQ2 + height;
        if (layoutParams.topMargin == i && layoutParams.bottomMargin == i2) {
            return;
        }
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        this.l0.setLayoutParams(layoutParams);
    }

    public final void R() {
        int i;
        int i2;
        boolean zU = u();
        TextView textView = this.B0;
        if (textView != null) {
            if (zU) {
                i2 = -1;
            } else {
                i2 = this.i ? 1442840575 : 1712592411;
            }
            textView.setTextColor(i2);
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = this.s0;
        if (liquidGlass$LiquidGlassPanel != null) {
            if (zU) {
                i = -586513153;
            } else {
                i = this.i ? 1780359208 : -1191774214;
            }
            liquidGlass$LiquidGlassPanel.setTintColor(i);
        }
        x10 x10Var = this.G0;
        if (x10Var != null) {
            boolean z = this.i;
            int i3 = z ? -657670 : -15460837;
            int i4 = z ? 1157627903 : 1142167067;
            if (this.q.b.isEmpty()) {
                i3 = i4;
            }
            x10Var.a(i3);
        }
        U();
    }

    public final void S() {
        Bitmap bitmap;
        if (this.B) {
            this.F = this.p.v;
            a0(0.0f, false);
            if (Math.abs(this.p.v - this.E) > 60 || (bitmap = this.H) == null || bitmap.isRecycled()) {
                K(this.p.v);
                return;
            }
            Bitmap bitmap2 = this.H;
            this.o = bitmap2;
            w10 w10Var = this.m0;
            if (w10Var != null) {
                w10Var.a(bitmap2);
            }
        }
    }

    public final void T() {
        LinearLayout[] linearLayoutArr = this.k1;
        LinearLayout linearLayout = linearLayoutArr[3];
        if (linearLayout != null) {
            linearLayout.setVisibility(this.A ? 0 : 8);
        }
        int i = 4;
        LinearLayout linearLayout2 = linearLayoutArr[4];
        if (linearLayout2 != null) {
            linearLayout2.setVisibility((this.A || !this.B) ? 8 : 0);
        }
        LinearLayout linearLayout3 = linearLayoutArr[5];
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(this.A ? 8 : 0);
        }
        if (!this.A && this.B) {
            i = 5;
        }
        int iMin = Math.min(q(78.0f), Math.max(q(56.0f), (this.d.getResources().getDisplayMetrics().widthPixels - q(56.0f)) / i));
        for (int i2 = 0; i2 < 6; i2++) {
            LinearLayout linearLayout4 = linearLayoutArr[i2];
            if (linearLayout4 != null && linearLayout4.getLayoutParams() != null) {
                linearLayoutArr[i2].getLayoutParams().width = iMin;
                linearLayoutArr[i2].requestLayout();
            }
        }
    }

    public final void U() {
        int i;
        int i2;
        int i3;
        x10 x10Var = this.I0;
        int i4 = -657670;
        int i5 = -15460837;
        if (x10Var != null) {
            int i6 = this.p.r ? 27 : 26;
            if (x10Var.d != i6) {
                x10Var.d = i6;
                x10Var.invalidate();
            }
            x10 x10Var2 = this.I0;
            if (this.p.r) {
                i3 = this.l;
            } else {
                i3 = this.i ? -657670 : -15460837;
            }
            x10Var2.a(i3);
        }
        x10 x10Var3 = this.K0;
        if (x10Var3 != null) {
            int i7 = this.p.r ? 27 : 26;
            if (x10Var3.d != i7) {
                x10Var3.d = i7;
                x10Var3.invalidate();
            }
            x10 x10Var4 = this.K0;
            if (this.p.r) {
                i4 = this.l;
            } else if (!this.i) {
                i4 = -15460837;
            }
            x10Var4.a(i4);
        }
        FrameLayout frameLayout = this.z0;
        if (frameLayout != null) {
            if (frameLayout.getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) this.z0.getBackground();
                if (this.p.u) {
                    i2 = -10742;
                } else {
                    i2 = this.i ? 1429748290 : 1150194331;
                }
                gradientDrawable.setColor(i2);
            }
            TextView textView = this.D0;
            if (textView != null) {
                if (this.p.u) {
                    i = -15460837;
                } else {
                    i = this.i ? -1426063361 : -11184032;
                }
                textView.setTextColor(i);
            }
            x10 x10Var5 = this.L0;
            if (x10Var5 != null) {
                if (!this.p.u) {
                    i5 = this.i ? -1426063361 : -11184032;
                }
                x10Var5.a(i5);
            }
        }
    }

    public final void V() {
        x10 x10Var = this.d1;
        if (x10Var != null) {
            int i = this.i0 ? 29 : 28;
            if (x10Var.d != i) {
                x10Var.d = i;
                x10Var.invalidate();
            }
        }
    }

    public final void W() {
        float f;
        String strE;
        float f2;
        a20 a20Var = this.h1;
        if (a20Var == null) {
            return;
        }
        int i = this.s;
        if (i == 0) {
            String[] strArr = {m20.e("Brightness"), m20.e("Contrast"), m20.e("Saturation"), m20.e("Exposure"), m20.e("Warmth")};
            v10 v10Var = this.p;
            f2 = new float[]{v10Var.a, v10Var.b, v10Var.c, v10Var.d, v10Var.e}[this.t];
            int iRound = Math.round(100.0f * f2);
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[this.t]);
            String string = "";
            if (iRound != 0) {
                StringBuilder sb2 = new StringBuilder(" ");
                sb2.append(iRound > 0 ? "+" : "");
                sb2.append(iRound);
                string = sb2.toString();
            }
            sb.append(string);
            strE = sb.toString();
        } else if (i == 1) {
            v10 v10Var2 = this.p;
            float f3 = v10Var2.g;
            float f4 = (2.0f * f3) - 1.0f;
            strE = v10Var2.f == 0 ? m20.e("Original") : m20.a("Intensity %d%%", Integer.valueOf(Math.round(f3 * 100.0f)));
            f2 = f4;
        } else {
            if (this.A) {
                this.u = 0;
            }
            String[] strArr2 = {m20.e("Straighten"), m20.e("Vertical"), m20.e("Horizontal")};
            int i2 = this.u;
            if (i2 == 0) {
                float f5 = this.p.j;
                strE = String.format(Locale.US, "%s %.0f°", strArr2[0], Float.valueOf(f5));
                f2 = f5 / 45.0f;
            } else {
                if (i2 == 1) {
                    float f6 = this.p.k;
                    f = f6 / 30.0f;
                    strE = String.format(Locale.US, "%s %.0f", strArr2[1], Float.valueOf(f6));
                } else {
                    float f7 = this.p.l;
                    f = f7 / 30.0f;
                    strE = String.format(Locale.US, "%s %.0f", strArr2[2], Float.valueOf(f7));
                }
                f2 = f;
            }
        }
        a20Var.getClass();
        a20Var.g = Math.max(-1.0f, Math.min(1.0f, f2));
        a20Var.invalidate();
        TextView textView = this.i1;
        if (textView != null) {
            textView.setText(strE);
        }
    }

    public final void X() {
        Uri uri;
        if (!this.A || (uri = this.m) == null) {
            return;
        }
        vz vzVar = this.f0;
        if (vzVar != null && this.h0) {
            if (!vzVar.a()) {
                O(this.m, this.b0);
                return;
            }
            if (this.i0) {
                this.f0.j = true;
                this.i0 = false;
                this.g.removeCallbacks(this.r1);
            } else {
                long j = this.f0.p;
                v10 v10Var = this.p;
                long j2 = v10Var.t;
                if (j2 <= 0) {
                    j2 = this.R;
                }
                long j3 = v10Var.s;
                if (j < j3 || (j2 > 0 && j >= j2 - 40)) {
                    this.f0.e(j3);
                }
                this.f0.f();
                this.i0 = true;
                this.g.removeCallbacks(this.r1);
                this.g.post(this.r1);
            }
            V();
            D();
            return;
        }
        MediaPlayer mediaPlayer = this.e0;
        if (mediaPlayer == null || !this.h0) {
            P(uri, this.b0);
            return;
        }
        try {
            if (this.i0) {
                mediaPlayer.pause();
                this.i0 = false;
                this.g.removeCallbacks(this.r1);
            } else {
                long currentPosition = mediaPlayer.getCurrentPosition();
                v10 v10Var2 = this.p;
                long j4 = v10Var2.t;
                if (j4 <= 0) {
                    j4 = this.R;
                }
                long j5 = v10Var2.s;
                if (currentPosition < j5 || (j4 > 0 && currentPosition >= j4 - 40)) {
                    this.e0.seekTo(j5, 3);
                }
                this.e0.start();
                this.i0 = true;
                this.g.removeCallbacks(this.r1);
                this.g.post(this.r1);
            }
            V();
            D();
        } catch (Exception unused) {
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 40181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean Y(android.net.Uri r81, java.io.File r82, defpackage.v10 r83, long r84) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 4018
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c20.Y(android.net.Uri, java.io.File, v10, long):boolean");
    }

    public final boolean Z(Uri uri, File file, v10 v10Var, long j) throws Throwable {
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaMuxer mediaMuxer = null;
        try {
            mediaExtractor.setDataSource(this.d, uri, (Map<String, String>) null);
            int trackCount = mediaExtractor.getTrackCount();
            int integer = 0;
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < trackCount; i3++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i3);
                String string = trackFormat.getString("mime");
                if (string != null) {
                    if (i < 0 && string.startsWith("video/")) {
                        if (trackFormat.containsKey("rotation-degrees")) {
                            integer = trackFormat.getInteger("rotation-degrees");
                        }
                        i = i3;
                    } else if (i2 < 0 && !v10Var.r && string.startsWith("audio/")) {
                        i2 = i3;
                    }
                }
            }
            if (i < 0) {
                try {
                    mediaExtractor.release();
                } catch (Exception unused) {
                }
                return false;
            }
            MediaMuxer mediaMuxer2 = new MediaMuxer(file.getAbsolutePath(), 0);
            if (integer != 0) {
                try {
                    mediaMuxer2.setOrientationHint(integer);
                } catch (Exception unused2) {
                    mediaMuxer = mediaMuxer2;
                } catch (Throwable th) {
                    th = th;
                    mediaMuxer = mediaMuxer2;
                    try {
                        mediaExtractor.release();
                    } catch (Exception unused3) {
                    }
                    if (mediaMuxer == null) {
                        throw th;
                    }
                    try {
                        mediaMuxer.stop();
                    } catch (Exception unused4) {
                    }
                    try {
                        mediaMuxer.release();
                        throw th;
                    } catch (Exception unused5) {
                        throw th;
                    }
                }
            }
            int iAddTrack = mediaMuxer2.addTrack(mediaExtractor.getTrackFormat(i));
            int iAddTrack2 = i2 >= 0 ? mediaMuxer2.addTrack(mediaExtractor.getTrackFormat(i2)) : -1;
            mediaMuxer2.start();
            long jMax = Math.max(0L, v10Var.s) * 1000;
            int i4 = iAddTrack;
            long j2 = v10Var.t;
            long j3 = (j2 <= 0 || (j > 0 && j2 >= j)) ? Long.MAX_VALUE : j2 * 1000;
            mediaExtractor.selectTrack(i);
            if (jMax > 0) {
                mediaExtractor.seekTo(jMax, 0);
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1048576);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            long j4 = -1;
            while (true) {
                int sampleData = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                if (sampleData < 0) {
                    break;
                }
                long sampleTime = mediaExtractor.getSampleTime();
                if (sampleTime > j3) {
                    break;
                }
                long j5 = j3;
                if (j4 < 0) {
                    j4 = sampleTime;
                }
                bufferInfo.offset = 0;
                bufferInfo.size = sampleData;
                int i5 = iAddTrack2;
                bufferInfo.presentationTimeUs = Math.max(0L, sampleTime - j4);
                bufferInfo.flags = (mediaExtractor.getSampleFlags() & 1) != 0 ? 1 : 0;
                int i6 = i4;
                mediaMuxer2.writeSampleData(i6, byteBufferAllocateDirect, bufferInfo);
                mediaExtractor.advance();
                iAddTrack2 = i5;
                j3 = j5;
                i4 = i6;
            }
            mediaExtractor.unselectTrack(i);
            if (iAddTrack2 >= 0) {
                mediaExtractor.selectTrack(i2);
                if (jMax > 0) {
                    mediaExtractor.seekTo(jMax, 2);
                }
                if (j4 < 0) {
                    j4 = jMax;
                }
                while (true) {
                    int sampleData2 = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                    if (sampleData2 < 0) {
                        break;
                    }
                    long sampleTime2 = mediaExtractor.getSampleTime();
                    if (sampleTime2 < jMax - 30000) {
                        mediaExtractor.advance();
                    } else {
                        if (sampleTime2 > j3) {
                            break;
                        }
                        bufferInfo.offset = 0;
                        bufferInfo.size = sampleData2;
                        int i7 = iAddTrack2;
                        long j6 = j3;
                        bufferInfo.presentationTimeUs = Math.max(0L, sampleTime2 - j4);
                        bufferInfo.flags = (mediaExtractor.getSampleFlags() & 1) != 0 ? 1 : 0;
                        iAddTrack2 = i7;
                        mediaMuxer2.writeSampleData(iAddTrack2, byteBufferAllocateDirect, bufferInfo);
                        mediaExtractor.advance();
                        j3 = j6;
                    }
                }
            }
            try {
                mediaExtractor.release();
            } catch (Exception unused6) {
            }
            try {
                mediaMuxer2.stop();
            } catch (Exception unused7) {
            }
            try {
                mediaMuxer2.release();
            } catch (Exception unused8) {
            }
            return true;
        } catch (Exception unused9) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            mediaExtractor.release();
        } catch (Exception unused10) {
        }
        if (mediaMuxer == null) {
            return false;
        }
        try {
            mediaMuxer.stop();
        } catch (Exception unused11) {
        }
        try {
            mediaMuxer.release();
            return false;
        } catch (Exception unused12) {
            return false;
        }
    }

    public final void a(int i, boolean z, Runnable runnable) {
        GalleryActivity galleryActivity = this.d;
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = new LiquidGlass$LiquidGlassPanel(galleryActivity, this.e);
        liquidGlass$LiquidGlassPanel.setPill(true);
        int i2 = -15460837;
        if (z) {
            liquidGlass$LiquidGlassPanel.setTintColor(this.i ? 1442840575 : -571148808);
            liquidGlass$LiquidGlassPanel.setRimHighlightColor(this.i ? -855638017 : -15460837);
        } else {
            liquidGlass$LiquidGlassPanel.setTintColor(this.i ? 1109138982 : -1460538634);
            liquidGlass$LiquidGlassPanel.setRimHighlightColor(this.i ? 1224736767 : 1426063360);
        }
        x10 x10Var = new x10(galleryActivity, i);
        if (!z) {
            i2 = this.i ? -1426063361 : -11183772;
        } else if (this.i) {
            i2 = -1;
        }
        x10Var.a(i2);
        liquidGlass$LiquidGlassPanel.addView(x10Var, new FrameLayout.LayoutParams(q(22.0f), q(22.0f), 17));
        k(liquidGlass$LiquidGlassPanel, runnable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(q(46.0f), q(46.0f));
        layoutParams.setMargins(q(10.0f), q(4.0f), q(10.0f), q(4.0f));
        this.O0.addView(liquidGlass$LiquidGlassPanel, layoutParams);
    }

    public final void a0(float f, boolean z) {
        FrameLayout frameLayout = this.a1;
        if (frameLayout == null || this.T0 == null) {
            return;
        }
        if (!z) {
            if (frameLayout.getVisibility() == 0) {
                this.a1.animate().alpha(0.0f).scaleX(0.92f).scaleY(0.92f).setDuration(ad0.a(140L)).withEndAction(new o00(this, 28)).start();
                return;
            }
            return;
        }
        int width = frameLayout.getWidth();
        if (width <= 0) {
            this.a1.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            width = this.a1.getMeasuredWidth();
        }
        int width2 = (this.T0.getWidth() - this.T0.getPaddingLeft()) - this.T0.getPaddingRight();
        if (width > 0 && width2 > 0) {
            float f2 = width;
            float f3 = 0.5f * f2;
            float fMax = Math.max(0.0f, Math.min(width2 - width, f - f3));
            this.a1.setTranslationX(fMax);
            r10 r10Var = this.c1;
            if (r10Var != null) {
                r10Var.setTranslationX(Math.max((-width) * 0.34f, Math.min(f2 * 0.34f, (f - fMax) - f3)));
            }
        }
        if (this.a1.getVisibility() != 0) {
            this.a1.animate().cancel();
            this.a1.setVisibility(0);
            this.a1.setAlpha(0.0f);
            this.a1.setScaleX(0.9f);
            this.a1.setScaleY(0.9f);
            this.a1.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad0.a(190L)).setInterpolator(ad0.g).start();
        }
    }

    public final void b() {
        View view = new View(this.d);
        view.setBackgroundColor(this.i ? 654311423 : 436207616);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, q(0.6f)));
        layoutParams.setMargins(q(16.0f), q(3.0f), q(16.0f), q(3.0f));
        this.q1.addView(view, layoutParams);
    }

    public final void b0() {
        TextureView textureView;
        int i;
        int i2;
        if (!this.A || (textureView = this.c0) == null) {
            return;
        }
        int width = textureView.getWidth();
        int height = this.c0.getHeight();
        if (width <= 0 || height <= 0 || (i = this.S) <= 0 || (i2 = this.T) <= 0) {
            return;
        }
        int i3 = this.U;
        boolean z = i3 == 90 || i3 == 270;
        float f = z ? i2 : i;
        float f2 = z ? i : i2;
        int i4 = this.p.h % 2;
        float f3 = i4 == 1 ? f2 : f;
        float f4 = i4 == 1 ? f : f2;
        float f5 = width;
        float fR = r(14.0f) * 2.0f;
        float f6 = height;
        float fMin = Math.min(Math.max(1.0f, f5 - fR) / f3, Math.max(1.0f, f6 - fR) / f4);
        float f7 = f3 * fMin;
        float f8 = f4 * fMin;
        float f9 = f * fMin;
        float f10 = f2 * fMin;
        float f11 = (f5 - f7) * 0.5f;
        float f12 = (f6 - f8) * 0.5f;
        Matrix matrix = new Matrix();
        float f13 = f9 / f5;
        float f14 = f10 / f6;
        float f15 = f5 * 0.5f;
        float f16 = f6 * 0.5f;
        matrix.setScale(f13, f14, f15, f16);
        if (this.p.i) {
            matrix.postScale(-1.0f, 1.0f, f15, f16);
        }
        int i5 = this.p.h;
        if (i5 != 0) {
            matrix.postRotate(i5 * 90.0f, f15, f16);
        }
        if (Math.abs(this.p.j) > 0.05f) {
            matrix.postRotate(this.p.j, f15, f16);
        }
        this.c0.setTransform(matrix);
        v10 v10Var = this.p;
        boolean z2 = v10Var.m > 0.005f || v10Var.n > 0.005f || v10Var.o < 0.995f || v10Var.p < 0.995f;
        if (this.s == 2 || !z2) {
            this.c0.setClipBounds(null);
        } else {
            this.c0.setClipBounds(new Rect(z1.d(this.p.m, f7, f11), z1.d(this.p.n, f8, f12), z1.d(this.p.o, f7, f11), z1.d(this.p.p, f8, f12)));
        }
    }

    public final void c(int i, String str, boolean z, boolean z2, String str2, Runnable runnable) {
        GalleryActivity galleryActivity = this.d;
        LinearLayout linearLayout = new LinearLayout(galleryActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(q(18.0f), q(11.0f), q(18.0f), q(11.0f));
        boolean z3 = this.i;
        int i2 = z3 ? -657670 : -15460837;
        if (!z) {
            i2 = z3 ? 1174405119 : 1377048091;
        } else if (z2) {
            i2 = this.l;
        }
        x10 x10Var = new x10(galleryActivity, i);
        x10Var.a(i2);
        linearLayout.addView(x10Var, new LinearLayout.LayoutParams(q(18.0f), q(18.0f)));
        TextView textView = new TextView(galleryActivity);
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTypeface(ad0.m(z2 ? 600 : 500));
        textView.setTextColor(i2);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = q(14.0f);
        linearLayout.addView(textView, layoutParams);
        if (str2 != null && !str2.isEmpty()) {
            TextView textView2 = new TextView(galleryActivity);
            textView2.setText(str2);
            textView2.setTextSize(13.0f);
            textView2.setTypeface(ad0.m(500));
            textView2.setTextColor(this.i ? -1711276033 : -9538691);
            linearLayout.addView(textView2);
        }
        if (z) {
            k(linearLayout, runnable);
        }
        this.q1.addView(linearLayout);
    }

    public final void c0(long j) {
        if (this.g1 == null) {
            return;
        }
        long jMax = Math.max(0L, this.p.s);
        long j2 = this.p.t;
        if (j2 <= 0) {
            j2 = this.R;
        }
        this.g1.setText(String.format(Locale.US, "%s  •  %s - %s (%.1fs)", t(j), t(jMax), t(j2), Float.valueOf(Math.max(0L, j2 - jMax) / 1000.0f)));
    }

    public final void d(String str, int i, int i2, int i3, IntConsumer intConsumer) {
        int i4 = this.i ? -1191182337 : -10591636;
        GalleryActivity galleryActivity = this.d;
        LinearLayout linearLayout = new LinearLayout(galleryActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(galleryActivity);
        textView.setText(str);
        textView.setTextSize(11.5f);
        textView.setTypeface(ad0.m(600));
        textView.setTextColor(i4);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(q(92.0f), -2));
        LiquidGlass$LiquidSlider liquidGlass$LiquidSlider = new LiquidGlass$LiquidSlider(galleryActivity);
        liquidGlass$LiquidSlider.setAccentColor(this.l);
        int i5 = i2 - i;
        liquidGlass$LiquidSlider.setMax(Math.max(1, i5));
        liquidGlass$LiquidSlider.setProgress(Math.max(0, Math.min(i5, i3 - i)));
        TextView textView2 = new TextView(galleryActivity);
        textView2.setText(i3 + "%");
        textView2.setTextSize(11.5f);
        textView2.setTypeface(ad0.m(700));
        textView2.setTextColor(this.i ? -657670 : -15460837);
        textView2.setGravity(8388629);
        liquidGlass$LiquidSlider.setOnChangeListener(new h10(this, i, textView2, new long[]{0}, intConsumer));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = q(2.0f);
        layoutParams.rightMargin = q(8.0f);
        linearLayout.addView(liquidGlass$LiquidSlider, layoutParams);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(q(42.0f), -2));
        this.X0.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    public final FrameLayout d0(x10 x10Var, int i) {
        FrameLayout frameLayout = new FrameLayout(this.d);
        float f = i;
        frameLayout.addView(x10Var, new FrameLayout.LayoutParams(q(f), q(f), 17));
        return frameLayout;
    }

    public final void e(String str, String str2, String str3, Consumer consumer) {
        boolean z = this.i;
        int i = z ? -657670 : -15460837;
        int i2 = z ? 1728053247 : 1712592411;
        GalleryActivity galleryActivity = this.d;
        LinearLayout linearLayout = new LinearLayout(galleryActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, q(3.0f), 0, q(4.0f));
        EditText editText = new EditText(galleryActivity);
        if (str2 == null) {
            str2 = "";
        }
        editText.setText(str2);
        if (str3 != null) {
            str = str3;
        }
        editText.setHint(str);
        editText.setHintTextColor(i2);
        editText.setTextColor(i);
        editText.setTextSize(12.0f);
        editText.setTypeface(ad0.m(500));
        editText.setSingleLine(true);
        editText.setPadding(q(12.0f), q(6.0f), q(12.0f), q(6.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(q(12.0f));
        gradientDrawable.setColor(this.i ? 687865855 : 335544320);
        gradientDrawable.setStroke(Math.max(1, q(0.8f)), this.i ? 956301311 : 570425344);
        editText.setBackground(gradientDrawable);
        TextView textView = new TextView(galleryActivity);
        textView.setText(m20.e("Save"));
        textView.setTextSize(11.5f);
        textView.setTypeface(ad0.m(600));
        textView.setTextColor(-1);
        GradientDrawable gradientDrawableJ = z1.j(textView, q(12.0f), q(7.0f), q(12.0f), q(7.0f));
        gradientDrawableJ.setCornerRadius(q(12.0f));
        gradientDrawableJ.setColor(this.l);
        textView.setBackground(gradientDrawableJ);
        k(textView, new y1(this, editText, consumer, 7));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, q(34.0f), 1.0f);
        layoutParams.rightMargin = q(8.0f);
        linearLayout.addView(editText, layoutParams);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, q(34.0f)));
        this.X0.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    public final void f(int i, boolean z) {
        this.i = z;
        this.l = i;
        setBackgroundColor(z ? -16777216 : -1);
        w10 w10Var = this.m0;
        if (w10Var != null) {
            w10Var.invalidate();
        }
        boolean z2 = this.i;
        int i2 = z2 ? 1780359208 : -1191774214;
        int i3 = z2 ? 1929379839 : -654311425;
        int i4 = z2 ? -657670 : -15460837;
        LiquidGlass$LiquidGlassPanel[] liquidGlass$LiquidGlassPanelArr = {this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.j1};
        for (int i5 = 0; i5 < 9; i5++) {
            LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel = liquidGlass$LiquidGlassPanelArr[i5];
            if (liquidGlass$LiquidGlassPanel != null) {
                liquidGlass$LiquidGlassPanel.setTintColor(i2);
                liquidGlass$LiquidGlassPanel.setRimHighlightColor(i3);
            }
        }
        LiquidGlass$LiquidGlassPanel liquidGlass$LiquidGlassPanel2 = this.p1;
        if (liquidGlass$LiquidGlassPanel2 != null) {
            liquidGlass$LiquidGlassPanel2.setTintColor(this.i ? -1205985240 : -856164101);
            this.p1.setRimHighlightColor(this.i ? -2130706433 : -251658241);
        }
        TextView textView = this.A0;
        if (textView != null) {
            textView.setTextColor(i4);
        }
        x10 x10Var = this.E0;
        if (x10Var != null) {
            x10Var.a(i4);
        }
        x10 x10Var2 = this.F0;
        if (x10Var2 != null) {
            x10Var2.a(i4);
        }
        x10 x10Var3 = this.H0;
        if (x10Var3 != null) {
            x10Var3.a(i4);
        }
        x10 x10Var4 = this.J0;
        if (x10Var4 != null) {
            x10Var4.a(i4);
        }
        x10 x10Var5 = this.M0;
        if (x10Var5 != null) {
            x10Var5.a(i4);
        }
        TextView textView2 = this.C0;
        if (textView2 != null) {
            textView2.setTextColor(this.i ? -1426063361 : -8683641);
        }
        TextView textView3 = this.g1;
        if (textView3 != null) {
            textView3.setTextColor(this.i ? -1426063361 : -9933706);
        }
        x10 x10Var6 = this.d1;
        if (x10Var6 != null) {
            x10Var6.a(-1);
        }
        FrameLayout frameLayout = this.Z0;
        if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable)) {
            ((GradientDrawable) this.Z0.getBackground()).setColor(this.i ? -1724368318 : -1197826908);
        }
        b20 b20Var = this.e1;
        if (b20Var != null) {
            b20Var.i = this.i;
            b20Var.invalidate();
        }
        y10 y10Var = this.f1;
        if (y10Var != null) {
            y10Var.j = this.i;
            y10Var.invalidate();
        }
        TextView textView4 = this.i1;
        if (textView4 != null) {
            textView4.setTextColor(this.i ? -1426063361 : -9933706);
        }
        U();
        R();
        B();
        E();
        a20 a20Var = this.h1;
        if (a20Var != null) {
            a20Var.i = z;
            a20Var.invalidate();
        }
        if (this.y) {
            A();
        }
        D();
    }

    public final void h() {
        vz vzVar = this.f0;
        if (vzVar != null) {
            vzVar.l = this.p.r;
        }
        MediaPlayer mediaPlayer = this.e0;
        if (mediaPlayer == null || !this.h0) {
            return;
        }
        float f = this.p.r ? 0.0f : 1.0f;
        try {
            mediaPlayer.setVolume(f, f);
        } catch (Exception unused) {
        }
    }

    public final void i() {
        int i;
        int i2;
        w10 w10Var = this.m0;
        if (w10Var == null || (i = this.S) <= 0 || (i2 = this.T) <= 0) {
            return;
        }
        int i3 = this.U;
        boolean z = i3 == 90 || i3 == 270;
        int i4 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        w10Var.h = i4;
        w10Var.i = i;
        w10Var.invalidate();
    }

    public final void j() {
        if (this.c0 != null && Build.VERSION.SDK_INT >= 31) {
            if (Math.abs(this.p.a) > 0.01f || Math.abs(this.p.b) > 0.01f || Math.abs(this.p.c) > 0.01f || Math.abs(this.p.d) > 0.01f || Math.abs(this.p.e) > 0.01f || this.p.f != 0) {
                this.c0.setRenderEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(l(this.p))));
            } else {
                this.c0.setRenderEffect(null);
            }
        }
    }

    public final vg1 m(v10 v10Var) {
        String strP;
        String str;
        if (v10Var == null || !v10Var.w || this.A) {
            return null;
        }
        if (!v10Var.y || (str = v10Var.z) == null || str.trim().isEmpty()) {
            String str2 = this.M;
            strP = (str2 == null || str2.isEmpty()) ? wg1.p() : this.M;
        } else {
            strP = v10Var.z.trim();
        }
        String str3 = strP;
        jc0 jc0Var = this.e;
        return new vg1(jc0Var != null ? jc0Var.F : LiquidGlass$GlassMode.values()[0], jc0Var != null ? jc0Var.g : 10, jc0Var != null ? jc0Var.f : 60, jc0Var != null ? jc0Var.h : 20, jc0Var != null ? jc0Var.e : 55, this.l, str3, this.O, this.P, v10Var.x, this.N, this.Q, v10Var.B, v10Var.C, v10Var.D, v10Var.A);
    }

    public final void n() {
        File file = this.G;
        this.G = null;
        if (file != null && file.exists()) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
        }
        this.H = null;
        Bitmap bitmap = this.I;
        if (bitmap != null && bitmap != this.o && !bitmap.isRecycled()) {
            this.I.recycle();
        }
        this.I = null;
        w10 w10Var = this.m0;
        if (w10Var != null) {
            w10Var.f = null;
            w10Var.invalidate();
        }
        Bitmap bitmap2 = this.J;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.J.recycle();
        }
        this.J = null;
    }

    public final void o(boolean z) {
        if (this.z) {
            if (this.y) {
                N(false);
            }
            F();
            n();
            this.z = false;
            animate().alpha(0.0f).scaleX(0.96f).scaleY(0.96f).setDuration(ad0.a(220L)).setInterpolator(ad0.j).withEndAction(new q00(this, z, 1)).start();
        }
    }

    public final int q(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    public final float r(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public final boolean u() {
        boolean z;
        if (this.A) {
            return this.p.c(this.R);
        }
        boolean z2 = this.B;
        ArrayList arrayList = this.r;
        if (!z2) {
            v10 v10Var = this.p;
            return v10Var.b() || v10Var.q || v10Var.r || !arrayList.isEmpty();
        }
        v10 v10Var2 = this.p;
        long j = this.D;
        long j2 = this.E;
        if (j <= 0) {
            z = false;
        } else {
            if (v10Var2.s <= 120) {
                long j3 = v10Var2.t;
                if (j3 <= 0 || j3 >= j - 120) {
                    z = false;
                }
            }
            z = true;
        }
        return v10Var2.b() || v10Var2.q || v10Var2.r || !v10Var2.u || z || ((Math.abs(v10Var2.v - j2) > 60L ? 1 : (Math.abs(v10Var2.v - j2) == 60L ? 0 : -1)) > 0) || !arrayList.isEmpty();
    }

    public final void v() {
        long jMax;
        w10 w10Var = this.m0;
        if (w10Var != null) {
            w10Var.invalidate();
        }
        if (this.A) {
            b20 b20Var = this.e1;
            if (b20Var != null) {
                v10 v10Var = this.p;
                long j = v10Var.s;
                long j2 = v10Var.t;
                long jMax2 = Math.max(0L, j);
                b20Var.f = jMax2;
                if (j2 > 0) {
                    long j3 = b20Var.e;
                    if (j3 <= 0) {
                        j3 = j2;
                    }
                    jMax = Math.max(jMax2, Math.min(j3, j2));
                } else {
                    jMax = b20Var.e;
                }
                b20Var.g = jMax;
                b20Var.invalidate();
            }
            j();
            h();
            b0();
        } else if (this.B) {
            y10 y10Var = this.f1;
            if (y10Var != null) {
                v10 v10Var2 = this.p;
                y10Var.e(v10Var2.s, v10Var2.t);
                this.f1.d(this.p.v);
                this.f1.setAlpha(this.p.u ? 1.0f : 0.45f);
            }
            if (!this.p.u) {
                a0(0.0f, false);
            }
        }
        if (!this.A) {
            J();
        }
        R();
        D();
    }

    public final void w() {
        Object objRemoveLast;
        v10 v10VarA = this.p.a();
        wq wqVar = this.q;
        wqVar.getClass();
        ArrayDeque arrayDeque = wqVar.b;
        if (arrayDeque.isEmpty()) {
            objRemoveLast = null;
        } else {
            wqVar.c.addLast(v10VarA);
            objRemoveLast = arrayDeque.removeLast();
            wqVar.a();
        }
        v10 v10Var = (v10) objRemoveLast;
        if (v10Var == null) {
            return;
        }
        this.p = v10Var;
        S();
        v();
        W();
        if (this.A || this.s != 5) {
            return;
        }
        C();
    }

    public final void x() {
        this.q.b(this.p.a());
    }

    public final byte[] z(Uri uri, long j) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.d.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize() - j;
                if (statSize > 1024 && statSize <= 67108864) {
                    int i = (int) statSize;
                    byte[] bArr = new byte[i];
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    int i2 = 0;
                    while (i2 < i) {
                        try {
                            int i3 = fileInputStream.read(bArr, i2, i - i2);
                            if (i3 <= 0) {
                                break;
                            }
                            i2 += i3;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (i2 != i) {
                        bArr = null;
                    }
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return bArr;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
