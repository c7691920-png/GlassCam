package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yr0 extends as0 implements zr0 {
    public static final yr0 g = new yr0(jd1.e, 0);

    @Override // defpackage.as0, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof bv0) {
            return super.containsKey((bv0) obj);
        }
        return false;
    }

    @Override // defpackage.w, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ue1) {
            return super.containsValue((ue1) obj);
        }
        return false;
    }

    @Override // defpackage.as0, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof bv0) {
            return (ue1) super.get((bv0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof bv0) ? obj2 : (ue1) super.getOrDefault((bv0) obj, (ue1) obj2);
    }
}
