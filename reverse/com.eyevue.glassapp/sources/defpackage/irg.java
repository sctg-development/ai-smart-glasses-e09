package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@smd(21)
public class irg extends cb4 {
    public Context c;
    public Uri d;

    public irg(@l1b cb4 cb4Var, Context context, Uri uri) {
        super(cb4Var);
        this.c = context;
        this.d = uri;
    }

    private static void closeQuietly(@l1b AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.cb4
    public boolean canRead() {
        return mc4.canRead(this.c, this.d);
    }

    @Override // defpackage.cb4
    public boolean canWrite() {
        return mc4.canWrite(this.c, this.d);
    }

    @Override // defpackage.cb4
    @l1b
    public cb4 createDirectory(String str) {
        Uri uriCreateFile = createFile(this.c, this.d, "vnd.android.document/directory", str);
        if (uriCreateFile != null) {
            return new irg(this, this.c, uriCreateFile);
        }
        return null;
    }

    @Override // defpackage.cb4
    @l1b
    public cb4 createFile(String str, String str2) {
        Uri uriCreateFile = createFile(this.c, this.d, str, str2);
        if (uriCreateFile != null) {
            return new irg(this, this.c, uriCreateFile);
        }
        return null;
    }

    @Override // defpackage.cb4
    public boolean delete() {
        try {
            return DocumentsContract.deleteDocument(this.c.getContentResolver(), this.d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.cb4
    public boolean exists() {
        return mc4.exists(this.c, this.d);
    }

    @Override // defpackage.cb4
    @l1b
    public String getName() {
        return mc4.getName(this.c, this.d);
    }

    @Override // defpackage.cb4
    @l1b
    public String getType() {
        return mc4.getType(this.c, this.d);
    }

    @Override // defpackage.cb4
    public Uri getUri() {
        return this.d;
    }

    @Override // defpackage.cb4
    public boolean isDirectory() {
        return mc4.isDirectory(this.c, this.d);
    }

    @Override // defpackage.cb4
    public boolean isFile() {
        return mc4.isFile(this.c, this.d);
    }

    @Override // defpackage.cb4
    public boolean isVirtual() {
        return mc4.isVirtual(this.c, this.d);
    }

    @Override // defpackage.cb4
    public long lastModified() {
        return mc4.lastModified(this.c, this.d);
    }

    @Override // defpackage.cb4
    public long length() {
        return mc4.length(this.c, this.d);
    }

    @Override // defpackage.cb4
    public cb4[] listFiles() {
        ContentResolver contentResolver = this.c.getContentResolver();
        Uri uri = this.d;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.d, cursorQuery.getString(0)));
                }
            } catch (Exception e) {
                Log.w("DocumentFile", "Failed query: " + e);
            }
            closeQuietly(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            cb4[] cb4VarArr = new cb4[uriArr.length];
            for (int i = 0; i < uriArr.length; i++) {
                cb4VarArr[i] = new irg(this, this.c, uriArr[i]);
            }
            return cb4VarArr;
        } catch (Throwable th) {
            closeQuietly(cursorQuery);
            throw th;
        }
    }

    @Override // defpackage.cb4
    public boolean renameTo(String str) {
        try {
            Uri uriRenameDocument = DocumentsContract.renameDocument(this.c.getContentResolver(), this.d, str);
            if (uriRenameDocument != null) {
                this.d = uriRenameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @l1b
    private static Uri createFile(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }
}
