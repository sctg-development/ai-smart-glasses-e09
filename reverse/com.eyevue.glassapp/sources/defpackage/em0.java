package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface em0 extends nca {
    String getAddress();

    ui1 getAddressBytes();

    dm0.b getAuthenticationCase();

    double getDeadline();

    boolean getDisableAuth();

    String getJwtAudience();

    ui1 getJwtAudienceBytes();

    double getMinDeadline();

    double getOperationDeadline();

    dm0.d getPathTranslation();

    int getPathTranslationValue();

    String getProtocol();

    ui1 getProtocolBytes();

    String getSelector();

    ui1 getSelectorBytes();

    boolean hasDisableAuth();

    boolean hasJwtAudience();
}
