package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
public class kze extends cb4 {
    public Context c;
    public Uri d;

    public kze(@l1b cb4 cb4Var, Context context, Uri uri) {
        super(cb4Var);
        this.c = context;
        this.d = uri;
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
    public cb4 createDirectory(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.cb4
    public cb4 createFile(String str, String str2) {
        throw new UnsupportedOperationException();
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
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.cb4
    public boolean renameTo(String str) {
        throw new UnsupportedOperationException();
    }
}
