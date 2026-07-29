package com.google.android.play.core.integrity;

import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IntegrityTokenRequest {

    public static abstract class Builder {
        public abstract IntegrityTokenRequest build();

        public abstract Builder setCloudProjectNumber(long j);

        public abstract Builder setNonce(String str);
    }

    public static Builder builder() {
        return new am();
    }

    @l1b
    public abstract Long cloudProjectNumber();

    public abstract String nonce();
}
