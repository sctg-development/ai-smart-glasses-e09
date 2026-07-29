package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class r12 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract r12 build();

        @kya
        public abstract a setAndroidClientInfo(@l1b dq dqVar);

        @kya
        public abstract a setClientType(@l1b b bVar);
    }

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        public final int a;

        b(int i) {
            this.a = i;
        }
    }

    @kya
    public static a builder() {
        return new vh0.b();
    }

    @l1b
    public abstract dq getAndroidClientInfo();

    @l1b
    public abstract b getClientType();
}
