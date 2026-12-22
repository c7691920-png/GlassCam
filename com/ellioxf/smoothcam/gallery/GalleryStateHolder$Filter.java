package com.ellioxf.smoothcam.gallery;

import defpackage.es;
import defpackage.w4;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter[], still in use, count: 1, list:
  (r0v1 com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter[]) from 0x003a: CONSTRUCTOR (r0v1 com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: es.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class GalleryStateHolder$Filter {
    ALL(0),
    PHOTOS(1),
    VIDEOS(2),
    LIVE(3),
    FAVORITES(4);

    public static final w4 e = new w4(20, false);
    public static final /* synthetic */ es l;
    public final int d;

    static {
        l = new es(new GalleryStateHolder$Filter[]{r0, r1, r2, r3, r4});
    }

    public GalleryStateHolder$Filter(int i) {
        super(str, i);
        this.d = i;
    }

    public static GalleryStateHolder$Filter valueOf(String str) {
        return (GalleryStateHolder$Filter) Enum.valueOf(GalleryStateHolder$Filter.class, str);
    }

    public static GalleryStateHolder$Filter[] values() {
        return (GalleryStateHolder$Filter[]) k.clone();
    }
}
