package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class v49 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract a a(@l1b byte[] bArr);

        @kya
        public abstract a b(@l1b String str);

        @kya
        public abstract v49 build();

        @kya
        public abstract a setComplianceData(@l1b gj2 gj2Var);

        @kya
        public abstract a setEventCode(@l1b Integer num);

        @kya
        public abstract a setEventTimeMs(long j);

        @kya
        public abstract a setEventUptimeMs(long j);

        @kya
        public abstract a setExperimentIds(@l1b y45 y45Var);

        @kya
        public abstract a setNetworkConnectionInfo(@l1b nua nuaVar);

        @kya
        public abstract a setTimezoneOffsetSeconds(long j);
    }

    private static a builder() {
        return new qj0.b();
    }

    @kya
    public static a jsonBuilder(@kya String str) {
        return builder().b(str);
    }

    @kya
    public static a protoBuilder(@kya byte[] bArr) {
        return builder().a(bArr);
    }

    @l1b
    public abstract gj2 getComplianceData();

    @l1b
    public abstract Integer getEventCode();

    public abstract long getEventTimeMs();

    public abstract long getEventUptimeMs();

    @l1b
    public abstract y45 getExperimentIds();

    @l1b
    public abstract nua getNetworkConnectionInfo();

    @l1b
    public abstract byte[] getSourceExtension();

    @l1b
    public abstract String getSourceExtensionJsonProto3();

    public abstract long getTimezoneOffsetSeconds();
}
