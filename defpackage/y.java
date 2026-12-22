package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y extends s70 implements ex {
    public final /* synthetic */ int e;
    public final /* synthetic */ Collection f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i, Collection collection) {
        super(1);
        this.e = i;
        this.f = collection;
    }

    @Override // defpackage.ex
    public final Object g(Object obj) {
        switch (this.e) {
            case 0:
                return Boolean.valueOf(this.f.contains(obj));
            case 1:
                return Boolean.valueOf(this.f.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f));
        }
    }
}
