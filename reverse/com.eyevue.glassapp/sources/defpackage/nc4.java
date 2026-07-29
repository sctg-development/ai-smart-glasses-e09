package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class nc4 {
    public static final String a = "tree";

    public static final class a {
        public static final int a = 512;

        private a() {
        }
    }

    @smd(21)
    public static class b {
        private b() {
        }

        @la4
        public static Uri a(String str, String str2) {
            return DocumentsContract.buildChildDocumentsUri(str, str2);
        }

        @la4
        public static Uri b(Uri uri, String str) {
            return DocumentsContract.buildChildDocumentsUriUsingTree(uri, str);
        }

        @la4
        public static Uri buildTreeDocumentUri(String str, String str2) {
            return DocumentsContract.buildTreeDocumentUri(str, str2);
        }

        @la4
        public static Uri c(Uri uri, String str) {
            return DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        @la4
        public static Uri d(ContentResolver contentResolver, Uri uri, String str, String str2) throws FileNotFoundException {
            return DocumentsContract.createDocument(contentResolver, uri, str, str2);
        }

        @la4
        public static String e(Uri uri) {
            return DocumentsContract.getTreeDocumentId(uri);
        }

        @la4
        public static Uri f(@kya ContentResolver contentResolver, @kya Uri uri, @kya String str) throws FileNotFoundException {
            return DocumentsContract.renameDocument(contentResolver, uri, str);
        }
    }

    @smd(24)
    public static class c {
        private c() {
        }

        @la4
        public static boolean a(@kya Uri uri) {
            return DocumentsContract.isTreeUri(uri);
        }

        @la4
        public static boolean b(ContentResolver contentResolver, Uri uri, Uri uri2) throws FileNotFoundException {
            return DocumentsContract.removeDocument(contentResolver, uri, uri2);
        }
    }

    private nc4() {
    }

    @l1b
    public static Uri buildChildDocumentsUri(@kya String str, @l1b String str2) {
        return b.a(str, str2);
    }

    @l1b
    public static Uri buildChildDocumentsUriUsingTree(@kya Uri uri, @kya String str) {
        return b.b(uri, str);
    }

    @l1b
    public static Uri buildDocumentUri(@kya String str, @kya String str2) {
        return DocumentsContract.buildDocumentUri(str, str2);
    }

    @l1b
    public static Uri buildDocumentUriUsingTree(@kya Uri uri, @kya String str) {
        return b.c(uri, str);
    }

    @l1b
    public static Uri buildTreeDocumentUri(@kya String str, @kya String str2) {
        return b.buildTreeDocumentUri(str, str2);
    }

    @l1b
    public static Uri createDocument(@kya ContentResolver contentResolver, @kya Uri uri, @kya String str, @kya String str2) throws FileNotFoundException {
        return b.d(contentResolver, uri, str, str2);
    }

    @l1b
    public static String getDocumentId(@kya Uri uri) {
        return DocumentsContract.getDocumentId(uri);
    }

    @l1b
    public static String getTreeDocumentId(@kya Uri uri) {
        return b.e(uri);
    }

    public static boolean isDocumentUri(@kya Context context, @l1b Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    public static boolean isTreeUri(@kya Uri uri) {
        return c.a(uri);
    }

    public static boolean removeDocument(@kya ContentResolver contentResolver, @kya Uri uri, @kya Uri uri2) throws FileNotFoundException {
        return c.b(contentResolver, uri, uri2);
    }

    @l1b
    public static Uri renameDocument(@kya ContentResolver contentResolver, @kya Uri uri, @kya String str) throws FileNotFoundException {
        return b.f(contentResolver, uri, str);
    }
}
