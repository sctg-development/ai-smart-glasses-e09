package defpackage;

import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes.dex */
@smd(22)
public final class f9c {

    @dza
    public static final f9c a = new f9c();

    private f9c() {
    }

    @lb8
    @la4
    public static final void putBoolean(@dza PersistableBundle persistableBundle, @k1b String str, boolean z) {
        persistableBundle.putBoolean(str, z);
    }

    @lb8
    @la4
    public static final void putBooleanArray(@dza PersistableBundle persistableBundle, @k1b String str, @dza boolean[] zArr) {
        persistableBundle.putBooleanArray(str, zArr);
    }
}
