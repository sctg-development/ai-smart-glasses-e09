package okhttp3;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class Handshake$Companion$handshake$1 extends ah8 implements dm6<List<? extends Certificate>> {
    final /* synthetic */ List<Certificate> $peerCertificatesCopy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$Companion$handshake$1(List<? extends Certificate> list) {
        super(0);
        this.$peerCertificatesCopy = list;
    }

    @Override // defpackage.dm6
    @dza
    public final List<? extends Certificate> invoke() {
        return this.$peerCertificatesCopy;
    }
}
