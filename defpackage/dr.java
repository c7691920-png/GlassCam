package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: loaded from: classes.dex */
public final class dr implements cn {
    public final /* synthetic */ tb0 d;
    public final /* synthetic */ EmojiCompatInitializer e;

    public dr(EmojiCompatInitializer emojiCompatInitializer, tb0 tb0Var) {
        this.e = emojiCompatInitializer;
        this.d = tb0Var;
    }

    @Override // defpackage.cn
    public final void d(rb0 rb0Var) {
        this.e.getClass();
        (Build.VERSION.SDK_INT >= 28 ? jk.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new fr(0), 500L);
        this.d.f(this);
    }
}
