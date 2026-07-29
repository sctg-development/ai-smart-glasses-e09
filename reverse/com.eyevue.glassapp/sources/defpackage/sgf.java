package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class sgf {

    @AutoValue
    public static abstract class a {
        public static a create(String str, String str2, String str3, String str4, int i, b14 b14Var) {
            return new hk0(str, str2, str3, str4, i, b14Var);
        }

        public abstract String appIdentifier();

        public abstract int deliveryMechanism();

        public abstract b14 developmentPlatformProvider();

        public abstract String installUuid();

        public abstract String versionCode();

        public abstract String versionName();
    }

    @AutoValue
    public static abstract class b {
        public static b create(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
            return new ik0(i, str, i2, j, j2, z, i3, str2, str3);
        }

        public abstract int arch();

        public abstract int availableProcessors();

        public abstract long diskSpace();

        public abstract boolean isEmulator();

        public abstract String manufacturer();

        public abstract String model();

        public abstract String modelClass();

        public abstract int state();

        public abstract long totalRam();
    }

    @AutoValue
    public static abstract class c {
        public static c create(String str, String str2, boolean z) {
            return new jk0(str, str2, z);
        }

        public abstract boolean isRooted();

        public abstract String osCodeName();

        public abstract String osRelease();
    }

    public static sgf create(a aVar, c cVar, b bVar) {
        return new gk0(aVar, cVar, bVar);
    }

    public abstract a appData();

    public abstract b deviceData();

    public abstract c osData();
}
