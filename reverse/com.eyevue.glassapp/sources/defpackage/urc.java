package defpackage;

import android.os.Trace;
import androidx.compose.foundation.lazy.layout.c;
import androidx.compose.ui.layout.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@u55
public final class urc {
    public static final int d = 8;

    @dza
    public final ym8 a;

    @dza
    public final y b;

    @dza
    public final yrc c;

    @p9f({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n+ 2 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n177#2:506\n178#2,10:518\n193#2:534\n194#2,9:546\n31#3,5:507\n36#3:517\n31#3,5:535\n36#3:545\n26#4,5:512\n26#4,5:528\n26#4,5:540\n1#5:533\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n*L\n303#1:506\n303#1:518,10\n347#1:534\n347#1:546,9\n303#1:507,5\n303#1:517\n347#1:535,5\n347#1:545\n304#1:512,5\n324#1:528,5\n348#1:540,5\n*E\n"})
    @u55
    public final class a implements nn8.b, wrc {
        public final int a;
        public final long b;

        @dza
        public final vrc c;

        @k1b
        public y.a d;
        public boolean e;
        public boolean f;
        public boolean g;

        @k1b
        public C0723a h;
        public boolean i;

        /* JADX INFO: renamed from: urc$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,505:1\n1#2:506\n26#3,5:507\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController\n*L\n430#1:507,5\n*E\n"})
        public final class C0723a {

            @dza
            public final List<nn8> a;

            @dza
            public final List<wrc>[] b;
            public int c;
            public int d;

            public C0723a(List<nn8> list) {
                this.a = list;
                this.b = new List[list.size()];
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                }
            }

            public final boolean executeNestedPrefetches(@dza xrc xrcVar) {
                if (this.c >= this.a.size()) {
                    return false;
                }
                if (a.this.f) {
                    throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                }
                Trace.beginSection("compose:lazy:prefetch:nested");
                while (this.c < this.a.size()) {
                    try {
                        if (this.b[this.c] == null) {
                            if (xrcVar.availableTimeNanos() <= 0) {
                                Trace.endSection();
                                return true;
                            }
                            List<wrc>[] listArr = this.b;
                            int i = this.c;
                            listArr[i] = this.a.get(i).collectNestedPrefetchRequests$foundation_release();
                        }
                        List<wrc> list = this.b[this.c];
                        t08.checkNotNull(list);
                        while (this.d < list.size()) {
                            if (list.get(this.d).execute(xrcVar)) {
                                Trace.endSection();
                                return true;
                            }
                            this.d++;
                        }
                        this.d = 0;
                        this.c++;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                u1h u1hVar = u1h.a;
                Trace.endSection();
                return false;
            }
        }

        @p9f({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$resolveNestedPrefetchStates$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
        public static final class b extends ah8 implements gm6<crg, crg.a.EnumC0305a> {
            public final /* synthetic */ gdd.h<List<nn8>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(gdd.h<List<nn8>> hVar) {
                super(1);
                this.a = hVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.gm6
            @dza
            public final crg.a.EnumC0305a invoke(@dza crg crgVar) {
                T tMutableListOf;
                t08.checkNotNull(crgVar, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                nn8 prefetchState = ((erg) crgVar).getPrefetchState();
                gdd.h<List<nn8>> hVar = this.a;
                List<nn8> list = hVar.a;
                if (list != null) {
                    list.add(prefetchState);
                    tMutableListOf = list;
                } else {
                    tMutableListOf = t82.mutableListOf(prefetchState);
                }
                hVar.a = tMutableListOf;
                return crg.a.EnumC0305a.SkipSubtreeAndContinueTraversal;
            }
        }

        public /* synthetic */ a(urc urcVar, int i, long j, vrc vrcVar, oo3 oo3Var) {
            this(i, j, vrcVar);
        }

        private final boolean isComposed() {
            return this.d != null;
        }

        private final boolean isValid() {
            if (!this.f) {
                int itemCount = urc.this.a.getItemProvider().invoke().getItemCount();
                int i = this.a;
                if (i >= 0 && i < itemCount) {
                    return true;
                }
            }
            return false;
        }

        private final void performComposition() {
            if (!isValid()) {
                throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
            }
            if (this.d != null) {
                throw new IllegalArgumentException("Request was already composed!");
            }
            an8 an8VarInvoke = urc.this.a.getItemProvider().invoke();
            Object key = an8VarInvoke.getKey(this.a);
            this.d = urc.this.b.precompose(key, urc.this.a.getContent(this.a, key, an8VarInvoke.getContentType(this.a)));
        }

        /* JADX INFO: renamed from: performMeasure-BRTryo0, reason: not valid java name */
        private final void m4706performMeasureBRTryo0(long j) {
            if (this.f) {
                throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.e) {
                throw new IllegalArgumentException("Request was already measured!");
            }
            this.e = true;
            y.a aVar = this.d;
            if (aVar == null) {
                throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
            }
            int placeablesCount = aVar.getPlaceablesCount();
            for (int i = 0; i < placeablesCount; i++) {
                aVar.mo654premeasure0kLqBqw(i, j);
            }
        }

        private final C0723a resolveNestedPrefetchStates() {
            y.a aVar = this.d;
            if (aVar == null) {
                throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
            }
            gdd.h hVar = new gdd.h();
            aVar.traverseDescendants(c.a, new b(hVar));
            List list = (List) hVar.a;
            if (list != null) {
                return new C0723a(list);
            }
            return null;
        }

        private final boolean shouldExecute(xrc xrcVar, long j) {
            long jAvailableTimeNanos = xrcVar.availableTimeNanos();
            return (this.i && jAvailableTimeNanos > 0) || j < jAvailableTimeNanos;
        }

        @Override // nn8.b
        public void cancel() {
            if (this.f) {
                return;
            }
            this.f = true;
            y.a aVar = this.d;
            if (aVar != null) {
                aVar.dispose();
            }
            this.d = null;
        }

        @Override // defpackage.wrc
        public boolean execute(@dza xrc xrcVar) {
            if (!isValid()) {
                return false;
            }
            Object contentType = urc.this.a.getItemProvider().invoke().getContentType(this.a);
            if (!isComposed()) {
                if (!shouldExecute(xrcVar, (contentType == null || !this.c.getAverageCompositionTimeNanosByContentType().contains(contentType)) ? this.c.getAverageCompositionTimeNanos() : this.c.getAverageCompositionTimeNanosByContentType().get(contentType))) {
                    return true;
                }
                vrc vrcVar = this.c;
                long jNanoTime = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    performComposition();
                    u1h u1hVar = u1h.a;
                    Trace.endSection();
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    if (contentType != null) {
                        vrcVar.getAverageCompositionTimeNanosByContentType().set(contentType, vrcVar.calculateAverageTime(jNanoTime2, vrcVar.getAverageCompositionTimeNanosByContentType().getOrDefault(contentType, 0L)));
                    }
                    vrcVar.c = vrcVar.calculateAverageTime(jNanoTime2, vrcVar.getAverageCompositionTimeNanos());
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            if (!this.i) {
                if (!this.g) {
                    if (xrcVar.availableTimeNanos() <= 0) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        this.h = resolveNestedPrefetchStates();
                        this.g = true;
                        u1h u1hVar2 = u1h.a;
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                C0723a c0723a = this.h;
                if (c0723a != null ? c0723a.executeNestedPrefetches(xrcVar) : false) {
                    return true;
                }
            }
            if (!this.e && !ku2.m2966isZeroimpl(this.b)) {
                if (!shouldExecute(xrcVar, (contentType == null || !this.c.getAverageMeasureTimeNanosByContentType().contains(contentType)) ? this.c.getAverageMeasureTimeNanos() : this.c.getAverageMeasureTimeNanosByContentType().get(contentType))) {
                    return true;
                }
                vrc vrcVar2 = this.c;
                long jNanoTime3 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:measure");
                try {
                    m4706performMeasureBRTryo0(this.b);
                    u1h u1hVar3 = u1h.a;
                    Trace.endSection();
                    long jNanoTime4 = System.nanoTime() - jNanoTime3;
                    if (contentType != null) {
                        vrcVar2.getAverageMeasureTimeNanosByContentType().set(contentType, vrcVar2.calculateAverageTime(jNanoTime4, vrcVar2.getAverageMeasureTimeNanosByContentType().getOrDefault(contentType, 0L)));
                    }
                    vrcVar2.d = vrcVar2.calculateAverageTime(jNanoTime4, vrcVar2.getAverageMeasureTimeNanos());
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
            return false;
        }

        @Override // nn8.b
        public void markAsUrgent() {
            this.i = true;
        }

        @dza
        public String toString() {
            return "HandleAndRequestImpl { index = " + this.a + ", constraints = " + ((Object) ku2.m2967toStringimpl(this.b)) + ", isComposed = " + isComposed() + ", isMeasured = " + this.e + ", isCanceled = " + this.f + " }";
        }

        private a(int i, long j, vrc vrcVar) {
            this.a = i;
            this.b = j;
            this.c = vrcVar;
        }
    }

    public urc(@dza ym8 ym8Var, @dza y yVar, @dza yrc yrcVar) {
        this.a = ym8Var;
        this.b = yVar;
        this.c = yrcVar;
    }

    @dza
    /* JADX INFO: renamed from: createNestedPrefetchRequest-VKLhPVY, reason: not valid java name */
    public final wrc m4704createNestedPrefetchRequestVKLhPVY(int i, long j, @dza vrc vrcVar) {
        return new a(this, i, j, vrcVar, null);
    }

    @dza
    /* JADX INFO: renamed from: schedulePrefetch-VKLhPVY, reason: not valid java name */
    public final nn8.b m4705schedulePrefetchVKLhPVY(int i, long j, @dza vrc vrcVar) {
        a aVar = new a(this, i, j, vrcVar, null);
        this.c.schedulePrefetch(aVar);
        return aVar;
    }
}
