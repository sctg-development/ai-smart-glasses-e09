package defpackage;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d7d extends cb4 {
    public File c;

    public d7d(@l1b cb4 cb4Var, File file) {
        super(cb4Var);
        this.c = file;
    }

    private static boolean deleteContents(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteContents = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zDeleteContents &= deleteContents(file2);
                }
                if (!file2.delete()) {
                    Log.w("DocumentFile", "Failed to delete " + file2);
                    zDeleteContents = false;
                }
            }
        }
        return zDeleteContents;
    }

    private static String getTypeForName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iLastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // defpackage.cb4
    public boolean canRead() {
        return this.c.canRead();
    }

    @Override // defpackage.cb4
    public boolean canWrite() {
        return this.c.canWrite();
    }

    @Override // defpackage.cb4
    @l1b
    public cb4 createDirectory(String str) {
        File file = new File(this.c, str);
        if (file.isDirectory() || file.mkdir()) {
            return new d7d(this, file);
        }
        return null;
    }

    @Override // defpackage.cb4
    @l1b
    public cb4 createFile(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.c, str2);
        try {
            file.createNewFile();
            return new d7d(this, file);
        } catch (IOException e) {
            Log.w("DocumentFile", "Failed to createFile: " + e);
            return null;
        }
    }

    @Override // defpackage.cb4
    public boolean delete() {
        deleteContents(this.c);
        return this.c.delete();
    }

    @Override // defpackage.cb4
    public boolean exists() {
        return this.c.exists();
    }

    @Override // defpackage.cb4
    public String getName() {
        return this.c.getName();
    }

    @Override // defpackage.cb4
    @l1b
    public String getType() {
        if (this.c.isDirectory()) {
            return null;
        }
        return getTypeForName(this.c.getName());
    }

    @Override // defpackage.cb4
    public Uri getUri() {
        return Uri.fromFile(this.c);
    }

    @Override // defpackage.cb4
    public boolean isDirectory() {
        return this.c.isDirectory();
    }

    @Override // defpackage.cb4
    public boolean isFile() {
        return this.c.isFile();
    }

    @Override // defpackage.cb4
    public boolean isVirtual() {
        return false;
    }

    @Override // defpackage.cb4
    public long lastModified() {
        return this.c.lastModified();
    }

    @Override // defpackage.cb4
    public long length() {
        return this.c.length();
    }

    @Override // defpackage.cb4
    public cb4[] listFiles() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = this.c.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                arrayList.add(new d7d(this, file));
            }
        }
        return (cb4[]) arrayList.toArray(new cb4[arrayList.size()]);
    }

    @Override // defpackage.cb4
    public boolean renameTo(String str) {
        File file = new File(this.c.getParentFile(), str);
        if (!this.c.renameTo(file)) {
            return false;
        }
        this.c = file;
        return true;
    }
}
