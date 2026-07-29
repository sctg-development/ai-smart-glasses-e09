package defpackage;

import android.adservices.adselection.GetAdSelectionDataOutcome;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@s55.a
public final class cr6 {
    public final long a;

    @k1b
    public final byte[] b;

    @gb8
    public cr6(long j) {
        this(j, null, 2, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr6)) {
            return false;
        }
        cr6 cr6Var = (cr6) obj;
        return this.a == cr6Var.a && Arrays.equals(this.b, cr6Var.b);
    }

    @k1b
    public final byte[] getAdSelectionData() {
        return this.b;
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        byte[] bArr = this.b;
        return iHashCode + (bArr != null ? bArr.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "GetAdSelectionDataOutcome: adSelectionId=" + this.a + ", adSelectionData=" + this.b;
    }

    @gb8
    public cr6(long j, @k1b byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    public /* synthetic */ cr6(long j, byte[] bArr, int i, oo3 oo3Var) {
        this(j, (i & 2) != 0 ? null : bArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    @fpd({fpd.a.LIBRARY})
    public cr6(@dza GetAdSelectionDataOutcome getAdSelectionDataOutcome) {
        this(getAdSelectionDataOutcome.getAdSelectionId(), getAdSelectionDataOutcome.getAdSelectionData());
        t08.checkNotNullParameter(getAdSelectionDataOutcome, "response");
    }
}
