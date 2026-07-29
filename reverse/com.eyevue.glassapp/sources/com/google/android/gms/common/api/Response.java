package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class Response<T extends Result> {
    private Result zza;

    public Response() {
    }

    @kya
    public T getResult() {
        return (T) this.zza;
    }

    public void setResult(@kya T t) {
        this.zza = t;
    }

    public Response(@kya T t) {
        this.zza = t;
    }
}
