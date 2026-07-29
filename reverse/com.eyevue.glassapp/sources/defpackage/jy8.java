package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
public final class jy8 {

    @p9f({"SMAP\nLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveData.kt\nandroidx/lifecycle/LiveDataKt$observe$wrappedObserver$1\n*L\n1#1,56:1\n*E\n"})
    public static final class a<T> implements xgb {
        public final /* synthetic */ gm6<T, u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super T, u1h> gm6Var) {
            this.a = gm6Var;
        }

        @Override // defpackage.xgb
        public final void onChanged(T t) {
            this.a.invoke(t);
        }
    }

    @be9
    @qz3(message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\"")
    @dza
    public static final <T> xgb<T> observe(@dza q<T> qVar, @dza js8 js8Var, @dza gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(qVar, "<this>");
        t08.checkNotNullParameter(js8Var, "owner");
        t08.checkNotNullParameter(gm6Var, "onChanged");
        a aVar = new a(gm6Var);
        qVar.observe(js8Var, aVar);
        return aVar;
    }
}
