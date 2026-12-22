package defpackage;

import com.ellioxf.smoothcam.gallery.GalleryStateHolder$Filter;

/* JADX INFO: loaded from: classes.dex */
public final class l20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;
    public final GalleryStateHolder$Filter f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public l20(int i, int i2, int i3, boolean z, int i4, GalleryStateHolder$Filter galleryStateHolder$Filter, boolean z2, boolean z3, boolean z4) {
        g60.v(galleryStateHolder$Filter, "filter");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = i4;
        this.f = galleryStateHolder$Filter;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public static l20 a(l20 l20Var, int i, int i2, int i3, GalleryStateHolder$Filter galleryStateHolder$Filter, int i4) {
        if ((i4 & 1) != 0) {
            i = l20Var.a;
        }
        int i5 = i;
        if ((i4 & 2) != 0) {
            i2 = l20Var.b;
        }
        int i6 = i2;
        if ((i4 & 4) != 0) {
            i3 = l20Var.c;
        }
        int i7 = i3;
        boolean z = l20Var.d;
        int i8 = l20Var.e;
        if ((i4 & 32) != 0) {
            galleryStateHolder$Filter = l20Var.f;
        }
        GalleryStateHolder$Filter galleryStateHolder$Filter2 = galleryStateHolder$Filter;
        boolean z2 = l20Var.g;
        boolean z3 = l20Var.h;
        boolean z4 = l20Var.i;
        l20Var.getClass();
        g60.v(galleryStateHolder$Filter2, "filter");
        return new l20(i5, i6, i7, z, i8, galleryStateHolder$Filter2, z2, z3, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l20)) {
            return false;
        }
        l20 l20Var = (l20) obj;
        return this.a == l20Var.a && this.b == l20Var.b && this.c == l20Var.c && this.d == l20Var.d && this.e == l20Var.e && this.f == l20Var.f && this.g == l20Var.g && this.h == l20Var.h && this.i == l20Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + r71.b(r71.b((this.f.hashCode() + r71.a(this.e, r71.b(r71.a(this.c, r71.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31)) * 31, 31, this.g), 31, this.h);
    }

    public final String toString() {
        return "GalleryUiState(activeCount=" + this.a + ", trashCount=" + this.b + ", currentIndex=" + this.c + ", gridVisible=" + this.d + ", gridColTier=" + this.e + ", filter=" + this.f + ", darkTheme=" + this.g + ", immersive=" + this.h + ", slideshowActive=" + this.i + ")";
    }
}
