package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cb4 {
    public static final String b = "DocumentFile";

    @l1b
    public final cb4 a;

    public cb4(@l1b cb4 cb4Var) {
        this.a = cb4Var;
    }

    @kya
    public static cb4 fromFile(@kya File file) {
        return new d7d(null, file);
    }

    @l1b
    public static cb4 fromSingleUri(@kya Context context, @kya Uri uri) {
        return new kze(null, context, uri);
    }

    @l1b
    public static cb4 fromTreeUri(@kya Context context, @kya Uri uri) {
        return new irg(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }

    public static boolean isDocumentUri(@kya Context context, @l1b Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    public abstract boolean canRead();

    public abstract boolean canWrite();

    @l1b
    public abstract cb4 createDirectory(@kya String str);

    @l1b
    public abstract cb4 createFile(@kya String str, @kya String str2);

    public abstract boolean delete();

    public abstract boolean exists();

    @l1b
    public cb4 findFile(@kya String str) {
        for (cb4 cb4Var : listFiles()) {
            if (str.equals(cb4Var.getName())) {
                return cb4Var;
            }
        }
        return null;
    }

    @l1b
    public abstract String getName();

    @l1b
    public cb4 getParentFile() {
        return this.a;
    }

    @l1b
    public abstract String getType();

    @kya
    public abstract Uri getUri();

    public abstract boolean isDirectory();

    public abstract boolean isFile();

    public abstract boolean isVirtual();

    public abstract long lastModified();

    public abstract long length();

    @kya
    public abstract cb4[] listFiles();

    public abstract boolean renameTo(@kya String str);
}
