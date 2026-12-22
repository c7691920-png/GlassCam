package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c80 implements jr0 {
    public final ArrayList a;
    public final Object b;
    public final List c;
    public final Object d;
    public Object e;

    public c80(Layout layout) {
        this.b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iS = k81.s(((Layout) this.b).getText(), '\n', length, false, 4);
            length = iS < 0 ? ((Layout) this.b).getText().length() : iS + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.b).getText().length());
        this.a = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.d = new boolean[this.a.size()];
        this.a.size();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d90, java.lang.Object] */
    @Override // defpackage.jr0
    public float a() {
        return ((Number) this.d.getValue()).floatValue();
    }

    @Override // defpackage.jr0
    public boolean b() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ir0) arrayList.get(i)).a.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d90, java.lang.Object] */
    @Override // defpackage.jr0
    public float c() {
        return ((Number) this.e.getValue()).floatValue();
    }

    public float d(int i, boolean z) {
        Layout layout = (Layout) this.b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:122:0x0204  */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    public float e(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        boolean z3;
        Bidi bidi;
        char[] cArr;
        boolean z4;
        int i4;
        int i5;
        boolean z5;
        int iF = i;
        if (!z2) {
            return d(i, z);
        }
        Layout layout = (Layout) this.b;
        int iY = vi1.y(layout, iF, z2);
        int lineStart = layout.getLineStart(iY);
        int lineEnd = layout.getLineEnd(iY);
        if (iF != lineStart && iF != lineEnd) {
            return d(i, z);
        }
        if (iF == 0 || iF == layout.getText().length()) {
            return d(i, z);
        }
        ArrayList arrayList = this.a;
        Integer numValueOf = Integer.valueOf(i);
        int size = arrayList.size();
        g60.v(arrayList, "<this>");
        mg.c0(arrayList.size(), 0, size);
        int i6 = size - 1;
        int i7 = 0;
        while (true) {
            if (i7 > i6) {
                i2 = -(i7 + 1);
                break;
            }
            i2 = (i7 + i6) >>> 1;
            int iL = f60.l((Comparable) arrayList.get(i2), numValueOf);
            if (iL >= 0) {
                if (iL <= 0) {
                    break;
                }
                i6 = i2 - 1;
            } else {
                i7 = i2 + 1;
            }
        }
        int i8 = i2 < 0 ? -(i2 + 1) : i2 + 1;
        if (z2 && i8 > 0) {
            int i9 = i8 - 1;
            if (iF == ((Number) arrayList.get(i9)).intValue()) {
                i8 = i9;
            }
        }
        boolean z6 = layout.getParagraphDirection(layout.getLineForOffset(i8 == 0 ? 0 : ((Number) arrayList.get(i8 + (-1))).intValue())) == -1;
        int iF2 = f(lineEnd, lineStart);
        int iIntValue = i8 == 0 ? 0 : ((Number) arrayList.get(i8 - 1)).intValue();
        int i10 = lineStart - iIntValue;
        int i11 = iF2 - iIntValue;
        boolean[] zArr = (boolean[]) this.d;
        boolean z7 = zArr[i8];
        ArrayList arrayList2 = (ArrayList) this.c;
        if (z7) {
            bidi = (Bidi) arrayList2.get(i8);
            i3 = -1;
        } else {
            int iIntValue2 = i8 == 0 ? 0 : ((Number) arrayList.get(i8 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i8)).intValue();
            int i12 = iIntValue3 - iIntValue2;
            char[] cArr2 = (char[]) this.e;
            if (cArr2 == null || cArr2.length < i12) {
                cArr2 = new char[i12];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i12)) {
                i3 = -1;
                Bidi bidi2 = new Bidi(cArr2, 0, null, 0, i12, layout.getParagraphDirection(layout.getLineForOffset(i8 == 0 ? 0 : ((Number) arrayList.get(i8 + (-1))).intValue())) == -1 ? 1 : 0);
                z3 = true;
                if (bidi2.getRunCount() != 1) {
                    bidi = bidi2;
                }
                arrayList2.set(i8, bidi);
                zArr[i8] = z3;
                if (bidi != null) {
                    cArr = (char[]) this.e;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.e = cArr2;
            } else {
                i3 = -1;
                z3 = true;
            }
            bidi = null;
            arrayList2.set(i8, bidi);
            zArr[i8] = z3;
            if (bidi != null) {
                cArr = (char[]) this.e;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.e = cArr2;
        }
        Bidi bidiCreateLineBidi = bidi != null ? bidi.createLineBidi(i10, i11) : null;
        if (bidiCreateLineBidi == null) {
            z4 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                b80[] b80VarArr = new b80[runCount];
                for (int i13 = 0; i13 < runCount; i13++) {
                    b80VarArr[i13] = new b80(bidiCreateLineBidi.getRunStart(i13) + lineStart, bidiCreateLineBidi.getRunLimit(i13) + lineStart, bidiCreateLineBidi.getRunLevel(i13) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i14 = 0; i14 < runCount2; i14++) {
                    bArr[i14] = (byte) bidiCreateLineBidi.getRunLevel(i14);
                }
                Bidi.reorderVisually(bArr, 0, b80VarArr, 0, runCount);
                if (iF != lineStart) {
                    boolean z8 = z6;
                    if (iF > iF2) {
                        iF = f(iF, lineStart);
                    }
                    int i15 = 0;
                    while (true) {
                        if (i15 >= runCount) {
                            i4 = i3;
                            break;
                        }
                        if (b80VarArr[i15].b == iF) {
                            i4 = i15;
                            break;
                        }
                        i15++;
                    }
                    b80 b80Var = b80VarArr[i4];
                    if (!z && z8 != b80Var.c) {
                        z8 = !z8;
                    }
                    if (i4 == 0 && z8) {
                        return layout.getLineLeft(iY);
                    }
                    if (i4 != runCount - 1 || z8) {
                        return z8 ? layout.getPrimaryHorizontal(b80VarArr[i4 - 1].b) : layout.getPrimaryHorizontal(b80VarArr[i4 + 1].b);
                    }
                    return layout.getLineRight(iY);
                }
                int i16 = 0;
                while (true) {
                    if (i16 >= runCount) {
                        i5 = i3;
                        break;
                    }
                    if (b80VarArr[i16].a == iF) {
                        i5 = i16;
                        break;
                    }
                    i16++;
                }
                b80 b80Var2 = b80VarArr[i5];
                if (!z) {
                    z5 = z6;
                    if (z5 == b80Var2.c) {
                    }
                    if (i5 != 0 && z5) {
                        return layout.getLineLeft(iY);
                    }
                    if (i5 == runCount - 1 || z5) {
                        return z5 ? layout.getPrimaryHorizontal(b80VarArr[i5 - 1].a) : layout.getPrimaryHorizontal(b80VarArr[i5 + 1].a);
                    }
                    return layout.getLineRight(iY);
                }
                z5 = z6;
                z5 = !z5;
                if (i5 != 0) {
                }
                if (i5 == runCount - 1) {
                }
                if (z5) {
                }
            }
            z4 = true;
        }
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
        if (z || z6 == zIsRtlCharAt) {
            z6 = z6 == 0 ? z4 : false;
        }
        if (iF != lineStart) {
            z6 = !z6 ? z4 : false;
        }
        return z6 ? layout.getLineLeft(iY) : layout.getLineRight(iY);
    }

    public int f(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.b).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((g60.A(cCharAt, 8192) < 0 || g60.A(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i--;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public c80(k7 k7Var, vb1 vb1Var, List list, rn rnVar, fw fwVar) {
        lr0 lr0Var;
        int i;
        String strSubstring;
        ?? arrayList;
        int i2;
        ArrayList arrayList2;
        List list2;
        ?? r4;
        int i3;
        int i4;
        k7 k7Var2 = k7Var;
        this.b = k7Var2;
        this.c = list;
        this.d = vi1.G(new gl0(this, 1));
        this.e = vi1.G(new gl0(this, 0));
        int i5 = l7.a;
        int length = k7Var2.a.length();
        qr qrVar = qr.d;
        List list3 = k7Var2.c;
        list3 = list3 == null ? qrVar : list3;
        ArrayList arrayList3 = new ArrayList();
        int size = list3.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            lr0Var = vb1Var.b;
            if (i6 >= size) {
                break;
            }
            j7 j7Var = (j7) list3.get(i6);
            lr0 lr0Var2 = (lr0) j7Var.a;
            int i8 = j7Var.b;
            if (i8 != i7) {
                arrayList3.add(new j7(i7, i8, lr0Var));
            }
            lr0 lr0VarA = lr0Var.a(lr0Var2);
            int i9 = j7Var.c;
            arrayList3.add(new j7(i8, i9, lr0VarA));
            i6++;
            i7 = i9;
        }
        if (i7 != length) {
            arrayList3.add(new j7(i7, length, lr0Var));
        }
        if (arrayList3.isEmpty()) {
            i = 0;
            arrayList3.add(new j7(0, 0, lr0Var));
        } else {
            i = 0;
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        int i10 = i;
        while (i10 < size2) {
            j7 j7Var2 = (j7) arrayList3.get(i10);
            int i11 = j7Var2.b;
            String str = k7Var2.a;
            int i12 = j7Var2.c;
            if (i11 != i12) {
                strSubstring = str.substring(i11, i12);
                g60.u(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            if (i11 == i12 || (arrayList = k7Var2.b) == 0) {
                qrVar = qrVar;
                i2 = size2;
                arrayList2 = arrayList3;
                list2 = null;
                r4 = 0;
            } else {
                if (i11 != 0 || i12 < str.length()) {
                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    int i13 = 0;
                    ?? r5 = arrayList;
                    while (i13 < size3) {
                        int i14 = size3;
                        Object obj = r5.get(i13);
                        ?? r18 = r5;
                        j7 j7Var3 = (j7) obj;
                        int i15 = size2;
                        if (l7.b(i11, i12, j7Var3.b, j7Var3.c)) {
                            arrayList5.add(obj);
                        }
                        i13++;
                        size3 = i14;
                        r5 = r18;
                        size2 = i15;
                    }
                    i2 = size2;
                    arrayList = new ArrayList(arrayList5.size());
                    int size4 = arrayList5.size();
                    int i16 = 0;
                    while (i16 < size4) {
                        j7 j7Var4 = (j7) arrayList5.get(i16);
                        arrayList.add(new j7(vn0.n(j7Var4.b, i11, i12) - i11, vn0.n(j7Var4.c, i11, i12) - i11, j7Var4.a));
                        i16++;
                        size4 = size4;
                        arrayList5 = arrayList5;
                        arrayList3 = arrayList3;
                    }
                } else {
                    i2 = size2;
                }
                arrayList2 = arrayList3;
                list2 = null;
                r4 = arrayList;
            }
            new k7(strSubstring, r4, list2, list2);
            lr0 lr0Var3 = (lr0) j7Var2.a;
            if (ab1.a(lr0Var3.b, Integer.MIN_VALUE)) {
                lr0Var3 = new lr0(lr0Var3.a, lr0Var.b, lr0Var3.c, lr0Var3.d, lr0Var3.e, lr0Var3.f, lr0Var3.g, lr0Var3.h, lr0Var3.i);
            }
            vb1 vb1Var2 = new vb1(vb1Var.a, lr0Var.a(lr0Var3));
            ?? r19 = r4 == 0 ? qrVar : r4;
            List list4 = this.c;
            ArrayList arrayList6 = new ArrayList(list4.size());
            int size5 = list4.size();
            int i17 = 0;
            while (true) {
                i3 = j7Var2.b;
                if (i17 >= size5) {
                    break;
                }
                Object obj2 = list4.get(i17);
                j7 j7Var5 = (j7) obj2;
                int i18 = i12;
                if (l7.b(i3, i18, j7Var5.b, j7Var5.c)) {
                    arrayList6.add(obj2);
                }
                i17++;
                i12 = i18;
            }
            int i19 = i12;
            ArrayList arrayList7 = new ArrayList(arrayList6.size());
            int size6 = arrayList6.size();
            for (int i20 = 0; i20 < size6; i20++) {
                j7 j7Var6 = (j7) arrayList6.get(i20);
                int i21 = j7Var6.b;
                if (i3 <= i21 && (i4 = j7Var6.c) <= i19) {
                    arrayList7.add(new j7(i21 - i3, i4 - i3, j7Var6.a));
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
            }
            ir0 ir0Var = new ir0(new g5(strSubstring, vb1Var2, r19, arrayList7, fwVar, rnVar), i3, i19);
            ArrayList arrayList8 = arrayList4;
            arrayList8.add(ir0Var);
            i10++;
            qrVar = qrVar;
            size2 = i2;
            arrayList3 = arrayList2;
            arrayList4 = arrayList8;
            k7Var2 = k7Var;
        }
        this.a = arrayList4;
    }
}
