package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zl1 {

    public static abstract class a {
        public abstract void apply(bda bdaVar);

        public abstract void fail(fhf fhfVar);
    }

    public static abstract class b {
        public abstract String getAuthority();

        public bm1 getCallOptions() {
            throw new UnsupportedOperationException("Not implemented");
        }

        public abstract hea<?, ?> getMethodDescriptor();

        public abstract jbe getSecurityLevel();

        public abstract cc0 getTransportAttrs();
    }

    public abstract void applyRequestMetadata(b bVar, Executor executor, a aVar);

    @h55("https://github.com/grpc/grpc-java/issues/1914")
    @Deprecated
    public void thisUsesUnstableApi() {
    }
}
