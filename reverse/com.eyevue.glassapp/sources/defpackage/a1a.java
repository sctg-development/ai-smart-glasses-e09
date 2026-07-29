package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaDataSource;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class a1a {
    public static final String A = "MediaExtractorCompat";
    public static final int w = 0;
    public static final int x = 1;
    public static final int y = 2;
    public static final long z = 10000;
    public final u85 a;
    public final hg3.a b;
    public final jnc c;
    public final gn d;
    public final ArrayList<d> e;
    public final SparseArray<c> f;
    public final e g;
    public final te6 h;
    public final ak3 i;
    public final ak3 j;
    public final Set<Integer> k;
    public boolean l;
    public long m;

    @l1b
    public p85 n;

    @l1b
    public q85 o;

    @l1b
    public hg3 p;

    @l1b
    public nbe q;

    @l1b
    public lbe r;
    public boolean s;
    public int t;

    @l1b
    public Map<String, String> u;

    @l1b
    public LogSessionId v;

    public final class b implements r85 {
        private b() {
        }

        @Override // defpackage.r85
        public void endTracks() {
            a1a.this.s = true;
        }

        @Override // defpackage.r85
        public void seekMap(lbe lbeVar) {
            a1a.this.r = lbeVar;
        }

        @Override // defpackage.r85
        public rgg track(int i, int i2) {
            c cVar = (c) a1a.this.f.get(i);
            if (cVar != null) {
                return cVar;
            }
            if (a1a.this.s) {
                return new b74();
            }
            a1a a1aVar = a1a.this;
            c cVar2 = a1aVar.new c(a1aVar.d, i);
            a1a.this.f.put(i, cVar2);
            return cVar2;
        }
    }

    public final class c extends x2e {
        public final int M;
        public long N;
        public int O;
        public int P;

        public c(gn gnVar, int i) {
            super(gnVar, null, null);
            this.M = i;
            this.N = ij1.b;
            this.O = -1;
            this.P = -1;
        }

        private void queueSampleMetadata(long j, int i) {
            int i2 = ((1073741824 & i) != 0 ? 2 : 0) | ((i & 1) != 0 ? 1 : 0);
            if (this.P != -1) {
                a1a.this.g.addLast(j, i2, this.P);
            }
            a1a.this.g.addLast(j, i2, this.O);
        }

        @Override // defpackage.rgg
        public void durationUs(long j) {
            this.N = j;
            super.durationUs(j);
        }

        @Override // defpackage.x2e
        public androidx.media3.common.a getAdjustedUpstreamFormat(androidx.media3.common.a aVar) {
            if (getUpstreamFormat() == null) {
                a1a.this.onSampleQueueFormatInitialized(this, aVar);
            }
            return super.getAdjustedUpstreamFormat(aVar);
        }

        @Override // defpackage.x2e, defpackage.rgg
        public void sampleMetadata(long j, int i, int i2, int i3, @l1b rgg.a aVar) {
            int i4 = i & (-536870913);
            r80.checkState(this.O != -1);
            int writeIndex = getWriteIndex();
            super.sampleMetadata(j, i4, i2, i3, aVar);
            if (getWriteIndex() == writeIndex + 1) {
                queueSampleMetadata(j, i4);
            }
        }

        public void setCompatibilityTrackIndex(int i) {
            this.P = i;
        }

        public void setMainTrackIndex(int i) {
            this.O = i;
        }

        public String toString() {
            return String.format("trackId: %s, mainTrackIndex: %s, compatibilityTrackIndex: %s", Integer.valueOf(this.M), Integer.valueOf(this.O), Integer.valueOf(this.P));
        }
    }

    public static final class d {
        public final c a;
        public final boolean b;

        @l1b
        public final String c;

        /* JADX INFO: Access modifiers changed from: private */
        public androidx.media3.common.a getFormat(te6 te6Var, ak3 ak3Var) {
            te6Var.clear();
            this.a.read(te6Var, ak3Var, 2, false);
            androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(te6Var.b);
            te6Var.clear();
            return aVar;
        }

        public MediaFormat createDownstreamMediaFormat(te6 te6Var, ak3 ak3Var) {
            androidx.media3.common.a format = getFormat(te6Var, ak3Var);
            MediaFormat mediaFormatCreateMediaFormatFromFormat = e1a.createMediaFormatFromFormat(format);
            if (this.c != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    mediaFormatCreateMediaFormatFromFormat.removeKey("codecs-string");
                }
                mediaFormatCreateMediaFormatFromFormat.setString("mime", this.c);
            }
            Pair<Integer, Integer> codecProfileAndLevel = m42.getCodecProfileAndLevel(format);
            if (codecProfileAndLevel != null) {
                mediaFormatCreateMediaFormatFromFormat.setInteger(Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
                mediaFormatCreateMediaFormatFromFormat.setInteger(FirebaseAnalytics.d.t, ((Integer) codecProfileAndLevel.second).intValue());
            }
            return mediaFormatCreateMediaFormatFromFormat;
        }

        public void discardFrontSample() {
            this.a.skip(1);
            this.a.discardToRead();
        }

        public int getIdOfBackingTrack() {
            return this.a.M;
        }

        public String toString() {
            return String.format("MediaExtractorSampleQueue: %s, isCompatibilityTrack: %s, compatibilityTrackMimeType: %s", this.a, Boolean.valueOf(this.b), this.c);
        }

        private d(c cVar, boolean z, @l1b String str) {
            this.a = cVar;
            this.b = z;
            this.c = str;
        }
    }

    public static final class e {
        public final ArrayDeque<a> a = new ArrayDeque<>();
        public final ArrayDeque<a> b = new ArrayDeque<>();

        public static final class a {
            public int a;
            public long b;
            public int c;

            public a(long j, int i, int i2) {
                set(j, i, i2);
            }

            public void set(long j, int i, int i2) {
                this.b = j;
                this.a = i;
                this.c = i2;
            }
        }

        private a obtainSampleMetadata(long j, int i, int i2) {
            a aVar = this.a.isEmpty() ? new a(j, i, i2) : this.a.pop();
            aVar.set(j, i, i2);
            return aVar;
        }

        public void addLast(long j, int i, int i2) {
            this.b.addLast(obtainSampleMetadata(j, i, i2));
        }

        public void clear() {
            Iterator<a> it = this.b.iterator();
            while (it.hasNext()) {
                this.a.push(it.next());
            }
            this.b.clear();
        }

        public boolean isEmpty() {
            return this.b.isEmpty();
        }

        @l1b
        public a peekFirst() {
            return this.b.peekFirst();
        }

        public a removeFirst() {
            a aVarRemoveFirst = this.b.removeFirst();
            this.a.push(aVarRemoveFirst);
            return aVarRemoveFirst;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public a1a(Context context) {
        this(new qp3(), new ro3.a(context));
    }

    @tu4(expression = {"sampleMetadataQueue.peekFirst()"}, result = true)
    private boolean advanceToSampleOrEndOfInput() {
        try {
            maybeResolvePendingSeek();
            boolean z2 = false;
            while (true) {
                if (this.g.isEmpty()) {
                    if (z2) {
                        return false;
                    }
                    try {
                        int i = ((p85) r80.checkNotNull(this.n)).read((q85) r80.checkNotNull(this.o), this.c);
                        if (i == -1) {
                            z2 = true;
                        } else if (i == 1) {
                            this.o = reopenCurrentDataSource(this.c.a);
                        }
                    } catch (Exception | OutOfMemoryError e2) {
                        q49.w(A, "Treating exception as the end of input.", e2);
                    }
                } else {
                    if (this.k.contains(Integer.valueOf(((e.a) r80.checkNotNull(this.g.peekFirst())).c))) {
                        return true;
                    }
                    skipOneSample();
                }
            }
        } catch (IOException e3) {
            q49.w(A, "Treating exception as the end of input.", e3);
            return false;
        }
    }

    private qg3 buildDataSpec(Uri uri, long j) {
        qg3.b flags = new qg3.b().setUri(uri).setPosition(j).setFlags(6);
        Map<String, String> map = this.u;
        if (map != null) {
            flags.setHttpRequestHeaders(map);
        }
        return flags.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$selectExtractor$0(p85 p85Var) {
        return p85Var.getUnderlyingImplementation().getClass().getSimpleName();
    }

    private void maybeResolvePendingSeek() throws IOException {
        nbe nbeVar = this.q;
        if (nbeVar == null) {
            return;
        }
        nbe nbeVar2 = (nbe) r80.checkNotNull(nbeVar);
        ((p85) r80.checkNotNull(this.n)).seek(nbeVar2.b, nbeVar2.a);
        this.o = reopenCurrentDataSource(nbeVar2.b);
        this.q = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void onSampleQueueFormatInitialized(c cVar, androidx.media3.common.a aVar) {
        boolean z2 = true;
        this.t++;
        cVar.setMainTrackIndex(this.e.size());
        Object[] objArr = 0;
        this.e.add(new d(cVar, false, null));
        String alternativeCodecMimeType = n0a.getAlternativeCodecMimeType(aVar);
        if (alternativeCodecMimeType != null) {
            cVar.setCompatibilityTrackIndex(this.e.size());
            this.e.add(new d(cVar, z2, alternativeCodecMimeType));
        }
    }

    private void peekNextSelectedTrackSample(ak3 ak3Var) {
        c cVar = this.e.get(((e.a) r80.checkNotNull(this.g.peekFirst())).c).a;
        int i = cVar.read(this.h, ak3Var, 1, false);
        if (i == -5) {
            i = cVar.read(this.h, ak3Var, 1, false);
        }
        this.h.clear();
        r80.checkState(i == -4);
    }

    private void populatePlatformCryptoInfoParameters(MediaCodec.CryptoInfo cryptoInfo) {
        MediaCodec.CryptoInfo frameworkCryptoInfo = ((x83) r80.checkNotNull(this.j.c)).getFrameworkCryptoInfo();
        cryptoInfo.numSubSamples = frameworkCryptoInfo.numSubSamples;
        cryptoInfo.numBytesOfClearData = frameworkCryptoInfo.numBytesOfClearData;
        cryptoInfo.numBytesOfEncryptedData = frameworkCryptoInfo.numBytesOfEncryptedData;
        cryptoInfo.key = frameworkCryptoInfo.key;
        cryptoInfo.iv = frameworkCryptoInfo.iv;
        cryptoInfo.mode = frameworkCryptoInfo.mode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void prepareDataSource(hg3 hg3Var, qg3 qg3Var) throws IOException {
        int i;
        r80.checkState(!this.l);
        this.l = true;
        this.m = qg3Var.g;
        this.p = hg3Var;
        q85 np3Var = new np3(this.p, 0L, hg3Var.open(qg3Var));
        p85 p85VarSelectExtractor = selectExtractor(np3Var);
        Throwable e2 = null;
        p85VarSelectExtractor.init(new b());
        boolean z2 = true;
        while (z2) {
            try {
                i = p85VarSelectExtractor.read(np3Var, this.c);
            } catch (Exception | OutOfMemoryError e3) {
                e2 = e3;
                i = -1;
            }
            boolean z3 = !this.s || this.t < this.f.size() || this.r == null;
            if (e2 != null || (z3 && i == -1)) {
                release();
                throw b1c.createForMalformedContainer(e2 != null ? "Exception encountered while parsing input media." : "Reached end of input before preparation completed.", e2);
            }
            if (i == 1) {
                np3Var = reopenCurrentDataSource(this.c.a);
            }
            z2 = z3;
        }
        this.o = np3Var;
        this.n = p85VarSelectExtractor;
    }

    private q85 reopenCurrentDataSource(long j) throws IOException {
        hg3 hg3Var = (hg3) r80.checkNotNull(this.p);
        Uri uri = (Uri) r80.checkNotNull(hg3Var.getUri());
        pg3.closeQuietly(hg3Var);
        long jOpen = hg3Var.open(buildDataSpec(uri, this.m + j));
        if (jOpen != -1) {
            jOpen += j;
        }
        return new np3(hg3Var, j, jOpen);
    }

    private p85 selectExtractor(q85 q85Var) throws IOException {
        p85 p85Var;
        p85[] p85VarArrCreateExtractors = this.a.createExtractors();
        int length = p85VarArrCreateExtractors.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                p85Var = null;
                break;
            }
            p85Var = p85VarArrCreateExtractors[i];
            try {
                if (p85Var.sniff(q85Var)) {
                    q85Var.resetPeekPosition();
                    break;
                }
            } catch (EOFException unused) {
            } catch (Throwable th) {
                q85Var.resetPeekPosition();
                throw th;
            }
            q85Var.resetPeekPosition();
            i++;
        }
        if (p85Var != null) {
            return p85Var;
        }
        throw new q3h("None of the available extractors (" + g78.on(", ").join(dy8.transform(qk7.copyOf(p85VarArrCreateExtractors), new bn6() { // from class: z0a
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return a1a.lambda$selectExtractor$0((p85) obj);
            }
        })) + ") could read the stream.", (Uri) r80.checkNotNull(((hg3) r80.checkNotNull(this.p)).getUri()), qk7.of());
    }

    private void skipOneSample() {
        d dVar = this.e.get(this.g.removeFirst().c);
        if (dVar.b) {
            return;
        }
        dVar.discardFrontSample();
    }

    public boolean advance() {
        if (!advanceToSampleOrEndOfInput()) {
            return false;
        }
        skipOneSample();
        return advanceToSampleOrEndOfInput();
    }

    @mkh(otherwise = 5)
    public gn getAllocator() {
        return this.d;
    }

    public long getCachedDuration() {
        if (!advanceToSampleOrEndOfInput()) {
            return 0L;
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MIN_VALUE;
        for (int i = 0; i < this.e.size(); i++) {
            c cVar = this.e.get(i).a;
            jMax2 = Math.max(jMax2, cVar.getLargestReadTimestampUs());
            jMax = Math.max(jMax, cVar.getLargestQueuedTimestampUs());
        }
        r80.checkState(jMax != Long.MIN_VALUE);
        if (jMax2 == jMax) {
            return 0L;
        }
        return (jMax - (jMax2 != Long.MIN_VALUE ? jMax2 : 0L)) + 10000;
    }

    @l1b
    public DrmInitData getDrmInitData() {
        for (int i = 0; i < this.e.size(); i++) {
            DrmInitData drmInitData = this.e.get(i).getFormat(this.h, this.i).s;
            if (drmInitData != null) {
                return drmInitData;
            }
        }
        return null;
    }

    @smd(31)
    public LogSessionId getLogSessionId() {
        LogSessionId logSessionId = this.v;
        return logSessionId != null ? logSessionId : LogSessionId.LOG_SESSION_ID_NONE;
    }

    @smd(26)
    public PersistableBundle getMetrics() {
        String str;
        PersistableBundle persistableBundle = new PersistableBundle();
        p85 p85Var = this.n;
        if (p85Var != null) {
            persistableBundle.putString("android.media.mediaextractor.fmt", p85Var.getUnderlyingImplementation().getClass().getSimpleName());
        }
        if (!this.e.isEmpty() && (str = this.e.get(0).getFormat(this.h, this.i).n) != null) {
            persistableBundle.putString("android.media.mediaextractor.mime", str);
        }
        persistableBundle.putInt("android.media.mediaextractor.ntrk", this.e.size());
        return persistableBundle;
    }

    @l1b
    public Map<UUID, byte[]> getPsshInfo() {
        v0d.a psshAtom;
        DrmInitData drmInitData = getDrmInitData();
        if (drmInitData == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < drmInitData.d; i++) {
            byte[] bArr = drmInitData.get(i).e;
            if (bArr != null && (psshAtom = v0d.parsePsshAtom(bArr)) != null) {
                map.put(psshAtom.a, psshAtom.c);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public boolean getSampleCryptoInfo(MediaCodec.CryptoInfo cryptoInfo) {
        if (!advanceToSampleOrEndOfInput() || (this.g.peekFirst().a & 2) == 0) {
            return false;
        }
        peekNextSelectedTrackSample(this.j);
        populatePlatformCryptoInfoParameters(cryptoInfo);
        return true;
    }

    public int getSampleFlags() {
        if (advanceToSampleOrEndOfInput()) {
            return this.g.peekFirst().a;
        }
        return -1;
    }

    public long getSampleSize() {
        if (!advanceToSampleOrEndOfInput()) {
            return -1L;
        }
        peekNextSelectedTrackSample(this.j);
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(this.j.d);
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    public long getSampleTime() {
        if (advanceToSampleOrEndOfInput()) {
            return this.g.peekFirst().b;
        }
        return -1L;
    }

    public int getSampleTrackIndex() {
        if (advanceToSampleOrEndOfInput()) {
            return this.g.peekFirst().c;
        }
        return -1;
    }

    public int getTrackCount() {
        return this.e.size();
    }

    public MediaFormat getTrackFormat(int i) {
        d dVar = this.e.get(i);
        MediaFormat mediaFormatCreateDownstreamMediaFormat = dVar.createDownstreamMediaFormat(this.h, this.i);
        long j = dVar.a.N;
        if (j != ij1.b) {
            mediaFormatCreateDownstreamMediaFormat.setLong("durationUs", j);
        } else {
            lbe lbeVar = this.r;
            if (lbeVar != null && lbeVar.getDurationUs() != ij1.b) {
                mediaFormatCreateDownstreamMediaFormat.setLong("durationUs", this.r.getDurationUs());
            }
        }
        return mediaFormatCreateDownstreamMediaFormat;
    }

    public boolean hasCacheReachedEndOfStream() {
        return getCachedDuration() == 0;
    }

    public int readSampleData(ByteBuffer byteBuffer, int i) {
        if (!advanceToSampleOrEndOfInput()) {
            return -1;
        }
        byteBuffer.position(i);
        byteBuffer.limit(byteBuffer.capacity());
        ak3 ak3Var = this.i;
        ak3Var.d = byteBuffer;
        peekNextSelectedTrackSample(ak3Var);
        byteBuffer.flip();
        byteBuffer.position(i);
        this.i.d = null;
        return byteBuffer.remaining();
    }

    public void release() {
        for (int i = 0; i < this.f.size(); i++) {
            this.f.valueAt(i).release();
        }
        this.f.clear();
        p85 p85Var = this.n;
        if (p85Var != null) {
            p85Var.release();
            this.n = null;
        }
        this.o = null;
        this.q = null;
        pg3.closeQuietly(this.p);
        this.p = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    public void seekTo(long j, int i) {
        lbe.a seekPoints;
        nbe nbeVar;
        if (this.r == null) {
            return;
        }
        if (this.k.size() == 1) {
            p85 p85Var = this.n;
            if (p85Var instanceof tka) {
                seekPoints = ((tka) p85Var).getSeekPoints(j, this.e.get(this.k.iterator().next().intValue()).getIdOfBackingTrack());
            } else {
                seekPoints = this.r.getSeekPoints(j);
            }
        } else {
            seekPoints = this.r.getSeekPoints(j);
        }
        if (i == 0) {
            nbeVar = seekPoints.a;
        } else if (i == 1) {
            nbeVar = seekPoints.b;
        } else {
            if (i != 2) {
                throw new IllegalArgumentException();
            }
            nbeVar = Math.abs(j - seekPoints.b.a) < Math.abs(j - seekPoints.a.a) ? seekPoints.b : seekPoints.a;
        }
        this.g.clear();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.f.valueAt(i2).reset();
        }
        this.q = nbeVar;
    }

    public void selectTrack(int i) {
        this.k.add(Integer.valueOf(i));
    }

    public void setDataSource(Uri uri, long j) throws IOException {
        prepareDataSource(this.b.createDataSource(), buildDataSpec(uri, j));
    }

    @smd(31)
    public void setLogSessionId(LogSessionId logSessionId) {
        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.v = logSessionId;
    }

    public void unselectTrack(int i) {
        this.k.remove(Integer.valueOf(i));
    }

    public a1a(u85 u85Var, hg3.a aVar) {
        this.a = u85Var;
        this.b = aVar;
        this.c = new jnc();
        this.d = new rk3(true, 65536);
        this.e = new ArrayList<>();
        this.f = new SparseArray<>();
        this.g = new e();
        this.h = new te6();
        this.i = ak3.newNoDataInstance();
        this.j = new ak3(2);
        this.k = new HashSet();
    }

    public void setDataSource(AssetFileDescriptor assetFileDescriptor) throws IOException {
        if (assetFileDescriptor.getDeclaredLength() == -1) {
            setDataSource(assetFileDescriptor.getFileDescriptor());
        } else {
            setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getDeclaredLength());
        }
    }

    public void setDataSource(FileDescriptor fileDescriptor) throws IOException {
        setDataSource(fileDescriptor, 0L, -1L);
    }

    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        prepareDataSource(new th5(fileDescriptor, j, j2), buildDataSpec(Uri.EMPTY, 0L));
    }

    public void setDataSource(Context context, Uri uri, @l1b Map<String, String> map) throws IOException {
        if (x8h.isLocalFileUri(uri)) {
            setDataSource((String) r80.checkNotNull(uri.getPath()));
            return;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                try {
                    setDataSource(assetFileDescriptorOpenAssetFileDescriptor);
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return;
                } catch (Throwable th) {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                assetFileDescriptorOpenAssetFileDescriptor.close();
            }
            setDataSource(uri.toString(), map);
        } catch (FileNotFoundException | SecurityException unused) {
        }
    }

    public void setDataSource(String str) throws IOException {
        setDataSource(str, (Map<String, String>) null);
    }

    public void setDataSource(String str, @l1b Map<String, String> map) throws IOException {
        this.u = map;
        prepareDataSource(this.b.createDataSource(), buildDataSpec(Uri.parse(str), 0L));
    }

    @smd(23)
    public void setDataSource(MediaDataSource mediaDataSource) throws IOException {
        prepareDataSource(new u0a(mediaDataSource, false), buildDataSpec(Uri.EMPTY, 0L));
    }
}
