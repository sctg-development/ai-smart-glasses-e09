package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCustomCredential.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomCredential.kt\nandroidx/credentials/CustomCredential\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public class dc3 extends f63 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc3(@dza String str, @dza Bundle bundle) {
        super(str, bundle);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "data");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
    }
}
