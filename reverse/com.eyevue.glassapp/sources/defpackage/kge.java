package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class kge extends ege {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements yfe<T> {
        public final /* synthetic */ dm6<Iterator<T>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends Iterator<? extends T>> dm6Var) {
            this.a = dm6Var;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            return this.a.invoke();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt\n*L\n1#1,22:1\n30#2:23\n*E\n"})
    public static final class b<T> implements yfe<T> {
        public final /* synthetic */ Iterator a;

        public b(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            return this.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0}, l = {350}, m = "invokeSuspend", n = {"$this$sequence", "index"}, s = {"L$0", "I$0"})
    public static final class c<R> extends jpd implements wm6<age<? super R>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ yfe<T> e;
        public final /* synthetic */ wm6<Integer, T, C> f;
        public final /* synthetic */ gm6<C, Iterator<R>> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(yfe<? extends T> yfeVar, wm6<? super Integer, ? super T, ? extends C> wm6Var, gm6<? super C, ? extends Iterator<? extends R>> gm6Var, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.e = yfeVar;
            this.f = wm6Var;
            this.m = gm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            c cVar = new c(this.e, this.f, this.m, uy2Var);
            cVar.d = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super R> ageVar, uy2<? super u1h> uy2Var) {
            return ((c) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            age ageVar;
            int i;
            Iterator it;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                ageVar = (age) this.d;
                i = 0;
                it = this.e.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.b;
                it = (Iterator) this.a;
                ageVar = (age) this.d;
                opd.throwOnFailure(obj);
                i = i3;
            }
            while (it.hasNext()) {
                Object next = it.next();
                wm6<Integer, T, C> wm6Var = this.f;
                int i4 = i + 1;
                if (i < 0) {
                    t82.throwIndexOverflow();
                }
                Iterator<R> itInvoke = this.m.invoke((C) wm6Var.invoke(fb1.boxInt(i), (T) next));
                this.d = ageVar;
                this.a = it;
                this.b = i4;
                this.c = 1;
                if (ageVar.yieldAll(itInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i4;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", i = {}, l = {69, 71}, m = "invokeSuspend", n = {}, s = {})
    public static final class d<T> extends jpd implements wm6<age<? super T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ yfe<T> c;
        public final /* synthetic */ dm6<yfe<T>> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(yfe<? extends T> yfeVar, dm6<? extends yfe<? extends T>> dm6Var, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = yfeVar;
            this.d = dm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            d dVar = new d(this.c, this.d, uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super T> ageVar, uy2<? super u1h> uy2Var) {
            return ((d) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                age ageVar = (age) this.b;
                Iterator<? extends T> it = this.c.iterator();
                if (it.hasNext()) {
                    this.a = 1;
                    if (ageVar.yieldAll(it, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    yfe<T> yfeVarInvoke = this.d.invoke();
                    this.a = 2;
                    if (ageVar.yieldAll(yfeVarInvoke, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", i = {0, 0}, l = {145}, m = "invokeSuspend", n = {"$this$sequence", "buffer"}, s = {"L$0", "L$1"})
    public static final class e<T> extends jpd implements wm6<age<? super T>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ yfe<T> d;
        public final /* synthetic */ j6d e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(yfe<? extends T> yfeVar, j6d j6dVar, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.d = yfeVar;
            this.e = j6dVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            e eVar = new e(this.d, this.e, uy2Var);
            eVar.c = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super T> ageVar, uy2<? super u1h> uy2Var) {
            return ((e) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            List mutableList;
            age ageVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                age ageVar2 = (age) this.c;
                mutableList = xge.toMutableList(this.d);
                ageVar = ageVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableList = (List) this.a;
                age ageVar3 = (age) this.c;
                opd.throwOnFailure(obj);
                ageVar = ageVar3;
            }
            while (!mutableList.isEmpty()) {
                int iNextInt = this.e.nextInt(mutableList.size());
                Object objRemoveLast = y82.removeLast(mutableList);
                if (iNextInt < mutableList.size()) {
                    objRemoveLast = mutableList.set(iNextInt, objRemoveLast);
                }
                this.c = ageVar;
                this.a = mutableList;
                this.b = 1;
                if (ageVar.yield(objRemoveLast, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    @bq7
    private static final <T> yfe<T> Sequence(dm6<? extends Iterator<? extends T>> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "iterator");
        return new a(dm6Var);
    }

    @dza
    public static <T> yfe<T> asSequence(@dza Iterator<? extends T> it) {
        t08.checkNotNullParameter(it, "<this>");
        return constrainOnce(new b(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static <T> yfe<T> constrainOnce(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return yfeVar instanceof bu2 ? yfeVar : new bu2(yfeVar);
    }

    @dza
    public static <T> yfe<T> emptySequence() {
        return ls4.a;
    }

    @dza
    public static final <T, C, R> yfe<R> flatMapIndexed(@dza yfe<? extends T> yfeVar, @dza wm6<? super Integer, ? super T, ? extends C> wm6Var, @dza gm6<? super C, ? extends Iterator<? extends R>> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "source");
        t08.checkNotNullParameter(wm6Var, "transform");
        t08.checkNotNullParameter(gm6Var, "iterator");
        return dge.sequence(new c(yfeVar, wm6Var, gm6Var, null));
    }

    @dza
    public static final <T> yfe<T> flatten(@dza yfe<? extends yfe<? extends T>> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return flatten$SequencesKt__SequencesKt(yfeVar, new gm6() { // from class: hge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return kge.flatten$lambda$1$SequencesKt__SequencesKt((yfe) obj);
            }
        });
    }

    private static final <T, R> yfe<R> flatten$SequencesKt__SequencesKt(yfe<? extends T> yfeVar, gm6<? super T, ? extends Iterator<? extends R>> gm6Var) {
        return yfeVar instanceof wng ? ((wng) yfeVar).flatten$kotlin_stdlib(gm6Var) : new wr5(yfeVar, new gm6() { // from class: jge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return kge.flatten$lambda$3$SequencesKt__SequencesKt(obj);
            }
        }, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator flatten$lambda$1$SequencesKt__SequencesKt(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "it");
        return yfeVar.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator flatten$lambda$2$SequencesKt__SequencesKt(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "it");
        return iterable.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object flatten$lambda$3$SequencesKt__SequencesKt(Object obj) {
        return obj;
    }

    @fb8(name = "flattenSequenceOfIterable")
    @dza
    public static final <T> yfe<T> flattenSequenceOfIterable(@dza yfe<? extends Iterable<? extends T>> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return flatten$SequencesKt__SequencesKt(yfeVar, new gm6() { // from class: ige
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return kge.flatten$lambda$2$SequencesKt__SequencesKt((Iterable) obj);
            }
        });
    }

    @dza
    public static <T> yfe<T> generateSequence(@dza final dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "nextFunction");
        return constrainOnce(new pq6(dm6Var, new gm6() { // from class: gge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return kge.generateSequence$lambda$4$SequencesKt__SequencesKt(dm6Var, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object generateSequence$lambda$4$SequencesKt__SequencesKt(dm6 dm6Var, Object obj) {
        t08.checkNotNullParameter(obj, "it");
        return dm6Var.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object generateSequence$lambda$5$SequencesKt__SequencesKt(Object obj) {
        return obj;
    }

    @dza
    @nxe(version = "1.3")
    public static final <T> yfe<T> ifEmpty(@dza yfe<? extends T> yfeVar, @dza dm6<? extends yfe<? extends T>> dm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return dge.sequence(new d(yfeVar, dm6Var, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.3")
    private static final <T> yfe<T> orEmpty(yfe<? extends T> yfeVar) {
        return yfeVar == 0 ? emptySequence() : yfeVar;
    }

    @dza
    public static <T> yfe<T> sequenceOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return a80.asSequence(tArr);
    }

    @dza
    @nxe(version = "1.4")
    public static final <T> yfe<T> shuffled(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return shuffled(yfeVar, j6d.a);
    }

    @dza
    public static final <T, R> zvb<List<T>, List<R>> unzip(@dza yfe<? extends zvb<? extends T, ? extends R>> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (zvb<? extends T, ? extends R> zvbVar : yfeVar) {
            arrayList.add(zvbVar.getFirst());
            arrayList2.add(zvbVar.getSecond());
        }
        return rtg.to(arrayList, arrayList2);
    }

    @zb9
    @dza
    public static <T> yfe<T> generateSequence(@k1b final T t, @dza gm6<? super T, ? extends T> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "nextFunction");
        return t == null ? ls4.a : new pq6(new dm6() { // from class: fge
            @Override // defpackage.dm6
            public final Object invoke() {
                return kge.generateSequence$lambda$5$SequencesKt__SequencesKt(t);
            }
        }, gm6Var);
    }

    @dza
    @nxe(version = "1.4")
    public static final <T> yfe<T> shuffled(@dza yfe<? extends T> yfeVar, @dza j6d j6dVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        return dge.sequence(new e(yfeVar, j6dVar, null));
    }

    @dza
    public static <T> yfe<T> generateSequence(@dza dm6<? extends T> dm6Var, @dza gm6<? super T, ? extends T> gm6Var) {
        t08.checkNotNullParameter(dm6Var, "seedFunction");
        t08.checkNotNullParameter(gm6Var, "nextFunction");
        return new pq6(dm6Var, gm6Var);
    }
}
