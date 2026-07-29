package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class b1d {

    @dza
    public final String a;

    @dza
    public final byte[] b;

    @dza
    public final List<String> c;

    public b1d(@dza String str, @dza byte[] bArr, @dza List<String> list) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bArr, "id");
        t08.checkNotNullParameter(list, "transports");
        this.a = str;
        this.b = bArr;
        this.c = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b1d copy$default(b1d b1dVar, String str, byte[] bArr, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b1dVar.a;
        }
        if ((i & 2) != 0) {
            bArr = b1dVar.b;
        }
        if ((i & 4) != 0) {
            list = b1dVar.c;
        }
        return b1dVar.copy(str, bArr, list);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final byte[] component2() {
        return this.b;
    }

    @dza
    public final List<String> component3() {
        return this.c;
    }

    @dza
    public final b1d copy(@dza String str, @dza byte[] bArr, @dza List<String> list) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bArr, "id");
        t08.checkNotNullParameter(list, "transports");
        return new b1d(str, bArr, list);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1d)) {
            return false;
        }
        b1d b1dVar = (b1d) obj;
        return t08.areEqual(this.a, b1dVar.a) && t08.areEqual(this.b, b1dVar.b) && t08.areEqual(this.c, b1dVar.c);
    }

    @dza
    public final byte[] getId() {
        return this.b;
    }

    @dza
    public final List<String> getTransports() {
        return this.c;
    }

    @dza
    public final String getType() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "PublicKeyCredentialDescriptor(type=" + this.a + ", id=" + Arrays.toString(this.b) + ", transports=" + this.c + ')';
    }
}
