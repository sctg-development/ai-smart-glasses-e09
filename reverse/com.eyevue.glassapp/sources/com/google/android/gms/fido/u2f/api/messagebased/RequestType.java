package com.google.android.gms.fido.u2f.api.messagebased;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public enum RequestType {
    REGISTER("u2f_register_request"),
    SIGN("u2f_sign_request");

    private final String zzb;

    public static class UnsupportedRequestTypeException extends Exception {
        public UnsupportedRequestTypeException(@kya String str) {
            super("Unsupported request type ".concat(String.valueOf(str)));
        }
    }

    RequestType(String str) {
        this.zzb = str;
    }

    @kya
    public static RequestType fromString(@kya String str) throws UnsupportedRequestTypeException {
        for (RequestType requestType : values()) {
            if (str.equals(requestType.zzb)) {
                return requestType;
            }
        }
        throw new UnsupportedRequestTypeException(str);
    }

    @Override // java.lang.Enum
    @kya
    public String toString() {
        return this.zzb;
    }
}
