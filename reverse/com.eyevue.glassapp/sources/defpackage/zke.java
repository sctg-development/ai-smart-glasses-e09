package defpackage;

import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public class zke implements gng {
    public static final zke a = new zke();

    private zke() {
    }

    public static zke getInstance() {
        return a;
    }

    @Override // defpackage.gng
    public fah applyToLocalView(@l1b fah fahVar, Timestamp timestamp) {
        return ale.valueOf(timestamp, fahVar);
    }

    @Override // defpackage.gng
    public fah applyToRemoteDocument(@l1b fah fahVar, fah fahVar2) {
        return fahVar2;
    }

    @Override // defpackage.gng
    @l1b
    public fah computeBaseValue(@l1b fah fahVar) {
        return null;
    }
}
