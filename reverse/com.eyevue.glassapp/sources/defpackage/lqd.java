package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class lqd implements zw7.a, zw7.b {
    @Override // zw7.a
    @kya
    public ge4.a interceptConnect(fe4 fe4Var) throws IOException {
        de4 cache = fe4Var.getCache();
        while (true) {
            try {
                if (cache.isInterrupt()) {
                    throw uz7.a;
                }
                return fe4Var.processConnect();
            } catch (IOException e) {
                if (!(e instanceof hqd)) {
                    fe4Var.getCache().catchException(e);
                    fe4Var.getOutputStream().catchBlockConnectException(fe4Var.getBlockIndex());
                    throw e;
                }
                fe4Var.resetConnectForRetry();
            }
        }
    }

    @Override // zw7.b
    public long interceptFetch(fe4 fe4Var) throws IOException {
        try {
            return fe4Var.processFetch();
        } catch (IOException e) {
            fe4Var.getCache().catchException(e);
            throw e;
        }
    }
}
