package defpackage;

import androidx.lifecycle.f0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class fp7 implements f0.c {

    @dza
    public final mhh<?>[] b;

    public fp7(@dza mhh<?>... mhhVarArr) {
        t08.checkNotNullParameter(mhhVarArr, "initializers");
        this.b = mhhVarArr;
    }

    @Override // androidx.lifecycle.f0.c
    @dza
    public <VM extends jhh> VM create(@dza Class<VM> cls, @dza e63 e63Var) {
        t08.checkNotNullParameter(cls, "modelClass");
        t08.checkNotNullParameter(e63Var, "extras");
        rhh rhhVar = rhh.a;
        wb8<VM> kotlinClass = pa8.getKotlinClass(cls);
        mhh<?>[] mhhVarArr = this.b;
        return (VM) rhhVar.createViewModelFromInitializers$lifecycle_viewmodel_release(kotlinClass, e63Var, (mhh[]) Arrays.copyOf(mhhVarArr, mhhVarArr.length));
    }
}
