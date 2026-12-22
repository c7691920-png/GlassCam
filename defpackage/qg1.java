package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.ellioxf.smoothcam.nativebridge.NativeBridge;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class qg1 {
    public static final int[] a = {30660, 29427, 32170, 30877, 26159, 25368, 27713, 26998, 21522, 20773, 24188, 23371, 17913, 16590, 20375, 19104, 13663, 12392, 16177, 14854, 9396, 8579, 11994, 11245, 5769, 5054, 7399, 6608, 1890, 597, 3340, 2107};
    public static final int[][] b = {new int[0], new int[]{6, 18}, new int[]{6, 22}, new int[]{6, 26}, new int[]{6, 30}, new int[]{6, 34}, new int[]{6, 22, 38}, new int[]{6, 24, 42}, new int[]{6, 26, 46}, new int[]{6, 28, 50}};
    public static final int[][][] c = {new int[][]{new int[]{7, 1, 19, 0, 0}, new int[]{10, 1, 16, 0, 0}, new int[]{13, 1, 13, 0, 0}, new int[]{17, 1, 9, 0, 0}}, new int[][]{new int[]{10, 1, 34, 0, 0}, new int[]{16, 1, 28, 0, 0}, new int[]{22, 1, 22, 0, 0}, new int[]{28, 1, 16, 0, 0}}, new int[][]{new int[]{15, 1, 55, 0, 0}, new int[]{26, 1, 44, 0, 0}, new int[]{18, 2, 17, 0, 0}, new int[]{22, 2, 13, 0, 0}}, new int[][]{new int[]{20, 1, 80, 0, 0}, new int[]{18, 2, 32, 0, 0}, new int[]{26, 2, 24, 0, 0}, new int[]{16, 4, 9, 0, 0}}, new int[][]{new int[]{26, 1, 108, 0, 0}, new int[]{24, 2, 43, 0, 0}, new int[]{18, 2, 15, 2, 16}, new int[]{22, 2, 11, 2, 12}}, new int[][]{new int[]{18, 2, 68, 0, 0}, new int[]{16, 4, 27, 0, 0}, new int[]{24, 4, 19, 0, 0}, new int[]{28, 4, 15, 0, 0}}, new int[][]{new int[]{20, 2, 78, 0, 0}, new int[]{18, 4, 31, 0, 0}, new int[]{18, 2, 14, 4, 15}, new int[]{26, 4, 13, 1, 14}}, new int[][]{new int[]{24, 2, 97, 0, 0}, new int[]{22, 2, 38, 2, 39}, new int[]{22, 4, 18, 2, 19}, new int[]{26, 4, 14, 2, 15}}, new int[][]{new int[]{30, 2, 116, 0, 0}, new int[]{22, 3, 36, 2, 37}, new int[]{20, 4, 16, 4, 17}, new int[]{24, 4, 12, 4, 13}}, new int[][]{new int[]{18, 2, 68, 2, 69}, new int[]{26, 4, 43, 1, 44}, new int[]{24, 6, 19, 2, 20}, new int[]{28, 6, 15, 2, 16}}};
    public static final int[] d = new int[512];
    public static final int[] e = new int[256];

    static {
        int i = 1;
        for (int i2 = 0; i2 < 255; i2++) {
            d[i2] = i;
            e[i] = i2;
            i <<= 1;
            if ((i & 256) != 0) {
                i ^= 285;
            }
        }
        for (int i3 = 255; i3 < 512; i3++) {
            int[] iArr = d;
            iArr[i3] = iArr[i3 - 255];
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:334:0x09ae  */
    public static q7 a(Bitmap bitmap, boolean z, boolean z2) {
        byte[] bArr;
        mw mwVar;
        mw mwVar2;
        pg1 pg1Var;
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iIndexOf;
        int i13;
        int i14;
        int i15;
        float f2;
        float f3;
        og1 og1Var;
        int i16;
        if (bitmap.isRecycled() || !(z || z2)) {
            return new q7(20, null, null);
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width < 64 || height < 64) {
            return new q7(20, null, null);
        }
        int i17 = width * height;
        int[] iArr = new int[i17];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        byte[] bArr2 = new byte[i17];
        int i18 = 0;
        for (int i19 = 0; i19 < i17; i19++) {
            int i20 = iArr[i19];
            bArr2[i19] = (byte) ((((255 & i20) * 29) + ((((i20 >> 8) & 255) * 150) + (((i20 >> 16) & 255) * 77))) >> 8);
        }
        byte b2 = 1;
        if (!z) {
            bArr = bArr2;
            mwVar = null;
            break;
        }
        int i21 = width + 1;
        int[] iArr2 = new int[(height + 1) * i21];
        int i22 = 0;
        while (i22 < height) {
            int i23 = i22 * width;
            int i24 = i22 + 1;
            int i25 = i24 * i21;
            int i26 = i22 * i21;
            int i27 = 0;
            for (int i28 = 0; i28 < width; i28++) {
                i27 += bArr2[i23 + i28] & 255;
                iArr2[i25 + i28 + 1] = iArr2[i26 + i28 + 1] + i27;
            }
            i22 = i24;
        }
        byte[] bArr3 = new byte[i17];
        int iMax = Math.max(7, Math.min(width, height) / 14);
        int i29 = 0;
        while (i29 < height) {
            int iMax2 = Math.max(i18, i29 - iMax);
            int iMin = Math.min(height - 1, i29 + iMax);
            int i30 = i29 * width;
            int i31 = iMax2 * i21;
            int i32 = (iMin + 1) * i21;
            int i33 = i18;
            while (i33 < width) {
                int iMax3 = Math.max(i18, i33 - iMax);
                int iMin2 = Math.min(width - 1, i33 + iMax);
                int i34 = ((iMin - iMax2) + 1) * ((iMin2 - iMax3) + 1);
                int i35 = ((iArr2[(i32 + iMin2) + 1] - iArr2[(i31 + iMin2) + 1]) - iArr2[i32 + iMax3]) + iArr2[i31 + iMax3];
                int i36 = i30 + i33;
                bArr3[i36] = ((bArr2[i36] & 255) * i34) * 100 < i35 * 88 ? (byte) 1 : (byte) 0;
                i33++;
                i18 = 0;
            }
            i29++;
            i18 = 0;
        }
        ArrayList arrayList = new ArrayList();
        int[] iArr3 = new int[5];
        int iMax4 = Math.max(1, height / 160);
        int i37 = iMax4;
        while (true) {
            float f4 = 0.5f;
            if (i37 >= height - iMax4) {
                break;
            }
            iArr3[4] = 0;
            iArr3[3] = 0;
            iArr3[2] = 0;
            iArr3[b2] = 0;
            iArr3[0] = 0;
            int i38 = i37 * width;
            int i39 = 0;
            int i40 = 0;
            while (i40 < width) {
                if (bArr3[i38 + i40] == b2) {
                    if ((i39 & 1) == b2) {
                        i39++;
                    }
                    iArr3[i39] = iArr3[i39] + b2;
                    i16 = i38;
                } else if ((i39 & 1) != 0) {
                    i16 = i38;
                    iArr3[i39] = iArr3[i39] + b2;
                } else if (i39 != 4) {
                    i16 = i38;
                    int i41 = i39 + 1;
                    iArr3[i41] = iArr3[i41] + b2;
                    i39 = i41;
                } else if (e(iArr3)) {
                    int i42 = iArr3[4];
                    int i43 = iArr3[3];
                    int i44 = iArr3[2];
                    float f5 = ((i40 - i42) - i43) - (i44 * f4);
                    float f6 = ((((iArr3[0] + iArr3[b2]) + i44) + i43) + i42) / 7.0f;
                    int iRound = Math.round(f5);
                    if (iRound >= 2 && iRound < width - 2) {
                        int[] iArr4 = new int[5];
                        int i45 = i37;
                        while (true) {
                            if (i45 < 0) {
                                i16 = i38;
                                break;
                            }
                            i16 = i38;
                            if (bArr3[(i45 * width) + iRound] != b2) {
                                break;
                            }
                            iArr4[2] = iArr4[2] + 1;
                            i45--;
                            i38 = i16;
                        }
                        if (i45 >= 0) {
                            while (i45 >= 0 && bArr3[(i45 * width) + iRound] == 0) {
                                iArr4[b2] = iArr4[b2] + b2;
                                i45--;
                            }
                            if (i45 >= 0) {
                                while (i45 >= 0 && bArr3[(i45 * width) + iRound] == b2) {
                                    iArr4[0] = iArr4[0] + 1;
                                    i45--;
                                }
                                int i46 = i37 + 1;
                                while (i46 < height && bArr3[(i46 * width) + iRound] == b2) {
                                    iArr4[2] = iArr4[2] + 1;
                                    i46++;
                                }
                                if (i46 < height) {
                                    while (i46 < height && bArr3[(i46 * width) + iRound] == 0) {
                                        iArr4[3] = iArr4[3] + 1;
                                        i46++;
                                    }
                                    if (i46 < height) {
                                        while (i46 < height && bArr3[(i46 * width) + iRound] == b2) {
                                            iArr4[4] = iArr4[4] + 1;
                                            i46++;
                                        }
                                        if (e(iArr4)) {
                                            int i47 = iArr4[4];
                                            int i48 = iArr4[3];
                                            int i49 = iArr4[2];
                                            float f7 = ((i46 - i47) - i48) - (i49 * 0.5f);
                                            float f8 = ((((((iArr4[0] + iArr4[1]) + i49) + i48) + i47) / 7.0f) + f6) * 0.5f;
                                            Iterator it = arrayList.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    og1 og1Var2 = new og1();
                                                    og1Var2.d = 1;
                                                    og1Var2.a = f5;
                                                    og1Var2.b = f7;
                                                    og1Var2.c = f8;
                                                    arrayList.add(og1Var2);
                                                    break;
                                                }
                                                og1 og1Var3 = (og1) it.next();
                                                float f9 = 2.2f * f8;
                                                if (Math.abs(og1Var3.a - f5) < f9 && Math.abs(og1Var3.b - f7) < f9) {
                                                    int i50 = og1Var3.d;
                                                    int i51 = i50 + 1;
                                                    float f10 = i50;
                                                    float f11 = (og1Var3.a * f10) + f5;
                                                    float f12 = i51;
                                                    og1Var3.a = f11 / f12;
                                                    og1Var3.b = ((og1Var3.b * f10) + f7) / f12;
                                                    og1Var3.c = ((og1Var3.c * f10) + f8) / f12;
                                                    og1Var3.d = i51;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i16 = i38;
                    }
                    iArr3[0] = iArr3[2];
                    iArr3[1] = iArr3[3];
                    iArr3[2] = iArr3[4];
                    iArr3[3] = 1;
                    iArr3[4] = 0;
                    i39 = 3;
                } else {
                    i16 = i38;
                    byte b3 = b2;
                    iArr3[0] = iArr3[2];
                    iArr3[b3] = iArr3[3];
                    iArr3[2] = iArr3[4];
                    iArr3[3] = b3;
                    iArr3[4] = 0;
                    i39 = 3;
                }
                i40++;
                i38 = i16;
                b2 = 1;
                f4 = 0.5f;
            }
            i37 += iMax4;
            b2 = 1;
        }
        if (arrayList.size() >= 3) {
            arrayList.sort(new i3(15));
            int iMin3 = Math.min(arrayList.size(), 8);
            float f13 = Float.MAX_VALUE;
            int i52 = 0;
            og1[] og1VarArr = null;
            while (i52 < iMin3) {
                int i53 = i52 + 1;
                int i54 = i53;
                while (i54 < iMin3) {
                    int i55 = i54 + 1;
                    int i56 = i55;
                    while (i56 < iMin3) {
                        og1 og1Var4 = (og1) arrayList.get(i52);
                        og1 og1Var5 = (og1) arrayList.get(i54);
                        og1 og1Var6 = (og1) arrayList.get(i56);
                        ArrayList arrayList2 = arrayList;
                        float f14 = og1Var4.c;
                        int i57 = iMin3;
                        int i58 = i52;
                        float f15 = ((og1Var5.c + f14) + og1Var6.c) / 3.0f;
                        float f16 = 0.45f * f15;
                        if (Math.abs(f14 - f15) > f16 || Math.abs(og1Var5.c - f15) > f16 || Math.abs(og1Var6.c - f15) > f16) {
                            og1VarArr = og1VarArr;
                        } else {
                            float fC = c(og1Var4, og1Var5);
                            float fC2 = c(og1Var5, og1Var6);
                            float fC3 = c(og1Var6, og1Var4);
                            if (fC >= fC2 && fC >= fC3) {
                                f2 = 10.0f;
                                fC2 = fC;
                                fC = fC3;
                                og1Var = og1Var5;
                                og1Var5 = og1Var6;
                                f3 = fC2;
                            } else if (fC2 < fC || fC2 < fC3) {
                                f2 = 10.0f;
                                f3 = fC2;
                                fC2 = fC3;
                                og1Var = og1Var6;
                            } else {
                                f2 = 10.0f;
                                og1Var = og1Var6;
                                f3 = fC3;
                                og1Var5 = og1Var4;
                                og1Var4 = og1Var5;
                            }
                            float f17 = f15 * f2;
                            if (fC >= f17 && f3 >= f17) {
                                i14 = i53;
                                i13 = i54;
                                float fAbs = Math.abs(fC - f3) / Math.max(1.0f, Math.max(fC, f3));
                                double d2 = fC;
                                i15 = i55;
                                float fAbs2 = Math.abs(fC2 - ((float) Math.hypot(d2, f3))) / Math.max(1.0f, fC2);
                                if (fAbs < 0.24f && fAbs2 < 0.2f) {
                                    float f18 = fAbs + fAbs2;
                                    if (f18 < f13) {
                                        float f19 = og1Var4.a;
                                        float f20 = og1Var5.a;
                                        float f21 = og1Var.b;
                                        float f22 = og1Var5.b;
                                        og1VarArr = ((f21 - f22) * (f19 - f20)) - ((og1Var.a - f20) * (og1Var4.b - f22)) > 0.0f ? new og1[]{og1Var5, og1Var4, og1Var} : new og1[]{og1Var5, og1Var, og1Var4};
                                        f13 = f18;
                                    }
                                }
                                i56++;
                                i55 = i15;
                                arrayList = arrayList2;
                                iMin3 = i57;
                                i52 = i58;
                                i53 = i14;
                                i54 = i13;
                            }
                            og1VarArr = og1VarArr;
                            i56++;
                            i55 = i15;
                            arrayList = arrayList2;
                            iMin3 = i57;
                            i52 = i58;
                            i53 = i14;
                            i54 = i13;
                        }
                        i14 = i53;
                        i13 = i54;
                        i15 = i55;
                        og1VarArr = og1VarArr;
                        i56++;
                        i55 = i15;
                        arrayList = arrayList2;
                        iMin3 = i57;
                        i52 = i58;
                        i53 = i14;
                        i54 = i13;
                    }
                    i54 = i55;
                    arrayList = arrayList;
                }
                i52 = i53;
            }
            if (og1VarArr != null) {
                og1 og1Var7 = og1VarArr[0];
                og1 og1Var8 = og1VarArr[1];
                og1 og1Var9 = og1VarArr[2];
                float f23 = ((og1Var7.c + og1Var8.c) + og1Var9.c) / 3.0f;
                int iMax5 = Math.max(1, Math.min(10, Math.round((Math.round(((c(og1Var7, og1Var9) + c(og1Var7, og1Var8)) * 0.5f) / Math.max(1.0f, f23)) - 10) / 4.0f)));
                int i59 = 2;
                int[] iArr5 = iMax5 == 1 ? new int[]{1, 2} : iMax5 == 10 ? new int[]{10, 9} : new int[]{iMax5, iMax5 - 1, iMax5 + 1};
                int length = iArr5.length;
                int i60 = 0;
                while (true) {
                    if (i60 >= length) {
                        bArr = bArr2;
                        mwVar = null;
                        break;
                    }
                    int i61 = iArr5[i60];
                    int i62 = (i61 * 4) + 17;
                    int[] iArr6 = new int[i59];
                    iArr6[1] = i62;
                    iArr6[0] = i62;
                    boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr6);
                    float f24 = i62 - 7.0f;
                    float f25 = og1Var8.a;
                    int[] iArr7 = iArr5;
                    float f26 = og1Var7.a;
                    float f27 = (f25 - f26) / f24;
                    int i63 = length;
                    float f28 = og1Var8.b;
                    bArr = bArr2;
                    float f29 = og1Var7.b;
                    float f30 = (f28 - f29) / f24;
                    int i64 = i60;
                    float f31 = (og1Var9.a - f26) / f24;
                    float f32 = f23;
                    float f33 = (og1Var9.b - f29) / f24;
                    float f34 = (f26 - (f27 * 3.5f)) - (f31 * 3.5f);
                    float f35 = (f29 - (f30 * 3.5f)) - (3.5f * f33);
                    int i65 = 0;
                    while (i65 < i62) {
                        og1 og1Var10 = og1Var7;
                        float f36 = i65 + 0.5f;
                        og1 og1Var11 = og1Var9;
                        int i66 = 0;
                        while (i66 < i62) {
                            og1 og1Var12 = og1Var8;
                            float f37 = i66 + 0.5f;
                            float f38 = f27;
                            int iD = z1.d(f36, f31, (f37 * f27) + f34);
                            int iD2 = z1.d(f36, f33, (f37 * f30) + f35);
                            if (iD >= 0 && iD < width && iD2 >= 0 && iD2 < height) {
                                zArr[i65][i66] = bArr3[(iD2 * width) + iD] == 1;
                            }
                            i66++;
                            og1Var8 = og1Var12;
                            f27 = f38;
                        }
                        i65++;
                        og1Var7 = og1Var10;
                        og1Var9 = og1Var11;
                    }
                    og1 og1Var13 = og1Var7;
                    og1 og1Var14 = og1Var8;
                    og1 og1Var15 = og1Var9;
                    String strB = b(zArr, i61, i62);
                    if (strB != null && !strB.isEmpty()) {
                        float f39 = og1Var14.a;
                        float f40 = og1Var15.a + f39;
                        float f41 = og1Var13.a;
                        float f42 = f40 - f41;
                        float f43 = (og1Var14.b + og1Var15.b) - og1Var13.b;
                        float f44 = 3.8f * f32;
                        float fMin = Math.min(Math.min(f41, f39), Math.min(og1Var15.a, f42)) - f44;
                        float fMax = Math.max(Math.max(og1Var13.a, og1Var14.a), Math.max(og1Var15.a, f42)) + f44;
                        float fMin2 = Math.min(Math.min(og1Var13.b, og1Var14.b), Math.min(og1Var15.b, f43)) - f44;
                        float fMax2 = Math.max(Math.max(og1Var13.b, og1Var14.b), Math.max(og1Var15.b, f43)) + f44;
                        float f45 = width;
                        float f46 = height;
                        RectF rectF = new RectF(Math.max(0.0f, fMin / f45), Math.max(0.0f, fMin2 / f46), Math.min(1.0f, fMax / f45), Math.min(1.0f, fMax2 / f46));
                        String strTrim = strB.trim();
                        String lowerCase = strTrim.toLowerCase(Locale.US);
                        if (!lowerCase.startsWith("http://") && !lowerCase.startsWith("https://")) {
                            if (!strTrim.startsWith("WIFI:")) {
                                String strReplace = strTrim.replace('\n', ' ');
                                if (strReplace.length() > 28) {
                                    strReplace = strReplace.substring(0, 27) + "…";
                                }
                                mwVar = new mw(strTrim, strReplace, "text", rectF);
                                break;
                            }
                            int iIndexOf2 = strTrim.indexOf("S:");
                            mwVar = new mw(strTrim, (iIndexOf2 < 0 || (iIndexOf = strTrim.indexOf(59, (i12 = iIndexOf2 + 2))) <= i12) ? "Wi-Fi" : "Wi-Fi: " + strTrim.substring(i12, iIndexOf), "wifi", rectF);
                            break;
                        }
                        String strReplaceFirst = strTrim.replaceFirst("^https?://", "");
                        int iIndexOf3 = strReplaceFirst.indexOf(47);
                        if (iIndexOf3 > 0) {
                            strReplaceFirst = strReplaceFirst.substring(0, iIndexOf3);
                        }
                        if (strReplaceFirst.length() > 26) {
                            strReplaceFirst = strReplaceFirst.substring(0, 25) + "…";
                        }
                        mwVar = new mw(strTrim, strReplaceFirst, "url", rectF);
                        break;
                    }
                    i60 = i64 + 1;
                    og1Var9 = og1Var15;
                    og1Var7 = og1Var13;
                    iArr5 = iArr7;
                    length = i63;
                    f23 = f32;
                    i59 = 2;
                    og1Var8 = og1Var14;
                    bArr2 = bArr;
                }
            } else {
                bArr = bArr2;
                mwVar = null;
            }
        } else {
            bArr = bArr2;
            mwVar = null;
        }
        if (z2 && mwVar == null) {
            int iMax6 = Math.max(8, width / 28);
            int iMax7 = Math.max(8, height / 28);
            int i67 = width / iMax6;
            int i68 = height / iMax7;
            if (i67 < 6 || i68 < 6) {
                mwVar2 = mwVar;
            } else {
                int i69 = i67 * i68;
                float[] fArr = new float[i69];
                int i70 = 1;
                while (true) {
                    i = i68 - 1;
                    if (i70 >= i) {
                        break;
                    }
                    int i71 = i70 * iMax7;
                    int iMin4 = Math.min(height - 2, i71 + iMax7);
                    int i72 = 1;
                    while (i72 < i67 - 1) {
                        int i73 = i72 * iMax6;
                        int iMin5 = Math.min(width - 2, i73 + iMax6);
                        mw mwVar3 = mwVar;
                        int i74 = i68;
                        int i75 = height;
                        int i76 = i71;
                        int i77 = 0;
                        int i78 = 0;
                        int i79 = 0;
                        int i80 = 0;
                        int i81 = 0;
                        int i82 = 255;
                        while (i76 < iMin4) {
                            int i83 = i76 * width;
                            int i84 = iMax6;
                            int i85 = iMax7;
                            int i86 = iMin4;
                            int i87 = i73;
                            int i88 = i82;
                            int i89 = i81;
                            int i90 = i80;
                            int i91 = i79;
                            byte b4 = 0;
                            while (i87 < iMin5) {
                                int i92 = i83 + i87;
                                int i93 = iMin5;
                                int i94 = i69;
                                int i95 = bArr[i92] & 255;
                                if (i95 < i88) {
                                    i88 = i95;
                                }
                                if (i95 > i89) {
                                    i89 = i95;
                                }
                                int i96 = i88;
                                int i97 = (bArr[i92 + 1] & 255) - (bArr[i92 - 1] & 255);
                                int i98 = i89;
                                int i99 = (bArr[((i76 + 1) * width) + i87] & 255) - (bArr[((i76 - 1) * width) + i87] & 255);
                                if (Math.abs(i97) > 34) {
                                    i90++;
                                    byte b5 = i97 > 0 ? (byte) 1 : (byte) -1;
                                    if (b4 != 0 && b5 != b4) {
                                        i91++;
                                    }
                                    b4 = b5;
                                }
                                if (Math.abs(i99) > 34) {
                                    i77++;
                                }
                                i78++;
                                i87++;
                                i88 = i96;
                                iMin5 = i93;
                                i69 = i94;
                                i89 = i98;
                            }
                            i76 += 2;
                            i82 = i88;
                            i79 = i91;
                            i80 = i90;
                            i81 = i89;
                            iMin4 = i86;
                            iMax7 = i85;
                            iMax6 = i84;
                        }
                        int i100 = iMax6;
                        int i101 = iMax7;
                        int i102 = i69;
                        int i103 = iMin4;
                        int i104 = i81 - i82;
                        if (i78 > 8 && i104 >= 58) {
                            if (i79 >= 4) {
                                float f47 = i78;
                                float f48 = i80 / f47;
                                float f49 = i77 / f47;
                                if (f48 >= 0.08f && f48 <= 0.56f && f49 >= 0.04f && f49 <= 0.52f) {
                                    fArr[(i70 * i67) + i72] = Math.min(1.0f, (i104 / 135.0f) * (i79 / 12.0f));
                                }
                            }
                        }
                        i72++;
                        i68 = i74;
                        i71 = i76;
                        mwVar = mwVar3;
                        height = i75;
                        iMin4 = i103;
                        iMax7 = i101;
                        iMax6 = i100;
                        i69 = i102;
                    }
                    i70++;
                    iMax7 = iMax7;
                    iMax6 = iMax6;
                }
                int i105 = iMax6;
                mwVar2 = mwVar;
                int i106 = iMax7;
                int i107 = i69;
                int i108 = height;
                boolean[] zArr2 = new boolean[i107];
                int[] iArr8 = new int[i107];
                int[] iArr9 = new int[i107];
                float f50 = 0.0f;
                int i109 = 0;
                int i110 = 0;
                int i111 = 0;
                int i112 = 0;
                int i113 = 0;
                int i114 = 1;
                while (i114 < i) {
                    int i115 = i113;
                    int i116 = 1;
                    while (true) {
                        i2 = i109;
                        int i117 = i67 - 1;
                        if (i116 < i117) {
                            int i118 = (i114 * i67) + i116;
                            if (zArr2[i118] || fArr[i118] < 0.34f) {
                                i3 = width;
                                f = f50;
                                i4 = i110;
                                i5 = i111;
                                i6 = i112;
                                i7 = i;
                                i8 = i116;
                                i9 = i114;
                                i10 = i115;
                            } else {
                                iArr8[0] = i116;
                                iArr9[0] = i114;
                                zArr2[i118] = true;
                                i3 = width;
                                i4 = i110;
                                i5 = i111;
                                i6 = i112;
                                i112 = i116;
                                int i119 = i114;
                                i9 = i119;
                                i10 = i115;
                                int i120 = 0;
                                int i121 = 1;
                                float f51 = 0.0f;
                                int i122 = i112;
                                while (i120 < i121) {
                                    int i123 = i116;
                                    int i124 = iArr8[i120];
                                    float f52 = f50;
                                    int i125 = iArr9[i120];
                                    int i126 = i120 + 1;
                                    f51 += fArr[(i125 * i67) + i124];
                                    if (i124 < i122) {
                                        i122 = i124;
                                    }
                                    if (i124 > i112) {
                                        i112 = i124;
                                    }
                                    if (i125 < i114) {
                                        i114 = i125;
                                    }
                                    if (i125 > i119) {
                                        i119 = i125;
                                    }
                                    int i127 = i119;
                                    int i128 = -1;
                                    for (int i129 = 1; i128 <= i129; i129 = 1) {
                                        int i130 = i121;
                                        int i131 = i125 + i128;
                                        if (i131 < i129 || i131 >= i) {
                                            i11 = i125;
                                        } else {
                                            int i132 = -2;
                                            while (i132 <= 2) {
                                                int i133 = i124 + i132;
                                                int i134 = i125;
                                                if (i133 >= 1 && i133 < i117) {
                                                    int i135 = (i131 * i67) + i133;
                                                    if (!zArr2[i135] && fArr[i135] >= 0.28f) {
                                                        zArr2[i135] = true;
                                                        iArr8[i130] = i133;
                                                        iArr9[i130] = i131;
                                                        i130++;
                                                    }
                                                }
                                                i132++;
                                                i125 = i134;
                                            }
                                            i11 = i125;
                                        }
                                        i121 = i130;
                                        i128++;
                                        i = i;
                                        i125 = i11;
                                    }
                                    i116 = i123;
                                    f50 = f52;
                                    i119 = i127;
                                    i120 = i126;
                                }
                                f = f50;
                                i7 = i;
                                i8 = i116;
                                int i136 = (i112 - i122) + 1;
                                if (i121 >= 5 && i136 >= 3 && i121 <= i107 * 0.58f && f51 > f) {
                                    i109 = i121;
                                    i111 = i114;
                                    i110 = i122;
                                    f50 = f51;
                                    i115 = i119;
                                }
                                i116 = i8 + 1;
                                i = i7;
                                width = i3;
                                i114 = i9;
                            }
                            i109 = i2;
                            i110 = i4;
                            i111 = i5;
                            i112 = i6;
                            i115 = i10;
                            f50 = f;
                            i116 = i8 + 1;
                            i = i7;
                            width = i3;
                            i114 = i9;
                        }
                    }
                    i114++;
                    i109 = i2;
                    i = i;
                    i113 = i115;
                }
                int i137 = width;
                if (i109 >= 5 && f50 >= 2.6f) {
                    float f53 = i105 * 0.3f;
                    float f54 = i137;
                    float fMax3 = Math.max(0.03f, ((i110 * i105) - f53) / f54);
                    float f55 = i106 * 0.3f;
                    float f56 = i108;
                    float fMax4 = Math.max(0.03f, ((i111 * i106) - f55) / f56);
                    float fMin3 = Math.min(0.97f, (((i112 + 1) * i105) + f53) / f54);
                    float fMin4 = Math.min(0.97f, (((i113 + 1) * i106) + f55) / f56);
                    if (fMin3 - fMax3 >= 0.1f && fMin4 - fMax4 >= 0.04f) {
                        RectF rectF2 = new RectF(fMax3, fMax4, fMin3, fMin4);
                        Math.min(1.0f, f50 / 10.0f);
                        pg1Var = new pg1(rectF2);
                    }
                }
            }
            pg1Var = null;
        } else {
            mwVar2 = mwVar;
            pg1Var = null;
        }
        return new q7(20, mwVar2, pg1Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0215 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0217  */
    /* JADX WARN: Code duplicated, block: B:105:0x0222  */
    /* JADX WARN: Code duplicated, block: B:110:0x024c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x024e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0257  */
    /* JADX WARN: Code duplicated, block: B:116:0x0259  */
    /* JADX WARN: Code duplicated, block: B:120:0x026c  */
    /* JADX WARN: Code duplicated, block: B:122:0x026f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0273  */
    /* JADX WARN: Code duplicated, block: B:129:0x0287  */
    /* JADX WARN: Code duplicated, block: B:131:0x028a A[LOOP:14: B:130:0x0288->B:131:0x028a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b8 A[LOOP:17: B:139:0x02b6->B:140:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:146:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:151:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:153:0x0300 A[LOOP:20: B:152:0x02fe->B:153:0x0300, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x031c  */
    /* JADX WARN: Code duplicated, block: B:157:0x031f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0327  */
    /* JADX WARN: Code duplicated, block: B:160:0x0329  */
    /* JADX WARN: Code duplicated, block: B:164:0x033a A[LOOP:21: B:162:0x0336->B:164:0x033a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x0353  */
    /* JADX WARN: Code duplicated, block: B:172:0x0377  */
    /* JADX WARN: Code duplicated, block: B:174:0x037f  */
    /* JADX WARN: Code duplicated, block: B:176:0x038e A[LOOP:23: B:175:0x038c->B:176:0x038e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x03a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:186:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:188:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:191:0x03cc A[LOOP:25: B:189:0x03c6->B:191:0x03cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e9 A[LOOP:27: B:196:0x03e7->B:197:0x03e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x03fc A[LOOP:28: B:199:0x03fa->B:200:0x03fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0418  */
    /* JADX WARN: Code duplicated, block: B:206:0x041e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0420  */
    /* JADX WARN: Code duplicated, block: B:211:0x0435  */
    /* JADX WARN: Code duplicated, block: B:213:0x043b A[LOOP:30: B:212:0x0439->B:213:0x043b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x044a A[LOOP:29: B:210:0x0433->B:217:0x044a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x0455 A[LOOP:18: B:219:0x0451->B:221:0x0455, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x05f8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:338:0x0106 A[EDGE_INSN: B:338:0x0106->B:37:0x0106 BREAK  A[LOOP:4: B:34:0x00f8->B:36:0x00fb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0374 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0374 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0374 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0374 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0374 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x02cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb A[LOOP:4: B:34:0x00f8->B:36:0x00fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:371:0x0368 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:42:0x011b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x017f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:66:0x0189  */
    /* JADX WARN: Code duplicated, block: B:70:0x0191  */
    /* JADX WARN: Code duplicated, block: B:72:0x0199  */
    /* JADX WARN: Code duplicated, block: B:73:0x019f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fc  */
    public static String b(boolean[][] zArr, int i, int i2) {
        char c2;
        int i3;
        boolean[][] zArr2;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int length;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        byte[] bArr;
        int i15;
        int i16;
        int i17;
        boolean z;
        int i18;
        int i19;
        int[][] iArr2;
        int[] iArr3;
        int i20;
        int iMax;
        int i21;
        int i22;
        int i23;
        int i24;
        byte[] bArr2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String string;
        int iG;
        int iG2;
        int iG3;
        int i30;
        int iG4;
        int iG5;
        int iG6;
        int[] iArr4;
        int length2;
        int[] iArr5;
        int i31;
        boolean z2;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        int i32;
        int i33;
        int i34;
        int i35;
        int[] iArr9;
        byte[] bArr3;
        int i36;
        int i37;
        int i38;
        int[] iArr10;
        int[] iArr11;
        int i39;
        int i40;
        int[][] iArr12;
        int[] iArr13;
        int[] iArr14;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int iD;
        int i46;
        int i47;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int i48;
        int[] iArr15;
        int i49;
        int i50;
        int iD6;
        int i51;
        int iD7;
        int iD8;
        int i52;
        int i53;
        int iD9;
        int[] iArr16;
        int i54;
        int iD10;
        int i55;
        int i56;
        int i57;
        int i58;
        int i59;
        int i60;
        int iD11;
        int i61;
        int i62;
        int i63;
        int i64;
        int i65;
        int i66;
        int i67;
        int i68;
        int i69;
        int i70;
        int i71;
        int i72;
        int i73;
        boolean[][] zArr3;
        int i74;
        int length3;
        int i75;
        int i76;
        int i77 = i2;
        int i78 = 0;
        int[][] iArr17 = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
        int i79 = 0;
        for (int i80 = 0; i80 < 15; i80++) {
            int[] iArr18 = iArr17[i80];
            i79 = (i79 << 1) | (zArr[iArr18[0]][iArr18[1]] ? 1 : 0);
        }
        int i81 = 0;
        for (int i82 = 0; i82 < 7; i82++) {
            i81 = (zArr[(i77 + (-1)) - i82][8] ? 1 : 0) | (i81 << 1);
        }
        int i83 = 0;
        for (int i84 = 8; i83 < i84; i84 = 8) {
            i81 = (zArr[i84][(i77 + (-8)) + i83] ? 1 : 0) | (i81 << 1);
            i83++;
        }
        int i85 = -1;
        int i86 = 4;
        for (int i87 = 0; i87 < 32; i87++) {
            int[] iArr19 = a;
            int iMin = Math.min(Integer.bitCount(iArr19[i87] ^ i79), Integer.bitCount(iArr19[i87] ^ i81));
            if (iMin < i86) {
                i85 = i87;
                i86 = iMin;
            }
        }
        if (i85 < 0) {
            return null;
        }
        int i88 = i85 >> 3;
        int i89 = i85 & 7;
        if (i88 != 1) {
            if (i88 == 0) {
                c2 = 1;
            } else if (i88 == 3) {
                i3 = 2;
                c2 = 2;
            } else {
                c2 = 3;
                i3 = 2;
            }
            int[] iArr20 = new int[i3];
            iArr20[1] = i77;
            iArr20[0] = i77;
            zArr2 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr20);
            f(zArr2, 0, 0, 9, 9);
            i4 = i77 - 8;
            f(zArr2, 0, i4, 9, i77);
            f(zArr2, i4, 0, i77, 9);
            i5 = 0;
            while (true) {
                i6 = 6;
                if (i5 < i77) {
                    break;
                }
                zArr2[6][i5] = true;
                zArr2[i5][6] = true;
                i5++;
            }
            if (i >= 7) {
                int i90 = i77 - 11;
                f(zArr2, 0, i90, 6, i4);
                f(zArr2, i90, 0, i4, 6);
            }
            int i91 = i - 1;
            iArr = b[i91];
            length = iArr.length;
            i7 = 0;
            while (i7 < length) {
                i74 = iArr[i7];
                length3 = iArr.length;
                i75 = i78;
                while (i75 < length3) {
                    i76 = iArr[i75];
                    if ((i74 == i6 || i76 != i6) && ((i74 != i6 || i76 != i77 - 7) && (i74 != i77 - 7 || i76 != i6))) {
                        f(zArr2, i74 - 2, i76 - 2, i74 + 3, i76 + 3);
                    }
                    i75++;
                    i6 = 6;
                }
                i7++;
                i78 = 0;
                i6 = 6;
            }
            int[] iArr21 = c[i91][c2];
            i8 = iArr21[0];
            i9 = iArr21[1];
            i10 = iArr21[2];
            i11 = iArr21[3];
            i12 = iArr21[4];
            i13 = i9 + i11;
            i14 = ((i12 + i8) * i11) + ((i10 + i8) * i9);
            bArr = new byte[i14];
            i15 = i77 - 1;
            i16 = i15;
            i17 = 0;
            z = true;
            i18 = 0;
            i19 = 0;
            while (i16 > 0) {
                if (i16 == 6) {
                    i16--;
                }
                i64 = 0;
                while (i64 < i77) {
                    if (z) {
                        i65 = i15 - i64;
                    } else {
                        i65 = i64;
                    }
                    int i92 = i15;
                    i66 = 0;
                    while (i66 < 2) {
                        i67 = i16 - i66;
                        if (zArr2[i65][i67]) {
                            i72 = i89;
                            zArr3 = zArr2;
                        } else {
                            boolean z3 = zArr[i65][i67];
                            switch (i89) {
                                case 0:
                                    if (((i65 + i67) & 1) == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                case 1:
                                    if ((i65 & 1) == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                case 2:
                                    if (i67 % 3 == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                    if ((i65 + i67) % 3 == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                case 4:
                                    if ((((i67 / 3) + (i65 >> 1)) & 1) == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                case 5:
                                    i68 = i67 * i65;
                                    if ((i68 % 3) + (i68 & 1) == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                case 6:
                                    i70 = i67 * i65;
                                    if ((((i70 % 3) + (i70 & 1)) & 1) == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                                default:
                                    if (((((i67 * i65) % 3) + ((i65 + i67) & 1)) & 1) == 0) {
                                        i69 = 1;
                                    } else {
                                        i69 = 0;
                                    }
                                    break;
                            }
                            i71 = (i18 << 1) | ((z3 ? 1 : 0) ^ i69);
                            i72 = i89;
                            i73 = i19 + 1;
                            zArr3 = zArr2;
                            if (i73 == 8) {
                                if (i17 < i14) {
                                    bArr[i17] = (byte) i71;
                                    i17++;
                                }
                                i18 = 0;
                                i19 = 0;
                            } else {
                                i19 = i73;
                                i18 = i71;
                            }
                        }
                        i66++;
                        i89 = i72;
                        zArr2 = zArr3;
                    }
                    i64++;
                    i77 = i2;
                    i15 = i92;
                }
                z = !z;
                i16 -= 2;
                i77 = i2;
            }
            if (i17 < i14) {
                return null;
            }
            iArr2 = new int[i13][];
            iArr3 = new int[i13];
            for (i20 = 0; i20 < i13; i20++) {
                if (i20 < i9) {
                    i63 = i10;
                } else {
                    i63 = i12;
                }
                iArr3[i20] = i63;
                iArr2[i20] = new int[i63 + i8];
            }
            iMax = Math.max(i10, i12);
            i22 = 0;
            for (i21 = 0; i21 < iMax; i21++) {
                for (i62 = 0; i62 < i13; i62++) {
                    if (i21 < iArr3[i62]) {
                        iArr2[i62][i21] = bArr[i22] & 255;
                        i22++;
                    }
                }
            }
            for (i23 = 0; i23 < i8; i23++) {
                i61 = 0;
                while (i61 < i13) {
                    iArr2[i61][iArr3[i61] + i23] = bArr[i22] & 255;
                    i61++;
                    i22++;
                }
            }
            i24 = (i11 * i12) + (i9 * i10);
            bArr2 = new byte[i24];
            i25 = 0;
            i26 = 0;
            while (i25 < i13) {
                iArr4 = iArr2[i25];
                length2 = iArr4.length;
                iArr5 = new int[i8];
                i31 = 0;
                z2 = false;
                while (true) {
                    iArr6 = d;
                    if (i31 < i8) {
                        i59 = iArr6[i31];
                        iD11 = 0;
                        for (int i93 : iArr4) {
                            iD11 = d(iD11, i59) ^ i93;
                        }
                        iArr5[i31] = iD11;
                        if (iD11 != 0) {
                            z2 = true;
                        }
                        i31++;
                    } else {
                        if (z2) {
                            int i94 = i8 + 1;
                            iArr7 = new int[i94];
                            int[] iArr22 = new int[i94];
                            iArr7[0] = 1;
                            iArr22[0] = 1;
                            iArr8 = iArr22;
                            i32 = 0;
                            i33 = 0;
                            i34 = 1;
                            i35 = 1;
                            while (true) {
                                iArr9 = e;
                                if (i32 < i8) {
                                    int i95 = i26;
                                    i53 = 1;
                                    int i96 = i13;
                                    iD9 = iArr5[i32];
                                    while (i53 <= i33) {
                                        iD9 ^= d(iArr7[i53], iArr5[i32 - i53]);
                                        i53++;
                                        i24 = i24;
                                        bArr2 = bArr2;
                                    }
                                    byte[] bArr4 = bArr2;
                                    int i97 = i24;
                                    if (iD9 == 0) {
                                        i35++;
                                    } else {
                                        iArr16 = (int[]) iArr7.clone();
                                        if (i34 == 0) {
                                            i54 = 0;
                                        } else {
                                            i54 = iArr6[255 - iArr9[i34]];
                                        }
                                        iD10 = d(iD9, i54);
                                        i55 = 0;
                                        while (true) {
                                            i56 = i55 + i35;
                                            if (i56 <= i8) {
                                                iArr7[i56] = iArr7[i56] ^ d(iD10, iArr8[i55]);
                                                i55++;
                                                iD9 = iD9;
                                            } else {
                                                i57 = iD9;
                                                if (i33 * 2 <= i32) {
                                                    i33 = (i32 + 1) - i33;
                                                    iArr8 = iArr16;
                                                    i34 = i57;
                                                    i35 = 1;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    i32++;
                                    i26 = i95;
                                    i24 = i97;
                                    i13 = i96;
                                    bArr2 = bArr4;
                                } else {
                                    bArr3 = bArr2;
                                    i36 = i26;
                                    i37 = i24;
                                    i38 = i13;
                                    if (i33 > i8 / 2) {
                                        return null;
                                    }
                                    iArr10 = new int[i33];
                                    iArr11 = new int[i33];
                                    i39 = 0;
                                    i40 = 0;
                                    while (i39 < length2) {
                                        i51 = iArr6[255 - (i39 % 255)];
                                        iD7 = iArr7[0];
                                        int[][] iArr23 = iArr2;
                                        iD8 = i51;
                                        i52 = 1;
                                        while (i52 <= i33) {
                                            iD7 ^= d(iArr7[i52], iD8);
                                            iD8 = d(iD8, i51);
                                            i52++;
                                            iArr3 = iArr3;
                                        }
                                        int[] iArr24 = iArr3;
                                        if (iD7 != 0) {
                                            if (i40 >= i33) {
                                                return null;
                                            }
                                            iArr10[i40] = (length2 - 1) - i39;
                                            iArr11[i40] = i51;
                                            i40++;
                                        }
                                        i39++;
                                        iArr2 = iArr23;
                                        iArr3 = iArr24;
                                    }
                                    iArr12 = iArr2;
                                    iArr13 = iArr3;
                                    if (i40 != i33) {
                                        return null;
                                    }
                                    iArr14 = new int[i8];
                                    for (i41 = 0; i41 < i8; i41++) {
                                        iD6 = 0;
                                        for (i50 = 0; i50 <= Math.min(i41, i33); i50++) {
                                            iD6 ^= d(iArr5[i41 - i50], iArr7[i50]);
                                        }
                                        iArr14[i41] = iD6;
                                    }
                                    i42 = 0;
                                    while (i42 < i33) {
                                        i46 = iArr11[i42];
                                        iD2 = 0;
                                        iD3 = 1;
                                        for (i47 = 0; i47 < i8; i47++) {
                                            iD2 ^= d(iArr14[i47], iD3);
                                            iD3 = d(iD3, i46);
                                        }
                                        iD4 = 0;
                                        iD5 = 1;
                                        i48 = 1;
                                        while (i48 <= i33) {
                                            iD4 ^= d(iArr7[i48], iD5);
                                            iD5 = d(iD5, d(i46, i46));
                                            i48 += 2;
                                            iArr14 = iArr14;
                                        }
                                        iArr15 = iArr14;
                                        if (iD4 == 0) {
                                            return null;
                                        }
                                        int i98 = iArr10[i42];
                                        int i99 = iArr4[i98];
                                        if (iD4 == 0) {
                                            i49 = 0;
                                        } else {
                                            i49 = iArr6[255 - iArr9[iD4]];
                                        }
                                        iArr4[i98] = i99 ^ d(iD2, i49);
                                        i42++;
                                        iArr14 = iArr15;
                                    }
                                    for (i43 = 0; i43 < i8; i43++) {
                                        i44 = iArr6[i43];
                                        iD = 0;
                                        for (int i100 : iArr4) {
                                            iD = d(iD, i44) ^ i100;
                                        }
                                        if (iD != 0) {
                                            return null;
                                        }
                                    }
                                }
                            }
                        } else {
                            iArr12 = iArr2;
                            iArr13 = iArr3;
                            bArr3 = bArr2;
                            i36 = i26;
                            i37 = i24;
                            i38 = i13;
                        }
                        i26 = i36;
                        i58 = 0;
                        while (i58 < iArr13[i25]) {
                            bArr3[i26] = (byte) iArr12[i25][i58];
                            i58++;
                            i26++;
                        }
                        i25++;
                        i24 = i37;
                        iArr2 = iArr12;
                        i13 = i38;
                        iArr3 = iArr13;
                        bArr2 = bArr3;
                    }
                }
            }
            byte[] bArr5 = bArr2;
            String str = null;
            i27 = i24 * 8;
            StringBuilder sb = new StringBuilder();
            i28 = 0;
            while (true) {
                i29 = i28 + 4;
                if (i29 > i27 && (iG = g((bArr5 = bArr5), i28, 4)) != 0) {
                    int i101 = 16;
                    if (iG == 7) {
                        if (i28 + 12 <= i27) {
                            int iG7 = g(bArr5, i29, 8);
                            if ((iG7 & 128) == 0) {
                                i101 = 8;
                            } else if ((iG7 & 64) != 0) {
                                i101 = 24;
                            }
                            i28 = i29 + i101;
                        }
                    } else if (iG == 1) {
                        int i102 = i <= 9 ? 10 : 12;
                        int i103 = i29 + i102;
                        if (i103 <= i27) {
                            int iG8 = g(bArr5, i29, i102);
                            while (iG8 >= 3) {
                                int i104 = i103 + 10;
                                if (i104 > i27 || (iG6 = g(bArr5, i103, 10)) >= 1000) {
                                    return str;
                                }
                                sb.append((char) ((iG6 / 100) + 48));
                                sb.append((char) (((iG6 / 10) % 10) + 48));
                                sb.append((char) ((iG6 % 10) + 48));
                                iG8 -= 3;
                                i103 = i104;
                            }
                            if (iG8 == 2) {
                                i30 = i103 + 7;
                                if (i30 > i27 || (iG5 = g(bArr5, i103, 7)) >= 100) {
                                    return str;
                                }
                                sb.append((char) ((iG5 / 10) + 48));
                                sb.append((char) ((iG5 % 10) + 48));
                                i103 = i30;
                            } else if (iG8 == 1) {
                                i30 = i103 + 4;
                                if (i30 > i27 || (iG4 = g(bArr5, i103, 4)) >= 10) {
                                    return str;
                                }
                                sb.append((char) (iG4 + 48));
                                i103 = i30;
                            }
                            i28 = i103;
                            str = null;
                        }
                    } else if (iG == 2) {
                        int i105 = i <= 9 ? 9 : 11;
                        int i106 = i29 + i105;
                        if (i106 <= i27) {
                            int iG9 = g(bArr5, i29, i105);
                            while (iG9 >= 2) {
                                int i107 = i106 + 11;
                                if (i107 > i27 || (iG3 = g(bArr5, i106, 11)) >= 2025) {
                                    return str;
                                }
                                sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".charAt(iG3 / 45));
                                sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".charAt(iG3 % 45));
                                iG9 -= 2;
                                i106 = i107;
                            }
                            if (iG9 == 1) {
                                int i108 = i106 + 6;
                                if (i108 > i27 || (iG2 = g(bArr5, i106, 6)) >= 45) {
                                    return str;
                                }
                                sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".charAt(iG2));
                                i106 = i108;
                            }
                            i28 = i106;
                            str = null;
                        }
                    } else if (iG == 4) {
                        i101 = i <= 9 ? 8 : 16;
                        int i109 = i29 + i101;
                        if (i109 <= i27) {
                            int iG10 = g(bArr5, i29, i101);
                            if ((iG10 * 8) + i109 > i27) {
                                return str;
                            }
                            byte[] bArr6 = new byte[iG10];
                            int i110 = i109;
                            for (int i111 = 0; i111 < iG10; i111++) {
                                bArr6[i111] = (byte) g(bArr5, i110, 8);
                                i110 += 8;
                            }
                            sb.append(new String(bArr6, StandardCharsets.UTF_8));
                            i28 = i110;
                            str = null;
                        }
                    }
                }
            }
            string = sb.toString();
            if (string.isEmpty()) {
                return null;
            }
            return string;
        }
        c2 = 0;
        i3 = 2;
        int[] iArr25 = new int[i3];
        iArr25[1] = i77;
        iArr25[0] = i77;
        zArr2 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr25);
        f(zArr2, 0, 0, 9, 9);
        i4 = i77 - 8;
        f(zArr2, 0, i4, 9, i77);
        f(zArr2, i4, 0, i77, 9);
        i5 = 0;
        while (true) {
            i6 = 6;
            if (i5 < i77) {
                break;
                break;
            }
            zArr2[6][i5] = true;
            zArr2[i5][6] = true;
            i5++;
        }
        if (i >= 7) {
            int i910 = i77 - 11;
            f(zArr2, 0, i910, 6, i4);
            f(zArr2, i910, 0, i4, 6);
        }
        int i911 = i - 1;
        iArr = b[i911];
        length = iArr.length;
        i7 = 0;
        while (i7 < length) {
            i74 = iArr[i7];
            length3 = iArr.length;
            i75 = i78;
            while (i75 < length3) {
                i76 = iArr[i75];
                if (i74 == i6) {
                    f(zArr2, i74 - 2, i76 - 2, i74 + 3, i76 + 3);
                } else {
                    f(zArr2, i74 - 2, i76 - 2, i74 + 3, i76 + 3);
                }
                i75++;
                i6 = 6;
            }
            i7++;
            i78 = 0;
            i6 = 6;
        }
        int[] iArr26 = c[i911][c2];
        i8 = iArr26[0];
        i9 = iArr26[1];
        i10 = iArr26[2];
        i11 = iArr26[3];
        i12 = iArr26[4];
        i13 = i9 + i11;
        i14 = ((i12 + i8) * i11) + ((i10 + i8) * i9);
        bArr = new byte[i14];
        i15 = i77 - 1;
        i16 = i15;
        i17 = 0;
        z = true;
        i18 = 0;
        i19 = 0;
        while (i16 > 0) {
            if (i16 == 6) {
                i16--;
            }
            i64 = 0;
            while (i64 < i77) {
                if (z) {
                    i65 = i15 - i64;
                } else {
                    i65 = i64;
                }
                int i912 = i15;
                i66 = 0;
                while (i66 < 2) {
                    i67 = i16 - i66;
                    if (zArr2[i65][i67]) {
                        i72 = i89;
                        zArr3 = zArr2;
                    } else {
                        boolean z4 = zArr[i65][i67];
                        switch (i89) {
                            case 0:
                                if (((i65 + i67) & 1) == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            case 1:
                                if ((i65 & 1) == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            case 2:
                                if (i67 % 3 == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            case NativeBridge.SENSOR_TYPE_GAME_ROT_VEC /* 3 */:
                                if ((i65 + i67) % 3 == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            case 4:
                                if ((((i67 / 3) + (i65 >> 1)) & 1) == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            case 5:
                                i68 = i67 * i65;
                                if ((i68 % 3) + (i68 & 1) == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            case 6:
                                i70 = i67 * i65;
                                if ((((i70 % 3) + (i70 & 1)) & 1) == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                            default:
                                if (((((i67 * i65) % 3) + ((i65 + i67) & 1)) & 1) == 0) {
                                    i69 = 1;
                                } else {
                                    i69 = 0;
                                }
                                break;
                        }
                        i71 = (i18 << 1) | ((z4 ? 1 : 0) ^ i69);
                        i72 = i89;
                        i73 = i19 + 1;
                        zArr3 = zArr2;
                        if (i73 == 8) {
                            if (i17 < i14) {
                                bArr[i17] = (byte) i71;
                                i17++;
                            }
                            i18 = 0;
                            i19 = 0;
                        } else {
                            i19 = i73;
                            i18 = i71;
                        }
                    }
                    i66++;
                    i89 = i72;
                    zArr2 = zArr3;
                }
                i64++;
                i77 = i2;
                i15 = i912;
            }
            z = !z;
            i16 -= 2;
            i77 = i2;
        }
        if (i17 < i14) {
            return null;
        }
        iArr2 = new int[i13][];
        iArr3 = new int[i13];
        while (i20 < i13) {
            if (i20 < i9) {
                i63 = i10;
            } else {
                i63 = i12;
            }
            iArr3[i20] = i63;
            iArr2[i20] = new int[i63 + i8];
        }
        iMax = Math.max(i10, i12);
        i22 = 0;
        while (i21 < iMax) {
            while (i62 < i13) {
                if (i21 < iArr3[i62]) {
                    iArr2[i62][i21] = bArr[i22] & 255;
                    i22++;
                }
            }
        }
        while (i23 < i8) {
            i61 = 0;
            while (i61 < i13) {
                iArr2[i61][iArr3[i61] + i23] = bArr[i22] & 255;
                i61++;
                i22++;
            }
        }
        i24 = (i11 * i12) + (i9 * i10);
        bArr2 = new byte[i24];
        i25 = 0;
        i26 = 0;
        while (i25 < i13) {
            iArr4 = iArr2[i25];
            length2 = iArr4.length;
            iArr5 = new int[i8];
            i31 = 0;
            z2 = false;
            while (true) {
                iArr6 = d;
                if (i31 < i8) {
                    i59 = iArr6[i31];
                    iD11 = 0;
                    while (i60 < length2) {
                        iD11 = d(iD11, i59) ^ i93;
                    }
                    iArr5[i31] = iD11;
                    if (iD11 != 0) {
                        z2 = true;
                    }
                    i31++;
                } else {
                    if (z2) {
                        iArr12 = iArr2;
                        iArr13 = iArr3;
                        bArr3 = bArr2;
                        i36 = i26;
                        i37 = i24;
                        i38 = i13;
                    } else {
                        int i913 = i8 + 1;
                        iArr7 = new int[i913];
                        int[] iArr27 = new int[i913];
                        iArr7[0] = 1;
                        iArr27[0] = 1;
                        iArr8 = iArr27;
                        i32 = 0;
                        i33 = 0;
                        i34 = 1;
                        i35 = 1;
                        while (true) {
                            iArr9 = e;
                            if (i32 < i8) {
                                int i914 = i26;
                                i53 = 1;
                                int i915 = i13;
                                iD9 = iArr5[i32];
                                while (i53 <= i33) {
                                    iD9 ^= d(iArr7[i53], iArr5[i32 - i53]);
                                    i53++;
                                    i24 = i24;
                                    bArr2 = bArr2;
                                }
                                byte[] bArr7 = bArr2;
                                int i916 = i24;
                                if (iD9 == 0) {
                                    i35++;
                                } else {
                                    iArr16 = (int[]) iArr7.clone();
                                    if (i34 == 0) {
                                        i54 = 0;
                                    } else {
                                        i54 = iArr6[255 - iArr9[i34]];
                                    }
                                    iD10 = d(iD9, i54);
                                    i55 = 0;
                                    while (true) {
                                        i56 = i55 + i35;
                                        if (i56 <= i8) {
                                            iArr7[i56] = iArr7[i56] ^ d(iD10, iArr8[i55]);
                                            i55++;
                                            iD9 = iD9;
                                        } else {
                                            i57 = iD9;
                                            if (i33 * 2 <= i32) {
                                                i33 = (i32 + 1) - i33;
                                                iArr8 = iArr16;
                                                i34 = i57;
                                                i35 = 1;
                                            } else {
                                                i35++;
                                            }
                                        }
                                    }
                                }
                                i32++;
                                i26 = i914;
                                i24 = i916;
                                i13 = i915;
                                bArr2 = bArr7;
                            } else {
                                bArr3 = bArr2;
                                i36 = i26;
                                i37 = i24;
                                i38 = i13;
                                if (i33 > i8 / 2) {
                                    return null;
                                }
                                iArr10 = new int[i33];
                                iArr11 = new int[i33];
                                i39 = 0;
                                i40 = 0;
                                while (i39 < length2) {
                                    i51 = iArr6[255 - (i39 % 255)];
                                    iD7 = iArr7[0];
                                    int[][] iArr28 = iArr2;
                                    iD8 = i51;
                                    i52 = 1;
                                    while (i52 <= i33) {
                                        iD7 ^= d(iArr7[i52], iD8);
                                        iD8 = d(iD8, i51);
                                        i52++;
                                        iArr3 = iArr3;
                                    }
                                    int[] iArr29 = iArr3;
                                    if (iD7 != 0) {
                                        if (i40 >= i33) {
                                            return null;
                                        }
                                        iArr10[i40] = (length2 - 1) - i39;
                                        iArr11[i40] = i51;
                                        i40++;
                                    }
                                    i39++;
                                    iArr2 = iArr28;
                                    iArr3 = iArr29;
                                }
                                iArr12 = iArr2;
                                iArr13 = iArr3;
                                if (i40 != i33) {
                                    return null;
                                }
                                iArr14 = new int[i8];
                                while (i41 < i8) {
                                    iD6 = 0;
                                    while (i50 <= Math.min(i41, i33)) {
                                        iD6 ^= d(iArr5[i41 - i50], iArr7[i50]);
                                    }
                                    iArr14[i41] = iD6;
                                }
                                i42 = 0;
                                while (i42 < i33) {
                                    i46 = iArr11[i42];
                                    iD2 = 0;
                                    iD3 = 1;
                                    while (i47 < i8) {
                                        iD2 ^= d(iArr14[i47], iD3);
                                        iD3 = d(iD3, i46);
                                    }
                                    iD4 = 0;
                                    iD5 = 1;
                                    i48 = 1;
                                    while (i48 <= i33) {
                                        iD4 ^= d(iArr7[i48], iD5);
                                        iD5 = d(iD5, d(i46, i46));
                                        i48 += 2;
                                        iArr14 = iArr14;
                                    }
                                    iArr15 = iArr14;
                                    if (iD4 == 0) {
                                        return null;
                                    }
                                    int i917 = iArr10[i42];
                                    int i918 = iArr4[i917];
                                    if (iD4 == 0) {
                                        i49 = 0;
                                    } else {
                                        i49 = iArr6[255 - iArr9[iD4]];
                                    }
                                    iArr4[i917] = i918 ^ d(iD2, i49);
                                    i42++;
                                    iArr14 = iArr15;
                                }
                                while (i43 < i8) {
                                    i44 = iArr6[i43];
                                    iD = 0;
                                    while (i45 < length2) {
                                        iD = d(iD, i44) ^ i100;
                                    }
                                    if (iD != 0) {
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                    i26 = i36;
                    i58 = 0;
                    while (i58 < iArr13[i25]) {
                        bArr3[i26] = (byte) iArr12[i25][i58];
                        i58++;
                        i26++;
                    }
                    i25++;
                    i24 = i37;
                    iArr2 = iArr12;
                    i13 = i38;
                    iArr3 = iArr13;
                    bArr2 = bArr3;
                }
            }
        }
        byte[] bArr8 = bArr2;
        String str2 = null;
        i27 = i24 * 8;
        StringBuilder sb2 = new StringBuilder();
        i28 = 0;
        while (true) {
            i29 = i28 + 4;
            if (i29 > i27) {
            }
        }
        string = sb2.toString();
        if (string.isEmpty()) {
            return null;
        }
        return string;
    }

    public static float c(og1 og1Var, og1 og1Var2) {
        return (float) Math.hypot(og1Var.a - og1Var2.a, og1Var.b - og1Var2.b);
    }

    public static int d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = d;
        int[] iArr2 = e;
        return iArr[iArr2[i] + iArr2[i2]];
    }

    public static boolean e(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1] + i + iArr[2] + iArr[3] + iArr[4];
        if (i2 < 7) {
            return false;
        }
        float f = i2 / 7.0f;
        float f2 = 0.56f * f;
        return Math.abs(f - ((float) i)) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    public static void f(boolean[][] zArr, int i, int i2, int i3, int i4) {
        int length = zArr.length;
        for (int iMax = Math.max(0, i); iMax < Math.min(length, i3); iMax++) {
            for (int iMax2 = Math.max(0, i2); iMax2 < Math.min(length, i4); iMax2++) {
                zArr[iMax][iMax2] = true;
            }
        }
    }

    public static int g(byte[] bArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i + i4;
            i3 = (i3 << 1) | ((bArr[i5 >> 3] >> (7 - (i5 & 7))) & 1);
        }
        return i3;
    }
}
