package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import defpackage.dk2;
import defpackage.f2d;
import defpackage.fr8;
import defpackage.iz3;
import defpackage.kj1;
import defpackage.kqg;
import defpackage.kya;
import defpackage.nqg;
import defpackage.oj2;
import defpackage.vr8;
import defpackage.wj2;
import defpackage.xqg;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nqg lambda$getComponents$0(wj2 wj2Var) {
        xqg.initialize((Context) wj2Var.get(Context.class));
        return xqg.getInstance().newFactory(kj1.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nqg lambda$getComponents$1(wj2 wj2Var) {
        xqg.initialize((Context) wj2Var.get(Context.class));
        return xqg.getInstance().newFactory(kj1.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nqg lambda$getComponents$2(wj2 wj2Var) {
        xqg.initialize((Context) wj2Var.get(Context.class));
        return xqg.getInstance().newFactory(kj1.j);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @kya
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(nqg.class).name(LIBRARY_NAME).add(iz3.required((Class<?>) Context.class)).factory(new dk2() { // from class: uqg
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return TransportRegistrar.lambda$getComponents$0(wj2Var);
            }
        }).build(), oj2.builder(f2d.qualified(fr8.class, nqg.class)).add(iz3.required((Class<?>) Context.class)).factory(new dk2() { // from class: vqg
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return TransportRegistrar.lambda$getComponents$1(wj2Var);
            }
        }).build(), oj2.builder(f2d.qualified(kqg.class, nqg.class)).add(iz3.required((Class<?>) Context.class)).factory(new dk2() { // from class: wqg
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return TransportRegistrar.lambda$getComponents$2(wj2Var);
            }
        }).build(), vr8.create(LIBRARY_NAME, "19.0.0"));
    }
}
