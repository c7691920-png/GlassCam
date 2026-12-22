package com.ellioxf.smoothcam;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import defpackage.hm;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class LogFileProvider extends ContentProvider {
    public static Uri b(Context context, File file) {
        return new Uri.Builder().scheme("content").authority(context.getPackageName() + ".logprovider").appendPath("logs").appendPath(file.getName()).build();
    }

    public final File a(Uri uri) {
        String lastPathSegment;
        Context context = getContext();
        if (context == null || uri == null || (lastPathSegment = uri.getLastPathSegment()) == null || lastPathSegment.isEmpty() || lastPathSegment.contains("/") || lastPathSegment.contains("..")) {
            return null;
        }
        File fileN = hm.N(context);
        File file = new File(fileN, lastPathSegment);
        try {
            String canonicalPath = fileN.getCanonicalPath();
            if (file.getCanonicalPath().startsWith(canonicalPath + File.separator) && file.exists()) {
                return file;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
        return (lastPathSegment == null || !lastPathSegment.endsWith(".jpg")) ? "text/plain" : "image/jpeg";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        File fileA = a(uri);
        if (fileA == null || !fileA.exists()) {
            throw new FileNotFoundException("Log file not found");
        }
        return ParcelFileDescriptor.open(fileA, 268435456);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        File fileA = a(uri);
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr, 1);
        if (fileA != null) {
            Object[] objArr = new Object[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                if ("_display_name".equals(strArr[i])) {
                    objArr[i] = fileA.getName();
                } else if ("_size".equals(strArr[i])) {
                    objArr[i] = Long.valueOf(fileA.length());
                }
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
