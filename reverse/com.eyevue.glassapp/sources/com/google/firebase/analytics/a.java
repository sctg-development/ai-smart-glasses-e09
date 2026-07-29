package com.google.firebase.analytics;

import defpackage.dza;
import defpackage.k1b;
import defpackage.l1b;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @k1b
    public FirebaseAnalytics.a a;

    @k1b
    public FirebaseAnalytics.a b;

    @k1b
    public FirebaseAnalytics.a c;

    @k1b
    public FirebaseAnalytics.a d;

    @dza
    public final Map<FirebaseAnalytics.b, FirebaseAnalytics.a> asMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FirebaseAnalytics.a aVar = this.a;
        if (aVar != null) {
            linkedHashMap.put(FirebaseAnalytics.b.AD_STORAGE, aVar);
        }
        FirebaseAnalytics.a aVar2 = this.b;
        if (aVar2 != null) {
            linkedHashMap.put(FirebaseAnalytics.b.ANALYTICS_STORAGE, aVar2);
        }
        FirebaseAnalytics.a aVar3 = this.c;
        if (aVar3 != null) {
            linkedHashMap.put(FirebaseAnalytics.b.AD_USER_DATA, aVar3);
        }
        FirebaseAnalytics.a aVar4 = this.d;
        if (aVar4 != null) {
            linkedHashMap.put(FirebaseAnalytics.b.AD_PERSONALIZATION, aVar4);
        }
        return linkedHashMap;
    }

    @l1b
    public final FirebaseAnalytics.a getAdPersonalization() {
        return this.d;
    }

    @l1b
    public final FirebaseAnalytics.a getAdStorage() {
        return this.a;
    }

    @l1b
    public final FirebaseAnalytics.a getAdUserData() {
        return this.c;
    }

    @l1b
    public final FirebaseAnalytics.a getAnalyticsStorage() {
        return this.b;
    }

    public final void setAdPersonalization(@k1b FirebaseAnalytics.a aVar) {
        this.d = aVar;
    }

    public final void setAdStorage(@k1b FirebaseAnalytics.a aVar) {
        this.a = aVar;
    }

    public final void setAdUserData(@k1b FirebaseAnalytics.a aVar) {
        this.c = aVar;
    }

    public final void setAnalyticsStorage(@k1b FirebaseAnalytics.a aVar) {
        this.b = aVar;
    }
}
