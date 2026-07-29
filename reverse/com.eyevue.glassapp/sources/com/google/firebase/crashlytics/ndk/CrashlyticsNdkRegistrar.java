package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.b14;
import defpackage.dk2;
import defpackage.iz3;
import defpackage.l33;
import defpackage.oj2;
import defpackage.vr8;
import defpackage.wj2;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    public static final String a = "fire-cls-ndk";

    /* JADX INFO: Access modifiers changed from: private */
    public l33 buildCrashlyticsNdk(wj2 wj2Var) {
        Context context = (Context) wj2Var.get(Context.class);
        return a.b(context, !b14.isUnity(context));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(l33.class).name(a).add(iz3.required((Class<?>) Context.class)).factory(new dk2() { // from class: p33
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return this.a.buildCrashlyticsNdk(wj2Var);
            }
        }).eagerInDefaultApp().build(), vr8.create(a, "20.0.3"));
    }
}
