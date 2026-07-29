package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timeout.kt\nkotlinx/coroutines/TimeoutCancellationException\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
public final class kcg extends CancellationException implements b03<kcg> {

    @cb8
    @k1b
    public final transient s68 a;

    public kcg(@dza String str, @k1b s68 s68Var) {
        super(str);
        this.a = s68Var;
    }

    @Override // defpackage.b03
    @dza
    public kcg createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        kcg kcgVar = new kcg(message, this.a);
        kcgVar.initCause(this);
        return kcgVar;
    }

    public kcg(@dza String str) {
        this(str, null);
    }
}
