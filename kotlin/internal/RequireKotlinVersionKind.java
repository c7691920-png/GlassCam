package kotlin.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RequireKotlinVersionKind {
    public static final /* synthetic */ RequireKotlinVersionKind[] d = {new RequireKotlinVersionKind("LANGUAGE_VERSION", 0), new RequireKotlinVersionKind("COMPILER_VERSION", 1), new RequireKotlinVersionKind("API_VERSION", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    RequireKotlinVersionKind EF5;

    public static RequireKotlinVersionKind valueOf(String str) {
        return (RequireKotlinVersionKind) Enum.valueOf(RequireKotlinVersionKind.class, str);
    }

    public static RequireKotlinVersionKind[] values() {
        return (RequireKotlinVersionKind[]) d.clone();
    }
}
