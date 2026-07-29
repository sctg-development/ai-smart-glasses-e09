package okhttp3;

import defpackage.dza;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.t08;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");


    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private final String protocol;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final Protocol get(@dza String str) throws IOException {
            t08.checkNotNullParameter(str, "protocol");
            Protocol protocol = Protocol.HTTP_1_0;
            if (!t08.areEqual(str, protocol.protocol)) {
                protocol = Protocol.HTTP_1_1;
                if (!t08.areEqual(str, protocol.protocol)) {
                    protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (!t08.areEqual(str, protocol.protocol)) {
                        protocol = Protocol.HTTP_2;
                        if (!t08.areEqual(str, protocol.protocol)) {
                            protocol = Protocol.SPDY_3;
                            if (!t08.areEqual(str, protocol.protocol)) {
                                protocol = Protocol.QUIC;
                                if (!t08.areEqual(str, protocol.protocol)) {
                                    throw new IOException(t08.stringPlus("Unexpected protocol: ", str));
                                }
                            }
                        }
                    }
                }
            }
            return protocol;
        }

        private Companion() {
        }
    }

    Protocol(String str) {
        this.protocol = str;
    }

    @lb8
    @dza
    public static final Protocol get(@dza String str) throws IOException {
        return Companion.get(str);
    }

    @Override // java.lang.Enum
    @dza
    public String toString() {
        return this.protocol;
    }
}
