package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qv5 {

    @si3(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", f = "Collection.kt", i = {0}, l = {22}, m = "toCollection", n = {FirebaseAnalytics.d.z}, s = {"L$0"})
    public static final class a<T, C extends Collection<? super T>> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.toCollection(null, null, this);
        }
    }

    public static final class b<T> implements dv5 {

        /* JADX INFO: Incorrect field signature: TC; */
        public final /* synthetic */ Collection a;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        public b(Collection collection) {
            this.a = collection;
        }

        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            this.a.add(t);
            return u1h.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T, C extends Collection<? super T>> Object toCollection(@dza iu5<? extends T> iu5Var, @dza C c, @dza uy2<? super C> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection = (Collection) aVar.a;
            opd.throwOnFailure(obj);
            return collection;
        }
        opd.throwOnFailure(obj);
        dv5<? super Object> bVar = new b<>(c);
        aVar.a = c;
        aVar.c = 1;
        return iu5Var.collect(bVar, aVar) == coroutine_suspended ? coroutine_suspended : c;
    }

    @k1b
    public static final <T> Object toList(@dza iu5<? extends T> iu5Var, @dza List<T> list, @dza uy2<? super List<? extends T>> uy2Var) {
        return mv5.toCollection(iu5Var, list, uy2Var);
    }

    public static /* synthetic */ Object toList$default(iu5 iu5Var, List list, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        return mv5.toList(iu5Var, list, uy2Var);
    }

    @k1b
    public static final <T> Object toSet(@dza iu5<? extends T> iu5Var, @dza Set<T> set, @dza uy2<? super Set<? extends T>> uy2Var) {
        return mv5.toCollection(iu5Var, set, uy2Var);
    }

    public static /* synthetic */ Object toSet$default(iu5 iu5Var, Set set, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            set = new LinkedHashSet();
        }
        return mv5.toSet(iu5Var, set, uy2Var);
    }
}
