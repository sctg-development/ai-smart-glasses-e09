package defpackage;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class gz7 {

    @l1b
    public String a;

    @KeepForSdk
    public gz7(@l1b String str) {
        this.a = str;
    }

    public boolean equals(@l1b Object obj) {
        if (obj instanceof gz7) {
            return Objects.equal(this.a, ((gz7) obj).a);
        }
        return false;
    }

    @KeepForSdk
    @l1b
    public String getToken() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hashCode(this.a);
    }

    @kya
    public String toString() {
        return Objects.toStringHelper(this).add(if7.h, this.a).toString();
    }
}
