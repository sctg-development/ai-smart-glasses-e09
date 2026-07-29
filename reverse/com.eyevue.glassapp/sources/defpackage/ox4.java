package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class ox4 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract ox4 build();

        @kya
        public abstract a setExperimentIdsClear(byte[] bArr);

        @kya
        public abstract a setExperimentIdsEncrypted(byte[] bArr);

        @kya
        public abstract a setPseudonymousId(String str);
    }

    public static a builder() {
        return new aj0.b();
    }

    @l1b
    public abstract byte[] getExperimentIdsClear();

    @l1b
    public abstract byte[] getExperimentIdsEncrypted();

    @l1b
    public abstract String getPseudonymousId();
}
