package defpackage;

import android.content.Context;
import android.util.Xml;
import com.ellioxf.smoothcam.MainActivity;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class p20 {
    public static volatile o20 a = o20.y;

    public static o20 a(MainActivity mainActivity, String str) {
        if (str == null || str.isEmpty()) {
            a = o20.y;
            return a;
        }
        File file = new File(c(mainActivity), str);
        if (!file.isFile()) {
            a = o20.y;
            return a;
        }
        o20 o20VarI = i(file);
        if (o20VarI == null) {
            o20VarI = o20.y;
        }
        a = o20VarI;
        return a;
    }

    public static float b(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    public static File c(Context context) {
        File file = new File(context.getFilesDir(), "gcam_xml");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static boolean d(MainActivity mainActivity, String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        File file = new File(c(mainActivity), str);
        return file.isFile() && file.length() > 0;
    }

    public static ArrayList e(MainActivity mainActivity) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = c(mainActivity).listFiles();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        ArrayList<File> arrayList2 = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile() && file.getName().toLowerCase(Locale.US).endsWith(".xml")) {
                arrayList2.add(file);
            }
        }
        Collections.sort(arrayList2, new i3(5));
        for (File file2 : arrayList2) {
            o20 o20VarI = i(file2);
            if (o20VarI != null) {
                String name = file2.getName();
                String str = o20VarI.c;
                o20VarI.a();
                arrayList.add(new n20(name, o20VarI.b, str));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x03af  */
    /* JADX WARN: Code duplicated, block: B:201:0x03e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:221:0x0444 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0446  */
    /* JADX WARN: Code duplicated, block: B:241:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:250:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:264:0x050e A[PHI: r0
  0x050e: PHI (r0v84 byte) = (r0v25 byte), (r0v90 byte) binds: [B:277:0x053a, B:258:0x04dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:266:0x0514  */
    /* JADX WARN: Code duplicated, block: B:273:0x052b  */
    /* JADX WARN: Code duplicated, block: B:286:0x056d  */
    /* JADX WARN: Code duplicated, block: B:299:0x059c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0607  */
    /* JADX WARN: Code duplicated, block: B:341:0x066c  */
    /* JADX WARN: Code duplicated, block: B:343:0x0672  */
    /* JADX WARN: Code duplicated, block: B:362:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:364:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:373:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:386:0x0740  */
    /* JADX WARN: Code duplicated, block: B:395:0x0761  */
    /* JADX WARN: Code duplicated, block: B:408:0x079c  */
    /* JADX WARN: Code duplicated, block: B:417:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:429:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:436:0x0808  */
    /* JADX WARN: Code duplicated, block: B:451:0x0853  */
    /* JADX WARN: Code duplicated, block: B:488:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:515:0x0946  */
    /* JADX WARN: Code duplicated, block: B:520:0x0969  */
    /* JADX WARN: Code duplicated, block: B:522:0x0971  */
    /* JADX WARN: Code duplicated, block: B:528:0x0986  */
    /* JADX WARN: Code duplicated, block: B:536:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:558:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:561:0x09f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:640:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:738:0x08ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:774:0x09fd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:488:0x08f4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static defpackage.o20 f(java.lang.String r65, java.lang.String r66, java.lang.String r67, java.util.LinkedHashMap r68) {
        /*
            Method dump skipped, instruction units count: 3101
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p20.f(java.lang.String, java.lang.String, java.lang.String, java.util.LinkedHashMap):o20");
    }

    public static float g(float f, float f2, float f3) {
        float f4;
        if (f > 300.0f && f <= 4000.0f) {
            f4 = 1000.0f;
        } else {
            if (f <= 25.0f || f > 300.0f) {
                if (f > 4.0f && f <= 25.0f) {
                    f4 = 10.0f;
                } else if (f < 0.0f && f >= -1.0f) {
                    f = (f * 0.5f) + 1.0f;
                }
                return b(f, f2, f3);
            }
            f4 = 100.0f;
        }
        f /= f4;
        return b(f, f2, f3);
    }

    public static o20 h(byte[] bArr, String str) {
        boolean z;
        String str2;
        if (bArr == null || bArr.length < 10) {
            return null;
        }
        int i = (bArr.length >= 3 && (bArr[0] & 255) == 239 && (bArr[1] & 255) == 187 && (bArr[2] & 255) == 191) ? 3 : 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, bArr.length - i), "UTF-8");
            z = false;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("map".equalsIgnoreCase(name) || "gcam".equalsIgnoreCase(name) || "config".equalsIgnoreCase(name)) {
                        z = true;
                    } else if ("string".equalsIgnoreCase(name)) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                        String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                        if (attributeValue2 == null) {
                            try {
                                attributeValue2 = xmlPullParserNewPullParser.nextText();
                            } catch (Exception unused) {
                            }
                        }
                        if (attributeValue != null && attributeValue2 != null) {
                            linkedHashMap.put(attributeValue, attributeValue2.trim());
                        }
                    } else if ("int".equalsIgnoreCase(name) || "float".equalsIgnoreCase(name) || "long".equalsIgnoreCase(name) || "boolean".equalsIgnoreCase(name) || "double".equalsIgnoreCase(name)) {
                        String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                        String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                        if (attributeValue4 == null) {
                            try {
                                attributeValue4 = xmlPullParserNewPullParser.nextText();
                            } catch (Exception unused2) {
                            }
                        }
                        if (attributeValue3 != null && attributeValue4 != null) {
                            linkedHashMap.put(attributeValue3, attributeValue4.trim());
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
            String str3 = new String(bArr, i, bArr.length - i, StandardCharsets.UTF_8);
            if (!str3.contains("<map") && !str3.contains("name=")) {
                return null;
            }
            Matcher matcher = Pattern.compile("<(?:int|float|long|boolean|double)\\s+name=\"([^\"]+)\"\\s+value=\"([^\"]*)\"").matcher(str3);
            while (matcher.find()) {
                linkedHashMap.put(matcher.group(1), matcher.group(2).trim());
            }
            Matcher matcher2 = Pattern.compile("<string\\s+name=\"([^\"]+)\">([^<]*)</string>").matcher(str3);
            while (matcher2.find()) {
                linkedHashMap.put(matcher2.group(1), matcher2.group(2).trim());
            }
            z = true;
        }
        if ((!z && linkedHashMap.isEmpty()) || linkedHashMap.isEmpty()) {
            return null;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.US);
            if (lowerCase.contains("lmc") || lowerCase.contains("hasli") || lowerCase.startsWith("pref_leica") || lowerCase.contains("p_sharp")) {
                i3++;
            }
            if (lowerCase.contains("agc") || lowerCase.contains("bigkaka") || lowerCase.contains("lib_patcher_profile") || lowerCase.contains("pref_lut_")) {
                i2++;
            }
            if (lowerCase.contains("mgc") || lowerCase.contains("bsg") || lowerCase.contains("pref_qjpg") || lowerCase.contains("module_")) {
                i4++;
            }
            if (lowerCase.contains("sgcam") || lowerCase.contains("shamim") || lowerCase.contains("pref_sh_")) {
                i5++;
            }
            if (lowerCase.contains("arnova") || lowerCase.contains("nikita") || lowerCase.contains("urnyx") || lowerCase.contains("mtsl")) {
                i6++;
            }
        }
        String str4 = "GCam XML";
        if (i2 >= i3 && i2 >= i4 && i2 >= i5 && i2 > 0) {
            str2 = "AGC";
        } else if (i3 >= i4 && i3 >= i5 && i3 > 0) {
            str2 = "LMC";
        } else if (i5 >= i4 && i5 > 0) {
            str2 = "SGCAM";
        } else if (i4 > 0) {
            str2 = "BSG/MGC";
        } else {
            str2 = i6 > 0 ? "GCam Mod" : "GCam XML";
        }
        if (str != null && !str.isEmpty()) {
            int iMax = Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
            String strSubstring = iMax >= 0 ? str.substring(iMax + 1) : str;
            if (strSubstring.toLowerCase(Locale.US).endsWith(".xml")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
            }
            String strTrim = strSubstring.replace('_', ' ').trim();
            if (!strTrim.isEmpty()) {
                str4 = strTrim;
            }
        }
        return f(str, str4, str2, linkedHashMap);
    }

    public static o20 i(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.min(file.length(), 12582912L));
                byte[] bArr = new byte[16384];
                int i = 0;
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0 || (i = i + i2) > 12582912) {
                        break;
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                o20 o20VarH = h(byteArrayOutputStream.toByteArray(), file.getName());
                fileInputStream.close();
                return o20VarH;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String j(String str) {
        String strReplace = str.replace('\\', '/');
        int iLastIndexOf = strReplace.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            strReplace = strReplace.substring(iLastIndexOf + 1);
        }
        String strTrim = strReplace.replaceAll("[^A-Za-z0-9._\\-() ]", "_").trim();
        if (strTrim.isEmpty() || ".xml".equalsIgnoreCase(strTrim)) {
            strTrim = "gcam_" + System.currentTimeMillis() + ".xml";
        }
        return !strTrim.toLowerCase(Locale.US).endsWith(".xml") ? strTrim.concat(".xml") : strTrim;
    }
}
