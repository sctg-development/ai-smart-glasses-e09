package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class h09 implements v0a {
    public final byte[] a;

    public h09(byte[] bArr) {
        this.a = (byte[]) r80.checkNotNull(bArr);
    }

    @Override // defpackage.v0a
    public byte[] executeKeyRequest(UUID uuid, o15.b bVar) {
        return this.a;
    }

    @Override // defpackage.v0a
    public byte[] executeProvisionRequest(UUID uuid, o15.h hVar) {
        throw new UnsupportedOperationException();
    }
}
