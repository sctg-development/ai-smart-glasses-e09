package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class gy4 {

    @dza
    public final String a;
    public final long b;

    @dza
    public final Map<String, String> c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public gy4(@dza String str, long j) {
        this(str, j, null, 4, null);
        t08.checkNotNullParameter(str, "sessionId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ gy4 copy$default(gy4 gy4Var, String str, long j, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gy4Var.a;
        }
        if ((i & 2) != 0) {
            j = gy4Var.b;
        }
        if ((i & 4) != 0) {
            map = gy4Var.c;
        }
        return gy4Var.copy(str, j, map);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    public final long component2() {
        return this.b;
    }

    @dza
    public final Map<String, String> component3() {
        return this.c;
    }

    @dza
    public final gy4 copy(@dza String str, long j, @dza Map<String, String> map) {
        t08.checkNotNullParameter(str, "sessionId");
        t08.checkNotNullParameter(map, "additionalCustomKeys");
        return new gy4(str, j, map);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy4)) {
            return false;
        }
        gy4 gy4Var = (gy4) obj;
        return t08.areEqual(this.a, gy4Var.a) && this.b == gy4Var.b && t08.areEqual(this.c, gy4Var.c);
    }

    @dza
    public final Map<String, String> getAdditionalCustomKeys() {
        return this.c;
    }

    @dza
    public final String getSessionId() {
        return this.a;
    }

    public final long getTimestamp() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Long.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "EventMetadata(sessionId=" + this.a + ", timestamp=" + this.b + ", additionalCustomKeys=" + this.c + ')';
    }

    @gb8
    public gy4(@dza String str, long j, @dza Map<String, String> map) {
        t08.checkNotNullParameter(str, "sessionId");
        t08.checkNotNullParameter(map, "additionalCustomKeys");
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public /* synthetic */ gy4(String str, long j, Map map, int i, oo3 oo3Var) {
        this(str, j, (i & 4) != 0 ? pg9.emptyMap() : map);
    }
}
