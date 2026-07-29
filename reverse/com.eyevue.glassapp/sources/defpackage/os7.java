package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
public interface os7 {

    @AutoValue
    public static abstract class a {
        public static a a(String str, kn5 kn5Var) {
            return new mj0(str, kn5Var.getFid(), kn5Var.getAuthToken());
        }

        public static a createWithoutFid(String str) {
            return new mj0(str, null, null);
        }

        @kya
        public abstract String getCrashlyticsInstallId();

        @l1b
        public abstract String getFirebaseAuthenticationToken();

        @l1b
        public abstract String getFirebaseInstallationId();
    }

    a getInstallIds();
}
