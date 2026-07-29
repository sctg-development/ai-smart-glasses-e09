package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class rs7 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract rs7 build();

        @kya
        public abstract a setToken(@kya String str);

        @kya
        public abstract a setTokenCreationTimestamp(long j);

        @kya
        public abstract a setTokenExpirationTimestamp(long j);
    }

    @kya
    public static a builder() {
        return new oj0.b();
    }

    @kya
    public abstract String getToken();

    @kya
    public abstract long getTokenCreationTimestamp();

    @kya
    public abstract long getTokenExpirationTimestamp();

    @kya
    public abstract a toBuilder();
}
