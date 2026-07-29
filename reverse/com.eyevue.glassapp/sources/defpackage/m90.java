package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@pp4
public class m90 extends lx4 {
    public m90(String identifier, Executor executor) {
        super(identifier, executor, d84.c(), lx4.a.a);
    }

    public m90(Executor executor, rof subscriberExceptionHandler) {
        super("default", executor, d84.c(), subscriberExceptionHandler);
    }

    public m90(Executor executor) {
        super("default", executor, d84.c(), lx4.a.a);
    }
}
