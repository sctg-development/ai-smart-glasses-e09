package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;

/* JADX INFO: loaded from: classes.dex */
public final class qw2 {
    private qw2() {
    }

    @l1b
    @Deprecated
    public static Cursor query(@kya ContentResolver contentResolver, @kya Uri uri, @l1b String[] strArr, @l1b String str, @l1b String[] strArr2, @l1b String str2, @l1b wo1 wo1Var) {
        return query(contentResolver, uri, strArr, str, strArr2, str2, wo1Var != null ? (CancellationSignal) wo1Var.getCancellationSignalObject() : null);
    }

    @l1b
    public static Cursor query(@kya ContentResolver contentResolver, @kya Uri uri, @l1b String[] strArr, @l1b String str, @l1b String[] strArr2, @l1b String str2, @l1b CancellationSignal cancellationSignal) throws Exception {
        try {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        } catch (Exception e) {
            if (e instanceof OperationCanceledException) {
                throw new dpb();
            }
            throw e;
        }
    }
}
