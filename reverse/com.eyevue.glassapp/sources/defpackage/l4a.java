package defpackage;

import android.media.MediaParser;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@smd(30)
@f4h
public final class l4a implements xwc {

    @Deprecated
    public static final xwc.a e = new xwc.a() { // from class: k4a
        @Override // xwc.a
        public final xwc createProgressiveMediaExtractor(uic uicVar) {
            return l4a.lambda$static$0(uicVar);
        }
    };
    public final msb a;
    public final kr7 b;
    public final MediaParser c;
    public String d;

    public static final class b implements xwc.a {
        public static final Map<String, Object> a = new HashMap();

        public void setConstantBitrateSeekingEnabled(boolean z) {
            if (!z) {
                Map<String, Object> map = a;
                map.remove("android.media.mediaparser.adts.enableCbrSeeking");
                map.remove("android.media.mediaparser.amr.enableCbrSeeking");
                map.remove("android.media.mediaparser.mp3.enableCbrSeeking");
                return;
            }
            Map<String, Object> map2 = a;
            Boolean bool = Boolean.TRUE;
            map2.put("android.media.mediaparser.adts.enableCbrSeeking", bool);
            map2.put("android.media.mediaparser.amr.enableCbrSeeking", bool);
            map2.put("android.media.mediaparser.mp3.enableCbrSeeking", bool);
        }

        @Override // xwc.a
        public l4a createProgressiveMediaExtractor(uic uicVar) {
            return new l4a(uicVar, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xwc lambda$static$0(uic uicVar) {
        return new l4a(uicVar, uk7.of());
    }

    @Override // defpackage.xwc
    public void disableSeekingOnMp3Streams() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.d)) {
            this.a.disableSeeking();
        }
    }

    @Override // defpackage.xwc
    public long getCurrentInputPosition() {
        return this.b.getPosition();
    }

    @Override // defpackage.xwc
    public void init(eg3 eg3Var, Uri uri, Map<String, List<String>> map, long j, long j2, r85 r85Var) throws IOException {
        this.a.setExtractorOutput(r85Var);
        this.b.setDataReader(eg3Var, j2);
        this.b.setCurrentPosition(j);
        String parserName = this.c.getParserName();
        if ("android.media.mediaparser.UNKNOWN".equals(parserName)) {
            this.c.advance(this.b);
            String parserName2 = this.c.getParserName();
            this.d = parserName2;
            this.a.setSelectedParserName(parserName2);
            return;
        }
        if (parserName.equals(this.d)) {
            return;
        }
        String parserName3 = this.c.getParserName();
        this.d = parserName3;
        this.a.setSelectedParserName(parserName3);
    }

    @Override // defpackage.xwc
    public int read(jnc jncVar) throws IOException {
        boolean zAdvance = this.c.advance(this.b);
        long andResetSeekPosition = this.b.getAndResetSeekPosition();
        jncVar.a = andResetSeekPosition;
        if (zAdvance) {
            return andResetSeekPosition != -1 ? 1 : 0;
        }
        return -1;
    }

    @Override // defpackage.xwc
    public void release() {
        this.c.release();
    }

    @Override // defpackage.xwc
    public void seek(long j, long j2) {
        this.b.setCurrentPosition(j);
        Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> seekPoints = this.a.getSeekPoints(j2);
        this.c.seek(e4a.a(e4a.a(seekPoints.second).position == j ? seekPoints.second : seekPoints.first));
    }

    @Deprecated
    public l4a(uic uicVar) {
        this(uicVar, uk7.of());
    }

    @nrf({"WrongConstant"})
    private l4a(uic uicVar, Map<String, Object> map) {
        msb msbVar = new msb();
        this.a = msbVar;
        this.b = new kr7();
        MediaParser mediaParserCreate = MediaParser.create(msbVar, new String[0]);
        this.c = mediaParserCreate;
        Boolean bool = Boolean.TRUE;
        mediaParserCreate.setParameter(n4a.c, bool);
        mediaParserCreate.setParameter(n4a.a, bool);
        mediaParserCreate.setParameter(n4a.b, bool);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            this.c.setParameter(entry.getKey(), entry.getValue());
        }
        this.d = "android.media.mediaparser.UNKNOWN";
        if (Build.VERSION.SDK_INT >= 31) {
            n4a.setLogSessionIdOnMediaParser(this.c, uicVar);
        }
    }
}
