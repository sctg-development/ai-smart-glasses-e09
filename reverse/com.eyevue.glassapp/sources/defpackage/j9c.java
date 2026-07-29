package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class j9c {

    @kya
    public static j9c a = builder().build();

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract j9c build();

        @kya
        public abstract a setAuthToken(@l1b String str);

        @kya
        public abstract a setExpiresInSecs(long j);

        @kya
        public abstract a setFirebaseInstallationId(@kya String str);

        @kya
        public abstract a setFisError(@l1b String str);

        @kya
        public abstract a setRefreshToken(@l1b String str);

        @kya
        public abstract a setRegistrationStatus(@kya i9c.a aVar);

        @kya
        public abstract a setTokenCreationEpochInSecs(long j);
    }

    @kya
    public static a builder() {
        return new wj0.b().setTokenCreationEpochInSecs(0L).setRegistrationStatus(i9c.a.ATTEMPT_MIGRATION).setExpiresInSecs(0L);
    }

    @l1b
    public abstract String getAuthToken();

    public abstract long getExpiresInSecs();

    @l1b
    public abstract String getFirebaseInstallationId();

    @l1b
    public abstract String getFisError();

    @l1b
    public abstract String getRefreshToken();

    @kya
    public abstract i9c.a getRegistrationStatus();

    public abstract long getTokenCreationEpochInSecs();

    public boolean isErrored() {
        return getRegistrationStatus() == i9c.a.REGISTER_ERROR;
    }

    public boolean isNotGenerated() {
        return getRegistrationStatus() == i9c.a.NOT_GENERATED || getRegistrationStatus() == i9c.a.ATTEMPT_MIGRATION;
    }

    public boolean isRegistered() {
        return getRegistrationStatus() == i9c.a.REGISTERED;
    }

    public boolean isUnregistered() {
        return getRegistrationStatus() == i9c.a.UNREGISTERED;
    }

    public boolean shouldAttemptMigration() {
        return getRegistrationStatus() == i9c.a.ATTEMPT_MIGRATION;
    }

    @kya
    public abstract a toBuilder();

    @kya
    public j9c withAuthToken(@kya String str, long j, long j2) {
        return toBuilder().setAuthToken(str).setExpiresInSecs(j).setTokenCreationEpochInSecs(j2).build();
    }

    @kya
    public j9c withClearedAuthToken() {
        return toBuilder().setAuthToken(null).build();
    }

    @kya
    public j9c withFisError(@kya String str) {
        return toBuilder().setFisError(str).setRegistrationStatus(i9c.a.REGISTER_ERROR).build();
    }

    @kya
    public j9c withNoGeneratedFid() {
        return toBuilder().setRegistrationStatus(i9c.a.NOT_GENERATED).build();
    }

    @kya
    public j9c withRegisteredFid(@kya String str, @kya String str2, long j, @l1b String str3, long j2) {
        return toBuilder().setFirebaseInstallationId(str).setRegistrationStatus(i9c.a.REGISTERED).setAuthToken(str3).setRefreshToken(str2).setExpiresInSecs(j2).setTokenCreationEpochInSecs(j).build();
    }

    @kya
    public j9c withUnregisteredFid(@kya String str) {
        return toBuilder().setFirebaseInstallationId(str).setRegistrationStatus(i9c.a.UNREGISTERED).build();
    }
}
