package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface hg0 extends nca {
    String getAudiences();

    ui1 getAudiencesBytes();

    String getAuthorizationUrl();

    ui1 getAuthorizationUrlBytes();

    String getId();

    ui1 getIdBytes();

    String getIssuer();

    ui1 getIssuerBytes();

    String getJwksUri();

    ui1 getJwksUriBytes();

    rb8 getJwtLocations(int i);

    int getJwtLocationsCount();

    List<rb8> getJwtLocationsList();
}
