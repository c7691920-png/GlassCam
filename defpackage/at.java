package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class at {
    public final String a;
    public final List b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;

    public at(String str, List list, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        g60.v(str, "recipeName");
        g60.v(list, "curvePoints");
        this.a = str;
        this.b = list;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = f7;
        this.j = f8;
        this.k = f9;
        this.l = f10;
        this.m = f11;
    }

    public static at a(at atVar, ArrayList arrayList, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i) {
        String str = atVar.a;
        List list = (i & 2) != 0 ? atVar.b : arrayList;
        float f12 = (i & 4) != 0 ? atVar.c : f;
        float f13 = (i & 8) != 0 ? atVar.d : f2;
        float f14 = (i & 16) != 0 ? atVar.e : f3;
        float f15 = (i & 32) != 0 ? atVar.f : f4;
        float f16 = (i & 64) != 0 ? atVar.g : f5;
        float f17 = (i & 128) != 0 ? atVar.h : f6;
        float f18 = (i & 256) != 0 ? atVar.i : f7;
        float f19 = (i & 512) != 0 ? atVar.j : f8;
        float f20 = (i & 1024) != 0 ? atVar.k : f9;
        float f21 = (i & 2048) != 0 ? atVar.l : f10;
        float f22 = (i & 4096) != 0 ? atVar.m : f11;
        atVar.getClass();
        g60.v(str, "recipeName");
        g60.v(list, "curvePoints");
        return new at(str, list, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at)) {
            return false;
        }
        at atVar = (at) obj;
        return g60.p(this.a, atVar.a) && g60.p(this.b, atVar.b) && Float.compare(this.c, atVar.c) == 0 && Float.compare(this.d, atVar.d) == 0 && Float.compare(this.e, atVar.e) == 0 && Float.compare(this.f, atVar.f) == 0 && Float.compare(this.g, atVar.g) == 0 && Float.compare(this.h, atVar.h) == 0 && Float.compare(this.i, atVar.i) == 0 && Float.compare(this.j, atVar.j) == 0 && Float.compare(this.k, atVar.k) == 0 && Float.compare(this.l, atVar.l) == 0 && Float.compare(this.m, atVar.m) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.m) + z1.g(this.l, z1.g(this.k, z1.g(this.j, z1.g(this.i, z1.g(this.h, z1.g(this.g, z1.g(this.f, z1.g(this.e, z1.g(this.d, z1.g(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ExperimentalLabUiState(recipeName=" + this.a + ", curvePoints=" + this.b + ", redGain=" + this.c + ", greenGain=" + this.d + ", blueGain=" + this.e + ", saturation=" + this.f + ", contrast=" + this.g + ", brightness=" + this.h + ", hslWarmth=" + this.i + ", sharpen=" + this.j + ", ispShadowLift=" + this.k + ", ispHighlightRoll=" + this.l + ", ispClarity=" + this.m + ")";
    }
}
