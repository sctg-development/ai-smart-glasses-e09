package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class cm1 implements zw7.a {
    @Override // zw7.a
    @kya
    public ge4.a interceptConnect(fe4 fe4Var) throws IOException {
        ajb.with().downloadStrategy().inspectNetworkOnWifi(fe4Var.getTask());
        ajb.with().downloadStrategy().inspectNetworkAvailable();
        return fe4Var.getConnectionOrCreate().execute();
    }
}
