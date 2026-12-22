package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y21 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Context context;
        Context context2;
        try {
            Object obj = hm.o;
            synchronized (obj) {
                try {
                    if (hm.s == null && (context2 = hm.r) != null) {
                        hm.Q(context2);
                    }
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    StringBuilder sb = new StringBuilder();
                    sb.append(hm.e0());
                    sb.append(" [CRASH] Thread=");
                    sb.append(thread != null ? thread.getName() : "unknown");
                    hm.j0(sb.toString());
                    hm.j0(stringWriter.toString().trim());
                    hm.I();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            hm.r(true);
            synchronized (obj) {
                try {
                    hm.j0(hm.e0() + " [SESSION] === CRASH TERMINATED ===");
                    hm.I();
                    BufferedWriter bufferedWriter = hm.t;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable unused) {
                        }
                        hm.t = null;
                    }
                    hm.w = false;
                    File file = hm.s;
                    if (file != null && (context = hm.r) != null) {
                        hm.f0(context, file);
                        hm.X(hm.r);
                        hm.Y(hm.r);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable unused2) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = hm.y;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
