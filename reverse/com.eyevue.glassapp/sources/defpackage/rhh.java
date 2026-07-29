package defpackage;

import androidx.lifecycle.f0;
import androidx.lifecycle.h;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nViewModelProviders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviders.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviders\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,99:1\n37#2,2:100\n1282#3,2:102\n*S KotlinDebug\n*F\n+ 1 ViewModelProviders.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviders\n*L\n59#1:100,2\n85#1:102,2\n*E\n"})
public final class rhh {

    @dza
    public static final rhh a = new rhh();

    @dza
    public static final String b = "androidx.lifecycle.ViewModelProvider.DefaultKey";

    public static final class a implements e63.b<String> {

        @dza
        public static final a a = new a();

        private a() {
        }
    }

    private rhh() {
    }

    @dza
    public final f0.c createInitializerFactory$lifecycle_viewmodel_release(@dza Collection<? extends mhh<?>> collection) {
        t08.checkNotNullParameter(collection, "initializers");
        mhh[] mhhVarArr = (mhh[]) collection.toArray(new mhh[0]);
        return new fp7((mhh[]) Arrays.copyOf(mhhVarArr, mhhVarArr.length));
    }

    @dza
    public final <VM extends jhh> VM createViewModelFromInitializers$lifecycle_viewmodel_release(@dza wb8<VM> wb8Var, @dza e63 e63Var, @dza mhh<?>... mhhVarArr) {
        VM vm;
        mhh<?> mhhVar;
        gm6<e63, T> initializer$lifecycle_viewmodel_release;
        t08.checkNotNullParameter(wb8Var, "modelClass");
        t08.checkNotNullParameter(e63Var, "extras");
        t08.checkNotNullParameter(mhhVarArr, "initializers");
        int length = mhhVarArr.length;
        int i = 0;
        while (true) {
            vm = null;
            if (i >= length) {
                mhhVar = null;
                break;
            }
            mhhVar = mhhVarArr[i];
            if (t08.areEqual(mhhVar.getClazz$lifecycle_viewmodel_release(), wb8Var)) {
                break;
            }
            i++;
        }
        if (mhhVar != null && (initializer$lifecycle_viewmodel_release = mhhVar.getInitializer$lifecycle_viewmodel_release()) != 0) {
            vm = (VM) initializer$lifecycle_viewmodel_release.invoke(e63Var);
        }
        if (vm != null) {
            return vm;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + shh.getCanonicalName(wb8Var)).toString());
    }

    @dza
    public final e63 getDefaultCreationExtras$lifecycle_viewmodel_release(@dza uhh uhhVar) {
        t08.checkNotNullParameter(uhhVar, "owner");
        return uhhVar instanceof h ? ((h) uhhVar).getDefaultViewModelCreationExtras() : e63.a.b;
    }

    @dza
    public final f0.c getDefaultFactory$lifecycle_viewmodel_release(@dza uhh uhhVar) {
        t08.checkNotNullParameter(uhhVar, "owner");
        return uhhVar instanceof h ? ((h) uhhVar).getDefaultViewModelProviderFactory() : xv3.b;
    }

    @dza
    public final <T extends jhh> String getDefaultKey$lifecycle_viewmodel_release(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "modelClass");
        String canonicalName = shh.getCanonicalName(wb8Var);
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName;
    }

    @dza
    public final <VM extends jhh> VM unsupportedCreateViewModel$lifecycle_viewmodel_release() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    @dza
    public final f0.c createInitializerFactory$lifecycle_viewmodel_release(@dza mhh<?>... mhhVarArr) {
        t08.checkNotNullParameter(mhhVarArr, "initializers");
        return new fp7((mhh[]) Arrays.copyOf(mhhVarArr, mhhVarArr.length));
    }
}
