package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ji1 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final n71 a(Context context) {
        n71 n71Var;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                Object objX = linkedHashMap.get(context);
                if (objX == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    ab abVarA = vi1.a(-1, 6, null);
                    d1 d1Var = new d1(new hi1(contentResolver, uriFor, new ii1(abVarA, od1.A(Looper.getMainLooper())), abVarA, context, null));
                    u81 u81Var = new u81(null);
                    fn fnVar = mo.a;
                    objX = g60.X(d1Var, new gl(g60.R(u81Var, ui0.a)), new l71(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objX);
                }
                n71Var = (n71) objX;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n71Var;
    }

    public static final vj b(View view) {
        Object tag = view.getTag(2131034150);
        if (tag instanceof vj) {
            return (vj) tag;
        }
        return null;
    }
}
