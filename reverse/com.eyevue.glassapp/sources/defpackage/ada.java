package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ada {
    public final a[] a;
    public final long b;

    public interface a {
        @l1b
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        @l1b
        default androidx.media3.common.a getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(q1a.b bVar) {
        }
    }

    public ada(a... aVarArr) {
        this(ij1.b, aVarArr);
    }

    public ada copyWithAppendedEntries(a... aVarArr) {
        return aVarArr.length == 0 ? this : new ada(this.b, (a[]) x8h.nullSafeArrayConcatenation(this.a, aVarArr));
    }

    public ada copyWithAppendedEntriesFrom(@l1b ada adaVar) {
        return adaVar == null ? this : copyWithAppendedEntries(adaVar.a);
    }

    public ada copyWithPresentationTimeUs(long j) {
        return this.b == j ? this : new ada(j, this.a);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ada.class != obj.getClass()) {
            return false;
        }
        ada adaVar = (ada) obj;
        return Arrays.equals(this.a, adaVar.a) && this.b == adaVar.b;
    }

    public a get(int i) {
        return this.a[i];
    }

    public int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + z89.hashCode(this.b);
    }

    public int length() {
        return this.a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.a));
        if (this.b == ij1.b) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.b;
        }
        sb.append(str);
        return sb.toString();
    }

    public ada(long j, a... aVarArr) {
        this.b = j;
        this.a = aVarArr;
    }

    public ada(List<? extends a> list) {
        this((a[]) list.toArray(new a[0]));
    }

    public ada(long j, List<? extends a> list) {
        this(j, (a[]) list.toArray(new a[0]));
    }
}
