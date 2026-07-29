package defpackage;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class r6h<Data> implements jga<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final jga<yu6, Data> a;

    public static class a implements kga<Uri, InputStream> {
        @Override // defpackage.kga
        @kya
        public jga<Uri, InputStream> build(dma dmaVar) {
            return new r6h(dmaVar.build(yu6.class, InputStream.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public r6h(jga<yu6, Data> jgaVar) {
        this.a = jgaVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        return this.a.buildLoadData(new yu6(uri.toString()), i, i2, oqbVar);
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return b.contains(uri.getScheme());
    }
}
