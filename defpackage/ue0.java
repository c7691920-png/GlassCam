package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class ue0 {
    public static List b;
    public static final re0 a = new re0();
    private static final byte[] LUT_DITHER_REF = {17, 28, 36, 54, 124, -54, -19, -5, -61, -40, -104, -80, -69, -72, -112, -102, -38, 109, 113, 105, 79, 17, 93, 35, 51, 125, 27, 22, 13, -20, -5, -19, -53, -37, -89, -21, -81, -128, -126, -112, 34, 121, 125, 81, 93, 92, 55, 46, 46, 69, 3, 26, -21, -31, -3, -50, -110, -48, -83, -66, -68, -120, -105, -98, 42, 119, 65, 76, 95, 32, 34, 119, 22, 8, 10, -25, -17, -11, -59, -62, -102, -95, -79, -87, -113, -47, -102, 110, 126, 120, 8, 71, 76, 40, 58, 44, 12, 26, -14, -26, -9, -46, -59, -105, -75, -84, -86, -115, -113, -39, 109, 97, 115, 9, 58, 80, 35, 37, 61, 15, 7, 20, -28, -14, -10, -119, -42, -34, -94, -94, -127, -53, -123, 100, 96, 98, 80, 88, 80, 99, 44, 56, 22, 6, 9, -91, -4, -12, -63, -40, -41, -90, -2, -3, -115, -104, -115, 121, 113, 109, 67, 88, 37, 37, 118, 10, 25, 5, -12, -20, -72, -64, -49, -47, -91, -74, -69, -55, -48, -112, 105, 99, 121, 76, 65, 84, 104, 36, 63, 27, 26, 30, -90, -75, -60, -54, -40, -31, -66, -66, -128, -104, -103, 109, 46, 115, 69, 66, 26, 39, 53, 60, 7, 21, 29, -23, -11, -67, -52, -38, -98, -85, -75, -77, -125, -98, 10, 88, 123, 78, 67, 67, 42, 14, 57, 14, 78, 21, -27, -25, -13, -41, -112, -39, -77, -70, -67, -119, -46, -114, 109, 120, 127, 77, 85, 77, 106, 49, 1, 25, 31, -95, -19, -6, -64, -60, -53, -86, -18, -83, -127, -124, -108, 108, 99, 55, 6, 92, 89, 43, 51, 52, 6, 24, 31, -25, -76, -5, -53, -57, -87, -21, -92, -128, -97, -106, 34, 126, 121, 72, 71, 77, 100, 39, 59, 17, 25, 87, -90, -31, -7, -55, -53, -40, -69, -78, -78, -120, -102, -33, 121, 96, 78, 82, 95, 109, 108, 51, 3, 3, 114, -24, -21, -21, -51, -63, -34, -80, -79, -75, -58, -120, -99, 105, 117, 61, 91, 82, 80, 46, 53, 43, 74, 23, -27, -7, -9, -43, -116, -60, -89, -71, -67, -113, -113, -111, 36, 107, 115, 81, 89, 85, 33, 54, 61, 11, 25, 28, -26, -77, -4, -52, -45, -42, -66, -96, -64, -104, -105, 107, 109, 55, 77, 65, 93, 43, 110, 42, 1, 28, 31, -22, -30, -6, -56, -42, -100, -91, -73, -81, -127, -99, -105, 122, 125, 126, 70, 21, 98, 40, 55, 67, 76, 77, -86, -121, -110, -25, -57, -103, -87, -82, -74, -124, -99, -42, 107, 112, 112, 70, 95, 29, 35, 54, 42, 0, 31, 30, -86, -15, -63, -49, -41, -31, -72, -78, -112, -116, -117, 98, 46, 106, 65, 92, 91, 46, 124, 123, 13, 16, 17, -26, -32, -67, -36, -42, -52, -88, -89, -66, -54, -127, 101, 121, 122, 64, 64, 66, 98, 62, 45, 13, 23, 16, -88, -81, -2, -60, -34, -101, -81, -65, -69, -122, -122, -100, 102, 51, 106, 76, 90, 75, 43, 59, 7, 75, 21, -32, -2, -10, -52, -44, -39, -29, -93, -68, -119, -114, -108, 98, 119, 114, 74, 90, 73, 77, 112, 58, 9, 7, 31, -24, -74, -65, -34, -48, -78, -66, -91, -63, -114, -110, 112, 125, 109, 87, 79, 75, 100, 59, 59, 11, 0, 26, -90, -7, -7, -55, -58, -44, -28, -13, -77, -116, -102, -118, 102, 124, 83, 11, 93, 46, 40, 50, 66, 12, 28, -30, -30, -8, -52, -113, -55, -92, -92, -82, -53, -126, -99, 115, 103, 115, 81, 82, 30, 61, 49, 50, 26, 20, -12, -85, -26, -60, -64, -42, -80, -92, -71, -115, -50, -104, 99, 110, 104, 5, 81, 80, 51, 113, 40, 14, 22, 28, -29, -77, -10, -56, -38, -36, -65, -89, -64, -113, -97, 96, 97, 58, 70, 68, 89, 46, 96, 83, 55, 14, 23, -25, -7, -9, -122, -36, -39, -87, -77, -87, -119, -125, -34, 101, 117, 102, 75, 71, 96, 47, 55, 15, 76, 26, -25, -29, -31, -42, -35, -52, -86, -17, -87, -124, -124, -114, 38, 97, 121, 85, 18, 78, 41, 39, 43, 73, 22, 30, -8, -4, -45, -117, -33, -81, -91, -5, -62, -127, -103, 100, 123, 57, 6, 99, 91, 41, 37, 123, 36, 24, 14, -14, -80, -67, -52, -46, -52, -96, -12, -102, -122, -112, 97, 101, 121, 83, 12, 96, 42, 36, 43, 19, 11, 11, -92, -25, -5, -56, -64, -46, -76, -15, -81, -126, -98, -100, 100, 102, 20, 68, 81, 81, 45, 52, 12, 30, 24, -95, -31, -14, -52, -56, -43, -94, -96, -80, -33, -49, -119, 96, 100, 114, 71, 65, 28, 41, 51, 57, 9, 29, 7, -24, -76, -20, -49, -39, -95, -89, -93, -63, -114, -110, 112, 101, 121, 80, 71, 85, 100, 34, 63, 11, 17, 9, -17, -6, -9, -46, -110, -42, -83, -66, -68, -120, -104, -106, 42, 126, 69, 11, 69, 36, 33, 34, 3, 77, 19, -26, -32, -8, -54, -56, -37, -85, -16, -71, -125, -125, -113, 102, 127, 124, 70, 74, 95, 101, 116, 50, 15, 24, -30, -2, -9, -43, -116, -59, -85, -93, -68, -106, -28, -128, 101, 97, 125, 5, 91, 78, 54, 52, 50, 3, 19, 16, -88, -25, -5, -37, -43, -52, -85, -11, -115, -118, -99, 104, 98, 55, 76, 84, 89, 55, 47, 121, 23, 10, 17, -28, -4, -14, -63, -60, -49, -25, -65, -72, -122, -103, -97, 109, 125, 63, 72, 84, 40, 42, 56, 65, 14, 22, -23, -20, -22, -125, -61, -36, -86, -88, -69, -107, -111, -37, 103, 97, 112, 78, 89, 92, 59, 58, 126, 0, 26, 22, -86, -31, -55, -49, -41, -86, -20, -89, -121, -97, -106, 98, 102, 57, 70, 74, 72, 45, 53, 53, 18, 24, 92, -20, -25, -18, -51, -34, -50, -68, -90, -79, -117, -98, 97, 101, 56, 43, 38, 122, 
    35, 44, 62, 8, 15, 23, -92, -18, -15, -48, -100, -101, -91, -80, -14, -57, -65, -100, 105, 117, 62, 66, 85, 77, 47, 59, 1, 75, 2, -32, -30, -25, -61, -115, -53, -94, -86, -72, -106, -49, -101, 110, 101, 59, 82, 84, 80, 38, 58, 125, 5, 22, 16, -24, -26, -22, -62, -107, -76, -82, -92, -115, -115, -101, 119, 45, 122, 66, 64, 64, 37, 36, 122, 21, 21, 9, -25, -30, -3, -58, -36, -111, -24, -73, -79, -120, -40, -33, 110, 116, 78, 11, 92, 36, 38, 54, 9, 77, 12, -26, -32, -19, -59, -63, -35, -88, -91, -47, -126, -104, -36, 99, 115, 113, 73, 94, 30, 34, 53, 45, 19, 20, -96, -30, -8, -56, -128, -105, -86, -92, -74, -124, -119, -104, 36, 100, 115, 75, 89, 27, 54, 62, 40, 8, 28, 26, -23, -3, -66, -54, -47, -51, -93, -95, -127, -53, -110, 96, 98, 55, 80, 68, 86, 39, 59, 50, 17, 79, 10, -28, -12, -6, -53, -60, -100, -82, -71, -88, -100, -45, -118, 108, 102, 108, 79, 87, 33, 57, 118, 5, 13, 25, -94, -27, -15, -57, -37, -55, -28, -85, -77, -59, -108, -102, 106, 112, 113, 7, 64, 92, 60, 38, 45, 8, 26, 95, -8, -4, -62, -34, -68, -79, -87, -91, -125, -125, -97, 104, 111, 109, 4, 110, 84, 33, 34, 52, 15, 21, 92, -29, -5, -67, -37, -42, -46, -68, -90, -86, -126, -43, 100, 126, 120, 72, 77, 25, 98, 0, 45, 13, 9, 18, -19, -31, -70, -50, -47, -42, -77, -15, -88, -114, -106, -100, 99, 51, 127, 66, 85, 81, 106, 37, 5, 25, 24, -32, -28, -73, -42, -52, -48, -74, -18, -72, -112, -114, -113, 37, 125, 126, 75, 83, 73, 44, 51, 125, 10, 18, 12, -32, -25, -78, -56, -44, -78, -94, -91, -63, -123, -103, 107, 33, 56, 87, 75, 77, 37, 63, 51, 69, 20, 18, -116, -30, -7, -45, -37, -36, -72, -13, -72, -122, -128, -112, 42, 113, 65, 69, 22, 34, 45, 63, 3, 20, 25, -93, -9, -8, -54, -56, -102, -95, -71, -81, -121, -97, -101, 108, 115, 109, 8, 82, 78, 37, 61, 52, 11, 6, -23, -85, -1, -49, -59, -101, -30, -84, -68, -126, -50, -105, 101, 98, 123, 72, 69, 27, 63, 48, 50, 0, 82, 25, -31, -14, -13, -124, -48, -42, -85, -72, -64, -97, -109, 117, 109, 103, 2, 76, 90, 34, 42, 48, 68, 13, 31, -9, -29, -6, -53, -48, -100, -84, -73, -77, -119, -99, -103, 104, 122, 63, 94, 80, 46, 63, 55, 15, 11, 125, -15, -24, -21, -58, -63, -53, -91, -95, -67, -59, -119, -102, 104, 118, 60, 87, 87, 79, 38, 50, 54, 73, 25, 26, -25, -12, -50, -52, -47, -88, -96, -68, -105, -51, -38, 100, 111, 109, 69, 78, 24, 107, 90, 81, 61, 52, 50, -38, -104, -44, -50, -109, -33, -89, -83, -80, -124, -112, 32, 110, 96, 68, 94, 23, 53, 44, 54, 7, 11, 11, -9, -81, -2, -64, -43, -53, -26, -76, -78, -120, -121, -102, 96, 51, 119, 71, 64, 80, 106, 33, 8, 14, 86, -16, -7, -2, -57, -39, -35, -80, -70, -7, -121, -128, -120, 107, 117, 105, 6, 94, 90, 103, 38, 53, 1, 0, 94, -22, -5, -13, -59, -57, -19, -65, -92, -128, -126, -124, 100, 98, 106, 78, 14, 95, 45, 35, 63, 69, 4, 20, -90, -29, -7, -58, -42, -99, -68, -69, -69, -102, -111, -33, 102, 124, 78, 78, 69, 109, 70, 60, 12, 2, 15, -93, -6, -15, -59, -37, -102, -96, -90, -66, -108, -120, -36, 119, 123, 120, 75, 86, 30, 38, 50, 127, 25, 29, -31, -17, -13, -45, -116, -38, -93, -71, -80, -49, -50, -115, 107, 97, 127, 5, 83, 78, 52, 39, 57, 71, 6, 8, -26, -6, -16, -50, -104, -97, -85, -69, -124, -53, -107, 110, 121, 121, 86, 65, 93, 48, 61, 121, 23, 3, 31, -32, -32, -9, -61, -62, -49, -25, -68, -76, -113, -101, -118, 122, 52, 125, 79, 93, 41, 37, 50, 65, 63, 26, -19, -30, -20, -53, -19, -40, -87, -17, -83, -124, -125, -15, 100, 126, 110, 73, 18, 83, 39, 39, 126, 4, 17, 13, -17, -7, -39, -117, -39, -76, -72, -9, -115, -117, -40, 119, 107, 122, 76, 65, 83, 38, 49, 55, 70, 16, 17, -27, -5, -23, -63, -36, -48, -27, -12, -67, -97, -127, 32, 100, 99, 85, 12, 88, 36, 109, 60, 6, 11, 9, -92, -25, -1, -60, -62, -49, -92, -93, -71, -122, -103, -47, 40, 98, 107, 64, 81, 75, 106, 52, 3, 3, 19, -83, -84, -10, -52, -55, -104, -74, -96, -69, -127, -114, -120, 100, 114, 119, 67, 17, 80, 40, 60, 58, 1, 29, 25, -87, -11, -7, -34, -48, -78, -63, -76, -124, -123, -103, 101, 45, 116, 70, 72, 77, 100, 45, 63, 13, 25, 21, -30, -79, -2, -34, -110, -50, -89, -66, -69, -122, -102, -102, 42, 98, 73, 95, 94, 97, 56, 63, 7, 77, 17, -19, -25, -19, -51, -50, -42, -27, -14, -72, -121, -45, -36, 61, 58, 23, 34, 124, 80, 105, 32, 55, 15, 85, -20, -28, -8, -60, -64, -34, -89, -66, -84, -61, -128, -112, 99, 103, 110, 86, 16, 76, 46, 52, 50, 71, 31, 4, -88, -16, -10, -52, -57, -53, -22, -77, -123, -121, -126, 33, 100, 114, 67, 91, 65, 99, 47, 55, 0, 79, 23, -32, -3, -12, -44, -40, -39, -76, -14, -78, -114, -45, -118, 97, 113, 63, 93, 84, 57, 107, 37, 9, 9, 87, -9, -2, -3, -57, -114, -51, -85, -17, -71, -124, -100, -105, 38, 124, 121, 7, 16, 90, 41, 39, 63, 8, 86, 95, -31, -16, -48, -33, -68, -77, -87, -89, -114, -116, -127, 106, 96, 126, 4, 74, 
    84, 33, 60, 62, 21, 2, 16, -2, -78, -12, -58, -109, -54, -95, -79, -1, -103, -100, 108, 110, 120, 66, 73, 27, 98, 58, 42, 10, 26, 16, -22, -24, -70, -58, -33, -33, -93, -15, -85, -122, -127, -35, 124, 123, 123, 9, 91, 81, 38, 44, 64, 24, 30, -28, -32, -29, -57, -33, -104, -118, -18, -79, -123, -117, -38, 105, 117, 125, 82, 17, 72, 40, 114, 46, 28, 18, 7, -87, -10, -19, -49, -44, -76, -93, -65, -113, -117, -41, 99, 99, 124, 3, 89, 81, 43, 35, 63, 75, 122, 47, -18, -29, -13, -46, -43, -43, -24, -78, -78, -123, -44, -117, 98, 122, 83, 78, 22, 47, 37, 48, 10, 25, 11, -93, -20, -20, -51, -61, -34, -84, -66, -68, -58, -94, -111, 104, 125, 105, 64, 112, 95, 36, 120, 127, 30, 29, -27, -85, -27, -50, -62, -48, -30, -17, -108, -126, -126, -116, 36, 77, 115, 87, 69, 25, 102, 51, 37, 71, 55, 17, -19, -14, -16, -58, -58, -97, -99, -67, -119, -104, -122, 100, 126, 55, 82, 65, 89, 58, 43, 61, 68, 6, 20, -91, -28, -13, -61, -111, -34, -90, -79, -74, -113, -127, -111, 124, 122, 123, 6, 63, 37, 37, 50, 13, 9, 4, -15, -31, -31, -125, -36, -36, -87, -90, -76, -127, -103, -107, 97, 49, 113, 66, 18, 82, 46, 115, 54, 12, 6, -99, 10, 1, -44, -34, -60, -81, -91, -71, -123, -51, -99, 117, 107, 107, 93, 15, 89, 45, 63, 41, 2, 81, 21, -23, -26, -14, -120, -62, -53, -96, -79, -85, -54, -110, 114, 98, 115, 71, 0, 23, 46, 34, 54, 4, 7, 23, -29, -93, -70, -60, -34, -33, -26, -91, -76, -126, -46, -114, 124, 102, 124, 75, 91, 77, 36, 117, 4, 14, 2, -28, -2, -6, -53, -61, -39, -73, -89, -74, -118, -49, -114, 106, 26, 121, 83, 88, 80, 35, 114, 46, 7, 30, 27, -3, -4, -10, -60, -46, -32, -90, -77, -128, -126, -98, 108, 106, 126, 86, 66, 25, 43, 58, 46, 69, 31, 29, -90, -27, -12, -62, -110, -40, -91, -93, -86, -128, -102, -102, 121, 102, 0, 88, 94, 36, 108, 59, 7, 11, 12, -93, -20, -4, -52, -58, -44, -95, -2, -47, -20, -72, -36, 102, 127, 61, 76, 86, 91, 57, 56, 38, 74, 6, -17, -7, -28, -40, -128, -105, -95, -84, -10, -61, -88, -106, 118, 104, 115, 83, 85, 27, 43, 52, 124, 1, 29, 15, -88, -29, -15, -36, -58, -42, -92, -78, -64, -104, -103, 33, 97, 98, 65, 69, 24, 44, 40, 121, 9, 22, 90, -23, -1, -11, -63, -40, -46, -96, -14, -68, -122, -105, -34, 125, 102, 126, 73, 80, 51, 107, 57, 7, 76, 14, -19, -8, -72, -54, -64, -51, -85, -17, -82, -115, -107, -120, 99, 49, 112, 78, 92, 88, 59, 115, 42, 1, 21, 11, -128, -5, -49, -36, -102, -31, -67, -94, -117, -120, -116, 111, 119, 57, 69, 65, 94, 101, 39, 50, 18, 25, 19, -14, -26, -67, -36, -37, -37, -23, -93, -80, -104, -103, 100, 43, 115, 87, 73, 69, 98, 38, 54, 12, 25, 16, -22, -24, -74, -123, -55, -44, -77, -93, -4, -118, -105, -112, 103, 97, 103, 9, 93, 76, 106, 38, 3, 10, 2, -11, -23, -27, -57, -55, -104, -94, -96, -67, -60, -125, -109, 115, 117, 104, 6, 88, 82, 52, 59, 57, 13, 83, 22, -4, -6, -5, -40, -48, -92, -72, -10, -114, -118, -41, 118, 101, 119, 86, 93, 88, 42, 43, 41, 111, 31, 29, -90, -48, -14, -61, -64, -46, -95, -73, -2, -115, -111, -119, 99, 118, 69, 88, 22, 32, 32, 59, 66, 12, 10, -20, -5, -9, -64, -113, -50, -83, -75, -5, -111, -98, -114, 107, 118, 51, 8, 118, 72, 44, 58, 127, 3, 19, -96, -14, -7, -44, -116, -39, -89, -69, -67, -111, -50, -117, 97, 110, 126, 5, 68, 83, 47, 34, 112, 71, 23, 11, -19, -31, -25, -119, -46, -51, -85, -72, -123, -57, -42, 109, 101, 112, 74, 89, 20, 99, 47, 55, 0, 79, 29, -23, -15, -24, -43, -111, -50, -94, -76, -79, -115, -112, -118, 96, 123, 113, 32, 86, 33, 57, 36, 8, 9, 19, -94, -17, -31, -125, -38, -47, -83, -68, -6, -124, -128, -117, 38, 96, 105, 78, 87, 73, 36, 42, 126, 2, 17, 26, -6, -26, -128, -54, -38, -88, -70, -78, -62, -103, -112, 102, 46, 116, 65, 66, 85, 55, 41, 123, 9, 23, 92, -16, -6, -14, -120, -6, -98, -66, -75, -84, -54, -126, 104, 110, 120, 1, 85, 88, 55, 109, 45, 16, 11, 29, -92, -5, -11, -123, -45, -38, -86, -67, -4, -118, -105, -35, 42, 116, 127, 93, 85, 94, 104, 123, 106, 97, -108, 1, 24, -73, -29, -64, -47, -94, -106, -65, -60, -57, -99, 100, 100, 122, 71, 24};

    public static te0 a(int i, float[] fArr) {
        if (i <= 33) {
            return new te0(i, fArr, false);
        }
        float[] fArr2 = new float[107811];
        for (int i2 = 0; i2 < 33; i2++) {
            float f = i - 1.0f;
            float f2 = (i2 * f) / 32.0f;
            int i3 = 0;
            while (i3 < 33) {
                float f3 = (i3 * f) / 32.0f;
                int i4 = 0;
                while (i4 < 33) {
                    v(fArr, i, (i4 * f) / 32.0f, f3, f2, fArr2, ((((i2 * 33) + i3) * 33) + i4) * 3);
                    i4++;
                    i3 = i3;
                }
                i3++;
            }
        }
        return new te0(33, fArr2, false);
    }

    public static float b(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }

    public static int c(int i) {
        return Math.max(0, Math.min(3, i));
    }

    public static boolean d(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(" ");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append(" ");
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        String lowerCase = sb.toString().toLowerCase(Locale.US);
        return (lowerCase.contains("apple_log") || lowerCase.contains("apple log") || lowerCase.contains("applelog")) && (lowerCase.contains("restore") || lowerCase.contains("rec709") || lowerCase.contains("rec.709") || lowerCase.contains("to_709") || lowerCase.contains("to709") || lowerCase.contains("input : apple log"));
    }

    public static boolean e(int i, int i2, int i3, int[] iArr) {
        boolean z = true;
        int iMax = Math.max(1, i2 / 16);
        int i4 = i2 - 1;
        float fMax = 1.0f / Math.max(1, i4);
        double d = 0.0d;
        double dR = 0.0d;
        double dS = 0.0d;
        double dS2 = 0.0d;
        int i5 = 0;
        while (i5 < i4) {
            int i6 = (i5 % i3) * i2;
            int i7 = (i5 / i3) * i2;
            int i8 = i5 + 1;
            int i9 = (i8 % i3) * i2;
            int i10 = (i8 / i3) * i2;
            float f = i5 * fMax;
            int i11 = 0;
            while (i11 < i4) {
                double dR2 = d;
                float f2 = i11 * fMax;
                int i12 = 0;
                while (i12 < i4) {
                    int i13 = i4;
                    float f3 = i12 * fMax;
                    int i14 = i7 + i11;
                    int i15 = i6 + i12;
                    float f4 = fMax;
                    int i16 = iArr[(i14 * i) + i15];
                    int i17 = i6;
                    int i18 = iArr[((i14 + 1) * i) + i15];
                    int i19 = i7;
                    dR2 = r(i16, iArr[i9 + i12 + ((i10 + i11) * i)]) + r(i16, i18) + dR2;
                    dS += s(i16, f3, f2, f);
                    int i20 = (((i5 * i2) + i11) * i2) + i12;
                    int i21 = iArr[i20];
                    int i22 = iArr[i20 + i2];
                    dR = r(i21, iArr[(i2 * i2) + i20]) + r(i21, i22) + dR;
                    dS2 += s(i21, f3, f2, f);
                    i12 += iMax;
                    i4 = i13;
                    i7 = i19;
                    i6 = i17;
                    fMax = f4;
                }
                i11 += iMax;
                d = dR2;
            }
            i5 += iMax;
            z = true;
        }
        boolean z2 = z;
        if (Math.abs(d - dR) > Math.max(d, dR) * 0.05d) {
            if (d < dR) {
                return z2;
            }
            return false;
        }
        if (dS < dS2) {
            return z2;
        }
        return false;
    }

    public static String f(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            str = str.substring(0, iLastIndexOf);
        }
        return str.replace('_', ' ').trim();
    }

    public static synchronized te0 g(Context context, String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                te0 te0Var = (te0) a.get(str);
                if (te0Var != null) {
                    return te0Var;
                }
                String strSubstring = str.startsWith("user:") ? str.substring(5) : str;
                try {
                    InputStream fileInputStream = str.startsWith("user:") ? new FileInputStream(new File(y(context), strSubstring)) : context.getAssets().open("luts/".concat(str));
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                        byte[] bArr = new byte[16384];
                        do {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                te0 te0VarM = m(str, strSubstring, f(strSubstring), byteArrayOutputStream.toByteArray());
                                a.put(str, te0VarM);
                                fileInputStream.close();
                                return te0VarM;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } while (byteArrayOutputStream.size() <= 67108864);
                        throw new IOException("LUT too large");
                    } catch (Throwable th) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return null;
    }

    public static float[] h(float f) {
        float f2 = (((f % 360.0f) + 360.0f) % 360.0f) / 60.0f;
        float fAbs = 1.0f - Math.abs((f2 % 2.0f) - 1.0f);
        if (f2 < 1.0f) {
            return new float[]{1.0f, fAbs, 0.0f};
        }
        if (f2 < 2.0f) {
            return new float[]{fAbs, 1.0f, 0.0f};
        }
        if (f2 < 3.0f) {
            return new float[]{0.0f, 1.0f, fAbs};
        }
        if (f2 < 4.0f) {
            return new float[]{0.0f, fAbs, 1.0f};
        }
        return f2 < 5.0f ? new float[]{fAbs, 0.0f, 1.0f} : new float[]{1.0f, 0.0f, fAbs};
    }

    public static boolean i(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        return lowerCase.endsWith(".cube") || lowerCase.endsWith(".png") || lowerCase.endsWith(".xmp");
    }

    public static synchronized List j(Context context) {
        List list = b;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            String[] list2 = context.getAssets().list("luts");
            if (list2 != null) {
                Arrays.sort(list2);
                for (String str : list2) {
                    if (i(str)) {
                        arrayList.add(new se0(str, p(context, str), false));
                    }
                }
            }
        } catch (Exception unused) {
        }
        try {
            File[] fileArrListFiles = y(context).listFiles();
            if (fileArrListFiles != null) {
                Arrays.sort(fileArrListFiles);
                for (File file : fileArrListFiles) {
                    if (file.isFile() && i(file.getName())) {
                        arrayList.add(new se0("user:" + file.getName(), q(file), true));
                    }
                }
            }
        } catch (Exception unused2) {
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        b = listUnmodifiableList;
        return listUnmodifiableList;
    }

    public static String k(int i) {
        int iC = c(i);
        if (iC == 1) {
            return "S-LOG3";
        }
        if (iC != 2) {
            return iC != 3 ? "APPLE LOG" : "C-LOG3";
        }
        return "V-LOG";
    }

    public static String l(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            for (se0 se0Var : j(context)) {
                if (se0Var.a.equals(str)) {
                    return se0Var.b;
                }
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    public static te0 m(String str, String str2, String str3, byte[] bArr) throws IOException {
        char c;
        float f;
        char c2;
        float f2;
        int i;
        float f3;
        int i2;
        boolean z;
        te0 te0VarA;
        int i3;
        int i4;
        String lowerCase = str2.toLowerCase(Locale.US);
        int i5 = 0;
        if (lowerCase.endsWith(".png")) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i6 = options.outWidth;
            int i7 = options.outHeight;
            boolean z2 = i7 >= 8 && i7 <= 65 && i6 == i7 * i7;
            boolean z3 = !z2 && i6 >= 8 && i6 <= 65 && i7 == i6 * i6;
            int iRound = (z2 || z3 || i6 != i7 || i6 < 64 || i6 > 1024) ? 0 : (int) Math.round(Math.cbrt(((double) i6) * ((double) i7)));
            if (iRound < 8 || iRound > 100) {
                z = false;
            } else {
                long j = iRound;
                if (j * j * j == ((long) i6) * ((long) i7)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z2 && !z3 && !z) {
                throw new IOException(z1.n("unsupported PNG LUT dimensions: ", i6, "x", i7));
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inScaled = false;
            options2.inPremultiplied = false;
            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options2.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
            if (bitmapDecodeByteArray == null) {
                throw new IOException("bad PNG LUT");
            }
            try {
                int width = bitmapDecodeByteArray.getWidth();
                int height = bitmapDecodeByteArray.getHeight();
                int i8 = width * height;
                int[] iArr = new int[i8];
                bitmapDecodeByteArray.getPixels(iArr, 0, width, 0, 0, width, height);
                if (height >= 8 && height <= 65 && width == (i4 = height * height)) {
                    float[] fArr = new float[i4 * height * 3];
                    for (int i9 = 0; i9 < height; i9++) {
                        for (int i10 = 0; i10 < height; i10++) {
                            for (int i11 = 0; i11 < height; i11++) {
                                int i12 = i10 * height;
                                int i13 = iArr[i12 + i11 + (i9 * width)];
                                int i14 = (((i12 + i9) * height) + i11) * 3;
                                fArr[i14] = ((i13 >> 16) & 255) / 255.0f;
                                fArr[i14 + 1] = ((i13 >> 8) & 255) / 255.0f;
                                fArr[i14 + 2] = (i13 & 255) / 255.0f;
                            }
                        }
                    }
                    te0VarA = a(height, fArr);
                } else {
                    if (width < 8 || width > 65 || height != (i3 = width * width)) {
                        if (width == height && width >= 64) {
                            long j2 = ((long) width) * ((long) height);
                            int iRound2 = (int) Math.round(Math.cbrt(j2));
                            long j3 = iRound2;
                            if (j3 * j3 * j3 == j2 && iRound2 >= 8 && iRound2 <= 100) {
                                int i15 = width / iRound2;
                                float[] fArr2 = new float[iRound2 * iRound2 * iRound2 * 3];
                                if (i15 * iRound2 == width && i15 * i15 == iRound2 && e(width, iRound2, i15, iArr)) {
                                    int i16 = 0;
                                    while (i16 < iRound2) {
                                        int i17 = (i16 % i15) * iRound2;
                                        int i18 = (i16 / i15) * iRound2;
                                        int i19 = i5;
                                        while (i19 < iRound2) {
                                            int i20 = ((i18 + i19) * width) + i17;
                                            for (int i21 = i5; i21 < iRound2; i21++) {
                                                int i22 = iArr[i20 + i21];
                                                int i23 = ((((i16 * iRound2) + i19) * iRound2) + i21) * 3;
                                                fArr2[i23] = ((i22 >> 16) & 255) / 255.0f;
                                                fArr2[i23 + 1] = ((i22 >> 8) & 255) / 255.0f;
                                                fArr2[i23 + 2] = (i22 & 255) / 255.0f;
                                            }
                                            i19++;
                                            i5 = 0;
                                        }
                                        i16++;
                                        i5 = 0;
                                    }
                                } else {
                                    for (int i24 = 0; i24 < i8; i24++) {
                                        int i25 = iArr[i24];
                                        int i26 = i24 * 3;
                                        fArr2[i26] = ((i25 >> 16) & 255) / 255.0f;
                                        fArr2[i26 + 1] = ((i25 >> 8) & 255) / 255.0f;
                                        fArr2[i26 + 2] = (i25 & 255) / 255.0f;
                                    }
                                }
                                te0VarA = a(iRound2, fArr2);
                            }
                        }
                        throw new IOException("unsupported PNG LUT dimensions " + width + "x" + height);
                    }
                    float[] fArr3 = new float[i3 * width * 3];
                    for (int i27 = 0; i27 < width; i27++) {
                        for (int i28 = 0; i28 < width; i28++) {
                            for (int i29 = 0; i29 < width; i29++) {
                                int i30 = (((i27 * width) + i28) * width) + i29;
                                int i31 = iArr[i30];
                                int i32 = i30 * 3;
                                fArr3[i32] = ((i31 >> 16) & 255) / 255.0f;
                                fArr3[i32 + 1] = ((i31 >> 8) & 255) / 255.0f;
                                fArr3[i32 + 2] = (i31 & 255) / 255.0f;
                            }
                        }
                    }
                    te0VarA = a(width, fArr3);
                }
                bitmapDecodeByteArray.recycle();
                return te0VarA;
            } catch (Throwable th) {
                bitmapDecodeByteArray.recycle();
                throw th;
            }
        }
        if (lowerCase.endsWith(".xmp")) {
            String str4 = new String(bArr, StandardCharsets.UTF_8);
            if (!str4.contains("x:xmpmeta") && !str4.contains("crs:") && !str4.contains("rdf:Description")) {
                throw new IOException("not an XMP preset");
            }
            float fZ = z(str4, "Exposure2012", z(str4, "Exposure", 0.0f));
            float fZ2 = z(str4, "Contrast2012", z(str4, "Contrast", 0.0f)) / 100.0f;
            float fZ3 = z(str4, "Highlights2012", z(str4, "Highlights", 0.0f)) / 100.0f;
            float fZ4 = z(str4, "Shadows2012", z(str4, "Shadows", 0.0f)) / 100.0f;
            float fZ5 = z(str4, "Whites2012", 0.0f) / 100.0f;
            float fZ6 = z(str4, "Blacks2012", 0.0f) / 100.0f;
            float fZ7 = z(str4, "Saturation", 0.0f) / 100.0f;
            float fZ8 = z(str4, "Vibrance", 0.0f) / 100.0f;
            float fZ9 = z(str4, "IncrementalTemperature", 0.0f) / 100.0f;
            float fZ10 = z(str4, "IncrementalTint", 0.0f) / 100.0f;
            float fZ11 = z(str4, "SplitToningShadowHue", 0.0f);
            float fZ12 = z(str4, "SplitToningShadowSaturation", 0.0f) / 100.0f;
            float fZ13 = z(str4, "SplitToningHighlightHue", 0.0f);
            float fZ14 = z(str4, "SplitToningHighlightSaturation", 0.0f) / 100.0f;
            float[] fArrO = o(str4, "ToneCurvePV2012");
            float[] fArrO2 = o(str4, "ToneCurvePV2012Red");
            float[] fArrO3 = o(str4, "ToneCurvePV2012Green");
            float[] fArr4 = new float[107811];
            float[] fArrO4 = o(str4, "ToneCurvePV2012Blue");
            float fPow = (float) Math.pow(2.0d, Math.max(-3.0d, Math.min(3.0d, ((double) fZ) * 0.85d)));
            float[] fArrH = h(fZ11);
            float[] fArrH2 = h(fZ13);
            int i33 = 0;
            while (true) {
                if (i33 >= 33) {
                    return new te0(33, fArr4, d(str, str3, null));
                }
                float f4 = 32.0f;
                float f5 = i33 / 32.0f;
                int i34 = i33;
                int i35 = 0;
                for (int i36 = 33; i35 < i36; i36 = 33) {
                    float f6 = i35 / f4;
                    float[] fArr5 = fArrH2;
                    int i37 = i35;
                    int i38 = 33;
                    int i39 = 0;
                    while (i39 < i38) {
                        float f7 = (i39 / f4) * fPow;
                        int i40 = i39;
                        float f8 = fZ9 * 0.14f;
                        float f9 = fPow;
                        float f10 = 0.04f * fZ10;
                        float f11 = f6;
                        float fC = z1.C(fZ10, 0.1f, 1.0f, f6 * fPow);
                        float f12 = ((1.0f - f8) + f10) * f5 * fPow;
                        float fB = b(f7 * (f8 + 1.0f + f10));
                        float fB2 = b(fC);
                        float fB3 = b(f12);
                        float f13 = (fB3 * 0.114f) + (fB2 * 0.587f) + (fB * 0.299f);
                        float f14 = 1.0f - f13;
                        float f15 = f14 * f14;
                        float f16 = f13 * f13;
                        float fB4 = f13 > 1.0E-4f ? b((((0.55f * fZ2) + 1.0f) * (((((f16 * f13) * (fZ5 * 0.14f)) - ((f15 * f14) * (0.14f * fZ6))) + ((((0.22f * fZ3) * f16) + ((fZ4 * 0.22f) * f15)) + f13)) - 0.5f)) + 0.5f) / f13 : 1.0f;
                        float fB5 = b(fB * fB4);
                        float fB6 = b(fB2 * fB4);
                        float fB7 = b(fB3 * fB4);
                        if (fArrO != null) {
                            fB5 = u(fArrO, fB5);
                            fB6 = u(fArrO, fB6);
                            fB7 = u(fArrO, fB7);
                        }
                        if (fArrO2 != null) {
                            fB5 = u(fArrO2, fB5);
                        }
                        if (fArrO3 != null) {
                            fB6 = u(fArrO3, fB6);
                        }
                        float[] fArr6 = fArrO4;
                        if (fArrO4 != null) {
                            fB7 = u(fArr6, fB7);
                        }
                        float[] fArr7 = fArrO2;
                        float fMax = Math.max(fB5, Math.max(fB6, fB7));
                        float f17 = fZ6;
                        float fMax2 = Math.max(0.0f, Math.min(2.0f, ((1.0f - (fMax > 1.0E-4f ? (fMax - Math.min(fB5, Math.min(fB6, fB7))) / fMax : 0.0f)) * fZ8 * 0.65f) + fZ7 + 1.0f));
                        float f18 = (0.114f * fB7) + (0.587f * fB6) + (0.299f * fB5);
                        float fB8 = b(((fB5 - f18) * fMax2) + f18);
                        float fB9 = b(((fB6 - f18) * fMax2) + f18);
                        float fB10 = b(((fB7 - f18) * fMax2) + f18);
                        if (fZ12 > 0.01f) {
                            float f19 = 1.0f - f18;
                            float f20 = fZ12 * 0.35f * f19 * f19;
                            fB8 = b(((fArrH[0] - 0.5f) * f20) + fB8);
                            fB9 = b(((fArrH[1] - 0.5f) * f20) + fB9);
                            fB10 = b(((fArrH[2] - 0.5f) * f20) + fB10);
                        }
                        if (fZ14 > 0.01f) {
                            float f21 = fZ14 * 0.35f * f18 * f18;
                            fB8 = b(((fArr5[0] - 0.5f) * f21) + fB8);
                            fB9 = b(((fArr5[1] - 0.5f) * f21) + fB9);
                            fB10 = b(((fArr5[2] - 0.5f) * f21) + fB10);
                        }
                        int i41 = ((((i34 * 33) + i37) * 33) + i40) * 3;
                        fArr4[i41] = fB8;
                        fArr4[i41 + 1] = fB9;
                        fArr4[i41 + 2] = fB10;
                        i39 = i40 + 1;
                        fArrO2 = fArr7;
                        fPow = f9;
                        fZ6 = f17;
                        i38 = 33;
                        f4 = 32.0f;
                        fArrO4 = fArr6;
                        f6 = f11;
                    }
                    i35 = i37 + 1;
                    fArrH2 = fArr5;
                    f4 = 32.0f;
                    fArrO4 = fArrO4;
                }
                i33 = i34 + 1;
                fArrO4 = fArrO4;
            }
        } else {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), StandardCharsets.UTF_8), 65536);
            StringBuilder sb = new StringBuilder();
            int i42 = 0;
            int i43 = 1;
            float[] fArr8 = {0.0f, 0.0f, 0.0f};
            float[] fArr9 = {1.0f, 1.0f, 1.0f};
            float[] fArr10 = null;
            float[] fArr11 = null;
            float fMax3 = 0.0f;
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            String str5 = str3;
            boolean z4 = true;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    boolean zD = d(str, str5, sb.toString());
                    if (fArr10 == null && fArr11 != null && i46 == fArr11.length) {
                        if (fMax3 <= 2.0f) {
                            i = 107811;
                            f3 = 1.0f;
                        } else if (fMax3 > 260.0f) {
                            f3 = 1023.0f;
                            i = 107811;
                        } else {
                            i = 107811;
                            f3 = 255.0f;
                        }
                        float[] fArr12 = new float[i];
                        for (int i48 = 0; i48 < 33; i48++) {
                            float fT = t(fArr11, i47, 2, i48 / 32.0f, fArr8[2], fArr9[2]) / f3;
                            for (int i49 = 0; i49 < 33; i49++) {
                                float fT2 = t(fArr11, i47, 1, i49 / 32.0f, fArr8[1], fArr9[1]) / f3;
                                for (int i50 = 0; i50 < 33; i50++) {
                                    int i51 = ((((i48 * 33) + i49) * 33) + i50) * 3;
                                    fArr12[i51] = b(t(fArr11, i47, 0, i50 / 32.0f, fArr8[0], fArr9[0]) / f3);
                                    fArr12[i51 + 1] = b(fT2);
                                    fArr12[i51 + 2] = b(fT);
                                }
                            }
                        }
                        return new te0(33, fArr12, zD);
                    }
                    if (fArr10 == null || i44 != fArr10.length) {
                        throw new IOException(z1.m("incomplete LUT (", i44, ")"));
                    }
                    float f22 = fMax3 > 2.0f ? fMax3 > 260.0f ? 1023.0f : 255.0f : 1.0f;
                    for (int i52 = 0; i52 < fArr10.length; i52++) {
                        fArr10[i52] = b(fArr10[i52] / f22);
                    }
                    boolean z5 = fArr11 != null && i46 == fArr11.length;
                    boolean z6 = Math.abs(fArr8[0]) > 1.0E-4f || Math.abs(fArr8[1]) > 1.0E-4f || Math.abs(fArr8[2]) > 1.0E-4f || Math.abs(fArr9[0] - 1.0f) > 1.0E-4f || Math.abs(fArr9[1] - 1.0f) > 1.0E-4f || Math.abs(fArr9[2] - 1.0f) > 1.0E-4f;
                    if (!z5 && !z6) {
                        return new te0(i45, fArr10, zD);
                    }
                    int iMin = Math.min(i45, 33);
                    float[] fArr13 = new float[iMin * iMin * iMin * 3];
                    if (Math.abs(fArr9[0] - fArr8[0]) > 1.0E-5f) {
                        f = 1.0f / (fArr9[0] - fArr8[0]);
                        c = 1;
                    } else {
                        c = 1;
                        f = 1.0f;
                    }
                    if (Math.abs(fArr9[c] - fArr8[c]) > 1.0E-5f) {
                        f2 = 1.0f / (fArr9[c] - fArr8[c]);
                        c2 = 2;
                    } else {
                        c2 = 2;
                        f2 = 1.0f;
                    }
                    float f23 = Math.abs(fArr9[c2] - fArr8[c2]) > 1.0E-5f ? 1.0f / (fArr9[c2] - fArr8[c2]) : 1.0f;
                    int i53 = 0;
                    while (i53 < iMin) {
                        float f24 = iMin - 1;
                        float f25 = i53 / f24;
                        float f26 = i45 - 1.0f;
                        float fB11 = b(z5 ? t(fArr11, i47, 2, f25, fArr8[2], fArr9[2]) : b((f25 - fArr8[2]) * f23)) * f26;
                        float f27 = f23;
                        int i54 = 0;
                        while (i54 < iMin) {
                            boolean z7 = zD;
                            float f28 = i54 / f24;
                            float fB12 = b(z5 ? t(fArr11, i47, 1, f28, fArr8[1], fArr9[1]) : b((f28 - fArr8[1]) * f2)) * f26;
                            int i55 = 0;
                            while (i55 < iMin) {
                                float f29 = f2;
                                float f30 = i55 / f24;
                                v(fArr10, i45, b(z5 ? t(fArr11, i47, 0, f30, fArr8[0], fArr9[0]) : b((f30 - fArr8[0]) * f)) * f26, fB12, fB11, fArr13, ((((i53 * iMin) + i54) * iMin) + i55) * 3);
                                i55++;
                                f2 = f29;
                            }
                            i54++;
                            zD = z7;
                            f2 = f2;
                        }
                        i53++;
                        f23 = f27;
                        f2 = f2;
                    }
                    return new te0(iMin, fArr13, zD);
                }
                if (z4) {
                    if (!line.isEmpty() && line.charAt(i42) == 65279) {
                        line = line.substring(i43);
                    }
                    z4 = false;
                }
                int iIndexOf = line.indexOf(35);
                if (iIndexOf >= 0) {
                    if (sb.length() < 512) {
                        sb.append(line.substring(iIndexOf));
                        sb.append(' ');
                    }
                    i2 = 0;
                    line = line.substring(0, iIndexOf);
                } else {
                    i2 = 0;
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    char cCharAt = strTrim.charAt(i2);
                    if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-' || cCharAt == '+' || cCharAt == '.') {
                        StringTokenizer stringTokenizer = new StringTokenizer(strTrim, " \t,");
                        if (stringTokenizer.countTokens() < 3) {
                            continue;
                        } else {
                            float f31 = Float.parseFloat(stringTokenizer.nextToken());
                            float f32 = Float.parseFloat(stringTokenizer.nextToken());
                            float f33 = Float.parseFloat(stringTokenizer.nextToken());
                            if (Float.isNaN(f31) || Float.isInfinite(f31)) {
                                f31 = 0.0f;
                            }
                            if (Float.isNaN(f32) || Float.isInfinite(f32)) {
                                f32 = 0.0f;
                            }
                            if (Float.isNaN(f33) || Float.isInfinite(f33)) {
                                f33 = 0.0f;
                            }
                            fMax3 = Math.max(fMax3, Math.max(f31, Math.max(f32, f33)));
                            if (fArr11 != null && i46 < fArr11.length) {
                                fArr11[i46] = f31;
                                int i56 = i46 + 2;
                                fArr11[i46 + 1] = f32;
                                i46 += 3;
                                fArr11[i56] = f33;
                            } else {
                                if (fArr10 == null) {
                                    throw new IOException("data before LUT_3D_SIZE");
                                }
                                int i57 = i44 + 3;
                                if (i57 > fArr10.length) {
                                    throw new IOException("too many entries");
                                }
                                fArr10[i44] = f31;
                                fArr10[i44 + 1] = f32;
                                fArr10[i44 + 2] = f33;
                                i44 = i57;
                            }
                            z4 = z4;
                        }
                    } else if (strTrim.startsWith("TITLE")) {
                        String strN = n(strTrim);
                        if (strN != null) {
                            str5 = strN;
                        }
                    } else if (strTrim.startsWith("LUT_3D_SIZE")) {
                        i45 = Integer.parseInt(strTrim.substring(11).trim().split("\\s+")[0]);
                        if (i45 < 2 || i45 > 129) {
                            throw new IOException(z1.l("bad LUT_3D_SIZE ", i45));
                        }
                        fArr10 = new float[i45 * i45 * i45 * 3];
                    } else if (strTrim.startsWith("LUT_1D_SIZE")) {
                        int i58 = Integer.parseInt(strTrim.substring(11).trim().split("\\s+")[0]);
                        if (i58 < 2 || i58 > 65536) {
                            throw new IOException(z1.l("bad LUT_1D_SIZE ", i58));
                        }
                        fArr11 = new float[i58 * 3];
                        i47 = i58;
                    } else if (strTrim.startsWith("DOMAIN_MIN")) {
                        StringTokenizer stringTokenizer2 = new StringTokenizer(strTrim.substring(10));
                        if (stringTokenizer2.countTokens() >= 3) {
                            fArr8[0] = Float.parseFloat(stringTokenizer2.nextToken());
                            fArr8[1] = Float.parseFloat(stringTokenizer2.nextToken());
                            fArr8[2] = Float.parseFloat(stringTokenizer2.nextToken());
                        }
                    } else if (strTrim.startsWith("DOMAIN_MAX")) {
                        StringTokenizer stringTokenizer3 = new StringTokenizer(strTrim.substring(10));
                        if (stringTokenizer3.countTokens() >= 3) {
                            fArr9[0] = Float.parseFloat(stringTokenizer3.nextToken());
                            fArr9[1] = Float.parseFloat(stringTokenizer3.nextToken());
                            fArr9[2] = Float.parseFloat(stringTokenizer3.nextToken());
                        }
                    } else if (strTrim.startsWith("LUT_3D_INPUT_RANGE")) {
                        StringTokenizer stringTokenizer4 = new StringTokenizer(strTrim.substring(18));
                        if (stringTokenizer4.countTokens() >= 2) {
                            float f34 = Float.parseFloat(stringTokenizer4.nextToken());
                            float f35 = Float.parseFloat(stringTokenizer4.nextToken());
                            fArr8[2] = f34;
                            fArr8[1] = f34;
                            fArr8[0] = f34;
                            fArr9[2] = f35;
                            fArr9[1] = f35;
                            fArr9[0] = f35;
                        }
                    }
                }
                bufferedReader = bufferedReader;
                i42 = 0;
                i43 = 1;
            }
        }
    }

    public static String n(String str) {
        if (!str.startsWith("TITLE")) {
            return null;
        }
        int iIndexOf = str.indexOf(34);
        int iLastIndexOf = str.lastIndexOf(34);
        String strTrim = (iIndexOf < 0 || iLastIndexOf <= iIndexOf) ? str.substring(5).trim() : str.substring(iIndexOf + 1, iLastIndexOf);
        if (strTrim.isEmpty()) {
            return null;
        }
        return strTrim;
    }

    public static float[] o(String str, String str2) {
        int iIndexOf = str.indexOf("<crs:" + str2 + ">");
        if (iIndexOf < 0) {
            return null;
        }
        int iIndexOf2 = str.indexOf("</crs:" + str2 + ">", iIndexOf);
        if (iIndexOf2 < 0) {
            return null;
        }
        Matcher matcher = Pattern.compile("<rdf:li>(\\s*\\d+\\s*,\\s*\\d+\\s*)</rdf:li>").matcher(str.substring(iIndexOf, iIndexOf2));
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String[] strArrSplit = matcher.group(1).split(",");
            try {
                arrayList.add(new float[]{b(Float.parseFloat(strArrSplit[0].trim()) / 255.0f), b(Float.parseFloat(strArrSplit[1].trim()) / 255.0f)});
            } catch (Exception unused) {
            }
        }
        if (arrayList.size() < 2) {
            return null;
        }
        arrayList.sort(new i3(8));
        float[] fArr = new float[256];
        for (int i = 0; i < 256; i++) {
            float f = i / 255.0f;
            if (f <= ((float[]) arrayList.get(0))[0]) {
                fArr[i] = ((float[]) arrayList.get(0))[1];
            } else if (f >= ((float[]) r71.c(1, arrayList))[0]) {
                fArr[i] = ((float[]) r71.c(1, arrayList))[1];
            } else {
                int i2 = 0;
                while (i2 < arrayList.size() - 1) {
                    float[] fArr2 = (float[]) arrayList.get(i2);
                    i2++;
                    float[] fArr3 = (float[]) arrayList.get(i2);
                    float f2 = fArr2[0];
                    if (f >= f2) {
                        float f3 = fArr3[0];
                        if (f <= f3) {
                            float f4 = f3 - f2;
                            float f5 = f4 > 1.0E-4f ? (f - f2) / f4 : 0.0f;
                            float f6 = fArr2[1];
                            fArr[i] = z1.a(fArr3[1], f6, f5, f6);
                            break;
                        }
                    }
                }
            }
        }
        return fArr;
    }

    public static String p(Context context, String str) {
        if (!str.toLowerCase(Locale.US).endsWith(".cube")) {
            return f(str);
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("luts/".concat(str)), StandardCharsets.UTF_8));
            for (int i = 0; i < 40; i++) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String strN = n(line.trim());
                    if (strN != null) {
                        bufferedReader.close();
                        return strN;
                    }
                    return f(str);
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            bufferedReader.close();
        } catch (Exception unused) {
        }
        return f(str);
    }

    public static String q(File file) {
        if (!file.getName().toLowerCase(Locale.US).endsWith(".cube")) {
            return f(file.getName());
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
            for (int i = 0; i < 40; i++) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String strN = n(line.trim());
                    if (strN != null) {
                        bufferedReader.close();
                        return strN;
                    }
                    return f(file.getName());
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            bufferedReader.close();
        } catch (Exception unused) {
        }
        return f(file.getName());
    }

    public static double r(int i, int i2) {
        double d = ((double) (((i >> 16) & 255) - ((i2 >> 16) & 255))) / 255.0d;
        double d2 = ((double) (((i >> 8) & 255) - ((i2 >> 8) & 255))) / 255.0d;
        double d3 = ((double) ((i & 255) - (i2 & 255))) / 255.0d;
        return (d3 * d3) + (d2 * d2) + (d * d);
    }

    public static double s(int i, float f, float f2, float f3) {
        double d = (((double) ((i >> 16) & 255)) / 255.0d) - ((double) f);
        double d2 = (((double) ((i >> 8) & 255)) / 255.0d) - ((double) f2);
        double d3 = (((double) (i & 255)) / 255.0d) - ((double) f3);
        return (d3 * d3) + (d2 * d2) + (d * d);
    }

    public static float t(float[] fArr, int i, int i2, float f, float f2, float f3) {
        float f4 = f3 - f2;
        if (Math.abs(f4) > 1.0E-5f) {
            f = (f - f2) / f4;
        }
        float fB = b(f) * (i - 1);
        int iMin = Math.min(i - 2, Math.max(0, (int) fB));
        float f5 = fB - iMin;
        float f6 = fArr[(iMin * 3) + i2];
        return z1.a(fArr[((iMin + 1) * 3) + i2], f6, f5, f6);
    }

    public static float u(float[] fArr, float f) {
        float fB = b(f) * 255.0f;
        int iMin = Math.min(254, Math.max(0, (int) fB));
        float f2 = fArr[iMin];
        return z1.a(fB, iMin, fArr[iMin + 1] - f2, f2);
    }

    public static void v(float[] fArr, int i, float f, float f2, float f3, float[] fArr2, int i2) {
        int i3 = i - 2;
        int iMin = Math.min(i3, Math.max(0, (int) f));
        int iMin2 = Math.min(i3, Math.max(0, (int) f2));
        int iMin3 = Math.min(i3, Math.max(0, (int) f3));
        float f4 = f - iMin;
        float f5 = f2 - iMin2;
        float f6 = f3 - iMin3;
        int i4 = i * 3;
        int i5 = i * i4;
        int i6 = (iMin3 * i5) + (iMin2 * i4) + (iMin * 3);
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = i6 + i7;
            float f7 = fArr[i8];
            float fA = z1.a(fArr[i8 + 3], f7, f4, f7);
            int i9 = i8 + i4;
            float f8 = fArr[i9];
            float fA2 = z1.a(fArr[i9 + 3], f8, f4, f8);
            int i10 = i8 + i5;
            float f9 = fArr[i10];
            float fA3 = z1.a(fArr[i10 + 3], f9, f4, f9);
            int i11 = i10 + i4;
            float f10 = fArr[i11];
            float fA4 = z1.a(fArr[i11 + 3], f10, f4, f10);
            float fA5 = z1.a(fA2, fA, f5, fA);
            fArr2[i2 + i7] = z1.a(z1.a(fA4, fA3, f5, fA3), fA5, f6, fA5);
        }
    }

    public static String w(String str) {
        if (str == null || str.isEmpty()) {
            return "LUT.cube";
        }
        String strTrim = str.replaceAll("[^A-Za-z0-9._ -]", "_").trim();
        while (strTrim.startsWith(".")) {
            strTrim = strTrim.substring(1);
        }
        return strTrim.isEmpty() ? "LUT.cube" : strTrim;
    }

    public static synchronized String x(Context context, String str, String str2) {
        String str3;
        if (context != null && str2 != null) {
            try {
                if (!str2.isEmpty()) {
                    String strW = w((str == null || str.trim().isEmpty()) ? "Custom_LUT" : str.trim());
                    if (!strW.toLowerCase(Locale.US).endsWith(".cube")) {
                        strW = strW.concat(".cube");
                    }
                    byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
                    str3 = "user:" + strW;
                    te0 te0VarM = m(str3, strW, f(strW), bytes);
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(y(context), strW));
                    try {
                        fileOutputStream.write(bytes);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        a.put(str3, te0VarM);
                        b = null;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        throw new IOException("Empty LUT content");
        return str3;
    }

    public static File y(Context context) {
        File file = new File(context.getFilesDir(), "luts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static float z(String str, String str2, float f) {
        Matcher matcher = Pattern.compile("crs:" + str2 + "\\s*=\\s*\"([^\"]+)\"").matcher(str);
        if (!matcher.find()) {
            matcher = Pattern.compile("<crs:" + str2 + ">([^<]+)</crs:" + str2 + ">").matcher(str);
            if (!matcher.find()) {
                return f;
            }
        }
        try {
            return Float.parseFloat(matcher.group(1).trim());
        } catch (Exception unused) {
            return f;
        }
    }
}
