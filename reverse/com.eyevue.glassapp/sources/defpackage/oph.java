package defpackage;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface oph {
    InetSocketAddress getLocalSocketAddress(jph jphVar);

    InetSocketAddress getRemoteSocketAddress(jph jphVar);

    uec onPreparePing(jph jphVar);

    void onWebsocketClose(jph jphVar, int i, String str, boolean z);

    void onWebsocketCloseInitiated(jph jphVar, int i, String str);

    void onWebsocketClosing(jph jphVar, int i, String str, boolean z);

    void onWebsocketError(jph jphVar, Exception exc);

    void onWebsocketHandshakeReceivedAsClient(jph jphVar, o12 o12Var, hke hkeVar) throws b18;

    ike onWebsocketHandshakeReceivedAsServer(jph jphVar, eg4 eg4Var, o12 o12Var) throws b18;

    void onWebsocketHandshakeSentAsClient(jph jphVar, o12 o12Var) throws b18;

    void onWebsocketMessage(jph jphVar, String str);

    void onWebsocketMessage(jph jphVar, ByteBuffer byteBuffer);

    void onWebsocketOpen(jph jphVar, m27 m27Var);

    void onWebsocketPing(jph jphVar, jj6 jj6Var);

    void onWebsocketPong(jph jphVar, jj6 jj6Var);

    void onWriteDemand(jph jphVar);
}
