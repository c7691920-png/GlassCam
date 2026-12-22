package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kd implements lv {
    public static final kd a = new kd();
    public static Boolean b;

    @Override // defpackage.lv
    public final boolean b() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        g60.a0("canFocus is read before it is written");
        throw null;
    }

    @Override // defpackage.lv
    public final void c(boolean z) {
        b = Boolean.valueOf(z);
    }
}
