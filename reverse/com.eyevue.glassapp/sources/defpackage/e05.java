package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
@iha
public abstract class e05 {
    @i0d
    @p3f
    @nrf({"ThreadPoolCreation"})
    public static Executor a() {
        return new i2e(Executors.newSingleThreadExecutor());
    }
}
