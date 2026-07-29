package defpackage;

import androidx.core.content.FileProvider;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class g1d {

    @dza
    public final String a;

    @dza
    public final byte[] b;

    @dza
    public final String c;

    public g1d(@dza String str, @dza byte[] bArr, @dza String str2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(bArr, "id");
        t08.checkNotNullParameter(str2, FileProvider.Y);
        this.a = str;
        this.b = bArr;
        this.c = str2;
    }

    public static /* synthetic */ g1d copy$default(g1d g1dVar, String str, byte[] bArr, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = g1dVar.a;
        }
        if ((i & 2) != 0) {
            bArr = g1dVar.b;
        }
        if ((i & 4) != 0) {
            str2 = g1dVar.c;
        }
        return g1dVar.copy(str, bArr, str2);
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
    public final String component3() {
        return this.c;
    }

    @dza
    public final g1d copy(@dza String str, @dza byte[] bArr, @dza String str2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(bArr, "id");
        t08.checkNotNullParameter(str2, FileProvider.Y);
        return new g1d(str, bArr, str2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1d)) {
            return false;
        }
        g1d g1dVar = (g1d) obj;
        return t08.areEqual(this.a, g1dVar.a) && t08.areEqual(this.b, g1dVar.b) && t08.areEqual(this.c, g1dVar.c);
    }

    @dza
    public final String getDisplayName() {
        return this.c;
    }

    @dza
    public final byte[] getId() {
        return this.b;
    }

    @dza
    public final String getName() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "PublicKeyCredentialUserEntity(name=" + this.a + ", id=" + Arrays.toString(this.b) + ", displayName=" + this.c + ')';
    }
}
