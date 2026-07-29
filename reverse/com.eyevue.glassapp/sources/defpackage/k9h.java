package defpackage;

import com.squareup.okhttp.CipherSuite;
import com.squareup.okhttp.ConnectionSpec;
import com.squareup.okhttp.TlsVersion;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class k9h {
    public static final Logger a = Logger.getLogger(k9h.class.getName());
    public static final float b = 0.5f;
    public static final int c = 65535;
    public static final int d = 0;

    private k9h() {
    }

    public static ns2 a(ConnectionSpec connectionSpec) {
        bqc.checkArgument(connectionSpec.isTls(), "plaintext ConnectionSpec is not accepted");
        List listTlsVersions = connectionSpec.tlsVersions();
        int size = listTlsVersions.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = ((TlsVersion) listTlsVersions.get(i)).javaName();
        }
        List listCipherSuites = connectionSpec.cipherSuites();
        int size2 = listCipherSuites.size();
        kx1[] kx1VarArr = new kx1[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            kx1VarArr[i2] = kx1.valueOf(((CipherSuite) listCipherSuites.get(i2)).name());
        }
        return new ns2.b(connectionSpec.isTls()).supportsTlsExtensions(connectionSpec.supportsTlsExtensions()).tlsVersions(strArr).cipherSuites(kx1VarArr).build();
    }

    public static kx7.k b(Socket socket) {
        kx7.k.a aVar = new kx7.k.a();
        try {
            aVar.setSocketOptionLingerSeconds(Integer.valueOf(socket.getSoLinger()));
        } catch (SocketException e) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e);
            aVar.addOption("SO_LINGER", "channelz_internal_error");
        }
        try {
            aVar.setSocketOptionTimeoutMillis(Integer.valueOf(socket.getSoTimeout()));
        } catch (Exception e2) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e2);
            aVar.addOption("SO_TIMEOUT", "channelz_internal_error");
        }
        try {
            aVar.addOption("TCP_NODELAY", socket.getTcpNoDelay());
        } catch (SocketException e3) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e3);
            aVar.addOption("TCP_NODELAY", "channelz_internal_error");
        }
        try {
            aVar.addOption("SO_REUSEADDR", socket.getReuseAddress());
        } catch (SocketException e4) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e4);
            aVar.addOption("SO_REUSEADDR", "channelz_internal_error");
        }
        try {
            aVar.addOption("SO_SNDBUF", socket.getSendBufferSize());
        } catch (SocketException e5) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e5);
            aVar.addOption("SO_SNDBUF", "channelz_internal_error");
        }
        try {
            aVar.addOption("SO_RECVBUF", socket.getReceiveBufferSize());
        } catch (SocketException e6) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e6);
            aVar.addOption("SO_RECVBUF", "channelz_internal_error");
        }
        try {
            aVar.addOption("SO_KEEPALIVE", socket.getKeepAlive());
        } catch (SocketException e7) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e7);
            aVar.addOption("SO_KEEPALIVE", "channelz_internal_error");
        }
        try {
            aVar.addOption("SO_OOBINLINE", socket.getOOBInline());
        } catch (SocketException e8) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e8);
            aVar.addOption("SO_OOBINLINE", "channelz_internal_error");
        }
        try {
            aVar.addOption("IP_TOS", socket.getTrafficClass());
        } catch (SocketException e9) {
            a.log(Level.SEVERE, "Exception caught while reading socket option", (Throwable) e9);
            aVar.addOption("IP_TOS", "channelz_internal_error");
        }
        return aVar.build();
    }

    public static bda convertHeaders(List<w57> list) {
        return my7.newMetadata(convertHeadersToArray(list));
    }

    @aw1
    private static byte[][] convertHeadersToArray(List<w57> list) {
        byte[][] bArr = new byte[list.size() * 2][];
        int i = 0;
        for (w57 w57Var : list) {
            int i2 = i + 1;
            bArr[i] = w57Var.a.toByteArray();
            i += 2;
            bArr[i2] = w57Var.b.toByteArray();
        }
        return pqg.toRawSerializedHeaders(bArr);
    }

    public static bda convertTrailers(List<w57> list) {
        return my7.newMetadata(convertHeadersToArray(list));
    }
}
