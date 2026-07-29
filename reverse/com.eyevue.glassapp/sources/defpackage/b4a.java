package defpackage;

import android.media.MediaParser;
import android.os.Build;
import com.blankj.utilcode.util.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@smd(30)
@f4h
public final class b4a implements cx1 {
    public static final String F = "MediaPrsrChunkExtractor";

    @Deprecated
    public static final cx1.a H = new b();

    @l1b
    public androidx.media3.common.a[] C;
    public final msb a;
    public final kr7 b;
    public final MediaParser c;
    public final c d;
    public final b74 e;
    public long f;

    @l1b
    public cx1.b m;

    public static class b implements cx1.a {
        public xpf.a a = new ht3();
        public boolean b;

        @Override // cx1.a
        @l1b
        public cx1 createProgressiveMediaExtractor(int i, androidx.media3.common.a aVar, boolean z, List<androidx.media3.common.a> list, @l1b rgg rggVar, uic uicVar) {
            if (!hfa.isText(aVar.n)) {
                return new b4a(i, aVar, list, uicVar);
            }
            if (this.b) {
                return new ng1(new spf(this.a.create(aVar), aVar), i, aVar);
            }
            return null;
        }

        @Override // cx1.a
        public androidx.media3.common.a getOutputTextFormat(androidx.media3.common.a aVar) {
            String str;
            if (!this.b || !this.a.supportsFormat(aVar)) {
                return aVar;
            }
            androidx.media3.common.a.b cueReplacementBehavior = aVar.buildUpon().setSampleMimeType(hfa.T0).setCueReplacementBehavior(this.a.getCueReplacementBehavior(aVar));
            StringBuilder sb = new StringBuilder();
            sb.append(aVar.o);
            if (aVar.k != null) {
                str = f.z + aVar.k;
            } else {
                str = "";
            }
            sb.append(str);
            return cueReplacementBehavior.setCodecs(sb.toString()).setSubsampleOffsetUs(Long.MAX_VALUE).build();
        }

        @Override // cx1.a
        @vn1
        public b experimentalParseSubtitlesDuringExtraction(boolean z) {
            this.b = z;
            return this;
        }

        @Override // cx1.a
        @vn1
        public b setSubtitleParserFactory(xpf.a aVar) {
            this.a = (xpf.a) r80.checkNotNull(aVar);
            return this;
        }
    }

    public class c implements r85 {
        private c() {
        }

        @Override // defpackage.r85
        public void endTracks() {
            b4a b4aVar = b4a.this;
            b4aVar.C = b4aVar.a.getSampleFormats();
        }

        @Override // defpackage.r85
        public void seekMap(lbe lbeVar) {
        }

        @Override // defpackage.r85
        public rgg track(int i, int i2) {
            return b4a.this.m != null ? b4a.this.m.track(i, i2) : b4a.this.e;
        }
    }

    @nrf({"WrongConstant"})
    public b4a(int i, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, uic uicVar) {
        msb msbVar = new msb(aVar, i, true);
        this.a = msbVar;
        this.b = new kr7();
        String str = hfa.isMatroska((String) r80.checkNotNull(aVar.n)) ? "android.media.mediaparser.MatroskaParser" : "android.media.mediaparser.FragmentedMp4Parser";
        msbVar.setSelectedParserName(str);
        MediaParser mediaParserCreateByName = MediaParser.createByName(str, msbVar);
        this.c = mediaParserCreateByName;
        Boolean bool = Boolean.TRUE;
        mediaParserCreateByName.setParameter("android.media.mediaparser.matroska.disableCuesSeeking", bool);
        mediaParserCreateByName.setParameter(n4a.a, bool);
        mediaParserCreateByName.setParameter(n4a.b, bool);
        mediaParserCreateByName.setParameter(n4a.c, bool);
        mediaParserCreateByName.setParameter(n4a.d, bool);
        mediaParserCreateByName.setParameter(n4a.e, bool);
        mediaParserCreateByName.setParameter(n4a.f, bool);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(n4a.toCaptionsMediaFormat(list.get(i2)));
        }
        this.c.setParameter(n4a.g, arrayList);
        if (Build.VERSION.SDK_INT >= 31) {
            n4a.setLogSessionIdOnMediaParser(this.c, uicVar);
        }
        this.a.setMuxedCaptionFormats(list);
        this.d = new c();
        this.e = new b74();
        this.f = ij1.b;
    }

    private void maybeExecutePendingSeek() {
        MediaParser.SeekMap dummySeekMap = this.a.getDummySeekMap();
        long j = this.f;
        if (j == ij1.b || dummySeekMap == null) {
            return;
        }
        this.c.seek(e4a.a(dummySeekMap.getSeekPoints(j).first));
        this.f = ij1.b;
    }

    @Override // defpackage.cx1
    @l1b
    public ex1 getChunkIndex() {
        return this.a.getChunkIndex();
    }

    @Override // defpackage.cx1
    @l1b
    public androidx.media3.common.a[] getSampleFormats() {
        return this.C;
    }

    @Override // defpackage.cx1
    public void init(@l1b cx1.b bVar, long j, long j2) {
        this.m = bVar;
        this.a.setSampleTimestampUpperLimitFilterUs(j2);
        this.a.setExtractorOutput(this.d);
        this.f = j;
    }

    @Override // defpackage.cx1
    public boolean read(q85 q85Var) throws IOException {
        maybeExecutePendingSeek();
        this.b.setDataReader(q85Var, q85Var.getLength());
        return this.c.advance(this.b);
    }

    @Override // defpackage.cx1
    public void release() {
        this.c.release();
    }
}
