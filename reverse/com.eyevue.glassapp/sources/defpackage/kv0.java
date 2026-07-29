package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kv0 {

    @dza
    public static final b d = new b(null);

    @dza
    public final String a;

    @dza
    public final Bundle b;

    @k1b
    public final bn1 c;

    @smd(34)
    public static final class a {

        @dza
        public static final a a = new a();

        @dza
        public static final String b = "androidx.credentials.provider.BeginCreateCredentialRequest";

        private a() {
        }

        @lb8
        @la4
        public static final void asBundle(@dza Bundle bundle, @dza kv0 kv0Var) {
            t08.checkNotNullParameter(bundle, "bundle");
            t08.checkNotNullParameter(kv0Var, "request");
            bundle.putParcelable(b, iw0.a.convertToFrameworkRequest(kv0Var));
        }

        @lb8
        @la4
        @k1b
        public static final kv0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            BeginCreateCredentialRequest beginCreateCredentialRequest = (BeginCreateCredentialRequest) bundle.getParcelable(b, BeginCreateCredentialRequest.class);
            if (beginCreateCredentialRequest != null) {
                return iw0.a.convertToJetpackRequest$credentials_release(beginCreateCredentialRequest);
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
        public final Bundle asBundle(@dza kv0 kv0Var) {
            t08.checkNotNullParameter(kv0Var, "request");
            Bundle bundle = new Bundle();
            if (Build.VERSION.SDK_INT >= 34) {
                a.asBundle(bundle, kv0Var);
            }
            return bundle;
        }

        @lb8
        @k1b
        public final kv0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromBundle(bundle);
            }
            return null;
        }

        private b() {
        }
    }

    public kv0(@dza String str, @dza Bundle bundle, @k1b bn1 bn1Var) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(bundle, "candidateQueryData");
        this.a = str;
        this.b = bundle;
        this.c = bn1Var;
    }

    @lb8
    @dza
    public static final Bundle asBundle(@dza kv0 kv0Var) {
        return d.asBundle(kv0Var);
    }

    @lb8
    @k1b
    public static final kv0 fromBundle(@dza Bundle bundle) {
        return d.fromBundle(bundle);
    }

    @k1b
    public final bn1 getCallingAppInfo() {
        return this.c;
    }

    @dza
    public final Bundle getCandidateQueryData() {
        return this.b;
    }

    @dza
    public final String getType() {
        return this.a;
    }
}
