package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public class vl5 extends pm5 {
    public final String a;

    public vl5(@kya String str, @kya String str2) {
        super(str2);
        this.a = Preconditions.checkNotEmpty(str);
    }

    @kya
    public String getErrorCode() {
        return this.a;
    }
}
