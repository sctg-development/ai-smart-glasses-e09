package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kya;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class RequestParams extends AbstractSafeParcelable implements ReflectedParcelable {
    @kya
    public abstract Set<Uri> getAllAppIds();

    @kya
    public abstract Uri getAppId();

    @kya
    public abstract ChannelIdValue getChannelIdValue();

    @kya
    public abstract String getDisplayHint();

    @kya
    public abstract List<RegisteredKey> getRegisteredKeys();

    @kya
    public abstract Integer getRequestId();

    @kya
    public abstract Double getTimeoutSeconds();
}
