package defpackage;

import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class ux4 {

    @AutoValue.Builder
    public static abstract class a {
        public abstract Map<String, String> a();

        public final a addMetadata(String str, String str2) {
            a().put(str, str2);
            return this;
        }

        public abstract a b(Map<String, String> map);

        public abstract ux4 build();

        public abstract a setCode(Integer num);

        public abstract a setEncodedPayload(ct4 ct4Var);

        public abstract a setEventMillis(long j);

        public abstract a setExperimentIdsClear(byte[] bArr);

        public abstract a setExperimentIdsEncrypted(byte[] bArr);

        public abstract a setProductId(Integer num);

        public abstract a setPseudonymousId(String str);

        public abstract a setTransportName(String str);

        public abstract a setUptimeMillis(long j);

        public final a addMetadata(String str, long j) {
            a().put(str, String.valueOf(j));
            return this;
        }

        public final a addMetadata(String str, int i) {
            a().put(str, String.valueOf(i));
            return this;
        }
    }

    public static a builder() {
        return new bj0.b().b(new HashMap());
    }

    public abstract Map<String, String> a();

    public final String get(String str) {
        String str2 = a().get(str);
        return str2 == null ? "" : str2;
    }

    @l1b
    public abstract Integer getCode();

    public abstract ct4 getEncodedPayload();

    public abstract long getEventMillis();

    @l1b
    public abstract byte[] getExperimentIdsClear();

    @l1b
    public abstract byte[] getExperimentIdsEncrypted();

    public final int getInteger(String str) {
        String str2 = a().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final long getLong(String str) {
        String str2 = a().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    public final Map<String, String> getMetadata() {
        return Collections.unmodifiableMap(a());
    }

    public final String getOrDefault(String str, String str2) {
        String str3 = a().get(str);
        return str3 == null ? str2 : str3;
    }

    @Deprecated
    public byte[] getPayload() {
        return getEncodedPayload().getBytes();
    }

    @l1b
    public abstract Integer getProductId();

    @l1b
    public abstract String getPseudonymousId();

    public abstract String getTransportName();

    public abstract long getUptimeMillis();

    public a toBuilder() {
        return new bj0.b().setTransportName(getTransportName()).setCode(getCode()).setProductId(getProductId()).setPseudonymousId(getPseudonymousId()).setExperimentIdsClear(getExperimentIdsClear()).setExperimentIdsEncrypted(getExperimentIdsEncrypted()).setEncodedPayload(getEncodedPayload()).setEventMillis(getEventMillis()).setUptimeMillis(getUptimeMillis()).b(new HashMap(a()));
    }
}
