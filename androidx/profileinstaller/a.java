package androidx.profileinstaller;

import defpackage.eo;
import defpackage.g60;
import defpackage.wi0;
import defpackage.z1;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(eo[] eoVarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (eo eoVar : eoVarArr) {
            length += ((((eoVar.g * 2) + 7) & (-8)) / 8) + (eoVar.e * 2) + b(eoVar.a, eoVar.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + eoVar.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, g60.g)) {
            int length2 = eoVarArr.length;
            while (i < length2) {
                eo eoVar2 = eoVarArr[i];
                k(byteArrayOutputStream, eoVar2, b(eoVar2.a, eoVar2.b, bArr));
                j(byteArrayOutputStream, eoVar2);
                i++;
            }
        } else {
            for (eo eoVar3 : eoVarArr) {
                k(byteArrayOutputStream, eoVar3, b(eoVar3.a, eoVar3.b, bArr));
            }
            int length3 = eoVarArr.length;
            while (i < length3) {
                j(byteArrayOutputStream, eoVarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = g60.i;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = g60.h;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return z1.p(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iV = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iV += (int) wi0.V(byteArrayInputStream, 2);
            iArr[i2] = iV;
        }
        return iArr;
    }

    public static eo[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, eo[] eoVarArr) throws IOException {
        byte[] bArr3 = g60.j;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, g60.k)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iV = (int) wi0.V(fileInputStream, 2);
            byte[] bArrU = wi0.U(fileInputStream, (int) wi0.V(fileInputStream, 4), (int) wi0.V(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrU);
            try {
                eo[] eoVarArrF = f(byteArrayInputStream, bArr2, iV, eoVarArr);
                byteArrayInputStream.close();
                return eoVarArrF;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(g60.e, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iV2 = (int) wi0.V(fileInputStream, 1);
        byte[] bArrU2 = wi0.U(fileInputStream, (int) wi0.V(fileInputStream, 4), (int) wi0.V(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrU2);
        try {
            eo[] eoVarArrE = e(byteArrayInputStream2, iV2, eoVarArr);
            byteArrayInputStream2.close();
            return eoVarArrE;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static eo[] e(ByteArrayInputStream byteArrayInputStream, int i, eo[] eoVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new eo[0];
        }
        if (i != eoVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iV = (int) wi0.V(byteArrayInputStream, 2);
            iArr[i2] = (int) wi0.V(byteArrayInputStream, 2);
            strArr[i2] = new String(wi0.T(byteArrayInputStream, iV), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            eo eoVar = eoVarArr[i3];
            if (!eoVar.b.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            eoVar.e = i4;
            eoVar.h = c(byteArrayInputStream, i4);
        }
        return eoVarArr;
    }

    public static eo[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, eo[] eoVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new eo[0];
        }
        if (i != eoVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            wi0.V(byteArrayInputStream, 2);
            String str = new String(wi0.T(byteArrayInputStream, (int) wi0.V(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jV = wi0.V(byteArrayInputStream, 4);
            int iV = (int) wi0.V(byteArrayInputStream, 2);
            eo eoVar = null;
            if (eoVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i3 = 0; i3 < eoVarArr.length; i3++) {
                    if (eoVarArr[i3].b.equals(strSubstring)) {
                        eoVar = eoVarArr[i3];
                        break;
                    }
                }
            }
            if (eoVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            eoVar.d = jV;
            int[] iArrC = c(byteArrayInputStream, iV);
            if (Arrays.equals(bArr, g60.i)) {
                eoVar.e = iV;
                eoVar.h = iArrC;
            }
        }
        return eoVarArr;
    }

    public static eo[] g(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, g60.f)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iV = (int) wi0.V(fileInputStream, 1);
        byte[] bArrU = wi0.U(fileInputStream, (int) wi0.V(fileInputStream, 4), (int) wi0.V(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrU);
        try {
            eo[] eoVarArrH = h(byteArrayInputStream, str, iV);
            byteArrayInputStream.close();
            return eoVarArrH;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static eo[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new eo[0];
        }
        eo[] eoVarArr = new eo[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iV = (int) wi0.V(byteArrayInputStream, 2);
            int iV2 = (int) wi0.V(byteArrayInputStream, 2);
            eoVarArr[i2] = new eo(str, new String(wi0.T(byteArrayInputStream, iV), StandardCharsets.UTF_8), wi0.V(byteArrayInputStream, 4), iV2, (int) wi0.V(byteArrayInputStream, 4), (int) wi0.V(byteArrayInputStream, 4), new int[iV2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            eo eoVar = eoVarArr[i3];
            int iAvailable = byteArrayInputStream.available() - eoVar.f;
            int iV3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = eoVar.i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iV3 += (int) wi0.V(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iV3), 1);
                for (int iV4 = (int) wi0.V(byteArrayInputStream, 2); iV4 > 0; iV4--) {
                    wi0.V(byteArrayInputStream, 2);
                    int iV5 = (int) wi0.V(byteArrayInputStream, 1);
                    if (iV5 != 6 && iV5 != 7) {
                        while (iV5 > 0) {
                            wi0.V(byteArrayInputStream, 1);
                            for (int iV6 = (int) wi0.V(byteArrayInputStream, 1); iV6 > 0; iV6--) {
                                wi0.V(byteArrayInputStream, 2);
                            }
                            iV5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            eoVar.h = c(byteArrayInputStream, eoVar.e);
            int i4 = eoVar.g;
            BitSet bitSetValueOf = BitSet.valueOf(wi0.T(byteArrayInputStream, (((i4 * 2) + 7) & (-8)) / 8));
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = bitSetValueOf.get(i5) ? 2 : 0;
                if (bitSetValueOf.get(i5 + i4)) {
                    i6 |= 4;
                }
                if (i6 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i5));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i5), Integer.valueOf(i6 | num.intValue()));
                }
            }
        }
        return eoVarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, eo[] eoVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = g60.e;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = g60.f;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(eoVarArr, bArr3);
                wi0.l0(byteArrayOutputStream, eoVarArr.length, 1);
                wi0.l0(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrV = wi0.v(bArrA);
                wi0.l0(byteArrayOutputStream, bArrV.length, 4);
                byteArrayOutputStream.write(bArrV);
                return true;
            }
            byte[] bArr4 = g60.h;
            if (Arrays.equals(bArr, bArr4)) {
                wi0.l0(byteArrayOutputStream, eoVarArr.length, 1);
                for (eo eoVar : eoVarArr) {
                    int size = eoVar.i.size() * 4;
                    String strB = b(eoVar.a, eoVar.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    wi0.m0(byteArrayOutputStream, strB.getBytes(charset).length);
                    wi0.m0(byteArrayOutputStream, eoVar.h.length);
                    wi0.l0(byteArrayOutputStream, size, 4);
                    wi0.l0(byteArrayOutputStream, eoVar.c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = eoVar.i.keySet().iterator();
                    while (it.hasNext()) {
                        wi0.m0(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        wi0.m0(byteArrayOutputStream, 0);
                    }
                    for (int i2 : eoVar.h) {
                        wi0.m0(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = g60.g;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA2 = a(eoVarArr, bArr5);
                wi0.l0(byteArrayOutputStream, eoVarArr.length, 1);
                wi0.l0(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrV2 = wi0.v(bArrA2);
                wi0.l0(byteArrayOutputStream, bArrV2.length, 4);
                byteArrayOutputStream.write(bArrV2);
                return true;
            }
            byte[] bArr6 = g60.i;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            wi0.m0(byteArrayOutputStream, eoVarArr.length);
            for (eo eoVar2 : eoVarArr) {
                String strB2 = b(eoVar2.a, eoVar2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                wi0.m0(byteArrayOutputStream, strB2.getBytes(charset2).length);
                TreeMap treeMap = eoVar2.i;
                wi0.m0(byteArrayOutputStream, treeMap.size());
                wi0.m0(byteArrayOutputStream, eoVar2.h.length);
                wi0.l0(byteArrayOutputStream, eoVar2.c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    wi0.m0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : eoVar2.h) {
                    wi0.m0(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            wi0.m0(byteArrayOutputStream2, eoVarArr.length);
            int i4 = 2;
            int i5 = 2;
            for (eo eoVar3 : eoVarArr) {
                wi0.l0(byteArrayOutputStream2, eoVar3.c, 4);
                wi0.l0(byteArrayOutputStream2, eoVar3.d, 4);
                wi0.l0(byteArrayOutputStream2, eoVar3.g, 4);
                String strB3 = b(eoVar3.a, eoVar3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                wi0.m0(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            b bVar = new b(FileSectionType.e, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(bVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < eoVarArr.length) {
                try {
                    eo eoVar4 = eoVarArr[i6];
                    wi0.m0(byteArrayOutputStream3, i6);
                    wi0.m0(byteArrayOutputStream3, eoVar4.e);
                    i7 = i7 + 4 + (eoVar4.e * 2);
                    int[] iArr = eoVar4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    int i9 = i8;
                    while (i8 < length3) {
                        int i10 = iArr[i8];
                        wi0.m0(byteArrayOutputStream3, i10 - i9);
                        i8++;
                        i9 = i10;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            b bVar2 = new b(FileSectionType.f, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(bVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < eoVarArr.length) {
                try {
                    eo eoVar5 = eoVarArr[i11];
                    Iterator it3 = eoVar5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        l(byteArrayOutputStream5, iIntValue, eoVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m(byteArrayOutputStream6, eoVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            wi0.m0(byteArrayOutputStream4, i11);
                            int length4 = byteArray3.length + i4 + byteArray4.length;
                            int i13 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            wi0.l0(byteArrayOutputStream4, length4, 4);
                            wi0.m0(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i13 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                            i4 = 2;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            b bVar3 = new b(FileSectionType.g, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(bVar3);
            long j = 4;
            long size2 = j + j + 4 + ((long) (arrayList2.size() * 16));
            wi0.l0(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                b bVar4 = (b) arrayList2.get(i14);
                wi0.l0(byteArrayOutputStream, bVar4.a.d, 4);
                wi0.l0(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = bVar4.b;
                if (bVar4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrV3 = wi0.v(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrV3);
                    wi0.l0(byteArrayOutputStream, bArrV3.length, 4);
                    wi0.l0(byteArrayOutputStream, length5, 4);
                    length = bArrV3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    wi0.l0(byteArrayOutputStream, bArr7.length, 4);
                    wi0.l0(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i14++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, eo eoVar) throws IOException {
        m(byteArrayOutputStream, eoVar);
        int[] iArr = eoVar.h;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            wi0.m0(byteArrayOutputStream, i3 - i2);
            i++;
            i2 = i3;
        }
        int i4 = eoVar.g;
        byte[] bArr = new byte[(((i4 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : eoVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i4;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, eo eoVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        wi0.m0(byteArrayOutputStream, str.getBytes(charset).length);
        wi0.m0(byteArrayOutputStream, eoVar.e);
        wi0.l0(byteArrayOutputStream, eoVar.f, 4);
        wi0.l0(byteArrayOutputStream, eoVar.c, 4);
        wi0.l0(byteArrayOutputStream, eoVar.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, int i, eo eoVar) throws IOException {
        int iBitCount = Integer.bitCount(i & (-2));
        int i2 = eoVar.g;
        byte[] bArr = new byte[(((iBitCount * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : eoVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, eo eoVar) throws IOException {
        int i = 0;
        for (Map.Entry entry : eoVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                wi0.m0(byteArrayOutputStream, iIntValue - i);
                wi0.m0(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }
}
