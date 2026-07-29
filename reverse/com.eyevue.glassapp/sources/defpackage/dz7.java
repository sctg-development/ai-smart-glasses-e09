package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class dz7 implements im6<xwd, a5e> {
    public final swd a;

    @jp7
    public dz7(swd swdVar) {
        this.a = swdVar;
    }

    @Override // defpackage.im6
    public a5e apply(xwd xwdVar) {
        return new a5e(this.a.getBleDevice(xwdVar.getBluetoothDevice().getAddress()), xwdVar.getRssi(), xwdVar.getTimestampNanos(), xwdVar.getScanCallbackType(), xwdVar.getScanRecord(), xwdVar.isConnectable());
    }
}
