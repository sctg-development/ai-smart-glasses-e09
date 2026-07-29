package defpackage;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class f59 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract a a(@l1b Integer num);

        @kya
        public abstract a b(@l1b String str);

        @kya
        public abstract f59 build();

        @kya
        public abstract a setClientInfo(@l1b r12 r12Var);

        @kya
        public abstract a setLogEvents(@l1b List<v49> list);

        @kya
        public abstract a setQosTier(@l1b b2d b2dVar);

        @kya
        public abstract a setRequestTimeMs(long j);

        @kya
        public abstract a setRequestUptimeMs(long j);

        @kya
        public a setSource(int i) {
            return a(Integer.valueOf(i));
        }

        @kya
        public a setSource(@kya String str) {
            return b(str);
        }
    }

    @kya
    public static a builder() {
        return new rj0.b();
    }

    @l1b
    public abstract r12 getClientInfo();

    @us4.a(name = "logEvent")
    @l1b
    public abstract List<v49> getLogEvents();

    @l1b
    public abstract Integer getLogSource();

    @l1b
    public abstract String getLogSourceName();

    @l1b
    public abstract b2d getQosTier();

    public abstract long getRequestTimeMs();

    public abstract long getRequestUptimeMs();
}
