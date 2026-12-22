package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cw0 {
    public static String a(lx lxVar) {
        String string = lxVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
