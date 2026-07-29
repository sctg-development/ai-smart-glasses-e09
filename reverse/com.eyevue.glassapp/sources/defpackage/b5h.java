package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@s55.c
public final class b5h {

    @dza
    public final Uri a;

    public b5h(@dza Uri uri) {
        t08.checkNotNullParameter(uri, "updateUri");
        this.a = uri;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b5h) {
            return t08.areEqual(this.a, ((b5h) obj).a);
        }
        return false;
    }

    @dza
    public final Uri getUpdateUri() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "UpdateSignalsRequest: updateUri=" + this.a;
    }
}
