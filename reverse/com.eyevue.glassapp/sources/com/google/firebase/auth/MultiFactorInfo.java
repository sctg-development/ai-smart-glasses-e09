package com.google.firebase.auth;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kya;
import defpackage.l1b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MultiFactorInfo extends AbstractSafeParcelable {

    @kya
    public static final String a = "factorIdKey";

    @l1b
    public abstract String getDisplayName();

    public abstract long getEnrollmentTimestamp();

    @kya
    public abstract String getFactorId();

    @kya
    public abstract String getUid();

    @l1b
    public abstract JSONObject toJson();
}
