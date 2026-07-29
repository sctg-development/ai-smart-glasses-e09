package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.service.credentials.BeginGetCredentialRequest;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class nw0 {

    @dza
    public static final b c = new b(null);

    @dza
    public final List<mw0> a;

    @k1b
    public final bn1 b;

    @smd(34)
    public static final class a {

        @dza
        public static final a a = new a();

        @dza
        public static final String b = "androidx.credentials.provider.BeginGetCredentialRequest";

        private a() {
        }

        @lb8
        @la4
        public static final void asBundle(@dza Bundle bundle, @dza nw0 nw0Var) {
            t08.checkNotNullParameter(bundle, "bundle");
            t08.checkNotNullParameter(nw0Var, "request");
            bundle.putParcelable(b, zx0.a.convertToFrameworkRequest(nw0Var));
        }

        @lb8
        @la4
        @k1b
        public static final nw0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            BeginGetCredentialRequest beginGetCredentialRequest = (BeginGetCredentialRequest) bundle.getParcelable(b, BeginGetCredentialRequest.class);
            if (beginGetCredentialRequest != null) {
                return zx0.a.convertToJetpackRequest$credentials_release(beginGetCredentialRequest);
            }
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final Bundle asBundle(@dza nw0 nw0Var) {
            t08.checkNotNullParameter(nw0Var, "request");
            Bundle bundle = new Bundle();
            if (Build.VERSION.SDK_INT >= 34) {
                a.asBundle(bundle, nw0Var);
            }
            return bundle;
        }

        @lb8
        @k1b
        public final nw0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromBundle(bundle);
            }
            return null;
        }

        private b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public nw0(@dza List<? extends mw0> list) {
        this(list, null, 2, 0 == true ? 1 : 0);
        t08.checkNotNullParameter(list, "beginGetCredentialOptions");
    }

    @lb8
    @dza
    public static final Bundle asBundle(@dza nw0 nw0Var) {
        return c.asBundle(nw0Var);
    }

    @lb8
    @k1b
    public static final nw0 fromBundle(@dza Bundle bundle) {
        return c.fromBundle(bundle);
    }

    @dza
    public final List<mw0> getBeginGetCredentialOptions() {
        return this.a;
    }

    @k1b
    public final bn1 getCallingAppInfo() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public nw0(@dza List<? extends mw0> list, @k1b bn1 bn1Var) {
        t08.checkNotNullParameter(list, "beginGetCredentialOptions");
        this.a = list;
        this.b = bn1Var;
    }

    public /* synthetic */ nw0(List list, bn1 bn1Var, int i, oo3 oo3Var) {
        this(list, (i & 2) != 0 ? null : bn1Var);
    }
}
