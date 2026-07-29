package retrofit2;

import defpackage.ah8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.u1h;

/* JADX INFO: loaded from: classes7.dex */
public final class KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1 extends ah8 implements gm6<Throwable, u1h> {
    final /* synthetic */ Call $this_awaitResponse$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(Call call) {
        super(1);
        this.$this_awaitResponse$inlined = call;
    }

    @Override // defpackage.gm6
    public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
        invoke2(th);
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@k1b Throwable th) {
        this.$this_awaitResponse$inlined.cancel();
    }
}
