package androidx.compose.ui.window;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SecureFlagPolicy {
    public static final /* synthetic */ SecureFlagPolicy[] d = {new SecureFlagPolicy("Inherit", 0), new SecureFlagPolicy("SecureOn", 1), new SecureFlagPolicy("SecureOff", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    SecureFlagPolicy EF5;

    public static SecureFlagPolicy valueOf(String str) {
        return (SecureFlagPolicy) Enum.valueOf(SecureFlagPolicy.class, str);
    }

    public static SecureFlagPolicy[] values() {
        return (SecureFlagPolicy[]) d.clone();
    }
}
