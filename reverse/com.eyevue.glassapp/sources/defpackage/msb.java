package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.MediaParser$InputReader;
import android.media.MediaParser$OutputConsumer;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import com.arthenica.ffmpegkit.StreamInformation;
import com.watchfun.callvideo.base.BaseCallActivity;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@smd(30)
@f4h
public final class msb implements MediaParser$OutputConsumer {
    public static final String A = "chunk-index-long-us-times";
    public static final String u = "OConsumerAdapterV30";
    public static final String w = "track-type-string";
    public static final String x = "chunk-index-int-sizes";
    public static final String y = "chunk-index-long-offsets";
    public static final String z = "chunk-index-long-us-durations";
    public final ArrayList<rgg> a;
    public final ArrayList<androidx.media3.common.a> b;
    public final ArrayList<MediaCodec.CryptoInfo> c;
    public final ArrayList<rgg.a> d;
    public final b e;
    public final boolean f;
    public final int g;

    @l1b
    public final androidx.media3.common.a h;
    public r85 i;

    @l1b
    public MediaParser.SeekMap j;

    @l1b
    public MediaParser.SeekMap k;

    @l1b
    public String l;

    @l1b
    public ex1 m;

    @l1b
    public tcg n;
    public List<androidx.media3.common.a> o;
    public int p;
    public long q;
    public boolean r;
    public boolean s;
    public boolean t;
    public static final Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> v = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);
    public static final Pattern B = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");

    public static final class b implements eg3 {

        @l1b
        public MediaParser$InputReader b;

        private b() {
        }

        @Override // defpackage.eg3, defpackage.ka7
        public int read(byte[] bArr, int i, int i2) throws IOException {
            return nsb.a(x8h.castNonNull(this.b)).read(bArr, i, i2);
        }
    }

    public static final class c implements lbe {
        public final MediaParser.SeekMap d;

        public c(MediaParser.SeekMap seekMap) {
            this.d = seekMap;
        }

        private static nbe asExoPlayerSeekPoint(MediaParser.SeekPoint seekPoint) {
            return new nbe(seekPoint.timeMicros, seekPoint.position);
        }

        @Override // defpackage.lbe
        public long getDurationUs() {
            long durationMicros = this.d.getDurationMicros();
            return durationMicros != -2147483648L ? durationMicros : ij1.b;
        }

        @Override // defpackage.lbe
        public lbe.a getSeekPoints(long j) {
            Pair seekPoints = this.d.getSeekPoints(j);
            Object obj = seekPoints.first;
            return obj == seekPoints.second ? new lbe.a(asExoPlayerSeekPoint(e4a.a(obj))) : new lbe.a(asExoPlayerSeekPoint(e4a.a(obj)), asExoPlayerSeekPoint(e4a.a(seekPoints.second)));
        }

        @Override // defpackage.lbe
        public boolean isSeekable() {
            return this.d.isSeekable();
        }
    }

    public msb() {
        this(null, -2, false);
    }

    private void ensureSpaceForTrackIndex(int i) {
        for (int size = this.a.size(); size <= i; size++) {
            this.a.add(null);
            this.b.add(null);
            this.c.add(null);
            this.d.add(null);
        }
    }

    private static int getFlag(MediaFormat mediaFormat, String str, int i) {
        if (mediaFormat.getInteger(str, 0) != 0) {
            return i;
        }
        return 0;
    }

    private static List<byte[]> getInitializationData(MediaFormat mediaFormat) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            StringBuilder sb = new StringBuilder();
            sb.append("csd-");
            int i2 = i + 1;
            sb.append(i);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(sb.toString());
            if (byteBuffer == null) {
                return arrayList;
            }
            arrayList.add(e1a.getArray(byteBuffer));
            i = i2;
        }
    }

    private static String getMimeType(String str) {
        str.hashCode();
        switch (str) {
            case "android.media.mediaparser.Mp4Parser":
            case "android.media.mediaparser.FragmentedMp4Parser":
                return hfa.f;
            case "android.media.mediaparser.OggParser":
                return hfa.j0;
            case "android.media.mediaparser.TsParser":
                return hfa.p;
            case "android.media.mediaparser.AdtsParser":
                return hfa.H;
            case "android.media.mediaparser.WavParser":
                return hfa.P;
            case "android.media.mediaparser.PsParser":
                return hfa.s;
            case "android.media.mediaparser.Ac3Parser":
                return hfa.S;
            case "android.media.mediaparser.AmrParser":
                return hfa.d0;
            case "android.media.mediaparser.FlacParser":
                return hfa.g0;
            case "android.media.mediaparser.MatroskaParser":
                return hfa.h;
            case "android.media.mediaparser.Ac4Parser":
                return hfa.V;
            case "android.media.mediaparser.Mp3Parser":
                return hfa.K;
            case "android.media.mediaparser.FlvParser":
                return hfa.w;
            default:
                throw new IllegalArgumentException("Illegal parser name: " + str);
        }
    }

    private static int getSelectionFlags(MediaFormat mediaFormat) {
        return getFlag(mediaFormat, "is-forced-subtitle", 2) | getFlag(mediaFormat, "is-autoselect", 4) | getFlag(mediaFormat, "is-default", 1);
    }

    private void maybeEndTracks() {
        if (!this.r || this.s) {
            return;
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (this.a.get(i) == null) {
                return;
            }
        }
        this.i.endTracks();
        this.s = true;
    }

    private boolean maybeObtainChunkIndex(MediaFormat mediaFormat) {
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer(x);
        if (byteBuffer == null) {
            return false;
        }
        IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
        LongBuffer longBufferAsLongBuffer = ((ByteBuffer) r80.checkNotNull(mediaFormat.getByteBuffer(y))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer2 = ((ByteBuffer) r80.checkNotNull(mediaFormat.getByteBuffer(z))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer3 = ((ByteBuffer) r80.checkNotNull(mediaFormat.getByteBuffer(A))).asLongBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        long[] jArr = new long[longBufferAsLongBuffer.remaining()];
        long[] jArr2 = new long[longBufferAsLongBuffer2.remaining()];
        long[] jArr3 = new long[longBufferAsLongBuffer3.remaining()];
        intBufferAsIntBuffer.get(iArr);
        longBufferAsLongBuffer.get(jArr);
        longBufferAsLongBuffer2.get(jArr2);
        longBufferAsLongBuffer3.get(jArr3);
        ex1 ex1Var = new ex1(iArr, jArr, jArr2, jArr3);
        this.m = ex1Var;
        this.i.seekMap(ex1Var);
        return true;
    }

    @l1b
    private rgg.a toExoPlayerCryptoData(int i, @l1b MediaCodec.CryptoInfo cryptoInfo) {
        int i2;
        int i3;
        if (cryptoInfo == null) {
            return null;
        }
        if (this.c.get(i) == cryptoInfo) {
            return (rgg.a) r80.checkNotNull(this.d.get(i));
        }
        try {
            Matcher matcher = B.matcher(cryptoInfo.toString());
            matcher.find();
            i2 = Integer.parseInt((String) x8h.castNonNull(matcher.group(1)));
            i3 = Integer.parseInt((String) x8h.castNonNull(matcher.group(2)));
        } catch (RuntimeException e) {
            q49.e(u, "Unexpected error while parsing CryptoInfo: " + cryptoInfo, e);
            i2 = 0;
            i3 = 0;
        }
        rgg.a aVar = new rgg.a(cryptoInfo.mode, cryptoInfo.key, i2, i3);
        this.c.set(i, cryptoInfo);
        this.d.set(i, aVar);
        return aVar;
    }

    @l1b
    private static DrmInitData toExoPlayerDrmInitData(@l1b String str, @l1b android.media.DrmInitData drmInitData) {
        if (drmInitData == null) {
            return null;
        }
        int schemeInitDataCount = drmInitData.getSchemeInitDataCount();
        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[schemeInitDataCount];
        for (int i = 0; i < schemeInitDataCount; i++) {
            android.media.DrmInitData.SchemeInitData schemeInitDataAt = drmInitData.getSchemeInitDataAt(i);
            schemeDataArr[i] = new DrmInitData.SchemeData(schemeInitDataAt.uuid, schemeInitDataAt.mimeType, schemeInitDataAt.data);
        }
        return new DrmInitData(str, schemeDataArr);
    }

    private androidx.media3.common.a toExoPlayerFormat(MediaParser.TrackData trackData) {
        MediaFormat mediaFormat = trackData.mediaFormat;
        String string = mediaFormat.getString("mime");
        int integer = mediaFormat.getInteger("caption-service-number", -1);
        androidx.media3.common.a.b accessibilityChannel = new androidx.media3.common.a.b().setDrmInitData(toExoPlayerDrmInitData(mediaFormat.getString("crypto-mode-fourcc"), trackData.drmInitData)).setContainerMimeType(this.l).setPeakBitrate(mediaFormat.getInteger("bitrate", -1)).setChannelCount(mediaFormat.getInteger("channel-count", -1)).setColorInfo(e1a.getColorInfo(mediaFormat)).setSampleMimeType(string).setCodecs(mediaFormat.getString("codecs-string")).setFrameRate(mediaFormat.getFloat("frame-rate", -1.0f)).setWidth(mediaFormat.getInteger(StreamInformation.KEY_WIDTH, -1)).setHeight(mediaFormat.getInteger(StreamInformation.KEY_HEIGHT, -1)).setInitializationData(getInitializationData(mediaFormat)).setLanguage(mediaFormat.getString(BaseCallActivity.s1)).setMaxInputSize(mediaFormat.getInteger("max-input-size", -1)).setPcmEncoding(mediaFormat.getInteger("exo-pcm-encoding", -1)).setRotationDegrees(mediaFormat.getInteger("rotation-degrees", 0)).setSampleRate(mediaFormat.getInteger("sample-rate", -1)).setSelectionFlags(getSelectionFlags(mediaFormat)).setEncoderDelay(mediaFormat.getInteger("encoder-delay", 0)).setEncoderPadding(mediaFormat.getInteger("encoder-padding", 0)).setPixelWidthHeightRatio(mediaFormat.getFloat("pixel-width-height-ratio-float", 1.0f)).setSubsampleOffsetUs(mediaFormat.getLong("subsample-offset-us-long", Long.MAX_VALUE)).setAccessibilityChannel(integer);
        for (int i = 0; i < this.o.size(); i++) {
            androidx.media3.common.a aVar = this.o.get(i);
            if (Objects.equals(aVar.o, string) && aVar.L == integer) {
                accessibilityChannel.setLanguage(aVar.d).setRoleFlags(aVar.f).setSelectionFlags(aVar.e).setLabel(aVar.b).setLabels(aVar.c).setMetadata(aVar.l);
                break;
            }
        }
        return accessibilityChannel.build();
    }

    private static int toTrackTypeConstant(@l1b String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
            case "metadata":
                return 5;
            case "unknown":
                return -1;
            case "text":
                return 3;
            case "audio":
                return 1;
            case "video":
                return 2;
            default:
                return hfa.getTrackType(str);
        }
    }

    public void disableSeeking() {
        this.t = true;
    }

    @l1b
    public ex1 getChunkIndex() {
        return this.m;
    }

    @l1b
    public MediaParser.SeekMap getDummySeekMap() {
        return this.j;
    }

    @l1b
    public androidx.media3.common.a[] getSampleFormats() {
        if (!this.r) {
            return null;
        }
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[this.b.size()];
        for (int i = 0; i < this.b.size(); i++) {
            aVarArr[i] = (androidx.media3.common.a) r80.checkNotNull(this.b.get(i));
        }
        return aVarArr;
    }

    public Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> getSeekPoints(long j) {
        MediaParser.SeekMap seekMap = this.k;
        return seekMap != null ? seekMap.getSeekPoints(j) : v;
    }

    public void onSampleCompleted(int i, long j, int i2, int i3, int i4, @l1b MediaCodec.CryptoInfo cryptoInfo) {
        long j2 = this.q;
        if (j2 == ij1.b || j < j2) {
            tcg tcgVar = this.n;
            if (tcgVar != null) {
                j = tcgVar.adjustSampleTimestamp(j);
            }
            ((rgg) r80.checkNotNull(this.a.get(i))).sampleMetadata(j, i2, i3, i4, toExoPlayerCryptoData(i, cryptoInfo));
        }
    }

    public void onSampleDataFound(int i, MediaParser$InputReader mediaParser$InputReader) throws IOException {
        ensureSpaceForTrackIndex(i);
        this.e.b = mediaParser$InputReader;
        rgg rggVarTrack = this.a.get(i);
        if (rggVarTrack == null) {
            rggVarTrack = this.i.track(i, -1);
            this.a.set(i, rggVarTrack);
        }
        rggVarTrack.sampleData((eg3) this.e, (int) mediaParser$InputReader.getLength(), true);
    }

    public void onSeekMapFound(MediaParser.SeekMap seekMap) {
        lbe cVar;
        if (this.f && this.j == null) {
            this.j = seekMap;
            return;
        }
        this.k = seekMap;
        long durationMicros = seekMap.getDurationMicros();
        r85 r85Var = this.i;
        if (this.t) {
            if (durationMicros == -2147483648L) {
                durationMicros = ij1.b;
            }
            cVar = new lbe.b(durationMicros);
        } else {
            cVar = new c(seekMap);
        }
        r85Var.seekMap(cVar);
    }

    public void onTrackCountFound(int i) {
        this.r = true;
        maybeEndTracks();
    }

    public void onTrackDataFound(int i, MediaParser.TrackData trackData) {
        if (maybeObtainChunkIndex(trackData.mediaFormat)) {
            return;
        }
        ensureSpaceForTrackIndex(i);
        rgg rggVar = this.a.get(i);
        if (rggVar == null) {
            String string = trackData.mediaFormat.getString(w);
            int trackTypeConstant = toTrackTypeConstant(string != null ? string : trackData.mediaFormat.getString("mime"));
            if (trackTypeConstant == this.g) {
                this.p = i;
            }
            rgg rggVarTrack = this.i.track(i, trackTypeConstant);
            this.a.set(i, rggVarTrack);
            if (string != null) {
                return;
            } else {
                rggVar = rggVarTrack;
            }
        }
        androidx.media3.common.a exoPlayerFormat = toExoPlayerFormat(trackData);
        androidx.media3.common.a aVar = this.h;
        rggVar.format((aVar == null || i != this.p) ? exoPlayerFormat : exoPlayerFormat.withManifestFormatInfo(aVar));
        this.b.set(i, exoPlayerFormat);
        maybeEndTracks();
    }

    public void setExtractorOutput(r85 r85Var) {
        this.i = r85Var;
    }

    public void setMuxedCaptionFormats(List<androidx.media3.common.a> list) {
        this.o = list;
    }

    public void setSampleTimestampUpperLimitFilterUs(long j) {
        this.q = j;
    }

    public void setSelectedParserName(String str) {
        this.l = getMimeType(str);
    }

    public void setTimestampAdjuster(tcg tcgVar) {
        this.n = tcgVar;
    }

    public msb(@l1b androidx.media3.common.a aVar, int i, boolean z2) {
        this.f = z2;
        this.h = aVar;
        this.g = i;
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.e = new b();
        this.i = new axa();
        this.q = ij1.b;
        this.o = qk7.of();
    }
}
