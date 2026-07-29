package defpackage;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface qph extends mph {
    void close();

    @Override // defpackage.mph
    nph createWebSocket(kph kphVar, eg4 eg4Var);

    @Override // defpackage.mph
    nph createWebSocket(kph kphVar, List<eg4> list);

    ByteChannel wrapChannel(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException;
}
