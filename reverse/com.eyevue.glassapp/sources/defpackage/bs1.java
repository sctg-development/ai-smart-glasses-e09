package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/flow/ChannelAsFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
public final class bs1<T> extends es1<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(bs1.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    @dza
    public final bad<T> d;
    public final boolean e;

    public /* synthetic */ bs1(bad badVar, boolean z, y03 y03Var, int i, pe1 pe1Var, int i2, oo3 oo3Var) {
        this(badVar, z, (i2 & 4) != 0 ? tr4.a : y03Var, (i2 & 8) != 0 ? -3 : i, (i2 & 16) != 0 ? pe1.SUSPEND : pe1Var);
    }

    private final /* synthetic */ int getConsumed$volatile() {
        return this.consumed$volatile;
    }

    private final void markConsumed() {
        if (this.e && f.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    private final /* synthetic */ void setConsumed$volatile(int i) {
        this.consumed$volatile = i;
    }

    @Override // defpackage.es1
    @dza
    public String a() {
        return "channel=" + this.d;
    }

    @Override // defpackage.es1
    @k1b
    public Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var) {
        Object objEmitAllImpl$FlowKt__ChannelsKt = ov5.emitAllImpl$FlowKt__ChannelsKt(new wfe(yvcVar), this.d, this.e, uy2Var);
        return objEmitAllImpl$FlowKt__ChannelsKt == w08.getCOROUTINE_SUSPENDED() ? objEmitAllImpl$FlowKt__ChannelsKt : u1h.a;
    }

    @Override // defpackage.es1, defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        if (this.b != -3) {
            Object objCollect = super.collect(dv5Var, uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
        markConsumed();
        Object objEmitAllImpl$FlowKt__ChannelsKt = ov5.emitAllImpl$FlowKt__ChannelsKt(dv5Var, this.d, this.e, uy2Var);
        return objEmitAllImpl$FlowKt__ChannelsKt == w08.getCOROUTINE_SUSPENDED() ? objEmitAllImpl$FlowKt__ChannelsKt : u1h.a;
    }

    @Override // defpackage.es1
    @dza
    public es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new bs1(this.d, this.e, y03Var, i, pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public iu5<T> dropChannelOperators() {
        return new bs1(this.d, this.e, null, 0, null, 28, null);
    }

    @Override // defpackage.es1
    @dza
    public bad<T> produceImpl(@dza r13 r13Var) {
        markConsumed();
        return this.b == -3 ? this.d : super.produceImpl(r13Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bs1(@dza bad<? extends T> badVar, boolean z, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(y03Var, i, pe1Var);
        this.d = badVar;
        this.e = z;
        this.consumed$volatile = 0;
    }
}
