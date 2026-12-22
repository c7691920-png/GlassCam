package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class bo {
    public final Executor a;
    public final uu0 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public eo[] g;
    public byte[] h;

    public bo(AssetManager assetManager, Executor executor, uu0 uu0Var, String str, File file) {
        byte[] bArr;
        this.a = executor;
        this.b = uu0Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 26:
                    bArr = g60.h;
                    break;
                case 27:
                    bArr = g60.g;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = g60.f;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = g60.e;
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.b.f();
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new ao(this, i, serializable, 0));
    }
}
