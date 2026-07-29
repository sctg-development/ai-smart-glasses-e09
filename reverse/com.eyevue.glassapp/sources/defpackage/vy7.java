package defpackage;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public interface vy7 {
    SocketAddress getListenSocketAddress();

    List<? extends SocketAddress> getListenSocketAddresses();

    @i1b
    ey7<kx7.l> getListenSocketStats();

    @i1b
    List<ey7<kx7.l>> getListenSocketStatsList();

    void shutdown();

    void start(nke nkeVar) throws IOException;
}
