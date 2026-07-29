package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class iag {
    public static final String f = "ThumbStreamOpener";
    public static final ii5 g = new ii5();
    public final ii5 a;
    public final gag b;
    public final v60 c;
    public final ContentResolver d;
    public final List<ImageHeaderParser> e;

    public iag(List<ImageHeaderParser> list, gag gagVar, v60 v60Var, ContentResolver contentResolver) {
        this(list, g, gagVar, v60Var, contentResolver);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    @l1b
    private String getPath(@kya Uri uri) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            cursorQuery = this.b.query(uri);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(0);
                            cursorQuery.close();
                            return string;
                        }
                    } catch (SecurityException unused) {
                        if (Log.isLoggable(f, 3)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Failed to query for thumbnail for Uri: ");
                            sb.append(uri);
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (SecurityException unused2) {
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private boolean isValid(File file) {
        return this.a.exists(file) && 0 < this.a.length(file);
    }

    public int a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            inputStreamOpenInputStream = this.d.openInputStream(uri);
            return a.getOrientation(this.e, inputStreamOpenInputStream, this.c);
        } catch (IOException | NullPointerException unused) {
            if (Log.isLoggable(f, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to open uri: ");
                sb.append(uri);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        } finally {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                }
            }
        }
    }

    public InputStream open(Uri uri) throws Throwable {
        String path = getPath(uri);
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        File file = this.a.get(path);
        if (!isValid(file)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(file);
        try {
            return this.d.openInputStream(uriFromFile);
        } catch (NullPointerException e) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
        }
    }

    public iag(List<ImageHeaderParser> list, ii5 ii5Var, gag gagVar, v60 v60Var, ContentResolver contentResolver) {
        this.a = ii5Var;
        this.b = gagVar;
        this.c = v60Var;
        this.d = contentResolver;
        this.e = list;
    }
}
