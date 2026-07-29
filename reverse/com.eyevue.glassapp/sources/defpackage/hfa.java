package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class hfa {
    public static final String A = "video/mjpeg";
    public static final String A0 = "application/cea-708";
    public static final String B = "video/mp42";
    public static final String B0 = "application/x-subrip";
    public static final String C = "video/mp43";
    public static final String C0 = "application/ttml+xml";

    @f4h
    public static final String D = "video/mv-hevc";
    public static final String D0 = "application/x-quicktime-tx3g";

    @f4h
    public static final String E = "video/raw";
    public static final String E0 = "application/x-mp4-vtt";

    @f4h
    public static final String F = "video/x-unknown";
    public static final String F0 = "application/x-mp4-cea-608";
    public static final String G = "audio/mp4";

    @Deprecated
    public static final String G0 = "application/x-rawcc";
    public static final String H = "audio/mp4a-latm";
    public static final String H0 = "application/vobsub";

    @f4h
    public static final String I = "audio/x-matroska";
    public static final String I0 = "application/pgs";
    public static final String J = "audio/webm";

    @f4h
    public static final String J0 = "application/x-scte35";
    public static final String K = "audio/mpeg";
    public static final String K0 = "application/sdp";
    public static final String L = "audio/mpeg-L1";

    @f4h
    public static final String L0 = "application/x-camera-motion";
    public static final String M = "audio/mpeg-L2";

    @f4h
    public static final String M0 = "application/x-depth-metadata";
    public static final String N = "audio/mha1";

    @f4h
    public static final String N0 = "application/x-emsg";
    public static final String O = "audio/mhm1";
    public static final String O0 = "application/dvbsubs";
    public static final String P = "audio/raw";

    @f4h
    public static final String P0 = "application/x-exif";
    public static final String Q = "audio/g711-alaw";

    @f4h
    public static final String Q0 = "application/x-icy";
    public static final String R = "audio/g711-mlaw";
    public static final String R0 = "application/vnd.dvb.ait";
    public static final String S = "audio/ac3";
    public static final String S0 = "application/x-rtsp";
    public static final String T = "audio/eac3";

    @f4h
    public static final String T0 = "application/x-media3-cues";
    public static final String U = "audio/eac3-joc";

    @f4h
    public static final String U0 = "application/x-image-uri";
    public static final String V = "audio/ac4";
    public static final String V0 = "image/jpeg";
    public static final String W = "audio/true-hd";

    @f4h
    public static final String W0 = "image/jpeg_r";
    public static final String X = "audio/vnd.dts";

    @f4h
    public static final String X0 = "image/png";
    public static final String Y = "audio/vnd.dts.hd";

    @f4h
    public static final String Y0 = "image/heif";
    public static final String Z = "audio/vnd.dts.hd;profile=lbr";

    @f4h
    public static final String Z0 = "image/heic";

    @f4h
    public static final String a = "video";

    @f4h
    public static final String a0 = "audio/vnd.dts.uhd;profile=p2";

    @f4h
    public static final String a1 = "image/avif";

    @f4h
    public static final String b = "audio";
    public static final String b0 = "audio/vorbis";

    @f4h
    public static final String b1 = "image/bmp";

    @f4h
    public static final String c = "text";
    public static final String c0 = "audio/opus";

    @f4h
    public static final String c1 = "image/webp";

    @f4h
    public static final String d = "image";
    public static final String d0 = "audio/amr";

    @f4h
    public static final String d1 = "image/raw";

    @f4h
    public static final String e = "application";
    public static final String e0 = "audio/3gpp";

    @f4h
    public static final String e1 = "ec+3";
    public static final String f = "video/mp4";
    public static final String f0 = "audio/amr-wb";

    @f4h
    public static final String g = "video/x-matroska";
    public static final String g0 = "audio/flac";
    public static final String h = "video/webm";
    public static final String h0 = "audio/alac";
    public static final String i = "video/3gpp";
    public static final String i0 = "audio/gsm";
    public static final String j = "video/avc";
    public static final String j0 = "audio/ogg";

    @f4h
    public static final String k = "video/apv";
    public static final String k0 = "audio/wav";
    public static final String l = "video/hevc";
    public static final String l0 = "audio/midi";

    @f4h
    public static final String m = "video/x-vnd.on2.vp8";

    @f4h
    public static final String m0 = "audio/iamf";

    @f4h
    public static final String n = "video/x-vnd.on2.vp9";

    @f4h
    public static final String n0 = "audio/x-exoplayer-midi";
    public static final String o = "video/av01";

    @f4h
    public static final String o0 = "audio/x-unknown";
    public static final String p = "video/mp2t";
    public static final String p0 = "text/vtt";
    public static final String q = "video/mp4v-es";
    public static final String q0 = "text/x-ssa";
    public static final String r = "video/mpeg";

    @f4h
    public static final String r0 = "text/x-unknown";
    public static final String s = "video/mp2p";
    public static final String s0 = "application/mp4";
    public static final String t = "video/mpeg2";
    public static final String t0 = "application/webm";
    public static final String u = "video/wvc1";
    public static final String u0 = "application/x-matroska";
    public static final String v = "video/divx";
    public static final String v0 = "application/dash+xml";

    @f4h
    public static final String w = "video/x-flv";
    public static final String w0 = "application/x-mpegURL";
    public static final String x = "video/dolby-vision";
    public static final String x0 = "application/vnd.ms-sstr+xml";
    public static final String y = "video/ogg";
    public static final String y0 = "application/id3";
    public static final String z = "video/x-msvideo";
    public static final String z0 = "application/cea-608";
    public static final ArrayList<a> f1 = new ArrayList<>();
    public static final Pattern g1 = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static final class a {
        public final String a;
        public final String b;
        public final int c;

        public a(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }
    }

    @mkh
    public static final class b {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int getEncoding() {
            int i = this.b;
            if (i == 2) {
                return 10;
            }
            if (i == 5) {
                return 11;
            }
            if (i == 29) {
                return 12;
            }
            if (i == 42) {
                return 16;
            }
            if (i != 22) {
                return i != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    private hfa() {
    }

    @l1b
    @mkh
    public static b a(String str) {
        Matcher matcher = g1.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) r80.checkNotNull(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new b(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @f4h
    public static boolean allSamplesAreSyncSamples(@l1b String str, @l1b String str2) {
        b bVarA;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarA = a(str2)) == null) {
                    return false;
                }
                int encoding = bVarA.getEncoding();
                return (encoding == 0 || encoding == 16) ? false : true;
            default:
                return false;
        }
    }

    @f4h
    public static boolean containsCodecsCorrespondingToMimeType(@l1b String str, String str2) {
        return getCodecsCorrespondingToMimeType(str, str2) != null;
    }

    @l1b
    @f4h
    public static String getAudioMediaMimeType(@l1b String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : x8h.splitCodecs(str)) {
            String mediaMimeType = getMediaMimeType(str2);
            if (mediaMimeType != null && isAudio(mediaMimeType)) {
                return mediaMimeType;
            }
        }
        return null;
    }

    @l1b
    @f4h
    public static String getCodecsCorrespondingToMimeType(@l1b String str, @l1b String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] strArrSplitCodecs = x8h.splitCodecs(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArrSplitCodecs) {
            if (str2.equals(getMediaMimeType(str3))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str3);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    @l1b
    private static String getCustomMimeTypeForCodec(String str) {
        int size = f1.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = f1.get(i2);
            if (str.startsWith(aVar.b)) {
                return aVar.a;
            }
        }
        return null;
    }

    @f4h
    public static int getEncoding(String str, @l1b String str2) {
        b bVarA;
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarA = a(str2)) == null) {
                    return 0;
                }
                return bVarA.getEncoding();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    @l1b
    @f4h
    public static String getMediaMimeType(@l1b String str) {
        b bVarA;
        String mimeTypeFromMp4ObjectType = null;
        if (str == null) {
            return null;
        }
        String lowerCase = e80.toLowerCase(str.trim());
        if (lowerCase.startsWith(m42.h) || lowerCase.startsWith("avc3")) {
            return j;
        }
        if (lowerCase.startsWith(m42.k) || lowerCase.startsWith(m42.l)) {
            return l;
        }
        if (lowerCase.startsWith("dvav") || lowerCase.startsWith("dva1") || lowerCase.startsWith("dvhe") || lowerCase.startsWith("dvh1")) {
            return x;
        }
        if (lowerCase.startsWith(m42.m)) {
            return o;
        }
        if (lowerCase.startsWith("vp9") || lowerCase.startsWith(m42.j)) {
            return n;
        }
        if (lowerCase.startsWith("vp8") || lowerCase.startsWith("vp08")) {
            return m;
        }
        if (lowerCase.startsWith(m42.n)) {
            if (lowerCase.startsWith("mp4a.") && (bVarA = a(lowerCase)) != null) {
                mimeTypeFromMp4ObjectType = getMimeTypeFromMp4ObjectType(bVarA.a);
            }
            return mimeTypeFromMp4ObjectType == null ? H : mimeTypeFromMp4ObjectType;
        }
        if (lowerCase.startsWith("mha1")) {
            return N;
        }
        if (lowerCase.startsWith("mhm1")) {
            return O;
        }
        if (lowerCase.startsWith("ac-3") || lowerCase.startsWith("dac3")) {
            return S;
        }
        if (lowerCase.startsWith("ec-3") || lowerCase.startsWith("dec3")) {
            return T;
        }
        if (lowerCase.startsWith(e1)) {
            return U;
        }
        if (lowerCase.startsWith(m42.o) || lowerCase.startsWith("dac4")) {
            return V;
        }
        if (lowerCase.startsWith("dtsc")) {
            return X;
        }
        if (lowerCase.startsWith("dtse")) {
            return Z;
        }
        if (lowerCase.startsWith("dtsh") || lowerCase.startsWith("dtsl")) {
            return Y;
        }
        if (lowerCase.startsWith("dtsx")) {
            return a0;
        }
        if (lowerCase.startsWith("opus")) {
            return c0;
        }
        if (lowerCase.startsWith("vorbis")) {
            return b0;
        }
        if (lowerCase.startsWith("flac")) {
            return g0;
        }
        if (lowerCase.startsWith("stpp")) {
            return C0;
        }
        if (lowerCase.startsWith("wvtt")) {
            return p0;
        }
        if (lowerCase.contains("cea708")) {
            return A0;
        }
        return (lowerCase.contains("eia608") || lowerCase.contains("cea608")) ? z0 : getCustomMimeTypeForCodec(lowerCase);
    }

    @l1b
    @f4h
    public static String getMimeTypeFromMp4ObjectType(int i2) {
        if (i2 == 32) {
            return q;
        }
        if (i2 == 33) {
            return j;
        }
        if (i2 == 35) {
            return l;
        }
        if (i2 == 64) {
            return H;
        }
        if (i2 == 163) {
            return u;
        }
        if (i2 == 177) {
            return n;
        }
        if (i2 == 221) {
            return b0;
        }
        if (i2 == 165) {
            return S;
        }
        if (i2 == 166) {
            return T;
        }
        switch (i2) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return t;
            case 102:
            case 103:
            case 104:
                return H;
            case 105:
            case BuiltinOperator.GATHER_ND /* 107 */:
                return K;
            case 106:
                return r;
            case 108:
                return V0;
            default:
                switch (i2) {
                    case cea.F /* 169 */:
                    case ftg.N /* 172 */:
                        return X;
                    case ld4.f /* 170 */:
                    case 171:
                        return Y;
                    case 173:
                        return c0;
                    case uq9.D1 /* 174 */:
                        return V;
                    default:
                        return null;
                }
        }
    }

    @l1b
    @f4h
    public static Byte getMp4ObjectTypeFromMimeType(String str) {
        str.hashCode();
        switch (str) {
            case "audio/vorbis":
                return (byte) -35;
            case "audio/mp4a-latm":
                return (byte) 64;
            case "video/mp4v-es":
                return (byte) 32;
            default:
                return null;
        }
    }

    @l1b
    @f4h
    public static String getTextMediaMimeType(@l1b String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : x8h.splitCodecs(str)) {
            String mediaMimeType = getMediaMimeType(str2);
            if (mediaMimeType != null && isText(mediaMimeType)) {
                return mediaMimeType;
            }
        }
        return null;
    }

    @l1b
    @f4h
    private static String getTopLevelType(@l1b String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    @f4h
    public static int getTrackType(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (isAudio(str)) {
            return 1;
        }
        if (isVideo(str)) {
            return 2;
        }
        if (isText(str)) {
            return 3;
        }
        if (isImage(str)) {
            return 4;
        }
        if (y0.equals(str) || N0.equals(str) || J0.equals(str) || Q0.equals(str) || R0.equals(str)) {
            return 5;
        }
        if (L0.equals(str)) {
            return 6;
        }
        return getTrackTypeForCustomMimeType(str);
    }

    private static int getTrackTypeForCustomMimeType(String str) {
        int size = f1.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = f1.get(i2);
            if (str.equals(aVar.a)) {
                return aVar.c;
            }
        }
        return -1;
    }

    @f4h
    public static int getTrackTypeOfCodec(String str) {
        return getTrackType(getMediaMimeType(str));
    }

    @l1b
    @f4h
    public static String getVideoMediaMimeType(@l1b String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : x8h.splitCodecs(str)) {
            String mediaMimeType = getMediaMimeType(str2);
            if (mediaMimeType != null && isVideo(mediaMimeType)) {
                return mediaMimeType;
            }
        }
        return null;
    }

    @f4h
    public static boolean isAudio(@l1b String str) {
        return "audio".equals(getTopLevelType(str));
    }

    @f4h
    public static boolean isDolbyVisionCodec(@l1b String str, @l1b String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith(m42.k)) || (str2.startsWith("dvh1") && str.startsWith(m42.l)) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith(m42.h)) || (str2.startsWith("dav1") && str.startsWith(m42.m))));
    }

    @f4h
    public static boolean isImage(@l1b String str) {
        return "image".equals(getTopLevelType(str)) || U0.equals(str);
    }

    @f4h
    public static boolean isMatroska(@l1b String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith(h) || str.startsWith(J) || str.startsWith(t0) || str.startsWith(g) || str.startsWith(I) || str.startsWith(u0);
    }

    @r1d
    @f4h
    public static boolean isText(@l1b String str) {
        return "text".equals(getTopLevelType(str)) || T0.equals(str) || z0.equals(str) || A0.equals(str) || F0.equals(str) || "application/x-subrip".equals(str) || C0.equals(str) || D0.equals(str) || E0.equals(str) || G0.equals(str) || H0.equals(str) || I0.equals(str) || O0.equals(str);
    }

    @f4h
    public static boolean isVideo(@l1b String str) {
        return "video".equals(getTopLevelType(str));
    }

    @f4h
    public static String normalizeMimeType(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = e80.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "video/x-mvhevc":
                return D;
            case "audio/x-flac":
                return g0;
            case "application/x-mpegurl":
                return w0;
            case "audio/x-wav":
                return k0;
            case "audio/mpeg-l1":
                return L;
            case "audio/mpeg-l2":
                return M;
            case "audio/mp3":
                return K;
            default:
                return lowerCase;
        }
    }

    @f4h
    public static void registerCustomMimeType(String str, String str2, int i2) {
        a aVar = new a(str, str2, i2);
        int size = f1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList<a> arrayList = f1;
            if (str.equals(arrayList.get(i3).a)) {
                arrayList.remove(i3);
                break;
            }
        }
        f1.add(aVar);
    }
}
