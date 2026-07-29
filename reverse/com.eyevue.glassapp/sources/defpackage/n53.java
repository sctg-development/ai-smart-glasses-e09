package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCreateCustomCredentialRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateCustomCredentialRequest.kt\nandroidx/credentials/CreateCustomCredentialRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
public class n53 extends j53 {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public n53(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @dza j53.b bVar) {
        this(str, bundle, bundle2, z, bVar, false, null, false, 224, null);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "credentialData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(bVar, "displayInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public n53(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @dza j53.b bVar, boolean z2) {
        this(str, bundle, bundle2, z, bVar, z2, null, false, u0d.x, null);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "credentialData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(bVar, "displayInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public n53(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @dza j53.b bVar, boolean z2, @k1b String str2) {
        this(str, bundle, bundle2, z, bVar, z2, str2, false, 128, null);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "credentialData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(bVar, "displayInfo");
    }

    public /* synthetic */ n53(String str, Bundle bundle, Bundle bundle2, boolean z, j53.b bVar, boolean z2, String str2, boolean z3, int i, oo3 oo3Var) {
        this(str, bundle, bundle2, z, bVar, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? false : z3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public n53(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, @dza j53.b bVar, boolean z2, @k1b String str2, boolean z3) {
        super(str, bundle, bundle2, z, z2, bVar, str2, z3);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "credentialData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(bVar, "displayInfo");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
    }
}
