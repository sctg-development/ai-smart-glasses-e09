package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class tf5 implements zw7.b {
    public final InputStream a;
    public final byte[] b;
    public final jma c;
    public final int d;
    public final rf4 e;
    public final qm1 f = ajb.with().callbackDispatcher();

    public tf5(int i, @kya InputStream inputStream, @kya jma jmaVar, rf4 rf4Var) {
        this.d = i;
        this.a = inputStream;
        this.b = new byte[rf4Var.getReadBufferSize()];
        this.c = jmaVar;
        this.e = rf4Var;
    }

    @Override // zw7.b
    public long interceptFetch(fe4 fe4Var) throws IOException {
        if (fe4Var.getCache().isInterrupt()) {
            throw uz7.a;
        }
        ajb.with().downloadStrategy().inspectNetworkOnWifi(fe4Var.getTask());
        int i = this.a.read(this.b);
        if (i == -1) {
            return i;
        }
        this.c.write(this.d, this.b, i);
        long j = i;
        fe4Var.increaseCallbackBytes(j);
        if (this.f.isFetchProcessMoment(this.e)) {
            fe4Var.flushNoCallbackIncreaseBytes();
        }
        return j;
    }
}
