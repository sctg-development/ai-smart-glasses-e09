package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCreateCustomCredentialResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateCustomCredentialResponse.kt\nandroidx/credentials/CreateCustomCredentialResponse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public class o53 extends k53 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o53(@dza String str, @dza Bundle bundle) {
        super(str, bundle);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "data");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
    }
}
