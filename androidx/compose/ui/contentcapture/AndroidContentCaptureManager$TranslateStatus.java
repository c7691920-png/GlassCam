package androidx.compose.ui.contentcapture;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class AndroidContentCaptureManager$TranslateStatus {
    public static final AndroidContentCaptureManager$TranslateStatus d;
    public static final AndroidContentCaptureManager$TranslateStatus e;
    public static final /* synthetic */ AndroidContentCaptureManager$TranslateStatus[] f;

    static {
        AndroidContentCaptureManager$TranslateStatus androidContentCaptureManager$TranslateStatus = new AndroidContentCaptureManager$TranslateStatus("SHOW_ORIGINAL", 0);
        d = androidContentCaptureManager$TranslateStatus;
        AndroidContentCaptureManager$TranslateStatus androidContentCaptureManager$TranslateStatus2 = new AndroidContentCaptureManager$TranslateStatus("SHOW_TRANSLATED", 1);
        e = androidContentCaptureManager$TranslateStatus2;
        f = new AndroidContentCaptureManager$TranslateStatus[]{androidContentCaptureManager$TranslateStatus, androidContentCaptureManager$TranslateStatus2};
    }

    public static AndroidContentCaptureManager$TranslateStatus valueOf(String str) {
        return (AndroidContentCaptureManager$TranslateStatus) Enum.valueOf(AndroidContentCaptureManager$TranslateStatus.class, str);
    }

    public static AndroidContentCaptureManager$TranslateStatus[] values() {
        return (AndroidContentCaptureManager$TranslateStatus[]) f.clone();
    }
}
