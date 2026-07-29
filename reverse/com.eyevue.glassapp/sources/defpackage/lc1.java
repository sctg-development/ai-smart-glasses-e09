package defpackage;

import android.app.PendingIntent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class lc1 {
    public final String a;

    @l1b
    public final PendingIntent b;

    @ui4
    public int c;

    @l1b
    public Uri d;

    @l1b
    public Runnable e;

    public lc1(@kya String str, @kya PendingIntent pendingIntent, @ui4 int i) {
        this.a = str;
        this.b = pendingIntent;
        this.c = i;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public Runnable a() {
        return this.e;
    }

    @kya
    public PendingIntent getAction() {
        PendingIntent pendingIntent = this.b;
        if (pendingIntent != null) {
            return pendingIntent;
        }
        throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
    }

    public int getIconId() {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Uri getIconUri() {
        return this.d;
    }

    @kya
    public String getTitle() {
        return this.a;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public lc1(@kya String str, @kya PendingIntent pendingIntent, @kya Uri uri) {
        this.a = str;
        this.b = pendingIntent;
        this.d = uri;
    }

    public lc1(@kya String str, @kya Runnable runnable) {
        this.a = str;
        this.b = null;
        this.e = runnable;
    }

    public lc1(@kya String str, @kya PendingIntent pendingIntent) {
        this(str, pendingIntent, 0);
    }
}
