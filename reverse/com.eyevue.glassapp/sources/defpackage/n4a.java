package defpackage;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class n4a {
    public static final String a = "android.media.mediaparser.inBandCryptoInfo";
    public static final String b = "android.media.mediaparser.includeSupplementalData";
    public static final String c = "android.media.mediaparser.eagerlyExposeTrackType";
    public static final String d = "android.media.mediaparser.exposeDummySeekMap";
    public static final String e = "android.media.mediaParser.exposeChunkIndexAsMediaFormat";
    public static final String f = "android.media.mediaParser.overrideInBandCaptionDeclarations";
    public static final String g = "android.media.mediaParser.exposeCaptionFormats";
    public static final String h = "android.media.mediaparser.ignoreTimestampOffset";

    @smd(31)
    public static final class a {
        private a() {
        }

        public static void setLogSessionIdOnMediaParser(MediaParser mediaParser, uic uicVar) {
            LogSessionId logSessionId = uicVar.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionId);
        }
    }

    private n4a() {
    }

    @smd(31)
    public static void setLogSessionIdOnMediaParser(MediaParser mediaParser, uic uicVar) {
        a.setLogSessionIdOnMediaParser(mediaParser, uicVar);
    }

    public static MediaFormat toCaptionsMediaFormat(androidx.media3.common.a aVar) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", aVar.o);
        int i = aVar.L;
        if (i != -1) {
            mediaFormat.setInteger("caption-service-number", i);
        }
        return mediaFormat;
    }
}
