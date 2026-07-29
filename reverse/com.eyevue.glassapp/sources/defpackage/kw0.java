package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class kw0 extends kv0 {

    @dza
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final kw0 createFrom$credentials_release(@dza Bundle bundle, @k1b bn1 bn1Var) throws mj6 {
            t08.checkNotNullParameter(bundle, "data");
            try {
                return new kw0(bn1Var, bundle);
            } catch (Exception unused) {
                throw new mj6();
            }
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw0(@k1b bn1 bn1Var, @dza Bundle bundle) {
        super(p1c.g, bundle, bn1Var);
        t08.checkNotNullParameter(bundle, "candidateQueryData");
    }
}
