package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBringIntoViewRequestPriorityQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1208#2:139\n1187#2,2:140\n53#3:142\n523#3:143\n523#3:144\n492#3,11:145\n53#3:156\n523#3:157\n48#3:158\n664#3,2:159\n523#3:161\n13579#4,2:162\n1#5:164\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n*L\n43#1:139\n43#1:140,2\n72#1:142\n73#1:143\n91#1:144\n107#1:145,11\n111#1:156\n112#1:157\n121#1:158\n132#1:159,2\n132#1:161\n132#1:162,2\n*E\n"})
public final class ub1 {
    public static final int b = pqa.d;

    @dza
    public final pqa<nv2.a> a = new pqa<>(new nv2.a[16], 0);

    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ nv2.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nv2.a aVar) {
            super(1);
            this.b = aVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            ub1.this.a.remove(this.b);
        }
    }

    public final void cancelAndRemoveAll(@k1b Throwable th) {
        pqa<nv2.a> pqaVar = this.a;
        int size = pqaVar.getSize();
        ko1[] ko1VarArr = new ko1[size];
        for (int i = 0; i < size; i++) {
            ko1VarArr[i] = pqaVar.getContent()[i].getContinuation();
        }
        for (int i2 = 0; i2 < size; i2++) {
            ko1VarArr[i2].cancel(th);
        }
        if (!this.a.isEmpty()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public final boolean enqueue(@dza nv2.a aVar) {
        ocd ocdVarInvoke = aVar.getCurrentBounds().invoke();
        if (ocdVarInvoke == null) {
            ko1<u1h> continuation = aVar.getContinuation();
            lpd.a aVar2 = lpd.b;
            continuation.resumeWith(lpd.m3125constructorimpl(u1h.a));
            return false;
        }
        aVar.getContinuation().invokeOnCancellation(new a(aVar));
        lu7 lu7Var = new lu7(0, this.a.getSize() - 1);
        int first = lu7Var.getFirst();
        int last = lu7Var.getLast();
        if (first <= last) {
            while (true) {
                ocd ocdVarInvoke2 = this.a.getContent()[last].getCurrentBounds().invoke();
                if (ocdVarInvoke2 != null) {
                    ocd ocdVarIntersect = ocdVarInvoke.intersect(ocdVarInvoke2);
                    if (!t08.areEqual(ocdVarIntersect, ocdVarInvoke)) {
                        if (!t08.areEqual(ocdVarIntersect, ocdVarInvoke2)) {
                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                            int size = this.a.getSize() - 1;
                            if (size <= last) {
                                while (true) {
                                    this.a.getContent()[last].getContinuation().cancel(cancellationException);
                                    if (size == last) {
                                        break;
                                    }
                                    size++;
                                }
                            }
                        }
                    } else {
                        this.a.add(last + 1, aVar);
                        return true;
                    }
                }
                if (last != first) {
                    last--;
                }
            }
        }
        this.a.add(0, aVar);
        return true;
    }

    public final void forEachFromSmallest(@dza gm6<? super ocd, u1h> gm6Var) {
        pqa pqaVar = this.a;
        int size = pqaVar.getSize();
        if (size > 0) {
            int i = size - 1;
            Object[] content = pqaVar.getContent();
            do {
                gm6Var.invoke(((nv2.a) content[i]).getCurrentBounds().invoke());
                i--;
            } while (i >= 0);
        }
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final void resumeAndRemoveAll() {
        lu7 lu7Var = new lu7(0, this.a.getSize() - 1);
        int first = lu7Var.getFirst();
        int last = lu7Var.getLast();
        if (first <= last) {
            while (true) {
                ko1<u1h> continuation = this.a.getContent()[first].getContinuation();
                u1h u1hVar = u1h.a;
                lpd.a aVar = lpd.b;
                continuation.resumeWith(lpd.m3125constructorimpl(u1hVar));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.a.clear();
    }

    public final void resumeAndRemoveWhile(@dza gm6<? super ocd, Boolean> gm6Var) {
        while (this.a.isNotEmpty() && gm6Var.invoke(((nv2.a) this.a.last()).getCurrentBounds().invoke()).booleanValue()) {
            ko1<u1h> continuation = ((nv2.a) this.a.removeAt(this.a.getSize() - 1)).getContinuation();
            u1h u1hVar = u1h.a;
            lpd.a aVar = lpd.b;
            continuation.resumeWith(lpd.m3125constructorimpl(u1hVar));
        }
    }
}
