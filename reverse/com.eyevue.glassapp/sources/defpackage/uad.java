package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/RecomposerKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1646:1\n361#2,7:1647\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/RecomposerKt\n*L\n1637#1:1647,7\n*E\n"})
public final class uad {
    public static final int a = 1000;

    @dza
    public static final Object b = new Object();

    @dza
    public static final Object c = new Object();

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "androidx.compose.runtime.RecomposerKt$withRunningRecomposer$2", f = "Recomposer.kt", i = {0}, l = {76, 78}, m = "invokeSuspend", n = {"recomposer"}, s = {"L$0"})
    public static final class a<R> extends yrf implements wm6<r13, uy2<? super R>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ an6<r13, rad, uy2<? super R>, Object> c;

        /* JADX INFO: renamed from: uad$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.runtime.RecomposerKt$withRunningRecomposer$2$1", f = "Recomposer.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0709a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ rad b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0709a(rad radVar, uy2<? super C0709a> uy2Var) {
                super(2, uy2Var);
                this.b = radVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0709a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0709a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    rad radVar = this.b;
                    this.a = 1;
                    if (radVar.runRecomposeAndApplyChanges(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(an6<? super r13, ? super rad, ? super uy2<? super R>, ? extends Object> an6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = an6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super R> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            rad radVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                radVar = new rad(r13Var.getCoroutineContext());
                of1.launch$default(r13Var, null, null, new C0709a(radVar, null), 3, null);
                an6<r13, rad, uy2<? super R>, Object> an6Var = this.c;
                this.b = radVar;
                this.a = 1;
                obj = an6Var.invoke(r13Var, radVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.b;
                    opd.throwOnFailure(obj);
                    return obj2;
                }
                radVar = (rad) this.b;
                opd.throwOnFailure(obj);
            }
            radVar.close();
            this.b = obj;
            this.a = 2;
            return radVar.join(this) == coroutine_suspended ? coroutine_suspended : obj;
        }
    }

    public static final <K, V> boolean addMultiValue(@dza Map<K, List<V>> map, K k, V v) {
        List<V> arrayList = map.get(k);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(k, arrayList);
        }
        return arrayList.add(v);
    }

    @k1b
    public static final <K, V> V removeLastMultiValue(@dza Map<K, List<V>> map, K k) {
        List<V> list = map.get(k);
        if (list == null) {
            return null;
        }
        V v = (V) y82.removeFirst(list);
        if (!list.isEmpty()) {
            return v;
        }
        map.remove(k);
        return v;
    }

    @k1b
    public static final <R> Object withRunningRecomposer(@dza an6<? super r13, ? super rad, ? super uy2<? super R>, ? extends Object> an6Var, @dza uy2<? super R> uy2Var) {
        return s13.coroutineScope(new a(an6Var, null), uy2Var);
    }
}
