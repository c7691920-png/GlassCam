package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class jr implements ir {
    public final /* synthetic */ int d;
    public final String e;

    public /* synthetic */ jr(String str, int i) {
        this.d = i;
        this.e = str;
    }

    @Override // defpackage.ir
    public Object a() {
        return this;
    }

    @Override // defpackage.ir
    public boolean b(CharSequence charSequence, int i, int i2, ud1 ud1Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.e)) {
            return true;
        }
        ud1Var.c = (ud1Var.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.d) {
            case 1:
                return "<" + this.e + '>';
            default:
                return super.toString();
        }
    }
}
