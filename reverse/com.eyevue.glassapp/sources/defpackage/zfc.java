package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class zfc {
    public static final int b = 0;

    @k1b
    public final String a;

    /* JADX WARN: Multi-variable type inference failed */
    public zfc() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zfc) && t08.areEqual(this.a, ((zfc) obj).a);
    }

    @k1b
    public final String getPrivateImeOptions() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @dza
    public String toString() {
        return "PlatformImeOptions(privateImeOptions=" + this.a + ')';
    }

    public zfc(@k1b String str) {
        this.a = str;
    }

    public /* synthetic */ zfc(String str, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : str);
    }
}
