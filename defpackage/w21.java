package defpackage;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w21 implements FilenameFilter {
    public final /* synthetic */ int a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.a) {
            case 0:
                return str != null && str.endsWith(".txt");
            case 1:
                return str != null && str.endsWith(".txt");
            case 2:
                return str != null && str.startsWith("smoothcam_log_") && str.endsWith(".txt");
            default:
                return str != null && str.endsWith(".txt");
        }
    }
}
