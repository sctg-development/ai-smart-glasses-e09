package defpackage;

import androidx.lifecycle.f0;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "InitializerViewModelFactoryKt")
public final class hp7 {
    public static final /* synthetic */ <VM extends jhh> void initializer(gp7 gp7Var, gm6<? super e63, ? extends VM> gm6Var) {
        t08.checkNotNullParameter(gp7Var, "<this>");
        t08.checkNotNullParameter(gm6Var, "initializer");
        t08.reifiedOperationMarker(4, "VM");
        gp7Var.addInitializer(sdd.getOrCreateKotlinClass(jhh.class), gm6Var);
    }

    @dza
    public static final f0.c viewModelFactory(@dza gm6<? super gp7, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builder");
        gp7 gp7Var = new gp7();
        gm6Var.invoke(gp7Var);
        return gp7Var.build();
    }
}
