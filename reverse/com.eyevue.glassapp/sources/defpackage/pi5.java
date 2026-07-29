package defpackage;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pi5 {
    public static final String A = ".ac4";
    public static final String B = ".adts";
    public static final String C = ".aac";
    public static final String D = ".amr";
    public static final String E = ".flac";
    public static final String F = ".flv";
    public static final String G = ".mid";
    public static final String H = ".midi";
    public static final String I = ".smf";
    public static final String J = ".mk";
    public static final String K = ".webm";
    public static final String L = ".og";
    public static final String M = ".opus";
    public static final String N = ".mp3";
    public static final String O = ".mp4";
    public static final String P = ".m4";
    public static final String Q = ".mp4";
    public static final String R = ".cmf";
    public static final String S = ".ps";
    public static final String T = ".mpeg";
    public static final String U = ".mpg";
    public static final String V = ".m2p";
    public static final String W = ".ts";
    public static final String X = ".ts";
    public static final String Y = ".wav";
    public static final String Z = ".wave";
    public static final int a = -1;
    public static final String a0 = ".vtt";
    public static final int b = 0;
    public static final String b0 = ".webvtt";
    public static final int c = 1;
    public static final String c0 = ".jpg";
    public static final int d = 2;
    public static final String d0 = ".jpeg";
    public static final int e = 3;
    public static final String e0 = ".avi";
    public static final int f = 4;
    public static final String f0 = ".png";
    public static final int g = 5;
    public static final String g0 = ".webp";
    public static final int h = 6;
    public static final String h0 = ".bmp";
    public static final int i = 7;
    public static final String i0 = ".dib";
    public static final int j = 8;
    public static final String j0 = ".heic";
    public static final int k = 9;
    public static final String k0 = ".heif";
    public static final int l = 10;
    public static final String l0 = ".avif";
    public static final int m = 11;
    public static final int n = 12;
    public static final int o = 13;
    public static final int p = 14;
    public static final int q = 15;
    public static final int r = 16;
    public static final int s = 17;
    public static final int t = 18;
    public static final int u = 19;
    public static final int v = 20;
    public static final int w = 21;

    @mkh
    public static final String x = "Content-Type";
    public static final String y = ".ac3";
    public static final String z = ".ec3";

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private pi5() {
    }

    public static int inferFileTypeFromMimeType(@l1b String str) {
        if (str == null) {
            return -1;
        }
        String strNormalizeMimeType = hfa.normalizeMimeType(str);
        strNormalizeMimeType.hashCode();
        switch (strNormalizeMimeType) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int inferFileTypeFromResponseHeaders(Map<String, List<String>> map) {
        List<String> list = map.get("Content-Type");
        return inferFileTypeFromMimeType((list == null || list.isEmpty()) ? null : list.get(0));
    }

    public static int inferFileTypeFromUri(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(y) || lastPathSegment.endsWith(z)) {
            return 0;
        }
        if (lastPathSegment.endsWith(A)) {
            return 1;
        }
        if (lastPathSegment.endsWith(B) || lastPathSegment.endsWith(C)) {
            return 2;
        }
        if (lastPathSegment.endsWith(D)) {
            return 3;
        }
        if (lastPathSegment.endsWith(E)) {
            return 4;
        }
        if (lastPathSegment.endsWith(F)) {
            return 5;
        }
        if (lastPathSegment.endsWith(G) || lastPathSegment.endsWith(H) || lastPathSegment.endsWith(I)) {
            return 15;
        }
        if (lastPathSegment.startsWith(J, lastPathSegment.length() - 4) || lastPathSegment.endsWith(K)) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(P, lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(R, lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(L, lastPathSegment.length() - 4) || lastPathSegment.endsWith(M)) {
            return 9;
        }
        if (lastPathSegment.endsWith(S) || lastPathSegment.endsWith(T) || lastPathSegment.endsWith(U) || lastPathSegment.endsWith(V)) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(Z)) {
            return 12;
        }
        if (lastPathSegment.endsWith(a0) || lastPathSegment.endsWith(b0)) {
            return 13;
        }
        if (lastPathSegment.endsWith(c0) || lastPathSegment.endsWith(d0)) {
            return 14;
        }
        if (lastPathSegment.endsWith(e0)) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(g0)) {
            return 18;
        }
        if (lastPathSegment.endsWith(h0) || lastPathSegment.endsWith(i0)) {
            return 19;
        }
        if (lastPathSegment.endsWith(j0) || lastPathSegment.endsWith(k0)) {
            return 20;
        }
        return lastPathSegment.endsWith(l0) ? 21 : -1;
    }
}
