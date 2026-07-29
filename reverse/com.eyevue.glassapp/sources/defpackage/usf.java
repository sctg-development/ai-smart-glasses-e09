package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class usf {

    @dza
    @cb8
    public final String a;

    public usf(@dza String str) {
        this.a = str;
    }

    @dza
    public String toString() {
        return '<' + this.a + '>';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T unbox(@k1b Object obj) {
        if (obj == this) {
            return null;
        }
        return obj;
    }
}
