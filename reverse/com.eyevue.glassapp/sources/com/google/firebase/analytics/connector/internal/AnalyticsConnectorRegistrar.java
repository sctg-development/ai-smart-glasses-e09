package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.dk2;
import defpackage.iz3;
import defpackage.jl5;
import defpackage.kya;
import defpackage.mof;
import defpackage.nrf;
import defpackage.oj2;
import defpackage.qn;
import defpackage.rn;
import defpackage.vr8;
import defpackage.wj2;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ qn lambda$getComponents$0(wj2 wj2Var) {
        return rn.getInstance((jl5) wj2Var.get(jl5.class), (Context) wj2Var.get(Context.class), (mof) wj2Var.get(mof.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @kya
    @KeepForSdk
    @nrf({"MissingPermission"})
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(qn.class).add(iz3.required((Class<?>) jl5.class)).add(iz3.required((Class<?>) Context.class)).add(iz3.required((Class<?>) mof.class)).factory(new dk2() { // from class: ebi
            @Override // defpackage.dk2
            public final /* synthetic */ Object create(wj2 wj2Var) {
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(wj2Var);
            }
        }).eagerInDefaultApp().build(), vr8.create("fire-analytics", "23.0.0"));
    }
}
