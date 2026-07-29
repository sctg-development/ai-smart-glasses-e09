package defpackage;

import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
@h55("There is no plan to make this API stable, given transport API instability")
public final class bdf {

    public static final class b extends ds1 {
        public final SSLSocketFactory a;

        public SSLSocketFactory getFactory() {
            return this.a;
        }

        @Override // defpackage.ds1
        public ds1 withoutBearerTokens() {
            return this;
        }

        private b(SSLSocketFactory sSLSocketFactory) {
            this.a = (SSLSocketFactory) bqc.checkNotNull(sSLSocketFactory, "factory");
        }
    }

    private bdf() {
    }

    public static ds1 create(SSLSocketFactory sSLSocketFactory) {
        return new b(sSLSocketFactory);
    }
}
