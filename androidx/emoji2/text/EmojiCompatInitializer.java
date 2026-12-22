package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.b50;
import defpackage.cr;
import defpackage.d1;
import defpackage.dr;
import defpackage.ow;
import defpackage.p7;
import defpackage.rb0;
import defpackage.tb0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b50 {
    @Override // defpackage.b50
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.b50
    public final Object b(Context context) {
        Object objE;
        ow owVar = new ow(new d1(context));
        owVar.b = 1;
        if (cr.k == null) {
            synchronized (cr.j) {
                try {
                    if (cr.k == null) {
                        cr.k = new cr(owVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        p7 p7VarL = p7.l(context);
        p7VarL.getClass();
        synchronized (p7.e) {
            try {
                objE = ((HashMap) p7VarL.a).get(ProcessLifecycleInitializer.class);
                if (objE == null) {
                    objE = p7VarL.e(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        tb0 tb0VarA = ((rb0) objE).a();
        tb0VarA.a(new dr(this, tb0VarA));
        return Boolean.TRUE;
    }
}
