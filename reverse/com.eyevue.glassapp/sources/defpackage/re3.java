package defpackage;

import android.net.Uri;
import androidx.media3.common.a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class re3 {
    private re3() {
    }

    public static qg3 buildDataSpec(gld gldVar, String str, v6d v6dVar, int i, Map<String, String> map) {
        return new qg3.b().setUri(v6dVar.resolveUri(str)).setPosition(v6dVar.a).setLength(v6dVar.b).setKey(resolveCacheKey(gldVar, v6dVar)).setFlags(i).setHttpRequestHeaders(map).build();
    }

    @l1b
    private static gld getFirstRepresentation(w6c w6cVar, int i) {
        int adaptationSetIndex = w6cVar.getAdaptationSetIndex(i);
        if (adaptationSetIndex == -1) {
            return null;
        }
        List<gld> list = w6cVar.c.get(adaptationSetIndex).c;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @l1b
    public static ex1 loadChunkIndex(hg3 hg3Var, int i, gld gldVar, int i2) throws IOException {
        if (gldVar.getInitializationUri() == null) {
            return null;
        }
        cx1 cx1VarNewChunkExtractor = newChunkExtractor(i, gldVar.c);
        try {
            loadInitializationData(cx1VarNewChunkExtractor, hg3Var, gldVar, i2, true);
            return cx1VarNewChunkExtractor.getChunkIndex();
        } finally {
            cx1VarNewChunkExtractor.release();
        }
    }

    @l1b
    public static a loadFormatWithDrmInitData(hg3 hg3Var, w6c w6cVar) throws IOException {
        int i = 2;
        gld firstRepresentation = getFirstRepresentation(w6cVar, 2);
        if (firstRepresentation == null) {
            i = 1;
            firstRepresentation = getFirstRepresentation(w6cVar, 1);
            if (firstRepresentation == null) {
                return null;
            }
        }
        a aVar = firstRepresentation.c;
        a aVarLoadSampleFormat = loadSampleFormat(hg3Var, i, firstRepresentation);
        return aVarLoadSampleFormat == null ? aVar : aVarLoadSampleFormat.withManifestFormatInfo(aVar);
    }

    private static void loadInitializationData(cx1 cx1Var, hg3 hg3Var, gld gldVar, int i, boolean z) throws IOException {
        v6d v6dVar = (v6d) r80.checkNotNull(gldVar.getInitializationUri());
        if (z) {
            v6d indexUri = gldVar.getIndexUri();
            if (indexUri == null) {
                return;
            }
            v6d v6dVarAttemptMerge = v6dVar.attemptMerge(indexUri, gldVar.d.get(i).a);
            if (v6dVarAttemptMerge == null) {
                loadInitializationData(hg3Var, gldVar, i, cx1Var, v6dVar);
                v6dVar = indexUri;
            } else {
                v6dVar = v6dVarAttemptMerge;
            }
        }
        loadInitializationData(hg3Var, gldVar, i, cx1Var, v6dVar);
    }

    public static ke3 loadManifest(hg3 hg3Var, Uri uri) throws IOException {
        return (ke3) f1c.load(hg3Var, new le3(), uri, 4);
    }

    @l1b
    public static a loadSampleFormat(hg3 hg3Var, int i, gld gldVar, int i2) throws IOException {
        if (gldVar.getInitializationUri() == null) {
            return null;
        }
        cx1 cx1VarNewChunkExtractor = newChunkExtractor(i, gldVar.c);
        try {
            loadInitializationData(cx1VarNewChunkExtractor, hg3Var, gldVar, i2, false);
            return ((a[]) r80.checkStateNotNull(cx1VarNewChunkExtractor.getSampleFormats()))[0];
        } finally {
            cx1VarNewChunkExtractor.release();
        }
    }

    private static cx1 newChunkExtractor(int i, a aVar) {
        String str = aVar.n;
        return new ng1((str == null || !(str.startsWith(hfa.h) || str.startsWith(hfa.J))) ? new aj6(xpf.a.a, 32) : new uq9(xpf.a.a, 2), i, aVar);
    }

    public static String resolveCacheKey(gld gldVar, v6d v6dVar) {
        String cacheKey = gldVar.getCacheKey();
        return cacheKey != null ? cacheKey : v6dVar.resolveUri(gldVar.d.get(0).a).toString();
    }

    public static void loadInitializationData(cx1 cx1Var, hg3 hg3Var, gld gldVar, boolean z) throws IOException {
        loadInitializationData(cx1Var, hg3Var, gldVar, 0, z);
    }

    @l1b
    public static ex1 loadChunkIndex(hg3 hg3Var, int i, gld gldVar) throws IOException {
        return loadChunkIndex(hg3Var, i, gldVar, 0);
    }

    private static void loadInitializationData(hg3 hg3Var, gld gldVar, int i, cx1 cx1Var, v6d v6dVar) throws IOException {
        new vo7(hg3Var, buildDataSpec(gldVar, gldVar.d.get(i).a, v6dVar, 0, uk7.of()), gldVar.c, 0, null, cx1Var).load();
    }

    @l1b
    public static a loadSampleFormat(hg3 hg3Var, int i, gld gldVar) throws IOException {
        return loadSampleFormat(hg3Var, i, gldVar, 0);
    }

    @Deprecated
    public static qg3 buildDataSpec(gld gldVar, String str, v6d v6dVar, int i) {
        return buildDataSpec(gldVar, str, v6dVar, i, uk7.of());
    }

    @Deprecated
    public static qg3 buildDataSpec(gld gldVar, v6d v6dVar, int i) {
        return buildDataSpec(gldVar, gldVar.d.get(0).a, v6dVar, i, uk7.of());
    }
}
