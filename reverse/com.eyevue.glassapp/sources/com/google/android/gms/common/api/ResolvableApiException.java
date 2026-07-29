package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class ResolvableApiException extends ApiException {
    public ResolvableApiException(@kya Status status) {
        super(status);
    }

    @kya
    public PendingIntent getResolution() {
        return getStatus().getResolution();
    }

    public void startResolutionForResult(@kya Activity activity, int i) throws IntentSender.SendIntentException {
        getStatus().startResolutionForResult(activity, i);
    }
}
