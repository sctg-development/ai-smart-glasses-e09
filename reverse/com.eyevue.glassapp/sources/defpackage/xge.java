package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Sequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,3112:1\n183#1,2:3113\n320#1,7:3115\n1328#1,3:3123\n743#1,4:3126\n708#1,4:3130\n726#1,4:3134\n779#1,4:3138\n1021#1,3:3142\n1024#1,3:3152\n1041#1,3:3155\n1044#1,3:3165\n1328#1,3:3182\n1317#1,2:3185\n1#2:3122\n381#3,7:3145\n381#3,7:3158\n381#3,7:3168\n381#3,7:3175\n*S KotlinDebug\n*F\n+ 1 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n91#1:3113,2\n103#1:3115,7\n462#1:3123,3\n662#1:3126,4\n678#1:3130,4\n693#1:3134,4\n764#1:3138,4\n992#1:3142,3\n992#1:3152,3\n1007#1:3155,3\n1007#1:3165,3\n1110#1:3182,3\n1148#1:3185,2\n992#1:3145,7\n1007#1:3158,7\n1023#1:3168,7\n1043#1:3175,7\n*E\n"})
public class xge extends mge {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,17:1\n2921#2:18\n*E\n"})
    public static final class a<T> implements Iterable<T>, cc8 {
        public final /* synthetic */ yfe a;

