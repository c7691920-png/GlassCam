package com.ellioxf.smoothcam.ui.compose;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import defpackage.cd;
import defpackage.g60;
import defpackage.go0;
import defpackage.jg1;
import defpackage.m31;
import defpackage.o51;
import defpackage.pi;
import defpackage.ri;
import defpackage.s21;
import defpackage.sz0;
import defpackage.we1;
import defpackage.wq;
import defpackage.yh;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class SmoothCamComposeActivity extends ComponentActivity {
    public NativeBridge v;
    public final cd w = new cd(0);
    public final cd x = new cd(1);
    public final wq y = new wq();

    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Locale localeForLanguageTag;
        g60.v(context, "newBase");
        String string = context.getSharedPreferences("smoothcam", 0).getString("app_lang", "auto");
        if (string == null) {
            string = "auto";
        }
        List list = o51.a;
        int iHashCode = string.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 3355) {
                if (iHashCode != 3404) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 3886) {
                            if (iHashCode != 101385) {
                                if (iHashCode != 3005871) {
                                    if (iHashCode == 115813762 && string.equals("zh-TW")) {
                                        localeForLanguageTag = Locale.TRADITIONAL_CHINESE;
                                        g60.u(localeForLanguageTag, "TRADITIONAL_CHINESE");
                                    }
                                } else if (string.equals("auto")) {
                                    localeForLanguageTag = Locale.getDefault();
                                    g60.u(localeForLanguageTag, "getDefault(...)");
                                }
                                localeForLanguageTag = Locale.forLanguageTag(string);
                                g60.u(localeForLanguageTag, "forLanguageTag(...)");
                            } else if (string.equals("fil")) {
                                localeForLanguageTag = Locale.forLanguageTag("fil-PH");
                                g60.u(localeForLanguageTag, "forLanguageTag(...)");
                            } else {
                                localeForLanguageTag = Locale.forLanguageTag(string);
                                g60.u(localeForLanguageTag, "forLanguageTag(...)");
                            }
                        } else if (string.equals("zh")) {
                            localeForLanguageTag = Locale.SIMPLIFIED_CHINESE;
                            g60.u(localeForLanguageTag, "SIMPLIFIED_CHINESE");
                        } else {
                            localeForLanguageTag = Locale.forLanguageTag(string);
                            g60.u(localeForLanguageTag, "forLanguageTag(...)");
                        }
                    } else if (string.equals("ms")) {
                        localeForLanguageTag = new Locale("ms", "MY");
                    } else {
                        localeForLanguageTag = Locale.forLanguageTag(string);
                        g60.u(localeForLanguageTag, "forLanguageTag(...)");
                    }
                } else if (string.equals("jv")) {
                    localeForLanguageTag = Locale.forLanguageTag("jv");
                    g60.u(localeForLanguageTag, "forLanguageTag(...)");
                } else {
                    localeForLanguageTag = Locale.forLanguageTag(string);
                    g60.u(localeForLanguageTag, "forLanguageTag(...)");
                }
            } else if (string.equals("id")) {
                localeForLanguageTag = new Locale("in", "ID");
            } else {
                localeForLanguageTag = Locale.forLanguageTag(string);
                g60.u(localeForLanguageTag, "forLanguageTag(...)");
            }
        } else if (string.equals("")) {
            localeForLanguageTag = Locale.getDefault();
            g60.u(localeForLanguageTag, "getDefault(...)");
        } else {
            localeForLanguageTag = Locale.forLanguageTag(string);
            g60.u(localeForLanguageTag, "forLanguageTag(...)");
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        g60.u(contextCreateConfigurationContext, "createConfigurationContext(...)");
        super.attachBaseContext(contextCreateConfigurationContext);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        NativeBridge nativeBridge;
        super.onCreate(bundle);
        if (!yh.verifyBuildSeal(this, true)) {
            finish();
            return;
        }
        com.ellioxf.smoothcam.nativebridge.a aVar = NativeBridge.Companion;
        int i = Build.VERSION.SDK_INT;
        aVar.getClass();
        if (NativeBridge.isLibraryLoaded) {
            long jNativeCreateSession = NativeBridge.nativeCreateSession(i, 2048, false, 90, true);
            if (jNativeCreateSession > 0) {
                nativeBridge = new NativeBridge(jNativeCreateSession, null);
            } else {
                nativeBridge = null;
            }
        } else {
            nativeBridge = null;
        }
        this.v = nativeBridge;
        ri riVar = new ri(1416782971, new m31(1, this), true);
        ViewGroup.LayoutParams layoutParams = pi.a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(riVar);
            return;
        }
        ComposeView composeView2 = new ComposeView(this, null, 6, 0);
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(riVar);
        View decorView = getWindow().getDecorView();
        if (go0.e(decorView) == null) {
            decorView.setTag(2131034196, this);
        }
        if (((jg1) s21.E(s21.G(s21.F(decorView, we1.s), we1.t))) == null) {
            decorView.setTag(2131034199, this);
        }
        if (((sz0) s21.E(s21.G(s21.F(decorView, we1.q), we1.r))) == null) {
            decorView.setTag(2131034198, this);
        }
        setContentView(composeView2, pi.a);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        NativeBridge nativeBridge = this.v;
        if (nativeBridge != null) {
            nativeBridge.close();
        }
        this.v = null;
        super.onDestroy();
    }
}
