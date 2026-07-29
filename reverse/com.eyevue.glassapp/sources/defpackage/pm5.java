package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public class pm5 extends Exception {
    @Deprecated
    public pm5() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm5(@kya String str) {
        super(str);
        Preconditions.checkNotEmpty(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm5(@kya String str, @kya Throwable th) {
        super(str, th);
        Preconditions.checkNotEmpty(str, "Detail message must not be empty");
    }
}
