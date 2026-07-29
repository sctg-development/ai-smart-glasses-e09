package com.google.firebase.auth;

import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.l1b;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface AdditionalUserInfo extends SafeParcelable {
    @l1b
    Map<String, Object> getProfile();

    @l1b
    String getProviderId();

    @l1b
    String getUsername();

    boolean isNewUser();
}
