package defpackage;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dx4 implements oj4 {
    public final oj4.a f;

    public dx4(oj4.a aVar) {
        this.f = (oj4.a) r80.checkNotNull(aVar);
    }

    @Override // defpackage.oj4
    public void acquire(@l1b vj4.a aVar) {
    }

    @Override // defpackage.oj4
    @l1b
    public v83 getCryptoConfig() {
        return null;
    }

    @Override // defpackage.oj4
    @l1b
    public oj4.a getError() {
        return this.f;
    }

    @Override // defpackage.oj4
    @l1b
    public byte[] getOfflineLicenseKeySetId() {
        return null;
    }

    @Override // defpackage.oj4
    public final UUID getSchemeUuid() {
        return ij1.k2;
    }

    @Override // defpackage.oj4
    public int getState() {
        return 1;
    }

    @Override // defpackage.oj4
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // defpackage.oj4
    @l1b
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override // defpackage.oj4
    public void release(@l1b vj4.a aVar) {
    }

    @Override // defpackage.oj4
    public boolean requiresSecureDecoder(String str) {
        return false;
    }
}
