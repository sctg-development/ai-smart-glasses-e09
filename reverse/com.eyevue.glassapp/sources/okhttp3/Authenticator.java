package okhttp3;

import defpackage.cb8;
import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import java.io.IOException;
import okhttp3.internal.authenticator.JavaNetAuthenticator;

/* JADX INFO: loaded from: classes7.dex */
public interface Authenticator {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;

    @dza
    @cb8
    public static final Authenticator NONE = new Companion.AuthenticatorNone();

    @dza
    @cb8
    public static final Authenticator JAVA_NET_AUTHENTICATOR = new JavaNetAuthenticator(null, 1, null);

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class AuthenticatorNone implements Authenticator {
            @Override // okhttp3.Authenticator
            @k1b
            public Request authenticate(@k1b Route route, @dza Response response) {
                t08.checkNotNullParameter(response, "response");
                return null;
            }
        }

        private Companion() {
        }
    }

    @k1b
    Request authenticate(@k1b Route route, @dza Response response) throws IOException;
}
