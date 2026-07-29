package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class bkb {

    @nkh
    public static final List<nzc> a = Collections.unmodifiableList(Arrays.asList(nzc.HTTP_2));

    @nkh
    public static String a(String str) {
        return (str.startsWith("[") && str.endsWith("]")) ? str.substring(1, str.length() - 1) : str;
    }

    public static SSLSocket upgrade(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i, ns2 ns2Var) throws IOException {
        bqc.checkNotNull(sSLSocketFactory, "sslSocketFactory");
        bqc.checkNotNull(socket, "socket");
        bqc.checkNotNull(ns2Var, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i, true);
        ns2Var.apply(sSLSocket, false);
        String strNegotiate = hjb.get().negotiate(sSLSocket, str, ns2Var.supportsTlsExtensions() ? a : null);
        List<nzc> list = a;
        bqc.checkState(list.contains(nzc.get(strNegotiate)), "Only " + list + " are supported, but negotiated protocol is %s", strNegotiate);
        if (hostnameVerifier == null) {
            hostnameVerifier = bjb.a;
        }
        if (hostnameVerifier.verify(a(str), sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: " + str);
    }
}
