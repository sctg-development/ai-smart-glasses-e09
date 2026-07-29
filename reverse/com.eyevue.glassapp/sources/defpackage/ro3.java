package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ro3 implements hg3 {
    public static final String m = "DefaultDataSource";
    public static final String n = "asset";
    public static final String o = "content";
    public static final String p = "rtmp";
    public static final String q = "udp";
    public static final String r = "data";
    public static final String s = "rawresource";
    public static final String t = "android.resource";
    public final Context b;
    public final List<zmg> c;
    public final hg3 d;

    @l1b
    public hg3 e;

    @l1b
    public hg3 f;

    @l1b
    public hg3 g;

    @l1b
    public hg3 h;

    @l1b
    public hg3 i;

    @l1b
    public hg3 j;

    @l1b
    public hg3 k;

    @l1b
    public hg3 l;

    public static final class a implements hg3.a {
        public final Context a;
        public final hg3.a b;

        @l1b
        public zmg c;

        public a(Context context) {
            this(context, new iq3.b());
        }

        @vn1
        @f4h
        public a setTransferListener(@l1b zmg zmgVar) {
            this.c = zmgVar;
            return this;
        }

        public a(Context context, hg3.a aVar) {
            this.a = context.getApplicationContext();
            this.b = (hg3.a) r80.checkNotNull(aVar);
        }

        @Override // hg3.a
        @f4h
        public ro3 createDataSource() {
            ro3 ro3Var = new ro3(this.a, this.b.createDataSource());
            zmg zmgVar = this.c;
            if (zmgVar != null) {
                ro3Var.addTransferListener(zmgVar);
            }
            return ro3Var;
        }
    }

    @f4h
    public ro3(Context context, boolean z) {
        this(context, null, 8000, 8000, z);
    }

    private void addListenersToDataSource(hg3 hg3Var) {
        for (int i = 0; i < this.c.size(); i++) {
            hg3Var.addTransferListener(this.c.get(i));
        }
    }

    private hg3 getAssetDataSource() {
        if (this.f == null) {
            s80 s80Var = new s80(this.b);
            this.f = s80Var;
            addListenersToDataSource(s80Var);
        }
        return this.f;
    }

    private hg3 getContentDataSource() {
        if (this.g == null) {
            jv2 jv2Var = new jv2(this.b);
            this.g = jv2Var;
            addListenersToDataSource(jv2Var);
        }
        return this.g;
    }

    private hg3 getDataSchemeDataSource() {
        if (this.j == null) {
            fg3 fg3Var = new fg3();
            this.j = fg3Var;
            addListenersToDataSource(fg3Var);
        }
        return this.j;
    }

    private hg3 getFileDataSource() {
        if (this.e == null) {
            qh5 qh5Var = new qh5();
            this.e = qh5Var;
            addListenersToDataSource(qh5Var);
        }
        return this.e;
    }

    private hg3 getRawResourceDataSource() {
        if (this.k == null) {
            j7d j7dVar = new j7d(this.b);
            this.k = j7dVar;
            addListenersToDataSource(j7dVar);
        }
        return this.k;
    }

    private hg3 getRtmpDataSource() {
        if (this.h == null) {
            try {
                hg3 hg3Var = (hg3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.h = hg3Var;
                addListenersToDataSource(hg3Var);
            } catch (ClassNotFoundException unused) {
                q49.w(m, "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.h == null) {
                this.h = this.d;
            }
        }
        return this.h;
    }

    private hg3 getUdpDataSource() {
        if (this.i == null) {
            mzg mzgVar = new mzg();
            this.i = mzgVar;
            addListenersToDataSource(mzgVar);
        }
        return this.i;
    }

    private void maybeAddListenerToDataSource(@l1b hg3 hg3Var, zmg zmgVar) {
        if (hg3Var != null) {
            hg3Var.addTransferListener(zmgVar);
        }
    }

    @Override // defpackage.hg3
    @f4h
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.d.addTransferListener(zmgVar);
        this.c.add(zmgVar);
        maybeAddListenerToDataSource(this.e, zmgVar);
        maybeAddListenerToDataSource(this.f, zmgVar);
        maybeAddListenerToDataSource(this.g, zmgVar);
        maybeAddListenerToDataSource(this.h, zmgVar);
        maybeAddListenerToDataSource(this.i, zmgVar);
        maybeAddListenerToDataSource(this.j, zmgVar);
        maybeAddListenerToDataSource(this.k, zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public void close() throws IOException {
        hg3 hg3Var = this.l;
        if (hg3Var != null) {
            try {
                hg3Var.close();
            } finally {
                this.l = null;
            }
        }
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public Map<String, List<String>> getResponseHeaders() {
        hg3 hg3Var = this.l;
        return hg3Var == null ? Collections.emptyMap() : hg3Var.getResponseHeaders();
    }

    @Override // defpackage.hg3
    @l1b
    @f4h
    public Uri getUri() {
        hg3 hg3Var = this.l;
        if (hg3Var == null) {
            return null;
        }
        return hg3Var.getUri();
    }

    @Override // defpackage.hg3, defpackage.ka7
    @f4h
    public long open(qg3 qg3Var) throws IOException {
        r80.checkState(this.l == null);
        String scheme = qg3Var.a.getScheme();
        if (x8h.isLocalFileUri(qg3Var.a)) {
            String path = qg3Var.a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.l = getFileDataSource();
            } else {
                this.l = getAssetDataSource();
            }
        } else if (n.equals(scheme)) {
            this.l = getAssetDataSource();
        } else if ("content".equals(scheme)) {
            this.l = getContentDataSource();
        } else if (p.equals(scheme)) {
            this.l = getRtmpDataSource();
        } else if (q.equals(scheme)) {
            this.l = getUdpDataSource();
        } else if ("data".equals(scheme)) {
            this.l = getDataSchemeDataSource();
        } else if ("rawresource".equals(scheme) || t.equals(scheme)) {
            this.l = getRawResourceDataSource();
        } else {
            this.l = this.d;
        }
        return this.l.open(qg3Var);
    }

    @Override // defpackage.eg3, defpackage.ka7
    @f4h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return ((hg3) r80.checkNotNull(this.l)).read(bArr, i, i2);
    }

    @f4h
    public ro3(Context context, @l1b String str, boolean z) {
        this(context, str, 8000, 8000, z);
    }

    @f4h
    public ro3(Context context, @l1b String str, int i, int i2, boolean z) {
        this(context, new iq3.b().setUserAgent(str).setConnectTimeoutMs(i).setReadTimeoutMs(i2).setAllowCrossProtocolRedirects(z).createDataSource());
    }

    @f4h
    public ro3(Context context, hg3 hg3Var) {
        this.b = context.getApplicationContext();
        this.d = (hg3) r80.checkNotNull(hg3Var);
        this.c = new ArrayList();
    }
}
