package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes7.dex */
public final class lif<T> implements iu5<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(lif.class, "consumed$volatile");

    @dza
    public final Stream<T> a;
    private volatile /* synthetic */ int consumed$volatile = 0;

    @si3(c = "kotlinx.coroutines.stream.StreamFlow", f = "Stream.kt", i = {0, 0}, l = {22}, m = "collect", n = {"this", "collector"}, s = {"L$0", "L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public final /* synthetic */ lif<T> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(lif<T> lifVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.e = lifVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.collect(null, this);
        }
    }

    public lif(@dza Stream<T> stream) {
        this.a = stream;
    }

    private final /* synthetic */ int getConsumed$volatile() {
        return this.consumed$volatile;
    }

    private final /* synthetic */ void setConsumed$volatile(int i) {
        this.consumed$volatile = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) throws Throwable {
        a aVar;
        lif<T> lifVar;
        dv5 dv5Var2;
        Iterator<T> it;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.f = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, uy2Var);
            }
        } else {
            aVar = new a(this, uy2Var);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            if (!b.compareAndSet(this, 0, 1)) {
                throw new IllegalStateException("Stream.consumeAsFlow can be collected only once");
            }
            try {
                lifVar = this;
                dv5Var2 = dv5Var;
                it = this.a.iterator();
            } catch (Throwable th) {
                th = th;
                lifVar = this;
                lifVar.a.close();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) aVar.c;
            dv5 dv5Var3 = (dv5) aVar.b;
            lifVar = (lif) aVar.a;
            try {
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var3;
            } catch (Throwable th2) {
                th = th2;
                lifVar.a.close();
                throw th;
            }
        }
        while (it.hasNext()) {
            T next = it.next();
            aVar.a = lifVar;
            aVar.b = dv5Var2;
            aVar.c = it;
            aVar.f = 1;
            if (dv5Var2.emit(next, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        lifVar.a.close();
        return u1h.a;
    }
}
