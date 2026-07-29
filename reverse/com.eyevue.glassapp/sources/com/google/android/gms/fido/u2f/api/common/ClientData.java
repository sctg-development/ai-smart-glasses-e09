package com.google.android.gms.fido.u2f.api.common;

import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ClientData {

    @kya
    public static final String KEY_CHALLENGE = "challenge";

    @kya
    public static final String KEY_CID_PUBKEY = "cid_pubkey";

    @kya
    public static final String KEY_ORIGIN = "origin";

    @kya
    public static final String KEY_TYPE = "typ";

    @kya
    public static final String TYPE_FINISH_ENROLLMENT = "navigator.id.finishEnrollment";

    @kya
    public static final String TYPE_GET_ASSERTION = "navigator.id.getAssertion";
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final ChannelIdValue zzd;

    public static class Builder implements Cloneable {
        private String zza;
        private String zzb;
        private String zzc;
        private ChannelIdValue zzd;

        public Builder(String str, String str2, String str3, ChannelIdValue channelIdValue) {
            this.zza = str;
            this.zzb = str2;
            this.zzc = str3;
            this.zzd = channelIdValue;
        }

        @kya
        public static Builder newInstance() {
            return new Builder();
        }

        @kya
        public ClientData build() {
            return new ClientData(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @kya
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Builder m1049clone() {
            return new Builder(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @kya
        public Builder setChallenge(@kya String str) {
            this.zzb = str;
            return this;
        }

        @kya
        public Builder setChannelId(@kya ChannelIdValue channelIdValue) {
            this.zzd = channelIdValue;
            return this;
        }

        @kya
        public Builder setOrigin(@kya String str) {
            this.zzc = str;
            return this;
        }

        @kya
        public Builder setType(@kya String str) {
            this.zza = str;
            return this;
        }

        public Builder() {
            this.zzd = ChannelIdValue.ABSENT;
        }
    }

    public ClientData(String str, String str2, String str3, ChannelIdValue channelIdValue) {
        this.zza = (String) Preconditions.checkNotNull(str);
        this.zzb = (String) Preconditions.checkNotNull(str2);
        this.zzc = (String) Preconditions.checkNotNull(str3);
        this.zzd = (ChannelIdValue) Preconditions.checkNotNull(channelIdValue);
    }

    public boolean equals(@kya Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientData)) {
            return false;
        }
        ClientData clientData = (ClientData) obj;
        return this.zza.equals(clientData.zza) && this.zzb.equals(clientData.zzb) && this.zzc.equals(clientData.zzc) && this.zzd.equals(clientData.zzd);
    }

    public int hashCode() {
        return ((((((this.zza.hashCode() + 31) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    @kya
    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(KEY_TYPE, this.zza);
            jSONObject.put(KEY_CHALLENGE, this.zzb);
            jSONObject.put("origin", this.zzc);
            ChannelIdValue.ChannelIdValueType channelIdValueType = ChannelIdValue.ChannelIdValueType.ABSENT;
            int iOrdinal = this.zzd.getType().ordinal();
            if (iOrdinal == 1) {
                jSONObject.put(KEY_CID_PUBKEY, this.zzd.getStringValue());
            } else if (iOrdinal == 2) {
                jSONObject.put(KEY_CID_PUBKEY, this.zzd.getObjectValue());
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
