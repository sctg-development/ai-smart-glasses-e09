package defpackage;

import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class yv3 implements qph {
    @Override // defpackage.qph
    public void close() {
    }

    @Override // defpackage.mph
    public /* bridge */ /* synthetic */ jph createWebSocket(kph kphVar, List list) {
        return createWebSocket(kphVar, (List<eg4>) list);
    }

    @Override // defpackage.qph
    public SocketChannel wrapChannel(SocketChannel socketChannel, SelectionKey selectionKey) {
        return socketChannel;
    }

    @Override // defpackage.mph
    public nph createWebSocket(kph kphVar, eg4 eg4Var) {
        return new nph(kphVar, eg4Var);
    }

    @Override // defpackage.qph, defpackage.mph
    public nph createWebSocket(kph kphVar, List<eg4> list) {
        return new nph(kphVar, list);
    }
}
