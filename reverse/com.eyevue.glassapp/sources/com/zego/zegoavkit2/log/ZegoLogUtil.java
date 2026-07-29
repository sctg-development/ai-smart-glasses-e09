package com.zego.zegoavkit2.log;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import defpackage.rc4;
import defpackage.z49;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoLogUtil {
    public static void createIfNotExist(Context ctx, String uriString, String mimeType) {
        if (uriString == null || uriString.isEmpty()) {
            return;
        }
        if (mimeType == null || mimeType.isEmpty()) {
            mimeType = "application/octet-stream";
        }
        try {
            Uri uri = Uri.parse(uriString);
            File file = new File(DocumentsContract.getDocumentId(uri));
            String parent = file.getParent();
            String name = file.getName();
            Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, parent);
            if (find(ctx, uriBuildDocumentUriUsingTree, name) != null) {
                return;
            }
            DocumentsContract.createDocument(ctx.getContentResolver(), uriBuildDocumentUriUsingTree, mimeType, name);
        } catch (Exception unused) {
        }
    }

    public static void delete(Context ctx, String uriString) {
        try {
            Uri uri = Uri.parse(uriString);
            File file = new File(DocumentsContract.getDocumentId(uri));
            String parent = file.getParent();
            if (find(ctx, DocumentsContract.buildDocumentUriUsingTree(uri, parent), file.getName()) == null) {
                return;
            }
            DocumentsContract.deleteDocument(ctx.getContentResolver(), uri);
        } catch (Exception unused) {
        }
    }

    public static void dumpLogcat(String dumpDir) {
        if (dumpDir.isEmpty()) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(dumpDir, "zego_syslog_" + System.currentTimeMillis() + z49.c));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d").getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    fileOutputStream.close();
                    bufferedReader.close();
                    return;
                } else {
                    fileOutputStream.write((line + "\n").getBytes());
                }
            }
        } catch (Exception unused) {
        }
    }

    public static Uri find(Context ctx, Uri root, String lookupName) {
        Cursor cursorQuery = ctx.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(root, DocumentsContract.getDocumentId(root)), new String[]{"document_id", "_display_name"}, null, null, null);
        Uri uriBuildDocumentUriUsingTree = null;
        if (cursorQuery == null) {
            return null;
        }
        while (cursorQuery.moveToNext()) {
            if (cursorQuery.getString(cursorQuery.getColumnIndex("_display_name")).equalsIgnoreCase(lookupName)) {
                uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(root, cursorQuery.getString(cursorQuery.getColumnIndex("document_id")));
                break;
            }
        }
        cursorQuery.close();
        return uriBuildDocumentUriUsingTree;
    }

    public static int getFD(Context ctx, String uriString, String mode) {
        try {
            return ctx.getContentResolver().openFileDescriptor(Uri.parse(uriString), mode).detachFd();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long getFileSize(Context ctx, Uri root, String lookupName) {
        Cursor cursorQuery = ctx.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(root, DocumentsContract.getDocumentId(root)), new String[]{"_size", "_display_name"}, null, null, null);
        long j = 0;
        if (cursorQuery == null) {
            return 0L;
        }
        while (cursorQuery.moveToNext()) {
            if (cursorQuery.getString(cursorQuery.getColumnIndex("_display_name")).equalsIgnoreCase(lookupName)) {
                j = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
                break;
            }
        }
        cursorQuery.close();
        return j;
    }

    public static String withAppendedPath(String uriString, String displayName) {
        try {
            Uri uri = Uri.parse(uriString);
            return DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getDocumentId(uri) + rc4.b + displayName).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static long getFileSize(Context ctx, String uriString, String displayName) {
        if (uriString == null || uriString.isEmpty() || displayName == null || displayName.isEmpty()) {
            return 0L;
        }
        return getFileSize(ctx, Uri.parse(uriString), displayName);
    }

    public static long getFileSize(Context ctx, String uriString) {
        if (uriString == null || uriString.isEmpty()) {
            return 0L;
        }
        try {
            Uri uri = Uri.parse(uriString);
            File file = new File(DocumentsContract.getDocumentId(uri));
            String parent = file.getParent();
            return getFileSize(ctx, DocumentsContract.buildDocumentUriUsingTree(uri, parent), file.getName());
        } catch (Exception unused) {
            return 0L;
        }
    }
}
