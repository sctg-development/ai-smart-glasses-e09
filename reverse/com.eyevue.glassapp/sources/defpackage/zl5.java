package defpackage;

import com.google.firebase.auth.MultiFactorResolver;

/* JADX INFO: loaded from: classes5.dex */
public class zl5 extends vl5 {
    public MultiFactorResolver b;

    public zl5(@kya String str, @kya String str2, @kya MultiFactorResolver multiFactorResolver) {
        super(str, str2);
        this.b = multiFactorResolver;
    }

    @kya
    public MultiFactorResolver getResolver() {
        return this.b;
    }
}
