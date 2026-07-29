package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.firestore.FirestoreRegistrar;
import defpackage.d7h;
import defpackage.dk2;
import defpackage.fpd;
import defpackage.gm5;
import defpackage.hx7;
import defpackage.iz3;
import defpackage.jl5;
import defpackage.nz7;
import defpackage.oj2;
import defpackage.p67;
import defpackage.vr8;
import defpackage.wj2;
import defpackage.yn5;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@fpd({fpd.a.LIBRARY_GROUP})
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$0(wj2 wj2Var) {
        return new i((Context) wj2Var.get(Context.class), (jl5) wj2Var.get(jl5.class), wj2Var.getDeferred(hx7.class), wj2Var.getDeferred(nz7.class), new gm5(wj2Var.getProvider(d7h.class), wj2Var.getProvider(p67.class), (yn5) wj2Var.get(yn5.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(i.class).name("fire-fst").add(iz3.required((Class<?>) jl5.class)).add(iz3.required((Class<?>) Context.class)).add(iz3.optionalProvider((Class<?>) p67.class)).add(iz3.optionalProvider((Class<?>) d7h.class)).add(iz3.deferred((Class<?>) hx7.class)).add(iz3.deferred((Class<?>) nz7.class)).add(iz3.optional(yn5.class)).factory(new dk2() { // from class: cq5
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return FirestoreRegistrar.lambda$getComponents$0(wj2Var);
            }
        }).build(), vr8.create("fire-fst", BuildConfig.VERSION_NAME));
    }
}
