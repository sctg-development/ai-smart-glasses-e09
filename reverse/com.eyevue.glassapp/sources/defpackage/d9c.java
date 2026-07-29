package defpackage;

import android.adservices.adselection.PersistAdSelectionResultRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@s55.a
public final class d9c {
    public final long a;

    @k1b
    public final ch b;

    @k1b
    public final byte[] c;

    @gb8
    public d9c(long j) {
        this(j, null, null, 6, null);
    }

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final PersistAdSelectionResultRequest convertToAdServices$ads_adservices_release() {
        PersistAdSelectionResultRequest.Builder adSelectionId = c9c.a().setAdSelectionId(this.a);
        ch chVar = this.b;
        PersistAdSelectionResultRequest persistAdSelectionResultRequestBuild = adSelectionId.setSeller(chVar != null ? chVar.convertToAdServices$ads_adservices_release() : null).setAdSelectionResult(this.c).build();
        t08.checkNotNullExpressionValue(persistAdSelectionResultRequestBuild, "Builder()\n            .s…ult)\n            .build()");
        return persistAdSelectionResultRequestBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d9c)) {
            return false;
        }
        d9c d9cVar = (d9c) obj;
        return this.a == d9cVar.a && t08.areEqual(this.b, d9cVar.b) && Arrays.equals(this.c, d9cVar.c);
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    @k1b
    public final byte[] getAdSelectionResult() {
        return this.c;
    }

    @k1b
    public final ch getSeller() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        ch chVar = this.b;
        int iHashCode2 = (iHashCode + (chVar != null ? chVar.hashCode() : 0)) * 31;
        byte[] bArr = this.c;
        return iHashCode2 + (bArr != null ? bArr.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "PersistAdSelectionResultRequest: adSelectionId=" + this.a + ", seller=" + this.b + ", adSelectionResult=" + this.c;
    }

    @gb8
    public d9c(long j, @k1b ch chVar) {
        this(j, chVar, null, 4, null);
    }

    @gb8
    public d9c(long j, @k1b ch chVar, @k1b byte[] bArr) {
        this.a = j;
        this.b = chVar;
        this.c = bArr;
    }

    public /* synthetic */ d9c(long j, ch chVar, byte[] bArr, int i, oo3 oo3Var) {
        this(j, (i & 2) != 0 ? null : chVar, (i & 4) != 0 ? null : bArr);
    }
}
