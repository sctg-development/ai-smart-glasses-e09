package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class jdi implements ndi {
    public final ByteBuffer a;
    public final ti7 b;

    public jdi(ByteBuffer byteBuffer, int i) {
        this.a = byteBuffer;
        hbi hbiVar = new hbi();
        hbiVar.b(2);
        hbiVar.a(i);
        this.b = hbiVar.c();
    }

    public final ByteBuffer zza() {
        return this.a;
    }

    @Override // defpackage.ndi
    public final ti7 zzb() {
        return this.b;
    }

    @Override // defpackage.ndi
    public final void zzc() {
    }
}
