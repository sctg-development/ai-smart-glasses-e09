package androidx.media3.exoplayer.offline;

import android.util.SparseArray;
import defpackage.f4h;
import defpackage.gk1;
import defpackage.h1a;
import defpackage.j63;
import defpackage.je3;
import defpackage.r80;
import defpackage.uf4;
import defpackage.x8h;
import defpackage.xbe;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class b implements uf4 {
    public final gk1.d a;
    public final Executor b;
    public final SparseArray<xbe> c;

    @Deprecated
    public b(gk1.d dVar) {
        this(dVar, new j63());
    }

    private e createSegmentDownloader(DownloadRequest downloadRequest, int i) {
        xbe segmentDownloaderFactory = getSegmentDownloaderFactory(i, this.a);
        h1a h1aVarBuild = new h1a.c().setUri(downloadRequest.b).setStreamKeys(downloadRequest.d).setCustomCacheKey(downloadRequest.f).build();
        DownloadRequest.TimeRange timeRange = downloadRequest.F;
        if (timeRange != null) {
            segmentDownloaderFactory.setStartPositionUs(timeRange.a).setDurationUs(downloadRequest.F.b);
        }
        return segmentDownloaderFactory.setExecutor(this.b).create(h1aVarBuild);
    }

    private static xbe createSegmentDownloaderFactory(Class<? extends xbe> cls, gk1.d dVar) {
        try {
            return cls.getConstructor(gk1.d.class).newInstance(dVar);
        } catch (Exception e) {
            throw new IllegalStateException("Downloader factory missing", e);
        }
    }

    private xbe getSegmentDownloaderFactory(int i, gk1.d dVar) {
        if (x8h.contains(this.c, i)) {
            return this.c.get(i);
        }
        try {
            return loadSegmentDownloaderFactory(i, dVar);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Module missing for content type " + i, e);
        }
    }

    private xbe loadSegmentDownloaderFactory(int i, gk1.d dVar) throws ClassNotFoundException {
        xbe xbeVarCreateSegmentDownloaderFactory;
        if (i == 0) {
            xbeVarCreateSegmentDownloaderFactory = createSegmentDownloaderFactory(je3.b.class.asSubclass(xbe.class), dVar);
        } else if (i == 1) {
            xbeVarCreateSegmentDownloaderFactory = createSegmentDownloaderFactory(Class.forName("androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader$Factory").asSubclass(xbe.class), dVar);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unsupported type: " + i);
            }
            xbeVarCreateSegmentDownloaderFactory = createSegmentDownloaderFactory(Class.forName("androidx.media3.exoplayer.hls.offline.HlsDownloader$Factory").asSubclass(xbe.class), dVar);
        }
        this.c.put(i, xbeVarCreateSegmentDownloaderFactory);
        return xbeVarCreateSegmentDownloaderFactory;
    }

    @Override // defpackage.uf4
    public e createDownloader(DownloadRequest downloadRequest) {
        int iInferContentTypeForUriAndMimeType = x8h.inferContentTypeForUriAndMimeType(downloadRequest.b, downloadRequest.c);
        if (iInferContentTypeForUriAndMimeType == 0 || iInferContentTypeForUriAndMimeType == 1 || iInferContentTypeForUriAndMimeType == 2) {
            return createSegmentDownloader(downloadRequest, iInferContentTypeForUriAndMimeType);
        }
        if (iInferContentTypeForUriAndMimeType == 4) {
            DownloadRequest.ByteRange byteRange = downloadRequest.C;
            return new f(new h1a.c().setUri(downloadRequest.b).setCustomCacheKey(downloadRequest.f).build(), this.a, this.b, byteRange != null ? byteRange.a : 0L, byteRange != null ? byteRange.b : -1L);
        }
        throw new IllegalArgumentException("Unsupported type: " + iInferContentTypeForUriAndMimeType);
    }

    public b(gk1.d dVar, Executor executor) {
        this.a = (gk1.d) r80.checkNotNull(dVar);
        this.b = (Executor) r80.checkNotNull(executor);
        this.c = new SparseArray<>();
    }
}
