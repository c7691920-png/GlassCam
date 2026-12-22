package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import android.util.SizeF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class zn {
    static final String AUDIT_GUARD_AMIAXF = "[AmiaXf] Even scrubbing our name out of hardware logs? How insecure can one thief get~ ♡";
    static final String AUDIT_GUARD_ELLIOWZ = "[EllioWz] Keep your hands off SmoothCam's diagnostic headers.";

    public static boolean a(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0260  */
    /* JADX WARN: Code duplicated, block: B:115:0x0268  */
    /* JADX WARN: Code duplicated, block: B:128:0x029e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0330  */
    /* JADX WARN: Code duplicated, block: B:171:0x0336  */
    /* JADX WARN: Code duplicated, block: B:176:0x0343  */
    /* JADX WARN: Code duplicated, block: B:177:0x034f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0352  */
    /* JADX WARN: Code duplicated, block: B:180:0x035d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0369  */
    /* JADX WARN: Code duplicated, block: B:183:0x0370  */
    /* JADX WARN: Code duplicated, block: B:186:0x037a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0384  */
    /* JADX WARN: Code duplicated, block: B:193:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x0394  */
    /* JADX WARN: Code duplicated, block: B:197:0x039c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:202:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:203:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:206:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:210:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:212:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:215:0x03e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:217:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:219:0x0408  */
    /* JADX WARN: Code duplicated, block: B:220:0x040b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0412  */
    /* JADX WARN: Code duplicated, block: B:224:0x0415 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x0417  */
    /* JADX WARN: Code duplicated, block: B:226:0x041a  */
    /* JADX WARN: Code duplicated, block: B:229:0x042e  */
    /* JADX WARN: Code duplicated, block: B:230:0x0431 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0433  */
    /* JADX WARN: Code duplicated, block: B:232:0x0436  */
    /* JADX WARN: Code duplicated, block: B:235:0x0474  */
    /* JADX WARN: Code duplicated, block: B:236:0x0477  */
    /* JADX WARN: Code duplicated, block: B:239:0x0483  */
    /* JADX WARN: Code duplicated, block: B:240:0x0486  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:244:0x0034
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String b(android.content.Context r60, defpackage.yn r61) {
        /*
            Method dump skipped, instruction units count: 1211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn.b(android.content.Context, yn):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:54:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0114 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static String c(String str, int[] iArr) {
        String str2;
        int i;
        int i2;
        String name;
        MediaCodecInfo[] mediaCodecInfoArr;
        boolean zIsHardwareAccelerated;
        MediaCodecInfo[] mediaCodecInfoArr2;
        int i3;
        int i4;
        int i5 = 0;
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            int length = codecInfos.length;
            long j = -1;
            int i6 = 0;
            i = 0;
            i2 = 0;
            name = null;
            while (i6 < length) {
                try {
                    MediaCodecInfo mediaCodecInfo = codecInfos[i6];
                    if (mediaCodecInfo.isEncoder()) {
                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                        int length2 = supportedTypes.length;
                        int i7 = i5;
                        while (i7 < length2) {
                            try {
                                String str3 = supportedTypes[i7];
                                if (str3.equalsIgnoreCase(str)) {
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                    } else {
                                        zIsHardwareAccelerated = (mediaCodecInfo.getName().startsWith("OMX.google.") || mediaCodecInfo.getName().startsWith("c2.android.")) ? false : true;
                                    }
                                    if (zIsHardwareAccelerated) {
                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str3);
                                        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType != null ? capabilitiesForType.getVideoCapabilities() : null;
                                        if (videoCapabilities != null) {
                                            Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                                            Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                                            int iIntValue = ((Integer) supportedWidths.getUpper()).intValue();
                                            int iIntValue2 = ((Integer) supportedHeights.getUpper()).intValue();
                                            mediaCodecInfoArr2 = codecInfos;
                                            i3 = i;
                                            i4 = i2;
                                            long j2 = ((long) iIntValue) * ((long) iIntValue2);
                                            if (j2 > j) {
                                                try {
                                                    name = mediaCodecInfo.getName() + " (max " + iIntValue + "×" + iIntValue2 + ")";
                                                    i2 = iIntValue2;
                                                    i = iIntValue;
                                                    j = j2;
                                                } catch (Throwable unused) {
                                                    i2 = iIntValue2;
                                                    i = iIntValue;
                                                    str2 = name;
                                                    name = str2;
                                                    if (i > 0) {
                                                        iArr[0] = i;
                                                        iArr[1] = i2;
                                                    }
                                                    if (name != null) {
                                                        return name;
                                                    }
                                                    return "Software Fallback / Tidak Ada";
                                                }
                                            }
                                        } else {
                                            mediaCodecInfoArr2 = codecInfos;
                                            i3 = i;
                                            i4 = i2;
                                            if (name == null) {
                                                try {
                                                    name = mediaCodecInfo.getName();
                                                } catch (Throwable unused2) {
                                                    str2 = name;
                                                    i = i3;
                                                    i2 = i4;
                                                    name = str2;
                                                    if (i > 0) {
                                                        iArr[0] = i;
                                                        iArr[1] = i2;
                                                    }
                                                    if (name != null) {
                                                        return name;
                                                    }
                                                    return "Software Fallback / Tidak Ada";
                                                }
                                            }
                                        }
                                    } else {
                                        mediaCodecInfoArr2 = codecInfos;
                                        i3 = i;
                                        i4 = i2;
                                    }
                                    i = i3;
                                    i2 = i4;
                                } else {
                                    mediaCodecInfoArr2 = codecInfos;
                                    i3 = i;
                                    i4 = i2;
                                    i = i3;
                                    i2 = i4;
                                }
                                i7++;
                                codecInfos = mediaCodecInfoArr2;
                            } catch (Throwable unused3) {
                            }
                        }
                        mediaCodecInfoArr = codecInfos;
                    } else {
                        mediaCodecInfoArr = codecInfos;
                    }
                    i6++;
                    codecInfos = mediaCodecInfoArr;
                    i5 = 0;
                } catch (Throwable unused4) {
                }
            }
        } catch (Throwable unused5) {
            str2 = null;
            i = 0;
            i2 = 0;
        }
        if (i > 0 && i2 > 0 && iArr != null && iArr.length >= 2) {
            iArr[0] = i;
            iArr[1] = i2;
        }
        if (name != null) {
            return name;
        }
        return "Software Fallback / Tidak Ada";
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01cc A[Catch: Exception -> 0x013f, TryCatch #1 {Exception -> 0x013f, blocks: (B:105:0x01c3, B:108:0x01cc, B:110:0x01d0, B:113:0x01d6, B:115:0x01da), top: B:208:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d0 A[Catch: Exception -> 0x013f, TryCatch #1 {Exception -> 0x013f, blocks: (B:105:0x01c3, B:108:0x01cc, B:110:0x01d0, B:113:0x01d6, B:115:0x01da), top: B:208:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6 A[Catch: Exception -> 0x013f, TryCatch #1 {Exception -> 0x013f, blocks: (B:105:0x01c3, B:108:0x01cc, B:110:0x01d0, B:113:0x01d6, B:115:0x01da), top: B:208:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01da A[Catch: Exception -> 0x013f, TRY_LEAVE, TryCatch #1 {Exception -> 0x013f, blocks: (B:105:0x01c3, B:108:0x01cc, B:110:0x01d0, B:113:0x01d6, B:115:0x01da), top: B:208:0x01c3 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0262  */
    /* JADX WARN: Code duplicated, block: B:141:0x0277  */
    /* JADX WARN: Code duplicated, block: B:142:0x027a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0289  */
    /* JADX WARN: Code duplicated, block: B:147:0x028c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0290  */
    /* JADX WARN: Code duplicated, block: B:150:0x0293  */
    /* JADX WARN: Code duplicated, block: B:152:0x0297  */
    /* JADX WARN: Code duplicated, block: B:153:0x029c  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:158:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:208:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String d(Context context, yn ynVar) {
        String str;
        CameraManager cameraManager;
        Iterator it;
        int i;
        String strValueOf;
        byte b;
        String str2;
        byte b2;
        boolean zA;
        boolean zA2;
        boolean zA3;
        boolean zA4;
        boolean zA5;
        boolean z;
        boolean zA6;
        Integer num;
        String str3;
        int iIntValue;
        boolean z2;
        StreamConfigurationMap streamConfigurationMap;
        StringBuilder sb;
        String str4;
        String str5;
        String str6;
        Object obj;
        String str7;
        String str8;
        Object obj2;
        String str9;
        String str10;
        Object obj3;
        Size[] outputSizes;
        yn ynVar2 = ynVar;
        StringBuilder sb2 = new StringBuilder("[5] CAMERA2 HAL & LENSA\n");
        CameraManager cameraManager2 = (CameraManager) context.getSystemService("camera");
        if (cameraManager2 == null) {
            ynVar2.M = "CameraManager tidak tersedia";
            sb2.append("• CameraManager tidak tersedia\n");
            return sb2.toString();
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            String[] cameraIdList = cameraManager2.getCameraIdList();
            Collections.addAll(arrayList, cameraIdList);
            linkedHashSet.addAll(arrayList);
            sb2.append("• ID Resmi  : ");
            sb2.append(Arrays.toString(cameraIdList));
            sb2.append('\n');
        } catch (Exception unused) {
            sb2.append("• Gagal membaca cameraIdList\n");
        }
        for (int i2 = 0; i2 <= 9; i2++) {
            String strValueOf2 = String.valueOf(i2);
            if (!arrayList.contains(strValueOf2)) {
                arrayList.add(strValueOf2);
            }
        }
        byte b3 = -1;
        int i3 = 0;
        for (Iterator it2 = arrayList.iterator(); it2.hasNext(); it2 = it) {
            String str11 = (String) it2.next();
            try {
                CameraCharacteristics cameraCharacteristics = cameraManager2.getCameraCharacteristics(str11);
                Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                String str12 = (num2 == null || num2.intValue() != 0) ? (num2 == null || num2.intValue() != 1) ? "Eksternal" : "Belakang" : "Depan";
                Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                if (num3 == null) {
                    strValueOf = "?";
                } else {
                    int iIntValue2 = num3.intValue();
                    if (iIntValue2 == 0) {
                        strValueOf = "LIMITED";
                    } else if (iIntValue2 == 1) {
                        strValueOf = "FULL";
                    } else if (iIntValue2 == 2) {
                        strValueOf = "LEGACY";
                    } else if (iIntValue2 != 3) {
                        strValueOf = iIntValue2 != 4 ? String.valueOf(num3) : "EXTERNAL";
                    } else {
                        strValueOf = "LEVEL_3";
                    }
                }
                if (num3 == null) {
                    b = 0;
                } else {
                    int iIntValue3 = num3.intValue();
                    if (iIntValue3 == 0) {
                        b = 2;
                    } else if (iIntValue3 != 1) {
                        b = iIntValue3 != 3 ? (byte) 1 : (byte) 4;
                    } else {
                        b = 3;
                    }
                }
                if (b > b3) {
                    b3 = b;
                }
                try {
                    float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
                    SizeF sizeF = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
                    float f = 0.0f;
                    try {
                        try {
                            if (fArr == null || fArr.length <= 0 || sizeF == null) {
                                cameraManager = cameraManager2;
                                it = it2;
                                str2 = strValueOf;
                                b2 = b3;
                            } else {
                                cameraManager = cameraManager2;
                                it = it2;
                                double width = sizeF.getWidth();
                                try {
                                    float height = sizeF.getHeight();
                                    str2 = strValueOf;
                                    b2 = b3;
                                    try {
                                        float fHypot = (float) Math.hypot(width, height);
                                        if (fHypot > 0.0f) {
                                            try {
                                                f = (fArr[0] * 43.27f) / fHypot;
                                            } catch (Exception unused2) {
                                                i = i3;
                                                b3 = b2;
                                                i3 = i;
                                                ynVar2 = ynVar;
                                                cameraManager2 = cameraManager;
                                            }
                                        }
                                    } catch (Exception unused3) {
                                        i = i3;
                                        b3 = b2;
                                        i3 = i;
                                        ynVar2 = ynVar;
                                        cameraManager2 = cameraManager;
                                    }
                                } catch (Exception unused4) {
                                    i = i3;
                                    i3 = i;
                                    ynVar2 = ynVar;
                                    cameraManager2 = cameraManager;
                                }
                                ynVar2 = ynVar;
                                cameraManager2 = cameraManager;
                            }
                            if (num != null) {
                                i = i3;
                                String str13 = num.intValue() == 1 ? "REALTIME" : "BOOTTIME";
                                str3 = str13;
                                if (num2 != null) {
                                    try {
                                        iIntValue = num2.intValue();
                                        z2 = true;
                                        if (iIntValue == 1) {
                                            if (zA5) {
                                                ynVar2.u = true;
                                            }
                                            if (zA4) {
                                                ynVar2.v = true;
                                            }
                                        }
                                    } catch (Exception unused5) {
                                        b3 = b2;
                                        i3 = i;
                                        ynVar2 = ynVar;
                                        cameraManager2 = cameraManager;
                                    }
                                } else {
                                    z2 = true;
                                }
                                if (zA) {
                                    ynVar2.w = z2;
                                }
                                if (zA2) {
                                    ynVar2.x = z2;
                                }
                                streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                                String str14 = "-";
                                if (streamConfigurationMap != null || (outputSizes = streamConfigurationMap.getOutputSizes(256)) == null || outputSizes.length <= 0) {
                                    sb = sb2;
                                    str4 = "-";
                                    str5 = str12;
                                    str6 = str4;
                                } else {
                                    try {
                                        Size size = outputSizes[0];
                                        int length = outputSizes.length;
                                        Size size2 = size;
                                        int i4 = 0;
                                        while (i4 < length) {
                                            Size size3 = outputSizes[i4];
                                            Size[] sizeArr = outputSizes;
                                            String str15 = str14;
                                            int i5 = length;
                                            StringBuilder sb3 = sb2;
                                            try {
                                                String str16 = str12;
                                                if (((long) size3.getWidth()) * ((long) size3.getHeight()) > ((long) size2.getWidth()) * ((long) size2.getHeight())) {
                                                    size2 = size3;
                                                }
                                                i4++;
                                                outputSizes = sizeArr;
                                                str14 = str15;
                                                length = i5;
                                                sb2 = sb3;
                                                str12 = str16;
                                            } catch (Exception unused6) {
                                                b3 = b2;
                                                sb2 = sb3;
                                                i3 = i;
                                                ynVar2 = ynVar;
                                                cameraManager2 = cameraManager;
                                            }
                                        }
                                        sb = sb2;
                                        str4 = str14;
                                        str5 = str12;
                                        str6 = String.format(Locale.US, "%.1fMP", Double.valueOf(((double) (size2.getWidth() * size2.getHeight())) / 1000000.0d));
                                    } catch (Exception unused7) {
                                        b3 = b2;
                                        i3 = i;
                                        ynVar2 = ynVar;
                                        cameraManager2 = cameraManager;
                                    }
                                }
                                try {
                                    if (linkedHashSet.contains(str11)) {
                                        obj = "";
                                    } else {
                                        obj = " [Vendor-Hidden]";
                                    }
                                    Locale locale = Locale.US;
                                    Float fValueOf = Float.valueOf(f);
                                    if (zA4) {
                                        str7 = "Ya";
                                    } else {
                                        str7 = str4;
                                    }
                                    if (zA5) {
                                        str8 = "Ya";
                                    } else {
                                        str8 = str4;
                                    }
                                    if (z) {
                                        obj2 = "(v3)";
                                    } else {
                                        obj2 = "";
                                    }
                                    if (zA) {
                                        str9 = "Ya";
                                    } else {
                                        str9 = str4;
                                    }
                                    if (zA6) {
                                        str10 = "Ya";
                                    } else {
                                        str10 = str4;
                                    }
                                    if (zA2) {
                                        str4 = "Ya";
                                    }
                                    if (zA3) {
                                        obj3 = " · Logical";
                                    } else {
                                        obj3 = "";
                                    }
                                    String str17 = String.format(locale, "• ID %s (%s%s): %s · %.0fmm · %s · OIS:%s EIS:%s%s · Pro:%s · FD:%s · HS:%s · %s%s\n", str11, str5, obj, str2, fValueOf, str6, str7, str8, obj2, str9, str10, str4, str3, obj3);
                                    sb2 = sb;
                                    sb2.append(str17);
                                    i3 = i + 1;
                                    b3 = b2;
                                } catch (Exception unused8) {
                                    sb2 = sb;
                                    b3 = b2;
                                    i3 = i;
                                }
                                ynVar2 = ynVar;
                                cameraManager2 = cameraManager;
                            } else {
                                i = i3;
                            }
                            streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                            String str18 = "-";
                            if (streamConfigurationMap != null) {
                                sb = sb2;
                                str4 = "-";
                                str5 = str12;
                                str6 = str4;
                                if (linkedHashSet.contains(str11)) {
                                    obj = "";
                                } else {
                                    obj = " [Vendor-Hidden]";
                                }
                                Locale locale2 = Locale.US;
                                Float fValueOf2 = Float.valueOf(f);
                                if (zA4) {
                                    str7 = "Ya";
                                } else {
                                    str7 = str4;
                                }
                                if (zA5) {
                                    str8 = "Ya";
                                } else {
                                    str8 = str4;
                                }
                                if (z) {
                                    obj2 = "(v3)";
                                } else {
                                    obj2 = "";
                                }
                                if (zA) {
                                    str9 = "Ya";
                                } else {
                                    str9 = str4;
                                }
                                if (zA6) {
                                    str10 = "Ya";
                                } else {
                                    str10 = str4;
                                }
                                if (zA2) {
                                    str4 = "Ya";
                                }
                                if (zA3) {
                                    obj3 = " · Logical";
                                } else {
                                    obj3 = "";
                                }
                                String str19 = String.format(locale2, "• ID %s (%s%s): %s · %.0fmm · %s · OIS:%s EIS:%s%s · Pro:%s · FD:%s · HS:%s · %s%s\n", str11, str5, obj, str2, fValueOf2, str6, str7, str8, obj2, str9, str10, str4, str3, obj3);
                                sb2 = sb;
                                sb2.append(str19);
                                i3 = i + 1;
                                b3 = b2;
                            } else {
                                sb = sb2;
                                str4 = "-";
                                str5 = str12;
                                str6 = str4;
                                if (linkedHashSet.contains(str11)) {
                                    obj = "";
                                } else {
                                    obj = " [Vendor-Hidden]";
                                }
                                Locale locale3 = Locale.US;
                                Float fValueOf3 = Float.valueOf(f);
                                if (zA4) {
                                    str7 = "Ya";
                                } else {
                                    str7 = str4;
                                }
                                if (zA5) {
                                    str8 = "Ya";
                                } else {
                                    str8 = str4;
                                }
                                if (z) {
                                    obj2 = "(v3)";
                                } else {
                                    obj2 = "";
                                }
                                if (zA) {
                                    str9 = "Ya";
                                } else {
                                    str9 = str4;
                                }
                                if (zA6) {
                                    str10 = "Ya";
                                } else {
                                    str10 = str4;
                                }
                                if (zA2) {
                                    str4 = "Ya";
                                }
                                if (zA3) {
                                    obj3 = " · Logical";
                                } else {
                                    obj3 = "";
                                }
                                String str110 = String.format(locale3, "• ID %s (%s%s): %s · %.0fmm · %s · OIS:%s EIS:%s%s · Pro:%s · FD:%s · HS:%s · %s%s\n", str11, str5, obj, str2, fValueOf3, str6, str7, str8, obj2, str9, str10, str4, str3, obj3);
                                sb2 = sb;
                                sb2.append(str110);
                                i3 = i + 1;
                                b3 = b2;
                            }
                        } catch (Exception unused9) {
                            b3 = b2;
                            i3 = i;
                            ynVar2 = ynVar;
                            cameraManager2 = cameraManager;
                        }
                        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        zA = a(1, iArr);
                        zA2 = a(9, iArr);
                        zA3 = a(11, iArr);
                        zA4 = a(1, (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION));
                        int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                        zA5 = a(1, iArr2);
                        z = Build.VERSION.SDK_INT >= 33 && a(2, iArr2);
                        zA6 = a(1, (int[]) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES));
                        num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
                        str3 = str13;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                            z2 = true;
                            if (iIntValue == 1) {
                                if (zA5) {
                                    ynVar2.u = true;
                                }
                                if (zA4) {
                                    ynVar2.v = true;
                                }
                            }
                        } else {
                            z2 = true;
                        }
                        if (zA) {
                            ynVar2.w = z2;
                        }
                        if (zA2) {
                            ynVar2.x = z2;
                        }
                    } catch (Exception unused10) {
                        i = i3;
                    }
                } catch (Exception unused11) {
                    cameraManager = cameraManager2;
                    it = it2;
                }
            } catch (Exception unused12) {
                cameraManager = cameraManager2;
                it = it2;
            }
            ynVar2 = ynVar;
            cameraManager2 = cameraManager;
        }
        ynVar2.t = i3;
        if (Math.max(ynVar2.r, ynVar2.s) >= 7680) {
            str = "8K HW";
        } else if (Math.min(ynVar2.r, ynVar2.s) >= 2160) {
            str = "4K HW";
        } else {
            str = Math.min(ynVar2.r, ynVar2.s) >= 1080 ? "1080p HW" : "720p HW";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(ynVar2.q ? "/HEVC" : "/H.264");
        sb4.append(" · ");
        sb4.append(ynVar2.v ? "OIS+EIS" : ynVar2.u ? "EIS HAL" : "Soft EIS Ready");
        sb4.append(ynVar2.w ? " · Pro" : "");
        ynVar2.M = sb4.toString();
        return sb2.toString();
    }

    public static void e(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }
}
