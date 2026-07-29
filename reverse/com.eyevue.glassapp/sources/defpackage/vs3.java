package defpackage;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;

/* JADX INFO: loaded from: classes7.dex */
public class vs3 implements qph {
    public SSLContext a;
    public ExecutorService b;

    public vs3(SSLContext sSLContext) {
        this(sSLContext, Executors.newSingleThreadScheduledExecutor());
    }

    @Override // defpackage.qph
    public void close() {
        this.b.shutdown();
    }

    @Override // defpackage.qph
    public ByteChannel wrapChannel(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
        SSLEngine sSLEngineCreateSSLEngine = this.a.createSSLEngine();
        ArrayList arrayList = new ArrayList(Arrays.asList(sSLEngineCreateSSLEngine.getEnabledCipherSuites()));
        arrayList.remove("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        sSLEngineCreateSSLEngine.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
        sSLEngineCreateSSLEngine.setUseClientMode(false);
        return new w1e(socketChannel, sSLEngineCreateSSLEngine, this.b, selectionKey);
    }

    public vs3(SSLContext sSLContext, ExecutorService executorService) {
        if (sSLContext == null || executorService == null) {
            throw new IllegalArgumentException();
        }
        this.a = sSLContext;
        this.b = executorService;
    }

    @Override // defpackage.mph
    public /* bridge */ /* synthetic */ jph createWebSocket(kph kphVar, List list) {
        return createWebSocket(kphVar, (List<eg4>) list);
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
