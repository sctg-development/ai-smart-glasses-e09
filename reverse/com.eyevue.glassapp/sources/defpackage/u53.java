package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class u53 extends k53 {

    @dza
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final u53 createFrom$credentials_release(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "data");
            return new u53(bundle, null);
        }

        private a() {
        }
    }

    public /* synthetic */ u53(Bundle bundle, oo3 oo3Var) {
        this(bundle);
    }

    private u53(Bundle bundle) {
        super(p1c.g, bundle);
    }

    public u53() {
        this(new Bundle());
    }
}
