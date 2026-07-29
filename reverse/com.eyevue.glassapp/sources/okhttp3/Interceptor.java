package okhttp3;

import defpackage.dza;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.t08;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface Interceptor {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;

    public interface Chain {
        @dza
        Call call();

        int connectTimeoutMillis();

        @k1b
        Connection connection();

        @dza
        Response proceed(@dza Request request) throws IOException;

        int readTimeoutMillis();

        @dza
        Request request();

        @dza
        Chain withConnectTimeout(int i, @dza TimeUnit timeUnit);

        @dza
        Chain withReadTimeout(int i, @dza TimeUnit timeUnit);

        @dza
        Chain withWriteTimeout(int i, @dza TimeUnit timeUnit);

        int writeTimeoutMillis();
    }

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @dza
        public final Interceptor invoke(@dza final gm6<? super Chain, Response> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "block");
            return new Interceptor() { // from class: okhttp3.Interceptor$Companion$invoke$1
                @Override // okhttp3.Interceptor
                @dza
                public final Response intercept(@dza Interceptor.Chain chain) {
                    t08.checkNotNullParameter(chain, "it");
                    return gm6Var.invoke(chain);
                }
            };
        }
    }

    @dza
    Response intercept(@dza Chain chain) throws IOException;
}
