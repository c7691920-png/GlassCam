package defpackage;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class s7 extends vn0 {
    public static volatile s7 b;
    public final Object a;

    public s7(int i) {
        switch (i) {
            case 1:
                this.a = new Object();
                Executors.newFixedThreadPool(4, new kn());
                break;
            default:
                this.a = new s7(1);
                break;
        }
    }
}
