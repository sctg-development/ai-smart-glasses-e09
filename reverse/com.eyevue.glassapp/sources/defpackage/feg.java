package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class feg {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract feg build();

        @kya
        public abstract a setResponseCode(@kya b bVar);

        @kya
        public abstract a setToken(@kya String str);

        @kya
        public abstract a setTokenExpirationTimestamp(long j);
    }

    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @kya
    public static a builder() {
        return new mk0.b().setTokenExpirationTimestamp(0L);
    }

    @l1b
    public abstract b getResponseCode();

    @l1b
    public abstract String getToken();

    @kya
    public abstract long getTokenExpirationTimestamp();

    @kya
    public abstract a toBuilder();
}
