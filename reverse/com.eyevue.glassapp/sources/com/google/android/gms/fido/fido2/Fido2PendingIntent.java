package com.google.android.gms.fido.fido2;

import android.app.Activity;
import android.content.IntentSender;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface Fido2PendingIntent {
    boolean hasPendingIntent();

    void launchPendingIntent(@kya Activity activity, int i) throws IntentSender.SendIntentException;
}
