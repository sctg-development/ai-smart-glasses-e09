package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class qs7 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract qs7 build();

        @kya
        public abstract a setAuthToken(@kya feg fegVar);

        @kya
        public abstract a setFid(@kya String str);

        @kya
        public abstract a setRefreshToken(@kya String str);

        @kya
        public abstract a setResponseCode(@kya b bVar);

        @kya
        public abstract a setUri(@kya String str);
    }

    public enum b {
        OK,
        BAD_CONFIG
    }

    @kya
    public static a builder() {
        return new nj0.b();
    }

    @l1b
    public abstract feg getAuthToken();

    @l1b
    public abstract String getFid();

    @l1b
    public abstract String getRefreshToken();

    @l1b
    public abstract b getResponseCode();

    @l1b
    public abstract String getUri();

    @kya
    public abstract a toBuilder();
}
