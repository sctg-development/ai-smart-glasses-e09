package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.MultiFactorInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class tei extends q8 {
    public final MultiFactorInfo b;

    public tei(String str, MultiFactorInfo multiFactorInfo) {
        this.a = Preconditions.checkNotEmpty(str);
        this.b = (MultiFactorInfo) Preconditions.checkNotNull(multiFactorInfo);
    }

    @Override // defpackage.q8
    public final MultiFactorInfo getMultiFactorInfo() {
        return this.b;
    }
}