        public a(yfe yfeVar) {
            this.a = yfeVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    public static final class b implements gm6<Object, Boolean> {
        public static final b a = new b();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        public final Boolean invoke(Object obj) {
            t08.reifiedOperationMarker(3, "R");
            return Boolean.valueOf(Objects.nonNull(obj));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    public /* synthetic */ class c<R> extends eo6 implements gm6<Iterable<? extends R>, Iterator<? extends R>> {
        public static final c a = new c();

        public c() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // defpackage.gm6
        public final Iterator<R> invoke(Iterable<? extends R> iterable) {
            t08.checkNotNullParameter(iterable, "p0");
            return iterable.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    public /* synthetic */ class d<R> extends eo6 implements gm6<yfe<? extends R>, Iterator<? extends R>> {
        public static final d a = new d();

        public d() {
            super(1, yfe.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // defpackage.gm6
        public final Iterator<R> invoke(yfe<? extends R> yfeVar) {
            t08.checkNotNullParameter(yfeVar, "p0");
            return yfeVar.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    public /* synthetic */ class e<R> extends eo6 implements gm6<Iterable<? extends R>, Iterator<? extends R>> {
        public static final e a = new e();

        public e() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // defpackage.gm6
        public final Iterator<R> invoke(Iterable<? extends R> iterable) {
            t08.checkNotNullParameter(iterable, "p0");
            return iterable.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    public /* synthetic */ class f<R> extends eo6 implements gm6<yfe<? extends R>, Iterator<? extends R>> {
        public static final f a = new f();

        public f() {
            super(1, yfe.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // defpackage.gm6
        public final Iterator<R> invoke(yfe<? extends R> yfeVar) {
            t08.checkNotNullParameter(yfeVar, "p0");
            return yfeVar.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    public static final class g<K, T> implements jz6<T, K> {
        public final /* synthetic */ yfe<T> a;
        public final /* synthetic */ gm6<T, K> b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(yfe<? extends T> yfeVar, gm6<? super T, ? extends K> gm6Var) {
            this.a = yfeVar;
            this.b = gm6Var;
        }

        @Override // defpackage.jz6
        public K keyOf(T t) {
            return this.b.invoke(t);
        }

        @Override // defpackage.jz6
        public Iterator<T> sourceIterator() {
            return this.a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class h<T> implements yfe<T> {
        public final /* synthetic */ yfe<T> a;
        public final /* synthetic */ T b;

        /* JADX WARN: Multi-variable type inference failed */
        public h(yfe<? extends T> yfeVar, T t) {
            this.a = yfeVar;
            this.b = t;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean iterator$lambda$0(gdd.a aVar, Object obj, Object obj2) {
            if (aVar.a || !t08.areEqual(obj2, obj)) {
                return true;
            }
            aVar.a = true;
            return false;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            final gdd.a aVar = new gdd.a();
            yfe<T> yfeVar = this.a;
            final T t = this.b;
            return xge.filter(yfeVar, new gm6() { // from class: yge
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(xge.h.iterator$lambda$0(aVar, t, obj));
                }
            }).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class i<T> implements yfe<T> {
        public final /* synthetic */ yfe<T> a;
        public final /* synthetic */ T[] b;

        /* JADX WARN: Multi-variable type inference failed */
        public i(yfe<? extends T> yfeVar, T[] tArr) {
            this.a = yfeVar;
            this.b = tArr;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            yfe<T> yfeVar = this.a;
            final T[] tArr = this.b;
            return xge.filterNot(yfeVar, new gm6() { // from class: zge
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(a80.contains(tArr, obj));
                }
            }).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class j<T> implements yfe<T> {
        public final /* synthetic */ Iterable<T> a;
        public final /* synthetic */ yfe<T> b;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Iterable<? extends T> iterable, yfe<? extends T> yfeVar) {
            this.a = iterable;
            this.b = yfeVar;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            final Collection collectionConvertToListIfNotCollection = y82.convertToListIfNotCollection(this.a);
            return collectionConvertToListIfNotCollection.isEmpty() ? this.b.iterator() : xge.filterNot(this.b, new gm6() { // from class: ahe
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(collectionConvertToListIfNotCollection.contains(obj));
                }
            }).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class k<T> implements yfe<T> {
        public final /* synthetic */ yfe<T> a;
        public final /* synthetic */ yfe<T> b;

        /* JADX WARN: Multi-variable type inference failed */
        public k(yfe<? extends T> yfeVar, yfe<? extends T> yfeVar2) {
            this.a = yfeVar;
            this.b = yfeVar2;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            final List list = xge.toList(this.a);
            return list.isEmpty() ? this.b.iterator() : xge.filterNot(this.b, new gm6() { // from class: bhe
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(list.contains(obj));
                }
            }).iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", f = "_Sequences.kt", i = {0, 1, 1}, l = {2311, 2315}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator"}, s = {"L$0", "L$0", "L$1"})
    public static final class l<R> extends jpd implements wm6<age<? super R>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ R e;
        public final /* synthetic */ yfe<T> f;
        public final /* synthetic */ wm6<R, T, R> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(R r, yfe<? extends T> yfeVar, wm6<? super R, ? super T, ? extends R> wm6Var, uy2<? super l> uy2Var) {
            super(2, uy2Var);
            this.e = r;
            this.f = yfeVar;
            this.m = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            l lVar = new l(this.e, this.f, this.m, uy2Var);
            lVar.d = obj;
            return lVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super R> ageVar, uy2<? super u1h> uy2Var) {
            return ((l) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0052  */
        /* JADX WARN: Code duplicated, block: B:19:0x006a A[RETURN] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:7:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r6.c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r6.b
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r6.a
                java.lang.Object r4 = r6.d
                age r4 = (defpackage.age) r4
                defpackage.opd.throwOnFailure(r7)
            L1b:
                r7 = r3
                goto L4c
            L1d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L25:
                java.lang.Object r1 = r6.d
                age r1 = (defpackage.age) r1
                defpackage.opd.throwOnFailure(r7)
                goto L42
            L2d:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.d
                r1 = r7
                age r1 = (defpackage.age) r1
                R r7 = r6.e
                r6.d = r1
                r6.c = r3
                java.lang.Object r7 = r1.yield(r7, r6)
                if (r7 != r0) goto L42
                return r0
            L42:
                R r7 = r6.e
                yfe<T> r3 = r6.f
                java.util.Iterator r3 = r3.iterator()
                r4 = r1
                r1 = r3
            L4c:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L6b
                java.lang.Object r3 = r1.next()
                wm6<R, T, R> r5 = r6.m
                java.lang.Object r3 = r5.invoke(r7, r3)
                r6.d = r4
                r6.a = r3
                r6.b = r1
                r6.c = r2
                java.lang.Object r7 = r4.yield(r3, r6)
                if (r7 != r0) goto L1b
                return r0
            L6b:
                u1h r7 = defpackage.u1h.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: xge.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", i = {0, 1, 1, 1}, l = {2339, 2344}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator", "index"}, s = {"L$0", "L$0", "L$1", "I$0"})
    public static final class m<R> extends jpd implements wm6<age<? super R>, uy2<? super u1h>, Object> {
        public final /* synthetic */ an6<Integer, R, T, R> C;
        public Object a;
        public Object b;
        public int c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ R f;
        public final /* synthetic */ yfe<T> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(R r, yfe<? extends T> yfeVar, an6<? super Integer, ? super R, ? super T, ? extends R> an6Var, uy2<? super m> uy2Var) {
            super(2, uy2Var);
            this.f = r;
            this.m = yfeVar;
            this.C = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            m mVar = new m(this.f, this.m, this.C, uy2Var);
            mVar.e = obj;
            return mVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super R> ageVar, uy2<? super u1h> uy2Var) {
            return ((m) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0055  */
        /* JADX WARN: Code duplicated, block: B:18:0x005f  */
        /* JADX WARN: Code duplicated, block: B:22:0x007b A[LOOP:0: B:14:0x004f->B:22:0x007b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:25:0x007a A[SYNTHETIC] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            age ageVar;
            Object obj2;
            Iterator it;
            int i;
            age ageVar2;
            int i2;
            R rInvoke;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i3 = this.d;
            if (i3 != 0) {
                if (i3 == 1) {
                    ageVar = (age) this.e;
                    opd.throwOnFailure(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = this.c;
                    it = (Iterator) this.b;
                    Object obj3 = this.a;
                    ageVar2 = (age) this.e;
                    opd.throwOnFailure(obj);
                    obj2 = obj3;
                    i = i4;
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    an6<Integer, R, T, R> an6Var = this.C;
                    i2 = i + 1;
                    if (i < 0) {
                        t82.throwIndexOverflow();
                    }
                    rInvoke = an6Var.invoke(fb1.boxInt(i), (R) obj2, (T) next);
                    this.e = ageVar2;
                    this.a = rInvoke;
                    this.b = it;
                    this.c = i2;
                    this.d = 2;
                    if (ageVar2.yield(rInvoke, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = rInvoke;
                    i = i2;
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ageVar = (age) this.e;
            R r = this.f;
            this.e = ageVar;
            this.d = 1;
            if (ageVar.yield(r, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = this.f;
            it = this.m.iterator();
            i = 0;
            ageVar2 = ageVar;
            while (it.hasNext()) {
                Object next2 = it.next();
                an6<Integer, R, T, R> an6Var2 = this.C;
                i2 = i + 1;
                if (i < 0) {
                    t82.throwIndexOverflow();
                }
                rInvoke = an6Var2.invoke(fb1.boxInt(i), (R) obj2, (T) next2);
                this.e = ageVar2;
                this.a = rInvoke;
                this.b = it;
                this.c = i2;
                this.d = 2;
                if (ageVar2.yield(rInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = rInvoke;
                i = i2;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @si3(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1}, l = {2368, 2371}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class n<S> extends jpd implements wm6<age<? super S>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ yfe<T> e;
        public final /* synthetic */ wm6<S, T, S> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(yfe<? extends T> yfeVar, wm6<? super S, ? super T, ? extends S> wm6Var, uy2<? super n> uy2Var) {
            super(2, uy2Var);
            this.e = yfeVar;
            this.f = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            n nVar = new n(this.e, this.f, uy2Var);
            nVar.d = obj;
            return nVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super S> ageVar, uy2<? super u1h> uy2Var) {
            return ((n) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            age ageVar;
            Object next;
            Iterator it;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ageVar = (age) this.d;
                Iterator it2 = this.e.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    this.d = ageVar;
                    this.a = it2;
                    this.b = next;
                    this.c = 1;
                    if (ageVar.yield(next, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = it2;
                }
                return u1h.a;
            }
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            next = this.b;
            it = (Iterator) this.a;
            ageVar = (age) this.d;
            opd.throwOnFailure(obj);
            while (it.hasNext()) {
                next = this.f.invoke((S) next, (T) it.next());
                this.d = ageVar;
                this.a = it;
                this.b = next;
                this.c = 2;
                if (ageVar.yield(next, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    @si3(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {2397, 2401}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator", "index"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
    public static final class o<S> extends jpd implements wm6<age<? super S>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ yfe<T> f;
        public final /* synthetic */ an6<Integer, S, T, S> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(yfe<? extends T> yfeVar, an6<? super Integer, ? super S, ? super T, ? extends S> an6Var, uy2<? super o> uy2Var) {
            super(2, uy2Var);
            this.f = yfeVar;
            this.m = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            o oVar = new o(this.f, this.m, uy2Var);
            oVar.e = obj;
            return oVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super S> ageVar, uy2<? super u1h> uy2Var) {
            return ((o) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            age ageVar;
            Iterator it;
            Object next;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.d;
            int i2 = 1;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ageVar = (age) this.e;
                it = this.f.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    this.e = ageVar;
                    this.a = it;
                    this.b = next;
                    this.d = 1;
                    if (ageVar.yield(next, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return u1h.a;
            }
            if (i == 1) {
                next = this.b;
                it = (Iterator) this.a;
                ageVar = (age) this.e;
                opd.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.c;
                Object obj2 = this.b;
                it = (Iterator) this.a;
                ageVar = (age) this.e;
                opd.throwOnFailure(obj);
                i2 = i3;
                next = obj2;
            }
            while (it.hasNext()) {
                an6<Integer, S, T, S> an6Var = this.m;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    t82.throwIndexOverflow();
                }
                S sInvoke = an6Var.invoke(fb1.boxInt(i2), (S) next, (T) it.next());
                this.e = ageVar;
                this.a = it;
                this.b = sInvoke;
                this.c = i4;
                this.d = 2;
                if (ageVar.yield(sInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                next = sInvoke;
                i2 = i4;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class p<T> implements yfe<T> {
        public final /* synthetic */ yfe<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public p(yfe<? extends T> yfeVar) {
            this.a = yfeVar;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            List mutableList = xge.toMutableList(this.a);
            x82.sort(mutableList);
            return mutableList.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class q<T> implements yfe<T> {
        public final /* synthetic */ yfe<T> a;
        public final /* synthetic */ Comparator<? super T> b;

        /* JADX WARN: Multi-variable type inference failed */
        public q(yfe<? extends T> yfeVar, Comparator<? super T> comparator) {
            this.a = yfeVar;
            this.b = comparator;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            List mutableList = xge.toMutableList(this.a);
            x82.sortWith(mutableList, this.b);
            return mutableList.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", f = "_Sequences.kt", i = {0, 0, 0}, l = {2873}, m = "invokeSuspend", n = {"$this$result", "iterator", v85.b}, s = {"L$0", "L$1", "L$2"})
    public static final class r<R> extends jpd implements wm6<age<? super R>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ yfe<T> e;
        public final /* synthetic */ wm6<T, T, R> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(yfe<? extends T> yfeVar, wm6<? super T, ? super T, ? extends R> wm6Var, uy2<? super r> uy2Var) {
            super(2, uy2Var);
            this.e = yfeVar;
            this.f = wm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            r rVar = new r(this.e, this.f, uy2Var);
            rVar.d = obj;
            return rVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super R> ageVar, uy2<? super u1h> uy2Var) {
            return ((r) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0045  */
        /* JADX WARN: Code duplicated, block: B:18:0x005d A[RETURN] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:6:0x0018). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r6.c
                r2 = 1
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r6.b
                java.lang.Object r3 = r6.a
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r6.d
                age r4 = (defpackage.age) r4
                defpackage.opd.throwOnFailure(r7)
            L18:
                r7 = r1
                goto L3f
            L1a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L22:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.d
                age r7 = (defpackage.age) r7
                yfe<T> r1 = r6.e
                java.util.Iterator r1 = r1.iterator()
                boolean r3 = r1.hasNext()
                if (r3 != 0) goto L38
                u1h r7 = defpackage.u1h.a
                return r7
            L38:
                java.lang.Object r3 = r1.next()
                r4 = r7
                r7 = r3
                r3 = r1
            L3f:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L5e
                java.lang.Object r1 = r3.next()
                wm6<T, T, R> r5 = r6.f
                java.lang.Object r7 = r5.invoke(r7, r1)
                r6.d = r4
                r6.a = r3
                r6.b = r1
                r6.c = r2
                java.lang.Object r7 = r4.yield(r7, r6)
                if (r7 != r0) goto L18
                return r0
            L5e:
                u1h r7 = defpackage.u1h.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: xge.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T> boolean all(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            if (!gm6Var.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean any(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return yfeVar.iterator().hasNext();
    }

    @dza
    public static <T> Iterable<T> asIterable(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return new a(yfeVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> yfe<T> asSequence(yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return yfeVar;
    }

    @dza
    public static final <T, K, V> Map<K, V> associate(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(it.next());
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K> Map<K, T> associateBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : yfeVar) {
            linkedHashMap.put(gm6Var.invoke(t), t);
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K, M extends Map<? super K, ? super T>> M associateByTo(@dza yfe<? extends T> yfeVar, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (T t : yfeVar) {
            m2.put(gm6Var.invoke(t), t);
        }
        return m2;
    }

    @dza
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateTo(@dza yfe<? extends T> yfeVar, @dza M m2, @dza gm6<? super T, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(it.next());
            m2.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m2;
    }

    @dza
    @nxe(version = "1.3")
    public static final <K, V> Map<K, V> associateWith(@dza yfe<? extends K> yfeVar, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (K k2 : yfeVar) {
            linkedHashMap.put(k2, gm6Var.invoke(k2));
        }
        return linkedHashMap;
    }

    @dza
    @nxe(version = "1.3")
    public static final <K, V, M extends Map<? super K, ? super V>> M associateWithTo(@dza yfe<? extends K> yfeVar, @dza M m2, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (K k2 : yfeVar) {
            m2.put(k2, gm6Var.invoke(k2));
        }
        return m2;
    }

    @fb8(name = "averageOfByte")
    public static final double averageOfByte(@dza yfe<Byte> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Byte> it = yfeVar.iterator();
        double dByteValue = 0.0d;
        int i2 = 0;
        while (it.hasNext()) {
            dByteValue += (double) it.next().byteValue();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i2);
    }

    @fb8(name = "averageOfDouble")
    public static final double averageOfDouble(@dza yfe<Double> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Double> it = yfeVar.iterator();
        double dDoubleValue = 0.0d;
        int i2 = 0;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i2);
    }

    @fb8(name = "averageOfFloat")
    public static final double averageOfFloat(@dza yfe<Float> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Float> it = yfeVar.iterator();
        double dFloatValue = 0.0d;
        int i2 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) it.next().floatValue();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i2);
    }

    @fb8(name = "averageOfInt")
    public static final double averageOfInt(@dza yfe<Integer> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Integer> it = yfeVar.iterator();
        double dIntValue = 0.0d;
        int i2 = 0;
        while (it.hasNext()) {
            dIntValue += (double) it.next().intValue();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i2);
    }

    @fb8(name = "averageOfLong")
    public static final double averageOfLong(@dza yfe<Long> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Long> it = yfeVar.iterator();
        double dLongValue = 0.0d;
        int i2 = 0;
        while (it.hasNext()) {
            dLongValue += it.next().longValue();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i2);
    }

    @fb8(name = "averageOfShort")
    public static final double averageOfShort(@dza yfe<Short> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Short> it = yfeVar.iterator();
        double dShortValue = 0.0d;
        int i2 = 0;
        while (it.hasNext()) {
            dShortValue += (double) it.next().shortValue();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i2 == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i2);
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> yfe<List<T>> chunked(@dza yfe<? extends T> yfeVar, int i2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return windowed(yfeVar, i2, i2, true);
    }

    public static <T> boolean contains(@dza yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return indexOf(yfeVar, t) >= 0;
    }

    public static <T> int count(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            it.next();
            i2++;
            if (i2 < 0) {
                t82.throwCountOverflow();
            }
        }
        return i2;
    }

    @dza
    public static final <T> yfe<T> distinct(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return distinctBy(yfeVar, new gm6() { // from class: wge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return xge.distinct$lambda$13$SequencesKt___SequencesKt(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object distinct$lambda$13$SequencesKt___SequencesKt(Object obj) {
        return obj;
    }

    @dza
    public static final <T, K> yfe<T> distinctBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new aa4(yfeVar, gm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static <T> yfe<T> drop(@dza yfe<? extends T> yfeVar, int i2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        if (i2 >= 0) {
            if (i2 == 0) {
                return yfeVar;
            }
            return yfeVar instanceof fk4 ? ((fk4) yfeVar).drop(i2) : new bk4(yfeVar, i2);
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final <T> yfe<T> dropWhile(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return new hk4(yfeVar, gm6Var);
    }

    public static final <T> T elementAt(@dza yfe<? extends T> yfeVar, final int i2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return (T) elementAtOrElse(yfeVar, i2, new gm6() { // from class: sge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return xge.elementAt$lambda$0$SequencesKt___SequencesKt(i2, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object elementAt$lambda$0$SequencesKt___SequencesKt(int i2, int i3) {
        throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i2 + jo7.c);
    }

    public static final <T> T elementAtOrElse(@dza yfe<? extends T> yfeVar, int i2, @dza gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        if (i2 < 0) {
            return gm6Var.invoke(Integer.valueOf(i2));
        }
        int i3 = 0;
        for (T t : yfeVar) {
            int i4 = i3 + 1;
            if (i2 == i3) {
                return t;
            }
            i3 = i4;
        }
        return gm6Var.invoke(Integer.valueOf(i2));
    }

    @k1b
    public static final <T> T elementAtOrNull(@dza yfe<? extends T> yfeVar, int i2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (T t : yfeVar) {
            int i4 = i3 + 1;
            if (i2 == i3) {
                return t;
            }
            i3 = i4;
        }
        return null;
    }

    @dza
    public static <T> yfe<T> filter(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return new nk5(yfeVar, true, gm6Var);
    }

    @dza
    public static final <T> yfe<T> filterIndexed(@dza yfe<? extends T> yfeVar, @dza final wm6<? super Integer, ? super T, Boolean> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        return new wng(new nk5(new co7(yfeVar), true, new gm6() { // from class: pge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return Boolean.valueOf(xge.filterIndexed$lambda$2$SequencesKt___SequencesKt(wm6Var, (zn7) obj));
            }
        }), new gm6() { // from class: qge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return xge.filterIndexed$lambda$3$SequencesKt___SequencesKt((zn7) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterIndexed$lambda$2$SequencesKt___SequencesKt(wm6 wm6Var, zn7 zn7Var) {
        t08.checkNotNullParameter(zn7Var, "it");
        return ((Boolean) wm6Var.invoke(Integer.valueOf(zn7Var.getIndex()), zn7Var.getValue())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object filterIndexed$lambda$3$SequencesKt___SequencesKt(zn7 zn7Var) {
        t08.checkNotNullParameter(zn7Var, "it");
        return zn7Var.getValue();
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterIndexedTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza wm6<? super Integer, ? super T, Boolean> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (wm6Var.invoke(Integer.valueOf(i2), t).booleanValue()) {
                c2.add(t);
            }
            i2 = i3;
        }
        return c2;
    }

    public static final /* synthetic */ <R> yfe<R> filterIsInstance(yfe<?> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.needClassReification();
        yfe<R> yfeVarFilter = filter(yfeVar, b.a);
        t08.checkNotNull(yfeVarFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return yfeVarFilter;
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C filterIsInstanceTo(yfe<?> yfeVar, C c2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (Object obj : yfeVar) {
            t08.reifiedOperationMarker(3, "R");
            if (obj != null) {
                c2.add(obj);
            }
        }
        return c2;
    }

    @dza
    public static final <T> yfe<T> filterNot(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return new nk5(yfeVar, false, gm6Var);
    }

    @dza
    public static final <T> yfe<T> filterNotNull(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        yfe<T> yfeVarFilterNot = filterNot(yfeVar, new gm6() { // from class: tge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return Boolean.valueOf(xge.filterNotNull$lambda$5$SequencesKt___SequencesKt(obj));
            }
        });
        t08.checkNotNull(yfeVarFilterNot, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return yfeVarFilterNot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filterNotNull$lambda$5$SequencesKt___SequencesKt(Object obj) {
        return obj == null;
    }

    @dza
    public static final <C extends Collection<? super T>, T> C filterNotNullTo(@dza yfe<? extends T> yfeVar, @dza C c2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (T t : yfeVar) {
            if (t != null) {
                c2.add(t);
            }
        }
        return c2;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterNotTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : yfeVar) {
            if (!gm6Var.invoke(t).booleanValue()) {
                c2.add(t);
            }
        }
        return c2;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : yfeVar) {
            if (gm6Var.invoke(t).booleanValue()) {
                c2.add(t);
            }
        }
        return c2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @bq7
    private static final <T> T find(yfe<? extends T> yfeVar, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : yfeVar) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @bq7
    private static final <T> T findLast(yfe<? extends T> yfeVar, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        for (T t2 : yfeVar) {
            if (gm6Var.invoke(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    public static final <T> T first(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    @bq7
    @nxe(version = "1.5")
    private static final <T, R> R firstNotNullOf(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        R rInvoke;
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                if (rInvoke != null) {
                    return rInvoke;
                }
                throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
            }
        }
        rInvoke = null;
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the sequence was transformed to a non-null value.");
    }

    @bq7
    @nxe(version = "1.5")
    private static final <T, R> R firstNotNullOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @k1b
    public static <T> T firstOrNull(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @dza
    public static final <T, R> yfe<R> flatMap(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return new wr5(yfeVar, gm6Var, d.a);
    }

    @ysb
    @dza
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> flatMapIndexedIterable(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        return kge.flatMapIndexed(yfeVar, wm6Var, e.a);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <T, R, C extends Collection<? super R>> C flatMapIndexedIterableTo(yfe<? extends T> yfeVar, C c2, wm6<? super Integer, ? super T, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i2), t));
            i2 = i3;
        }
        return c2;
    }

    @ysb
    @dza
    @fb8(name = "flatMapIndexedSequence")
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> flatMapIndexedSequence(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, ? extends yfe<? extends R>> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        return kge.flatMapIndexed(yfeVar, wm6Var, f.a);
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedSequenceTo")
    @nxe(version = "1.4")
    private static final <T, R, C extends Collection<? super R>> C flatMapIndexedSequenceTo(yfe<? extends T> yfeVar, C c2, wm6<? super Integer, ? super T, ? extends yfe<? extends R>> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i2), t));
            i2 = i3;
        }
        return c2;
    }

    @ysb
    @dza
    @fb8(name = "flatMapIterable")
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> flatMapIterable(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return new wr5(yfeVar, gm6Var, c.a);
    }

    @ysb
    @dza
    @fb8(name = "flatMapIterableTo")
    @nxe(version = "1.4")
    public static final <T, R, C extends Collection<? super R>> C flatMapIterableTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza gm6<? super T, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            y82.addAll(c2, gm6Var.invoke(it.next()));
        }
        return c2;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C flatMapTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza gm6<? super T, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            y82.addAll(c2, gm6Var.invoke(it.next()));
        }
        return c2;
    }

    public static final <T, R> R fold(@dza yfe<? extends T> yfeVar, R r2, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            r2 = wm6Var.invoke(r2, it.next());
        }
        return r2;
    }

    public static final <T, R> R foldIndexed(@dza yfe<? extends T> yfeVar, R r2, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            r2 = an6Var.invoke(Integer.valueOf(i2), r2, t);
            i2 = i3;
        }
        return r2;
    }

    public static final <T> void forEach(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
    }

    public static final <T> void forEachIndexed(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            wm6Var.invoke(Integer.valueOf(i2), t);
            i2 = i3;
        }
    }

    @dza
    public static final <T, K> Map<K, List<T>> groupBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : yfeVar) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K, M extends Map<? super K, List<T>>> M groupByTo(@dza yfe<? extends T> yfeVar, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (T t : yfeVar) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return m2;
    }

    @dza
    @nxe(version = "1.1")
    public static final <T, K> jz6<T, K> groupingBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        return new g(yfeVar, gm6Var);
    }

    public static final <T> int indexOf(@dza yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        int i2 = 0;
        for (T t2 : yfeVar) {
            if (i2 < 0) {
                t82.throwIndexOverflow();
            }
            if (t08.areEqual(t, t2)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final <T> int indexOfFirst(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = 0;
        for (T t : yfeVar) {
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (gm6Var.invoke(t).booleanValue()) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final <T> int indexOfLast(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i2 = -1;
        int i3 = 0;
        for (T t : yfeVar) {
            if (i3 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (gm6Var.invoke(t).booleanValue()) {
                i2 = i3;
            }
            i3++;
        }
        return i2;
    }

    @dza
    public static final <T, A extends Appendable> A joinTo(@dza yfe<? extends T> yfeVar, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super T, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (T t : yfeVar) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            jlf.appendElement(a2, t, gm6Var);
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @dza
    public static final <T> String joinToString(@dza yfe<? extends T> yfeVar, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i2, @dza CharSequence charSequence4, @k1b gm6<? super T, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(yfeVar, new StringBuilder(), charSequence, charSequence2, charSequence3, i2, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(yfe yfeVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(yfeVar, charSequence, charSequence5, charSequence6, i4, charSequence7, gm6Var);
    }

    public static <T> T last(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static final <T> int lastIndexOf(@dza yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        int i2 = -1;
        int i3 = 0;
        for (T t2 : yfeVar) {
            if (i3 < 0) {
                t82.throwIndexOverflow();
            }
            if (t08.areEqual(t, t2)) {
                i2 = i3;
            }
            i3++;
        }
        return i2;
    }

    @k1b
    public static final <T> T lastOrNull(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    @dza
    public static <T, R> yfe<R> map(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return new wng(yfeVar, gm6Var);
    }

    @dza
    public static final <T, R> yfe<R> mapIndexed(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        return new vng(yfeVar, wm6Var);
    }

    @dza
    public static final <T, R> yfe<R> mapIndexedNotNull(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        return filterNotNull(new vng(yfeVar, wm6Var));
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapIndexedNotNullTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            R rInvoke = wm6Var.invoke(Integer.valueOf(i2), t);
            if (rInvoke != null) {
                c2.add(rInvoke);
            }
            i2 = i3;
        }
        return c2;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapIndexedTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i2 = 0;
        for (T t : yfeVar) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            c2.add(wm6Var.invoke(Integer.valueOf(i2), t));
            i2 = i3;
        }
        return c2;
    }

    @dza
    public static <T, R> yfe<R> mapNotNull(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return filterNotNull(new wng(yfeVar, gm6Var));
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapNotNullTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                c2.add(rInvoke);
            }
        }
        return c2;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapTo(@dza yfe<? extends T> yfeVar, @dza C c2, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            c2.add(gm6Var.invoke(it.next()));
        }
        return c2;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @nxe(version = "1.4")
    @k1b
    public static final <T, R extends Comparable<? super R>> T maxByOrNull(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T maxByOrThrow(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T> double maxOf(yfe<? extends T> yfeVar, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <T> Double m5197maxOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R maxOfWith(yfe<? extends T> yfeVar, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R maxOfWithOrNull(yfe<? extends T> yfeVar, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull, reason: collision with other method in class */
    public static final Double m5199maxOrNull(@dza yfe<Double> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Double> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final double maxOrThrow(@dza yfe<Double> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Double> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T maxWithOrNull(@dza yfe<? extends T> yfeVar, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final <T> T maxWithOrThrow(@dza yfe<? extends T> yfeVar, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @nxe(version = "1.4")
    @k1b
    public static final <T, R extends Comparable<? super R>> T minByOrNull(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T minByOrThrow(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T> double minOf(yfe<? extends T> yfeVar, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <T> Double m5205minOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R minOfWith(yfe<? extends T> yfeVar, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R minOfWithOrNull(yfe<? extends T> yfeVar, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull, reason: collision with other method in class */
    public static final Double m5207minOrNull(@dza yfe<Double> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Double> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final double minOrThrow(@dza yfe<Double> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Double> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T minWithOrNull(@dza yfe<? extends T> yfeVar, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final <T> T minWithOrThrow(@dza yfe<? extends T> yfeVar, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @dza
    public static final <T> yfe<T> minus(@dza yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return new h(yfeVar, t);
    }

    @bq7
    private static final <T> yfe<T> minusElement(yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return minus(yfeVar, t);
    }

    public static final <T> boolean none(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return !yfeVar.iterator().hasNext();
    }

    @dza
    @nxe(version = "1.1")
    public static final <T> yfe<T> onEach(@dza yfe<? extends T> yfeVar, @dza final gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        return map(yfeVar, new gm6() { // from class: uge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return xge.onEach$lambda$14$SequencesKt___SequencesKt(gm6Var, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object onEach$lambda$14$SequencesKt___SequencesKt(gm6 gm6Var, Object obj) {
        gm6Var.invoke(obj);
        return obj;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T> yfe<T> onEachIndexed(@dza yfe<? extends T> yfeVar, @dza final wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        return mapIndexed(yfeVar, new wm6() { // from class: vge
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return xge.onEachIndexed$lambda$15$SequencesKt___SequencesKt(wm6Var, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object onEachIndexed$lambda$15$SequencesKt___SequencesKt(wm6 wm6Var, int i2, Object obj) {
        wm6Var.invoke(Integer.valueOf(i2), obj);
        return obj;
    }

    @dza
    public static final <T> zvb<List<T>, List<T>> partition(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : yfeVar) {
            if (gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @dza
    public static final <T> yfe<T> plus(@dza yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return kge.flatten(kge.sequenceOf(yfeVar, kge.sequenceOf(t)));
    }

    @bq7
    private static final <T> yfe<T> plusElement(yfe<? extends T> yfeVar, T t) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return plus(yfeVar, t);
    }

    public static final <S, T extends S> S reduce(@dza yfe<? extends T> yfeVar, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S next = it.next();
        while (it.hasNext()) {
            next = wm6Var.invoke(next, it.next());
        }
        return next;
    }

    public static final <S, T extends S> S reduceIndexed(@dza yfe<? extends T> yfeVar, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S next = it.next();
        int i2 = 1;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            next = an6Var.invoke(Integer.valueOf(i2), next, it.next());
            i2 = i3;
        }
        return next;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceIndexedOrNull(@dza yfe<? extends T> yfeVar, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        int i2 = 1;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            next = an6Var.invoke(Integer.valueOf(i2), next, it.next());
            i2 = i3;
        }
        return next;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceOrNull(@dza yfe<? extends T> yfeVar, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        while (it.hasNext()) {
            next = wm6Var.invoke(next, it.next());
        }
        return next;
    }

    @dza
    public static final <T> yfe<T> requireNoNulls(@dza final yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return map(yfeVar, new gm6() { // from class: oge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return xge.requireNoNulls$lambda$16$SequencesKt___SequencesKt(yfeVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object requireNoNulls$lambda$16$SequencesKt___SequencesKt(yfe yfeVar, Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalArgumentException("null element found in " + yfeVar + jo7.c);
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> runningFold(@dza yfe<? extends T> yfeVar, R r2, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        return dge.sequence(new l(r2, yfeVar, wm6Var, null));
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> runningFoldIndexed(@dza yfe<? extends T> yfeVar, R r2, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        return dge.sequence(new m(r2, yfeVar, an6Var, null));
    }

    @dza
    @nxe(version = "1.4")
    public static final <S, T extends S> yfe<S> runningReduce(@dza yfe<? extends T> yfeVar, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        return dge.sequence(new n(yfeVar, wm6Var, null));
    }

    @dza
    @nxe(version = "1.4")
    public static final <S, T extends S> yfe<S> runningReduceIndexed(@dza yfe<? extends T> yfeVar, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        return dge.sequence(new o(yfeVar, an6Var, null));
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> scan(@dza yfe<? extends T> yfeVar, R r2, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        return runningFold(yfeVar, r2, wm6Var);
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> yfe<R> scanIndexed(@dza yfe<? extends T> yfeVar, R r2, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        return runningFoldIndexed(yfeVar, r2, an6Var);
    }

    public static final <T> T single(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Sequence has more than one element.");
        }
        return next;
    }

    @k1b
    public static final <T> T singleOrNull(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    @dza
    public static final <T extends Comparable<? super T>> yfe<T> sorted(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return new p(yfeVar);
    }

    @dza
    public static final <T, R extends Comparable<? super R>> yfe<T> sortedBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(yfeVar, new wd2.a(gm6Var));
    }

    @dza
    public static final <T, R extends Comparable<? super R>> yfe<T> sortedByDescending(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(yfeVar, new wd2.c(gm6Var));
    }

    @dza
    public static final <T extends Comparable<? super T>> yfe<T> sortedDescending(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return sortedWith(yfeVar, wd2.reverseOrder());
    }

    @dza
    public static <T> yfe<T> sortedWith(@dza yfe<? extends T> yfeVar, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return new q(yfeVar, comparator);
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final <T> int sumBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += gm6Var.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final <T> double sumByDouble(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += gm6Var.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfByte")
    public static final int sumOfByte(@dza yfe<Byte> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Byte> it = yfeVar.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += it.next().byteValue();
        }
        return iByteValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final <T> double sumOfDouble(yfe<? extends T> yfeVar, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += gm6Var.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfFloat")
    public static final float sumOfFloat(@dza yfe<Float> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Float> it = yfeVar.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        return fFloatValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final <T> int sumOfInt(yfe<? extends T> yfeVar, gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += gm6Var.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final <T> long sumOfLong(yfe<? extends T> yfeVar, gm6<? super T, Long> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += gm6Var.invoke(it.next()).longValue();
        }
        return jLongValue;
    }

    @fb8(name = "sumOfShort")
    public static final int sumOfShort(@dza yfe<Short> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Short> it = yfeVar.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += it.next().shortValue();
        }
        return iShortValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final <T> int sumOfUInt(yfe<? extends T> yfeVar, gm6<? super T, qxg> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(it.next()).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final <T> long sumOfULong(yfe<? extends T> yfeVar, gm6<? super T, iyg> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(it.next()).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static <T> yfe<T> take(@dza yfe<? extends T> yfeVar, int i2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        if (i2 >= 0) {
            if (i2 == 0) {
                return kge.emptySequence();
            }
            return yfeVar instanceof fk4 ? ((fk4) yfeVar).take(i2) : new cxf(yfeVar, i2);
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " is less than zero.").toString());
    }

    @dza
    public static final <T> yfe<T> takeWhile(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return new dxf(yfeVar, gm6Var);
    }

    @dza
    public static final <T, C extends Collection<? super T>> C toCollection(@dza yfe<? extends T> yfeVar, @dza C c2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            c2.add(it.next());
        }
        return c2;
    }

    @dza
    public static final <T> HashSet<T> toHashSet(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return (HashSet) toCollection(yfeVar, new HashSet());
    }

    @dza
    public static <T> List<T> toList(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return t82.emptyList();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return s82.listOf(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> toMutableList(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return (List) toCollection(yfeVar, new ArrayList());
    }

    @dza
    public static final <T> Set<T> toMutableSet(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    @dza
    public static final <T> Set<T> toSet(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return vne.emptySet();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return une.setOf(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> yfe<List<T>> windowed(@dza yfe<? extends T> yfeVar, int i2, int i3, boolean z) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return b5f.windowedSequence(yfeVar, i2, i3, z, false);
    }

    public static /* synthetic */ yfe windowed$default(yfe yfeVar, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if ((i4 & 4) != 0) {
            z = false;
        }
        return windowed(yfeVar, i2, i3, z);
    }

    @dza
    public static final <T> yfe<zn7<T>> withIndex(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return new co7(yfeVar);
    }

    @dza
    public static final <T, R> yfe<zvb<T, R>> zip(@dza yfe<? extends T> yfeVar, @dza yfe<? extends R> yfeVar2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(yfeVar2, "other");
        return new xba(yfeVar, yfeVar2, new wm6() { // from class: nge
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return rtg.to(obj, obj2);
            }
        });
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> yfe<zvb<T, T>> zipWithNext(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return zipWithNext(yfeVar, new wm6() { // from class: rge
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return rtg.to(obj, obj2);
            }
        });
    }

    public static final <T> boolean any(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    @nxe(version = "1.2")
    public static final <T, R> yfe<R> chunked(@dza yfe<? extends T> yfeVar, int i2, @dza gm6<? super List<? extends T>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return windowed(yfeVar, i2, i2, true, gm6Var);
    }

    public static final <T> int count(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Iterator<? extends T> it = yfeVar.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue() && (i2 = i2 + 1) < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
                t82.throwCountOverflow();
            }
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> yfe<T> minus(@dza yfe<? extends T> yfeVar, @dza T[] tArr) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        return tArr.length == 0 ? yfeVar : new i(yfeVar, tArr);
    }

    public static final <T> boolean none(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @dza
    public static final <T> yfe<T> plus(@dza yfe<? extends T> yfeVar, @dza T[] tArr) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        return plus((yfe) yfeVar, (Iterable) q70.asList(tArr));
    }

    @dza
    @nxe(version = "1.2")
    public static final <T, R> yfe<R> windowed(@dza yfe<? extends T> yfeVar, int i2, int i3, boolean z, @dza gm6<? super List<? extends T>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return map(b5f.windowedSequence(yfeVar, i2, i3, z, true), gm6Var);
    }

    public static /* synthetic */ yfe windowed$default(yfe yfeVar, int i2, int i3, boolean z, gm6 gm6Var, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if ((i4 & 4) != 0) {
            z = false;
        }
        return windowed(yfeVar, i2, i3, z, gm6Var);
    }

    @dza
    public static final <T, R, V> yfe<V> zip(@dza yfe<? extends T> yfeVar, @dza yfe<? extends R> yfeVar2, @dza wm6<? super T, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(yfeVar2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        return new xba(yfeVar, yfeVar2, wm6Var);
    }

    @dza
    @nxe(version = "1.2")
    public static final <T, R> yfe<R> zipWithNext(@dza yfe<? extends T> yfeVar, @dza wm6<? super T, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        return dge.sequence(new r(yfeVar, wm6Var, null));
    }

    @dza
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza yfe<? extends T> yfeVar, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (T t : yfeVar) {
            m2.put(gm6Var.invoke(t), gm6Var2.invoke(t));
        }
        return m2;
    }

    @dza
    public static final <T> yfe<T> plus(@dza yfe<? extends T> yfeVar, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        return kge.flatten(kge.sequenceOf(yfeVar, d92.asSequence(iterable)));
    }

    @fb8(name = "sumOfDouble")
    public static final double sumOfDouble(@dza yfe<Double> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Double> it = yfeVar.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfInt")
    public static final int sumOfInt(@dza yfe<Integer> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Integer> it = yfeVar.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @fb8(name = "sumOfLong")
    public static final long sumOfLong(@dza yfe<Long> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Long> it = yfeVar.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        return jLongValue;
    }

    @dza
    public static final <T, K, V> Map<K, V> associateBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : yfeVar) {
            linkedHashMap.put(gm6Var.invoke(t), gm6Var2.invoke(t));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @k1b
    public static final <T> T firstOrNull(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : yfeVar) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @dza
    public static final <T> yfe<T> minus(@dza yfe<? extends T> yfeVar, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        return new j(iterable, yfeVar);
    }

    @dza
    public static final <T> yfe<T> plus(@dza yfe<? extends T> yfeVar, @dza yfe<? extends T> yfeVar2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(yfeVar2, "elements");
        return kge.flatten(kge.sequenceOf(yfeVar, yfeVar2));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static final <T> T first(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : yfeVar) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @dza
    public static final <T> yfe<T> minus(@dza yfe<? extends T> yfeVar, @dza yfe<? extends T> yfeVar2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(yfeVar2, "elements");
        return new k(yfeVar2, yfeVar);
    }

    @k1b
    public static final <T> T singleOrNull(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        boolean z = false;
        T t = null;
        for (T t2 : yfeVar) {
            if (gm6Var.invoke(t2).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    @k1b
    public static final <T> T lastOrNull(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        for (T t2 : yfeVar) {
            if (gm6Var.invoke(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    public static final <T> T last(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : yfeVar) {
            if (gm6Var.invoke(t2).booleanValue()) {
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static final <T> T single(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : yfeVar) {
            if (gm6Var.invoke(t2).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza yfe<? extends T> yfeVar, @dza M m2, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (T t : yfeVar) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = m2.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m2.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(t));
        }
        return m2;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <T> float m5195maxOf(yfe<? extends T> yfeVar, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            float fFloatValue = gm6Var.invoke(it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(it.next()).floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <T> Float m5198maxOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, gm6Var.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull, reason: collision with other method in class */
    public static final Float m5200maxOrNull(@dza yfe<Float> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Float> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow, reason: collision with other method in class */
    public static final float m5201maxOrThrow(@dza yfe<Float> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Float> it = yfeVar.iterator();
        if (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, it.next().floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <T> float m5203minOf(yfe<? extends T> yfeVar, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            float fFloatValue = gm6Var.invoke(it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(it.next()).floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <T> Float m5206minOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, gm6Var.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull, reason: collision with other method in class */
    public static final Float m5208minOrNull(@dza yfe<Float> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Float> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow, reason: collision with other method in class */
    public static final float m5209minOrThrow(@dza yfe<Float> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<Float> it = yfeVar.iterator();
        if (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, it.next().floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <T, K, V> Map<K, List<V>> groupBy(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : yfeVar) {
            K kInvoke = gm6Var.invoke(t);
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(t));
        }
        return linkedHashMap;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <T, R extends Comparable<? super R>> R m5196maxOf(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            while (it.hasNext()) {
                R rInvoke2 = gm6Var.invoke(it.next());
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R extends Comparable<? super R>> R maxOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T extends Comparable<? super T>> T maxOrNull(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "maxOrThrow")
    @dza
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m5202maxOrThrow(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (next.compareTo(next2) < 0) {
                    next = next2;
                }
            }
            return next;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <T, R extends Comparable<? super R>> R m5204minOf(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            while (it.hasNext()) {
                R rInvoke2 = gm6Var.invoke(it.next());
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R extends Comparable<? super R>> R minOfOrNull(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T extends Comparable<? super T>> T minOrNull(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "minOrThrow")
    @dza
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m5210minOrThrow(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        Iterator<? extends T> it = yfeVar.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (next.compareTo(next2) > 0) {
                    next = next2;
                }
            }
            return next;
        }
        throw new NoSuchElementException();
    }
}
