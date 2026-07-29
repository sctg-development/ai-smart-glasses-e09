package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nBeginCreateCustomCredentialRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeginCreateCustomCredentialRequest.kt\nandroidx/credentials/provider/BeginCreateCustomCredentialRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public class jw0 extends kv0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw0(@dza String str, @dza Bundle bundle, @k1b bn1 bn1Var) {
        super(str, bundle, bn1Var);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
    }
}
