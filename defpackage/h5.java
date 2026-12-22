package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class h5 implements tr0 {
    public final Path a;
    public RectF b;
    public float[] c;

    public h5(Path path) {
        this.a = path;
    }

    public final vv0 c() {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        g60.s(rectF);
        this.a.computeBounds(rectF, true);
        return new vv0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final boolean d(tr0 tr0Var, tr0 tr0Var2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(tr0Var instanceof h5)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((h5) tr0Var).a;
        if (tr0Var2 instanceof h5) {
            return this.a.op(path, ((h5) tr0Var2).a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.a.reset();
    }
}
