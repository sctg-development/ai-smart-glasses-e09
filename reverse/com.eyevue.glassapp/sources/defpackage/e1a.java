package defpackage;

import android.media.MediaFormat;
import androidx.media3.common.a;
import com.arthenica.ffmpegkit.StreamInformation;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.watchfun.callvideo.base.BaseCallActivity;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class e1a {
    public static final String a = "exo-pixel-width-height-ratio-float";
    public static final String b = "exo-pcm-encoding-int";
    public static final String c = "max-bitrate";
    public static final int d = 1073741824;

    private e1a() {
    }

    @nrf({"InlinedApi"})
    public static a createFormatFromMediaFormat(MediaFormat mediaFormat) {
        int i = 0;
        a.b pcmEncoding = new a.b().setSampleMimeType(mediaFormat.getString("mime")).setLanguage(mediaFormat.getString(BaseCallActivity.s1)).setPeakBitrate(getInteger(mediaFormat, c, -1)).setAverageBitrate(getInteger(mediaFormat, "bitrate", -1)).setCodecs(getCodecString(mediaFormat)).setFrameRate(getFrameRate(mediaFormat, -1.0f)).setWidth(getInteger(mediaFormat, StreamInformation.KEY_WIDTH, -1)).setHeight(getInteger(mediaFormat, StreamInformation.KEY_HEIGHT, -1)).setPixelWidthHeightRatio(getPixelWidthHeightRatio(mediaFormat, 1.0f)).setMaxInputSize(getInteger(mediaFormat, "max-input-size", -1)).setRotationDegrees(getInteger(mediaFormat, "rotation-degrees", 0)).setColorInfo(getColorInfo(mediaFormat)).setSampleRate(getInteger(mediaFormat, "sample-rate", -1)).setChannelCount(getInteger(mediaFormat, "channel-count", -1)).setPcmEncoding(getInteger(mediaFormat, "pcm-encoding", -1));
        qk7.a aVar = new qk7.a();
        while (true) {
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-" + i);
            if (byteBuffer == null) {
                break;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            byteBuffer.rewind();
            aVar.add(bArr);
            i++;
        }
        pcmEncoding.setInitializationData(aVar.build());
        if (mediaFormat.containsKey("track-id")) {
            pcmEncoding.setId(mediaFormat.getInteger("track-id"));
        }
        return pcmEncoding.build();
    }

    @nrf({"InlinedApi"})
    public static MediaFormat createMediaFormatFromFormat(a aVar) {
        MediaFormat mediaFormat = new MediaFormat();
        maybeSetInteger(mediaFormat, "bitrate", aVar.j);
        maybeSetInteger(mediaFormat, c, aVar.i);
        maybeSetInteger(mediaFormat, "channel-count", aVar.G);
        maybeSetColorInfo(mediaFormat, aVar.E);
        maybeSetString(mediaFormat, "mime", aVar.o);
        maybeSetString(mediaFormat, "codecs-string", aVar.k);
        maybeSetFloat(mediaFormat, "frame-rate", aVar.z);
        maybeSetInteger(mediaFormat, StreamInformation.KEY_WIDTH, aVar.v);
        maybeSetInteger(mediaFormat, StreamInformation.KEY_HEIGHT, aVar.w);
        setCsdBuffers(mediaFormat, aVar.r);
        maybeSetPcmEncoding(mediaFormat, aVar.I);
        maybeSetString(mediaFormat, BaseCallActivity.s1, aVar.d);
        maybeSetInteger(mediaFormat, "max-input-size", aVar.p);
        maybeSetInteger(mediaFormat, "sample-rate", aVar.H);
        maybeSetInteger(mediaFormat, "caption-service-number", aVar.L);
        mediaFormat.setInteger("rotation-degrees", aVar.A);
        int i = aVar.e;
        setBooleanAsInt(mediaFormat, "is-autoselect", i & 4);
        setBooleanAsInt(mediaFormat, "is-default", i & 1);
        setBooleanAsInt(mediaFormat, "is-forced-subtitle", i & 2);
        mediaFormat.setInteger("encoder-delay", aVar.J);
        mediaFormat.setInteger("encoder-padding", aVar.K);
        maybeSetPixelAspectRatio(mediaFormat, aVar.B);
        String str = aVar.a;
        if (str != null) {
            try {
                mediaFormat.setInteger("track-id", Integer.parseInt(str));
            } catch (NumberFormatException unused) {
            }
        }
        return mediaFormat;
    }

    public static byte[] getArray(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    @l1b
    @nrf({"InlinedApi"})
    private static String getCodecString(MediaFormat mediaFormat) {
        if (Objects.equals(mediaFormat.getString("mime"), hfa.i) && mediaFormat.containsKey(Scopes.PROFILE) && mediaFormat.containsKey(FirebaseAnalytics.d.t)) {
            return m42.buildH263CodecString(mediaFormat.getInteger(Scopes.PROFILE), mediaFormat.getInteger(FirebaseAnalytics.d.t));
        }
        return (Objects.equals(mediaFormat.getString("mime"), hfa.x) && mediaFormat.containsKey(Scopes.PROFILE) && mediaFormat.containsKey(FirebaseAnalytics.d.t)) ? m42.buildDolbyVisionCodecString(m42.dolbyVisionConstantToProfileNumber(mediaFormat.getInteger(Scopes.PROFILE)), m42.dolbyVisionConstantToLevelNumber(mediaFormat.getInteger(FirebaseAnalytics.d.t))) : getString(mediaFormat, "codecs-string", null);
    }

    @l1b
    public static l92 getColorInfo(MediaFormat mediaFormat) {
        int integer = getInteger(mediaFormat, "color-standard", -1);
        int integer2 = getInteger(mediaFormat, "color-range", -1);
        int integer3 = getInteger(mediaFormat, "color-transfer", -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        byte[] array = byteBuffer != null ? getArray(byteBuffer) : null;
        if (!isValidColorSpace(integer)) {
            integer = -1;
        }
        if (!isValidColorRange(integer2)) {
            integer2 = -1;
        }
        if (!isValidColorTransfer(integer3)) {
            integer3 = -1;
        }
        if (integer == -1 && integer2 == -1 && integer3 == -1 && array == null) {
            return null;
        }
        return new l92.b().setColorSpace(integer).setColorRange(integer2).setColorTransfer(integer3).setHdrStaticInfo(array).build();
    }

    public static float getFloat(MediaFormat mediaFormat, String str, float f) {
        return mediaFormat.containsKey(str) ? mediaFormat.getFloat(str) : f;
    }

    private static float getFrameRate(MediaFormat mediaFormat, float f) {
        if (!mediaFormat.containsKey("frame-rate")) {
            return f;
        }
        try {
            return mediaFormat.getFloat("frame-rate");
        } catch (ClassCastException unused) {
            return mediaFormat.getInteger("frame-rate");
        }
    }

    public static int getInteger(MediaFormat mediaFormat, String str, int i) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i;
    }

    @nrf({"InlinedApi"})
    private static float getPixelWidthHeightRatio(MediaFormat mediaFormat, float f) {
        return (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : f;
    }

    @l1b
    public static String getString(MediaFormat mediaFormat, String str, @l1b String str2) {
        return mediaFormat.containsKey(str) ? mediaFormat.getString(str) : str2;
    }

    @l1b
    public static Integer getTimeLapseFrameRate(MediaFormat mediaFormat) {
        if (mediaFormat.containsKey("time-lapse-enable") && mediaFormat.getInteger("time-lapse-enable") > 0 && mediaFormat.containsKey("time-lapse-fps")) {
            return Integer.valueOf(mediaFormat.getInteger("time-lapse-fps"));
        }
        return null;
    }

    public static boolean isAudioFormat(MediaFormat mediaFormat) {
        return hfa.isAudio(mediaFormat.getString("mime"));
    }

    private static boolean isValidColorRange(int i) {
        return i == 2 || i == 1 || i == -1;
    }

    private static boolean isValidColorSpace(int i) {
        return i == 2 || i == 1 || i == 6 || i == -1;
    }

    private static boolean isValidColorTransfer(int i) {
        return i == 1 || i == 3 || i == 6 || i == 7 || i == -1;
    }

    public static boolean isVideoFormat(MediaFormat mediaFormat) {
        return hfa.isVideo(mediaFormat.getString("mime"));
    }

    public static void maybeSetByteBuffer(MediaFormat mediaFormat, String str, @l1b byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void maybeSetColorInfo(MediaFormat mediaFormat, @l1b l92 l92Var) {
        if (l92Var != null) {
            maybeSetInteger(mediaFormat, "color-transfer", l92Var.c);
            maybeSetInteger(mediaFormat, "color-standard", l92Var.a);
            maybeSetInteger(mediaFormat, "color-range", l92Var.b);
            maybeSetByteBuffer(mediaFormat, "hdr-static-info", l92Var.d);
        }
    }

    public static void maybeSetFloat(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    public static void maybeSetInteger(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    @nrf({"InlinedApi"})
    private static void maybeSetPcmEncoding(MediaFormat mediaFormat, int i) {
        int i2;
        if (i == -1) {
            return;
        }
        maybeSetInteger(mediaFormat, b, i);
        if (i != 0) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 21;
                        if (i != 21) {
                            i2 = 22;
                            if (i != 22) {
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            i2 = 0;
        }
        mediaFormat.setInteger("pcm-encoding", i2);
    }

    @nrf({"InlinedApi"})
    private static void maybeSetPixelAspectRatio(MediaFormat mediaFormat, float f) {
        int i;
        mediaFormat.setFloat(a, f);
        int i2 = 1073741824;
        if (f < 1.0f) {
            i2 = (int) (f * 1073741824);
            i = 1073741824;
        } else if (f > 1.0f) {
            i = (int) (1073741824 / f);
        } else {
            i2 = 1;
            i = 1;
        }
        mediaFormat.setInteger("sar-width", i2);
        mediaFormat.setInteger("sar-height", i);
    }

    public static void maybeSetString(MediaFormat mediaFormat, String str, @l1b String str2) {
        if (str2 != null) {
            mediaFormat.setString(str, str2);
        }
    }

    private static void setBooleanAsInt(MediaFormat mediaFormat, String str, int i) {
        mediaFormat.setInteger(str, i != 0 ? 1 : 0);
    }

    public static void setCsdBuffers(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer("csd-" + i, ByteBuffer.wrap(list.get(i)));
        }
    }
}
