package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bt0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt0)) {
            return false;
        }
        ((bt0) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Boolean.hashCode(false) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=false, emojiSupportMatch=EmojiSupportMatch.Default)";
    }
}
