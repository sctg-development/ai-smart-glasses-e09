package defpackage;

import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class p6h implements jga<URL, InputStream> {
    public final jga<yu6, InputStream> a;

    public static class a implements kga<URL, InputStream> {
        @Override // defpackage.kga
        @kya
        public jga<URL, InputStream> build(dma dmaVar) {
            return new p6h(dmaVar.build(yu6.class, InputStream.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public p6h(jga<yu6, InputStream> jgaVar) {
        this.a = jgaVar;
    }

    @Override // defpackage.jga
    public jga.a<InputStream> buildLoadData(@kya URL url, int i, int i2, @kya oqb oqbVar) {
        return this.a.buildLoadData(new yu6(url), i, i2, oqbVar);
    }

    @Override // defpackage.jga
    public boolean handles(@kya URL url) {
        return true;
    }
}
