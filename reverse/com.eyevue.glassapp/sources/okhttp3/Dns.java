package okhttp3;

import defpackage.a80;
import defpackage.cb8;
import defpackage.dza;
import defpackage.t08;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface Dns {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;

    @dza
    @cb8
    public static final Dns SYSTEM = new Companion.DnsSystem();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class DnsSystem implements Dns {
            @Override // okhttp3.Dns
            @dza
            public List<InetAddress> lookup(@dza String str) throws UnknownHostException {
                t08.checkNotNullParameter(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    t08.checkNotNullExpressionValue(allByName, "getAllByName(hostname)");
                    return a80.toList(allByName);
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException(t08.stringPlus("Broken system behaviour for dns lookup of ", str));
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }

        private Companion() {
        }
    }

    @dza
    List<InetAddress> lookup(@dza String str) throws UnknownHostException;
}
