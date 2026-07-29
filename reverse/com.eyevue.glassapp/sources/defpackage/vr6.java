package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nGetCustomCredentialOption.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetCustomCredentialOption.kt\nandroidx/credentials/GetCustomCredentialOption\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public class vr6 extends n63 {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public vr6(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z) {
        this(str, bundle, bundle2, z, false, null, 48, null);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "requestData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public vr6(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, boolean z2) {
        this(str, bundle, bundle2, z, z2, null, 32, null);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "requestData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
    }

    public /* synthetic */ vr6(String str, Bundle bundle, Bundle bundle2, boolean z, boolean z2, Set set, int i, oo3 oo3Var) {
        this(str, bundle, bundle2, z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? vne.emptySet() : set);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public vr6(@dza String str, @dza Bundle bundle, @dza Bundle bundle2, boolean z, boolean z2, @dza Set<ComponentName> set) {
        super(str, bundle, bundle2, z, z2, set);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "requestData");
        t08.checkNotNullParameter(bundle2, "candidateQueryData");
        t08.checkNotNullParameter(set, "allowedProviders");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("type should not be empty");
        }
    }
}
