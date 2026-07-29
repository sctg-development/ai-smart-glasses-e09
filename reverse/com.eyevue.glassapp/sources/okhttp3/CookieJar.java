package okhttp3;

import defpackage.cb8;
import defpackage.dza;
import defpackage.t08;
import defpackage.t82;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface CookieJar {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;

    @dza
    @cb8
    public static final CookieJar NO_COOKIES = new Companion.NoCookies();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class NoCookies implements CookieJar {
            @Override // okhttp3.CookieJar
            @dza
            public List<Cookie> loadForRequest(@dza HttpUrl httpUrl) {
                t08.checkNotNullParameter(httpUrl, "url");
                return t82.emptyList();
            }

            @Override // okhttp3.CookieJar
            public void saveFromResponse(@dza HttpUrl httpUrl, @dza List<Cookie> list) {
                t08.checkNotNullParameter(httpUrl, "url");
                t08.checkNotNullParameter(list, "cookies");
            }
        }

        private Companion() {
        }
    }

    @dza
    List<Cookie> loadForRequest(@dza HttpUrl httpUrl);

    void saveFromResponse(@dza HttpUrl httpUrl, @dza List<Cookie> list);
}
