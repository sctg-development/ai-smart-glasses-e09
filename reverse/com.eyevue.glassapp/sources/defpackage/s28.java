package defpackage;

import android.bluetooth.le.ScanResult;

/* JADX INFO: loaded from: classes5.dex */
@smd(26)
@fpd({fpd.a.LIBRARY_GROUP})
public class s28 implements p28 {
    @jp7
    public s28() {
    }

    @Override // defpackage.p28
    public o28 check(ScanResult scanResult) {
        return scanResult.isConnectable() ? o28.CONNECTABLE : o28.NOT_CONNECTABLE;
    }
}
