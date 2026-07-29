package okhttp3;

import androidx.media3.exoplayer.offline.a;
import com.google.android.gms.actions.SearchIntents;
import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g2;
import defpackage.gmf;
import defpackage.ju7;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.med;
import defpackage.o77;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.rb2;
import defpackage.rc4;
import defpackage.t08;
import defpackage.t2c;
import defpackage.t82;
import defpackage.tqh;
import defpackage.u82;
import defpackage.ulf;
import defpackage.uq9;
import defpackage.uz3;
import defpackage.vne;
import defpackage.vwc;
import defpackage.y6d;
import defpackage.zlf;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.Buffer;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpUrl {

    @dza
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    @dza
    public static final String FRAGMENT_ENCODE_SET = "";

    @dza
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";

    @dza
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";

    @dza
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";

    @dza
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";

    @dza
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    @dza
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";

    @dza
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";

    @dza
    public static final String QUERY_ENCODE_SET = " \"'<>#";

    @dza
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";

    @k1b
    private final String fragment;

    @dza
    private final String host;
    private final boolean isHttps;

    @dza
    private final String password;

    @dza
    private final List<String> pathSegments;
    private final int port;

    @k1b
    private final List<String> queryNamesAndValues;

    @dza
    private final String scheme;

    @dza
    private final String url;

    @dza
    private final String username;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', t2c.t, 'B', t2c.l, 'D', 'E', 'F'};

    public static final class Builder {

        @dza
        public static final Companion Companion = new Companion(null);

        @dza
        public static final String INVALID_HOST = "Invalid URL host";

        @k1b
        private String encodedFragment;

        @dza
        private final List<String> encodedPathSegments;

        @k1b
        private List<String> encodedQueryNamesAndValues;

        @k1b
        private String host;

        @k1b
        private String scheme;

        @dza
        private String encodedUsername = "";

        @dza
        private String encodedPassword = "";
        private int port = -1;

        public static final class Companion {
            public /* synthetic */ Companion(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int parsePort(String str, int i, int i2) {
                try {
                    int i3 = Integer.parseInt(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, "", false, false, false, false, null, 248, null));
                    if (1 > i3 || i3 >= 65536) {
                        return -1;
                    }
                    return i3;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int portColonOffset(String str, int i, int i2) {
                while (i < i2) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '[') {
                        do {
                            i++;
                            if (i >= i2) {
                                break;
                            }
                        } while (str.charAt(i) != ']');
                    } else if (cCharAt == ':') {
                        return i;
                    }
                    i++;
                }
                return i2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int schemeDelimiterOffset(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i);
                if ((t08.compare((int) cCharAt, 97) < 0 || t08.compare((int) cCharAt, 122) > 0) && (t08.compare((int) cCharAt, 65) < 0 || t08.compare((int) cCharAt, 90) > 0)) {
                    return -1;
                }
                int i3 = i + 1;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    char cCharAt2 = str.charAt(i3);
                    if (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && !(('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == '.'))) {
                        if (cCharAt2 == ':') {
                            return i3;
                        }
                        return -1;
                    }
                    i3 = i4;
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int slashCount(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    int i4 = i + 1;
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i3++;
                    i = i4;
                }
                return i3;
            }

            private Companion() {
            }
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.encodedPathSegments = arrayList;
            arrayList.add("");
        }

        private final int effectivePort() {
            int i = this.port;
            if (i != -1) {
                return i;
            }
            Companion companion = HttpUrl.Companion;
            String str = this.scheme;
            t08.checkNotNull(str);
            return companion.defaultPort(str);
        }

        private final boolean isDot(String str) {
            return t08.areEqual(str, ".") || ulf.equals(str, "%2e", true);
        }

        private final boolean isDotDot(String str) {
            return t08.areEqual(str, "..") || ulf.equals(str, "%2e.", true) || ulf.equals(str, ".%2e", true) || ulf.equals(str, "%2e%2e", true);
        }

        private final void pop() {
            List<String> list = this.encodedPathSegments;
            if (list.remove(list.size() - 1).length() != 0 || this.encodedPathSegments.isEmpty()) {
                this.encodedPathSegments.add("");
            } else {
                List<String> list2 = this.encodedPathSegments;
                list2.set(list2.size() - 1, "");
            }
        }

        private final void push(String str, int i, int i2, boolean z, boolean z2) {
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, false, null, 240, null);
            if (isDot(strCanonicalize$okhttp$default)) {
                return;
            }
            if (isDotDot(strCanonicalize$okhttp$default)) {
                pop();
                return;
            }
            List<String> list = this.encodedPathSegments;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.encodedPathSegments;
                list2.set(list2.size() - 1, strCanonicalize$okhttp$default);
            } else {
                this.encodedPathSegments.add(strCanonicalize$okhttp$default);
            }
            if (z) {
                this.encodedPathSegments.add("");
            }
        }

        private final void removeAllCanonicalQueryParameters(String str) {
            List<String> list = this.encodedQueryNamesAndValues;
            t08.checkNotNull(list);
            int size = list.size() - 2;
            int progressionLastElement = vwc.getProgressionLastElement(size, 0, -2);
            if (progressionLastElement > size) {
                return;
            }
            while (true) {
                int i = size - 2;
                List<String> list2 = this.encodedQueryNamesAndValues;
                t08.checkNotNull(list2);
                if (t08.areEqual(str, list2.get(size))) {
                    List<String> list3 = this.encodedQueryNamesAndValues;
                    t08.checkNotNull(list3);
                    list3.remove(size + 1);
                    List<String> list4 = this.encodedQueryNamesAndValues;
                    t08.checkNotNull(list4);
                    list4.remove(size);
                    List<String> list5 = this.encodedQueryNamesAndValues;
                    t08.checkNotNull(list5);
                    if (list5.isEmpty()) {
                        this.encodedQueryNamesAndValues = null;
                        return;
                    }
                }
                if (size == progressionLastElement) {
                    return;
                } else {
                    size = i;
                }
            }
        }

        private final void resolvePath(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.encodedPathSegments.clear();
                this.encodedPathSegments.add("");
                i++;
            } else {
                List<String> list = this.encodedPathSegments;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                while (i3 < i2) {
                    i = Util.delimiterOffset(str, "/\\", i3, i2);
                    boolean z = i < i2;
                    push(str, i3, i, z, true);
                    if (z) {
                        i3 = i + 1;
                    }
                }
                return;
            }
        }

        @dza
        public final Builder addEncodedPathSegment(@dza String str) {
            t08.checkNotNullParameter(str, "encodedPathSegment");
            push(str, 0, str.length(), false, true);
            return this;
        }

        @dza
        public final Builder addEncodedPathSegments(@dza String str) {
            t08.checkNotNullParameter(str, "encodedPathSegments");
            return addPathSegments(str, true);
        }

        @dza
        public final Builder addEncodedQueryParameter(@dza String str, @k1b String str2) {
            t08.checkNotNullParameter(str, "encodedName");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                setEncodedQueryNamesAndValues$okhttp(new ArrayList());
            }
            List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
            t08.checkNotNull(encodedQueryNamesAndValues$okhttp);
            Companion companion = HttpUrl.Companion;
            encodedQueryNamesAndValues$okhttp.add(Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            List<String> encodedQueryNamesAndValues$okhttp2 = getEncodedQueryNamesAndValues$okhttp();
            t08.checkNotNull(encodedQueryNamesAndValues$okhttp2);
            encodedQueryNamesAndValues$okhttp2.add(str2 == null ? null : Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            return this;
        }

        @dza
        public final Builder addPathSegment(@dza String str) {
            t08.checkNotNullParameter(str, "pathSegment");
            push(str, 0, str.length(), false, false);
            return this;
        }

        @dza
        public final Builder addPathSegments(@dza String str) {
            t08.checkNotNullParameter(str, "pathSegments");
            return addPathSegments(str, false);
        }

        @dza
        public final Builder addQueryParameter(@dza String str, @k1b String str2) {
            t08.checkNotNullParameter(str, "name");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                setEncodedQueryNamesAndValues$okhttp(new ArrayList());
            }
            List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
            t08.checkNotNull(encodedQueryNamesAndValues$okhttp);
            Companion companion = HttpUrl.Companion;
            encodedQueryNamesAndValues$okhttp.add(Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            List<String> encodedQueryNamesAndValues$okhttp2 = getEncodedQueryNamesAndValues$okhttp();
            t08.checkNotNull(encodedQueryNamesAndValues$okhttp2);
            encodedQueryNamesAndValues$okhttp2.add(str2 == null ? null : Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            return this;
        }

        @dza
        public final HttpUrl build() {
            ArrayList arrayList;
            String str = this.scheme;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            Companion companion = HttpUrl.Companion;
            String strPercentDecode$okhttp$default = Companion.percentDecode$okhttp$default(companion, this.encodedUsername, 0, 0, false, 7, null);
            String strPercentDecode$okhttp$default2 = Companion.percentDecode$okhttp$default(companion, this.encodedPassword, 0, 0, false, 7, null);
            String str2 = this.host;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iEffectivePort = effectivePort();
            List<String> list = this.encodedPathSegments;
            ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Companion.percentDecode$okhttp$default(HttpUrl.Companion, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.encodedQueryNamesAndValues;
            if (list2 == null) {
                arrayList = null;
            } else {
                List<String> list3 = list2;
                arrayList = new ArrayList(u82.collectionSizeOrDefault(list3, 10));
                for (String str3 : list3) {
                    arrayList.add(str3 == null ? null : Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, 0, 0, true, 3, null));
                }
            }
            String str4 = this.encodedFragment;
            return new HttpUrl(str, strPercentDecode$okhttp$default, strPercentDecode$okhttp$default2, str2, iEffectivePort, arrayList2, arrayList, str4 == null ? null : Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, 0, 0, false, 7, null), toString());
        }

        @dza
        public final Builder encodedFragment(@k1b String str) {
            setEncodedFragment$okhttp(str == null ? null : Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", true, false, false, true, null, 179, null));
            return this;
        }

        @dza
        public final Builder encodedPassword(@dza String str) {
            t08.checkNotNullParameter(str, "encodedPassword");
            setEncodedPassword$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null));
            return this;
        }

        @dza
        public final Builder encodedPath(@dza String str) {
            t08.checkNotNullParameter(str, "encodedPath");
            if (!ulf.startsWith$default(str, rc4.b, false, 2, null)) {
                throw new IllegalArgumentException(t08.stringPlus("unexpected encodedPath: ", str).toString());
            }
            resolvePath(str, 0, str.length());
            return this;
        }

        @dza
        public final Builder encodedQuery(@k1b String str) {
            List<String> queryNamesAndValues$okhttp = null;
            if (str != null) {
                Companion companion = HttpUrl.Companion;
                String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 211, null);
                if (strCanonicalize$okhttp$default != null) {
                    queryNamesAndValues$okhttp = companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
                }
            }
            setEncodedQueryNamesAndValues$okhttp(queryNamesAndValues$okhttp);
            return this;
        }

        @dza
        public final Builder encodedUsername(@dza String str) {
            t08.checkNotNullParameter(str, "encodedUsername");
            setEncodedUsername$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null));
            return this;
        }

        @dza
        public final Builder fragment(@k1b String str) {
            setEncodedFragment$okhttp(str == null ? null : Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", false, false, false, true, null, uq9.q2, null));
            return this;
        }

        @k1b
        public final String getEncodedFragment$okhttp() {
            return this.encodedFragment;
        }

        @dza
        public final String getEncodedPassword$okhttp() {
            return this.encodedPassword;
        }

        @dza
        public final List<String> getEncodedPathSegments$okhttp() {
            return this.encodedPathSegments;
        }

        @k1b
        public final List<String> getEncodedQueryNamesAndValues$okhttp() {
            return this.encodedQueryNamesAndValues;
        }

        @dza
        public final String getEncodedUsername$okhttp() {
            return this.encodedUsername;
        }

        @k1b
        public final String getHost$okhttp() {
            return this.host;
        }

        public final int getPort$okhttp() {
            return this.port;
        }

        @k1b
        public final String getScheme$okhttp() {
            return this.scheme;
        }

        @dza
        public final Builder host(@dza String str) {
            t08.checkNotNullParameter(str, "host");
            String canonicalHost = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, 0, 0, false, 7, null));
            if (canonicalHost == null) {
                throw new IllegalArgumentException(t08.stringPlus("unexpected host: ", str));
            }
            setHost$okhttp(canonicalHost);
            return this;
        }

        @dza
        public final Builder parse$okhttp(@k1b HttpUrl httpUrl, @dza String str) {
            int iDelimiterOffset;
            int i;
            int i2;
            boolean z;
            boolean z2;
            String strStringPlus = str;
            t08.checkNotNullParameter(strStringPlus, "input");
            int iIndexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(strStringPlus, 0, 0, 3, null);
            int iIndexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(strStringPlus, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
            Companion companion = Companion;
            int iSchemeDelimiterOffset = companion.schemeDelimiterOffset(strStringPlus, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            boolean z3 = true;
            byte b = -1;
            if (iSchemeDelimiterOffset != -1) {
                if (ulf.startsWith(strStringPlus, "https:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                    this.scheme = "https";
                    iIndexOfFirstNonAsciiWhitespace$default += 6;
                } else {
                    if (!ulf.startsWith(strStringPlus, "http:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = strStringPlus.substring(0, iSchemeDelimiterOffset);
                        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append('\'');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.scheme = "http";
                    iIndexOfFirstNonAsciiWhitespace$default += 5;
                }
            } else {
                if (httpUrl == null) {
                    if (str.length() > 6) {
                        strStringPlus = t08.stringPlus(gmf.take(strStringPlus, 6), "...");
                    }
                    throw new IllegalArgumentException(t08.stringPlus("Expected URL scheme 'http' or 'https' but no scheme was found for ", strStringPlus));
                }
                this.scheme = httpUrl.scheme();
            }
            int iSlashCount = companion.slashCount(strStringPlus, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
            byte b2 = 63;
            byte b3 = BuiltinOptions.SplitOptions;
            if (iSlashCount >= 2 || httpUrl == null || !t08.areEqual(httpUrl.scheme(), this.scheme)) {
                boolean z4 = false;
                boolean z5 = false;
                int i3 = iIndexOfFirstNonAsciiWhitespace$default + iSlashCount;
                while (true) {
                    iDelimiterOffset = Util.delimiterOffset(strStringPlus, "@/\\?#", i3, iIndexOfLastNonAsciiWhitespace$default);
                    byte bCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? strStringPlus.charAt(iDelimiterOffset) : b;
                    if (bCharAt == b || bCharAt == b3 || bCharAt == 47 || bCharAt == 92 || bCharAt == b2) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z4) {
                            i2 = iDelimiterOffset;
                            z = z3;
                            this.encodedPassword += "%40" + Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                        } else {
                            int iDelimiterOffset2 = Util.delimiterOffset(strStringPlus, ':', i3, iDelimiterOffset);
                            Companion companion2 = HttpUrl.Companion;
                            z = z3;
                            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion2, str, i3, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z5) {
                                strCanonicalize$okhttp$default = this.encodedUsername + "%40" + strCanonicalize$okhttp$default;
                            }
                            this.encodedUsername = strCanonicalize$okhttp$default;
                            i2 = iDelimiterOffset;
                            if (iDelimiterOffset2 != i2) {
                                this.encodedPassword = Companion.canonicalize$okhttp$default(companion2, str, iDelimiterOffset2 + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z2 = z;
                            } else {
                                z2 = z4;
                            }
                            z4 = z2;
                            z5 = z;
                        }
                        i3 = i2 + 1;
                        z3 = z;
                        iIndexOfLastNonAsciiWhitespace$default = iIndexOfLastNonAsciiWhitespace$default;
                        b3 = BuiltinOptions.SplitOptions;
                        b2 = 63;
                        b = -1;
                    }
                }
                i = iIndexOfLastNonAsciiWhitespace$default;
                Companion companion3 = Companion;
                int iPortColonOffset = companion3.portColonOffset(strStringPlus, i3, iDelimiterOffset);
                int i4 = iPortColonOffset + 1;
                if (i4 < iDelimiterOffset) {
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, i3, iPortColonOffset, false, 4, null));
                    int port = companion3.parsePort(strStringPlus, i4, iDelimiterOffset);
                    this.port = port;
                    if (port == -1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid URL port: \"");
                        String strSubstring2 = strStringPlus.substring(i4, iDelimiterOffset);
                        t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(strSubstring2);
                        sb2.append('\"');
                        throw new IllegalArgumentException(sb2.toString().toString());
                    }
                } else {
                    Companion companion4 = HttpUrl.Companion;
                    this.host = HostnamesKt.toCanonicalHost(Companion.percentDecode$okhttp$default(companion4, str, i3, iPortColonOffset, false, 4, null));
                    String str2 = this.scheme;
                    t08.checkNotNull(str2);
                    this.port = companion4.defaultPort(str2);
                }
                if (this.host == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Invalid URL host: \"");
                    String strSubstring3 = strStringPlus.substring(i3, iPortColonOffset);
                    t08.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb3.append(strSubstring3);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
                iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
            } else {
                this.encodedUsername = httpUrl.encodedUsername();
                this.encodedPassword = httpUrl.encodedPassword();
                this.host = httpUrl.host();
                this.port = httpUrl.port();
                this.encodedPathSegments.clear();
                this.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
                if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || strStringPlus.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
                i = iIndexOfLastNonAsciiWhitespace$default;
            }
            int i5 = i;
            int iDelimiterOffset3 = Util.delimiterOffset(strStringPlus, "?#", iIndexOfFirstNonAsciiWhitespace$default, i5);
            resolvePath(strStringPlus, iIndexOfFirstNonAsciiWhitespace$default, iDelimiterOffset3);
            if (iDelimiterOffset3 < i5 && strStringPlus.charAt(iDelimiterOffset3) == '?') {
                int iDelimiterOffset4 = Util.delimiterOffset(strStringPlus, '#', iDelimiterOffset3, i5);
                Companion companion5 = HttpUrl.Companion;
                this.encodedQueryNamesAndValues = companion5.toQueryNamesAndValues$okhttp(Companion.canonicalize$okhttp$default(companion5, str, iDelimiterOffset3 + 1, iDelimiterOffset4, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null));
                iDelimiterOffset3 = iDelimiterOffset4;
            }
            if (iDelimiterOffset3 < i5 && strStringPlus.charAt(iDelimiterOffset3) == '#') {
                this.encodedFragment = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, iDelimiterOffset3 + 1, i5, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        @dza
        public final Builder password(@dza String str) {
            t08.checkNotNullParameter(str, "password");
            setEncodedPassword$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, uq9.B1, null));
            return this;
        }

        @dza
        public final Builder port(int i) {
            if (1 > i || i >= 65536) {
                throw new IllegalArgumentException(t08.stringPlus("unexpected port: ", Integer.valueOf(i)).toString());
            }
            setPort$okhttp(i);
            return this;
        }

        @dza
        public final Builder query(@k1b String str) {
            List<String> queryNamesAndValues$okhttp = null;
            if (str != null) {
                Companion companion = HttpUrl.Companion;
                String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.QUERY_ENCODE_SET, false, false, true, false, null, 219, null);
                if (strCanonicalize$okhttp$default != null) {
                    queryNamesAndValues$okhttp = companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
                }
            }
            setEncodedQueryNamesAndValues$okhttp(queryNamesAndValues$okhttp);
            return this;
        }

        @dza
        public final Builder reencodeForUri$okhttp() {
            String host$okhttp = getHost$okhttp();
            setHost$okhttp(host$okhttp == null ? null : new med("[\"<>^`{|}]").replace(host$okhttp, ""));
            int size = getEncodedPathSegments$okhttp().size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                getEncodedPathSegments$okhttp().set(i2, Companion.canonicalize$okhttp$default(HttpUrl.Companion, getEncodedPathSegments$okhttp().get(i2), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, null, rb2.i, null));
            }
            List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
            if (encodedQueryNamesAndValues$okhttp != null) {
                int size2 = encodedQueryNamesAndValues$okhttp.size();
                while (i < size2) {
                    int i3 = i + 1;
                    String str = encodedQueryNamesAndValues$okhttp.get(i);
                    encodedQueryNamesAndValues$okhttp.set(i, str == null ? null : Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, null, rb2.s, null));
                    i = i3;
                }
            }
            String encodedFragment$okhttp = getEncodedFragment$okhttp();
            setEncodedFragment$okhttp(encodedFragment$okhttp != null ? Companion.canonicalize$okhttp$default(HttpUrl.Companion, encodedFragment$okhttp, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, null, uq9.t1, null) : null);
            return this;
        }

        @dza
        public final Builder removeAllEncodedQueryParameters(@dza String str) {
            t08.checkNotNullParameter(str, "encodedName");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
            return this;
        }

        @dza
        public final Builder removeAllQueryParameters(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            if (getEncodedQueryNamesAndValues$okhttp() == null) {
                return this;
            }
            removeAllCanonicalQueryParameters(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
            return this;
        }

        @dza
        public final Builder removePathSegment(int i) {
            getEncodedPathSegments$okhttp().remove(i);
            if (getEncodedPathSegments$okhttp().isEmpty()) {
                getEncodedPathSegments$okhttp().add("");
            }
            return this;
        }

        @dza
        public final Builder scheme(@dza String str) {
            t08.checkNotNullParameter(str, "scheme");
            if (ulf.equals(str, "http", true)) {
                setScheme$okhttp("http");
            } else {
                if (!ulf.equals(str, "https", true)) {
                    throw new IllegalArgumentException(t08.stringPlus("unexpected scheme: ", str));
                }
                setScheme$okhttp("https");
            }
            return this;
        }

        public final void setEncodedFragment$okhttp(@k1b String str) {
            this.encodedFragment = str;
        }

        public final void setEncodedPassword$okhttp(@dza String str) {
            t08.checkNotNullParameter(str, "<set-?>");
            this.encodedPassword = str;
        }

        @dza
        public final Builder setEncodedPathSegment(int i, @dza String str) {
            t08.checkNotNullParameter(str, "encodedPathSegment");
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, null, 243, null);
            getEncodedPathSegments$okhttp().set(i, strCanonicalize$okhttp$default);
            if (isDot(strCanonicalize$okhttp$default) || isDotDot(strCanonicalize$okhttp$default)) {
                throw new IllegalArgumentException(t08.stringPlus("unexpected path segment: ", str).toString());
            }
            return this;
        }

        public final void setEncodedQueryNamesAndValues$okhttp(@k1b List<String> list) {
            this.encodedQueryNamesAndValues = list;
        }

        @dza
        public final Builder setEncodedQueryParameter(@dza String str, @k1b String str2) {
            t08.checkNotNullParameter(str, "encodedName");
            removeAllEncodedQueryParameters(str);
            addEncodedQueryParameter(str, str2);
            return this;
        }

        public final void setEncodedUsername$okhttp(@dza String str) {
            t08.checkNotNullParameter(str, "<set-?>");
            this.encodedUsername = str;
        }

        public final void setHost$okhttp(@k1b String str) {
            this.host = str;
        }

        @dza
        public final Builder setPathSegment(int i, @dza String str) {
            t08.checkNotNullParameter(str, "pathSegment");
            String strCanonicalize$okhttp$default = Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, false, false, false, false, null, uq9.B1, null);
            if (isDot(strCanonicalize$okhttp$default) || isDotDot(strCanonicalize$okhttp$default)) {
                throw new IllegalArgumentException(t08.stringPlus("unexpected path segment: ", str).toString());
            }
            getEncodedPathSegments$okhttp().set(i, strCanonicalize$okhttp$default);
            return this;
        }

        public final void setPort$okhttp(int i) {
            this.port = i;
        }

        @dza
        public final Builder setQueryParameter(@dza String str, @k1b String str2) {
            t08.checkNotNullParameter(str, "name");
            removeAllQueryParameters(str);
            addQueryParameter(str, str2);
            return this;
        }

        public final void setScheme$okhttp(@k1b String str) {
            this.scheme = str;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
        @dza
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (getScheme$okhttp() != null) {
                sb.append(getScheme$okhttp());
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (getEncodedUsername$okhttp().length() > 0 || getEncodedPassword$okhttp().length() > 0) {
                sb.append(getEncodedUsername$okhttp());
                if (getEncodedPassword$okhttp().length() > 0) {
                    sb.append(':');
                    sb.append(getEncodedPassword$okhttp());
                }
                sb.append('@');
            }
            if (getHost$okhttp() != null) {
                String host$okhttp = getHost$okhttp();
                t08.checkNotNull(host$okhttp);
                if (zlf.contains$default((CharSequence) host$okhttp, ':', false, 2, (Object) null)) {
                    sb.append(g2.k);
                    sb.append(getHost$okhttp());
                    sb.append(g2.l);
                } else {
                    sb.append(getHost$okhttp());
                }
            }
            if (getPort$okhttp() != -1 || getScheme$okhttp() != null) {
                int iEffectivePort = effectivePort();
                if (getScheme$okhttp() != null) {
                    Companion companion = HttpUrl.Companion;
                    String scheme$okhttp = getScheme$okhttp();
                    t08.checkNotNull(scheme$okhttp);
                    if (iEffectivePort != companion.defaultPort(scheme$okhttp)) {
                        sb.append(':');
                        sb.append(iEffectivePort);
                    }
                } else {
                    sb.append(':');
                    sb.append(iEffectivePort);
                }
            }
            Companion companion2 = HttpUrl.Companion;
            companion2.toPathString$okhttp(getEncodedPathSegments$okhttp(), sb);
            if (getEncodedQueryNamesAndValues$okhttp() != null) {
                sb.append('?');
                List<String> encodedQueryNamesAndValues$okhttp = getEncodedQueryNamesAndValues$okhttp();
                t08.checkNotNull(encodedQueryNamesAndValues$okhttp);
                companion2.toQueryString$okhttp(encodedQueryNamesAndValues$okhttp, sb);
            }
            if (getEncodedFragment$okhttp() != null) {
                sb.append('#');
                sb.append(getEncodedFragment$okhttp());
            }
            String string = sb.toString();
            t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        @dza
        public final Builder username(@dza String str) {
            t08.checkNotNullParameter(str, o77.c);
            setEncodedUsername$okhttp(Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, uq9.B1, null));
            return this;
        }

        private final Builder addPathSegments(String str, boolean z) {
            int i = 0;
            do {
                int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i, str.length());
                push(str, i, iDelimiterOffset, iDelimiterOffset < str.length(), z);
                i = iDelimiterOffset + 1;
            } while (i <= str.length());
            return this;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ String canonicalize$okhttp$default(Companion companion, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            return companion.canonicalize$okhttp(str, (i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? str.length() : i2, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? null : charset);
        }

        private final boolean isPercentEncoded(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && Util.parseHexDigit(str.charAt(i + 1)) != -1 && Util.parseHexDigit(str.charAt(i3)) != -1;
        }

        public static /* synthetic */ String percentDecode$okhttp$default(Companion companion, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return companion.percentDecode$okhttp(str, i, i2, z);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0067  */
        /* JADX WARN: Code duplicated, block: B:40:0x0069  */
        /* JADX WARN: Code duplicated, block: B:43:0x0071  */
        /* JADX WARN: Code duplicated, block: B:49:0x008a  */
        /* JADX WARN: Code duplicated, block: B:52:0x0093 A[LOOP:1: B:50:0x008d->B:52:0x0093, LOOP_END] */
        private final void writeCanonicalized(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
            int iCharCount = i;
            Buffer buffer2 = null;
            while (iCharCount < i2) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z3) {
                        buffer.writeUtf8(z ? "+" : "%2B");
                    } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || zlf.contains$default((CharSequence) str2, (char) iCodePointAt, false, 2, (Object) null))) {
                        if (buffer2 == null) {
                            buffer2 = new Buffer();
                        }
                        if (charset != null || t08.areEqual(charset, StandardCharsets.UTF_8)) {
                            buffer2.writeUtf8CodePoint(iCodePointAt);
                        } else {
                            buffer2.writeString(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!buffer2.exhausted()) {
                            byte b = buffer2.readByte();
                            buffer.writeByte(37);
                            buffer.writeByte((int) HttpUrl.HEX_DIGITS[((b & 255) >> 4) & 15]);
                            buffer.writeByte((int) HttpUrl.HEX_DIGITS[b & 15]);
                        }
                    } else {
                        if (iCodePointAt == 37) {
                            if (z) {
                                if (z2) {
                                    if (!isPercentEncoded(str, iCharCount, i2)) {
                                    }
                                }
                            }
                            if (buffer2 == null) {
                                buffer2 = new Buffer();
                            }
                            if (charset != null) {
                                buffer2.writeUtf8CodePoint(iCodePointAt);
                            } else {
                                buffer2.writeUtf8CodePoint(iCodePointAt);
                            }
                            while (!buffer2.exhausted()) {
                                byte b2 = buffer2.readByte();
                                buffer.writeByte(37);
                                buffer.writeByte((int) HttpUrl.HEX_DIGITS[((b2 & 255) >> 4) & 15]);
                                buffer.writeByte((int) HttpUrl.HEX_DIGITS[b2 & 15]);
                            }
                        }
                        buffer.writeUtf8CodePoint(iCodePointAt);
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void writePercentDecoded(Buffer buffer, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                int iCodePointAt = str.codePointAt(i);
                if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                    int hexDigit = Util.parseHexDigit(str.charAt(i + 1));
                    int hexDigit2 = Util.parseHexDigit(str.charAt(i3));
                    if (hexDigit == -1 || hexDigit2 == -1) {
                        buffer.writeUtf8CodePoint(iCodePointAt);
                        i += Character.charCount(iCodePointAt);
                    } else {
                        buffer.writeByte((hexDigit << 4) + hexDigit2);
                        i = Character.charCount(iCodePointAt) + i3;
                    }
                } else if (iCodePointAt == 43 && z) {
                    buffer.writeByte(32);
                    i++;
                } else {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                    i += Character.charCount(iCodePointAt);
                }
            }
        }

        @fb8(name = "-deprecated_get")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "url.toHttpUrl()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrl"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m3681deprecated_get(@dza String str) {
            t08.checkNotNullParameter(str, "url");
            return get(str);
        }

        @fb8(name = "-deprecated_parse")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @k1b
        /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
        public final HttpUrl m3684deprecated_parse(@dza String str) {
            t08.checkNotNullParameter(str, "url");
            return parse(str);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0041  */
        @dza
        public final String canonicalize$okhttp(@dza String str, int i, int i2, @dza String str2, boolean z, boolean z2, boolean z3, boolean z4, @k1b Charset charset) throws EOFException {
            t08.checkNotNullParameter(str, "<this>");
            t08.checkNotNullParameter(str2, "encodeSet");
            int iCharCount = i;
            while (true) {
                if (iCharCount >= i2) {
                    String strSubstring = str.substring(i, i2);
                    t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring;
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || zlf.contains$default((CharSequence) str2, (char) iCodePointAt, false, 2, (Object) null))) {
                    break;
                }
                if (iCodePointAt == 37) {
                    if (!z) {
                        break;
                    }
                    if (z2) {
                        if (isPercentEncoded(str, iCharCount, i2)) {
                        }
                    }
                    if (iCodePointAt == 43) {
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                } else if (iCodePointAt == 43 || !z3) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, iCharCount);
                writeCanonicalized(buffer, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return buffer.readUtf8();
            }
            Buffer buffer2 = new Buffer();
            buffer2.writeUtf8(str, i, iCharCount);
            writeCanonicalized(buffer2, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return buffer2.readUtf8();
        }

        @lb8
        public final int defaultPort(@dza String str) {
            t08.checkNotNullParameter(str, "scheme");
            if (t08.areEqual(str, "http")) {
                return 80;
            }
            return t08.areEqual(str, "https") ? 443 : -1;
        }

        @lb8
        @fb8(name = "get")
        @dza
        public final HttpUrl get(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            return new Builder().parse$okhttp(null, str).build();
        }

        @lb8
        @fb8(name = "parse")
        @k1b
        public final HttpUrl parse(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @dza
        public final String percentDecode$okhttp(@dza String str, int i, int i2, boolean z) {
            t08.checkNotNullParameter(str, "<this>");
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char cCharAt = str.charAt(i3);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(str, i, i3);
                    writePercentDecoded(buffer, str, i3, i2, z);
                    return buffer.readUtf8();
                }
                i3 = i4;
            }
            String strSubstring = str.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void toPathString$okhttp(@dza List<String> list, @dza StringBuilder sb) {
            t08.checkNotNullParameter(list, "<this>");
            t08.checkNotNullParameter(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(tqh.j);
                sb.append(list.get(i));
            }
        }

        @dza
        public final List<String> toQueryNamesAndValues$okhttp(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int iIndexOf$default = zlf.indexOf$default((CharSequence) str, '&', i, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = str.length();
                }
                int i2 = iIndexOf$default;
                int iIndexOf$default2 = zlf.indexOf$default((CharSequence) str, '=', i, false, 4, (Object) null);
                if (iIndexOf$default2 == -1 || iIndexOf$default2 > i2) {
                    String strSubstring = str.substring(i, i2);
                    t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i, iIndexOf$default2);
                    t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iIndexOf$default2 + 1, i2);
                    t08.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i = i2 + 1;
            }
            return arrayList;
        }

        public final void toQueryString$okhttp(@dza List<String> list, @dza StringBuilder sb) {
            t08.checkNotNullParameter(list, "<this>");
            t08.checkNotNullParameter(sb, "out");
            ju7 ju7VarStep = y6d.step(y6d.until(0, list.size()), 2);
            int first = ju7VarStep.getFirst();
            int last = ju7VarStep.getLast();
            int step = ju7VarStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                return;
            }
            while (true) {
                int i = first + step;
                String str = list.get(first);
                String str2 = list.get(first + 1);
                if (first > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (first == last) {
                    return;
                } else {
                    first = i;
                }
            }
        }

        private Companion() {
        }

        @fb8(name = "-deprecated_get")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @k1b
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m3683deprecated_get(@dza URL url) {
            t08.checkNotNullParameter(url, "url");
            return get(url);
        }

        @lb8
        @fb8(name = "get")
        @k1b
        public final HttpUrl get(@dza URL url) {
            t08.checkNotNullParameter(url, "<this>");
            String string = url.toString();
            t08.checkNotNullExpressionValue(string, "toString()");
            return parse(string);
        }

        @fb8(name = "-deprecated_get")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "uri.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @k1b
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final HttpUrl m3682deprecated_get(@dza URI uri) {
            t08.checkNotNullParameter(uri, a.j);
            return get(uri);
        }

        @lb8
        @fb8(name = "get")
        @k1b
        public final HttpUrl get(@dza URI uri) {
            t08.checkNotNullParameter(uri, "<this>");
            String string = uri.toString();
            t08.checkNotNullExpressionValue(string, "toString()");
            return parse(string);
        }
    }

    public HttpUrl(@dza String str, @dza String str2, @dza String str3, @dza String str4, int i, @dza List<String> list, @k1b List<String> list2, @k1b String str5, @dza String str6) {
        t08.checkNotNullParameter(str, "scheme");
        t08.checkNotNullParameter(str2, o77.c);
        t08.checkNotNullParameter(str3, "password");
        t08.checkNotNullParameter(str4, "host");
        t08.checkNotNullParameter(list, "pathSegments");
        t08.checkNotNullParameter(str6, "url");
        this.scheme = str;
        this.username = str2;
        this.password = str3;
        this.host = str4;
        this.port = i;
        this.pathSegments = list;
        this.queryNamesAndValues = list2;
        this.fragment = str5;
        this.url = str6;
        this.isHttps = t08.areEqual(str, "https");
    }

    @lb8
    public static final int defaultPort(@dza String str) {
        return Companion.defaultPort(str);
    }

    @lb8
    @fb8(name = "get")
    @dza
    public static final HttpUrl get(@dza String str) {
        return Companion.get(str);
    }

    @lb8
    @fb8(name = "parse")
    @k1b
    public static final HttpUrl parse(@dza String str) {
        return Companion.parse(str);
    }

    @fb8(name = "-deprecated_encodedFragment")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "encodedFragment", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_encodedFragment, reason: not valid java name */
    public final String m3662deprecated_encodedFragment() {
        return encodedFragment();
    }

    @fb8(name = "-deprecated_encodedPassword")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "encodedPassword", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_encodedPassword, reason: not valid java name */
    public final String m3663deprecated_encodedPassword() {
        return encodedPassword();
    }

    @fb8(name = "-deprecated_encodedPath")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "encodedPath", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_encodedPath, reason: not valid java name */
    public final String m3664deprecated_encodedPath() {
        return encodedPath();
    }

    @fb8(name = "-deprecated_encodedPathSegments")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "encodedPathSegments", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_encodedPathSegments, reason: not valid java name */
    public final List<String> m3665deprecated_encodedPathSegments() {
        return encodedPathSegments();
    }

    @fb8(name = "-deprecated_encodedQuery")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "encodedQuery", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_encodedQuery, reason: not valid java name */
    public final String m3666deprecated_encodedQuery() {
        return encodedQuery();
    }

    @fb8(name = "-deprecated_encodedUsername")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "encodedUsername", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_encodedUsername, reason: not valid java name */
    public final String m3667deprecated_encodedUsername() {
        return encodedUsername();
    }

    @fb8(name = "-deprecated_fragment")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "fragment", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_fragment, reason: not valid java name */
    public final String m3668deprecated_fragment() {
        return this.fragment;
    }

    @fb8(name = "-deprecated_host")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "host", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_host, reason: not valid java name */
    public final String m3669deprecated_host() {
        return this.host;
    }

    @fb8(name = "-deprecated_password")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "password", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_password, reason: not valid java name */
    public final String m3670deprecated_password() {
        return this.password;
    }

    @fb8(name = "-deprecated_pathSegments")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "pathSegments", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_pathSegments, reason: not valid java name */
    public final List<String> m3671deprecated_pathSegments() {
        return this.pathSegments;
    }

    @fb8(name = "-deprecated_pathSize")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "pathSize", imports = {}))
    /* JADX INFO: renamed from: -deprecated_pathSize, reason: not valid java name */
    public final int m3672deprecated_pathSize() {
        return pathSize();
    }

    @fb8(name = "-deprecated_port")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "port", imports = {}))
    /* JADX INFO: renamed from: -deprecated_port, reason: not valid java name */
    public final int m3673deprecated_port() {
        return this.port;
    }

    @fb8(name = "-deprecated_query")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = SearchIntents.EXTRA_QUERY, imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_query, reason: not valid java name */
    public final String m3674deprecated_query() {
        return query();
    }

    @fb8(name = "-deprecated_queryParameterNames")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "queryParameterNames", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_queryParameterNames, reason: not valid java name */
    public final Set<String> m3675deprecated_queryParameterNames() {
        return queryParameterNames();
    }

    @fb8(name = "-deprecated_querySize")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "querySize", imports = {}))
    /* JADX INFO: renamed from: -deprecated_querySize, reason: not valid java name */
    public final int m3676deprecated_querySize() {
        return querySize();
    }

    @fb8(name = "-deprecated_scheme")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "scheme", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m3677deprecated_scheme() {
        return this.scheme;
    }

    @fb8(name = "-deprecated_uri")
    @qz3(level = uz3.ERROR, message = "moved to toUri()", replaceWith = @bkd(expression = "toUri()", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_uri, reason: not valid java name */
    public final URI m3678deprecated_uri() {
        return uri();
    }

    @fb8(name = "-deprecated_url")
    @qz3(level = uz3.ERROR, message = "moved to toUrl()", replaceWith = @bkd(expression = "toUrl()", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final URL m3679deprecated_url() {
        return url();
    }

    @fb8(name = "-deprecated_username")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = o77.c, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_username, reason: not valid java name */
    public final String m3680deprecated_username() {
        return this.username;
    }

    @fb8(name = "encodedFragment")
    @k1b
    public final String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        String strSubstring = this.url.substring(zlf.indexOf$default((CharSequence) this.url, '#', 0, false, 6, (Object) null) + 1);
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    @fb8(name = "encodedPassword")
    @dza
    public final String encodedPassword() {
        if (this.password.length() == 0) {
            return "";
        }
        String strSubstring = this.url.substring(zlf.indexOf$default((CharSequence) this.url, ':', this.scheme.length() + 3, false, 4, (Object) null) + 1, zlf.indexOf$default((CharSequence) this.url, '@', 0, false, 6, (Object) null));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @fb8(name = "encodedPath")
    @dza
    public final String encodedPath() {
        int iIndexOf$default = zlf.indexOf$default((CharSequence) this.url, tqh.j, this.scheme.length() + 3, false, 4, (Object) null);
        String str = this.url;
        String strSubstring = this.url.substring(iIndexOf$default, Util.delimiterOffset(str, "?#", iIndexOf$default, str.length()));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @fb8(name = "encodedPathSegments")
    @dza
    public final List<String> encodedPathSegments() {
        int iIndexOf$default = zlf.indexOf$default((CharSequence) this.url, tqh.j, this.scheme.length() + 3, false, 4, (Object) null);
        String str = this.url;
        int iDelimiterOffset = Util.delimiterOffset(str, "?#", iIndexOf$default, str.length());
        ArrayList arrayList = new ArrayList();
        while (iIndexOf$default < iDelimiterOffset) {
            int i = iIndexOf$default + 1;
            int iDelimiterOffset2 = Util.delimiterOffset(this.url, tqh.j, i, iDelimiterOffset);
            String strSubstring = this.url.substring(i, iDelimiterOffset2);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iIndexOf$default = iDelimiterOffset2;
        }
        return arrayList;
    }

    @fb8(name = "encodedQuery")
    @k1b
    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int iIndexOf$default = zlf.indexOf$default((CharSequence) this.url, '?', 0, false, 6, (Object) null) + 1;
        String str = this.url;
        String strSubstring = this.url.substring(iIndexOf$default, Util.delimiterOffset(str, '#', iIndexOf$default, str.length()));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @fb8(name = "encodedUsername")
    @dza
    public final String encodedUsername() {
        if (this.username.length() == 0) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        String strSubstring = this.url.substring(length, Util.delimiterOffset(str, ":@", length, str.length()));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof HttpUrl) && t08.areEqual(((HttpUrl) obj).url, this.url);
    }

    @fb8(name = "fragment")
    @k1b
    public final String fragment() {
        return this.fragment;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @fb8(name = "host")
    @dza
    public final String host() {
        return this.host;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    @dza
    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.setScheme$okhttp(this.scheme);
        builder.setEncodedUsername$okhttp(encodedUsername());
        builder.setEncodedPassword$okhttp(encodedPassword());
        builder.setHost$okhttp(this.host);
        builder.setPort$okhttp(this.port != Companion.defaultPort(this.scheme) ? this.port : -1);
        builder.getEncodedPathSegments$okhttp().clear();
        builder.getEncodedPathSegments$okhttp().addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        builder.setEncodedFragment$okhttp(encodedFragment());
        return builder;
    }

    @fb8(name = "password")
    @dza
    public final String password() {
        return this.password;
    }

    @fb8(name = "pathSegments")
    @dza
    public final List<String> pathSegments() {
        return this.pathSegments;
    }

    @fb8(name = "pathSize")
    public final int pathSize() {
        return this.pathSegments.size();
    }

    @fb8(name = "port")
    public final int port() {
        return this.port;
    }

    @fb8(name = SearchIntents.EXTRA_QUERY)
    @k1b
    public final String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Companion.toQueryString$okhttp(this.queryNamesAndValues, sb);
        return sb.toString();
    }

    @k1b
    public final String queryParameter(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            return null;
        }
        ju7 ju7VarStep = y6d.step(y6d.until(0, list.size()), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i = first + step;
                if (t08.areEqual(str, this.queryNamesAndValues.get(first))) {
                    return this.queryNamesAndValues.get(first + 1);
                }
                if (first != last) {
                    first = i;
                }
            }
        }
        return null;
    }

    @dza
    public final String queryParameterName(int i) {
        List<String> list = this.queryNamesAndValues;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = list.get(i * 2);
        t08.checkNotNull(str);
        return str;
    }

    @fb8(name = "queryParameterNames")
    @dza
    public final Set<String> queryParameterNames() {
        if (this.queryNamesAndValues == null) {
            return vne.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.queryNamesAndValues.size()), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i = first + step;
                String str = this.queryNamesAndValues.get(first);
                t08.checkNotNull(str);
                linkedHashSet.add(str);
                if (first == last) {
                    break;
                }
                first = i;
            }
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        t08.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @k1b
    public final String queryParameterValue(int i) {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @dza
    public final List<String> queryParameterValues(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        if (this.queryNamesAndValues == null) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.queryNamesAndValues.size()), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i = first + step;
                if (t08.areEqual(str, this.queryNamesAndValues.get(first))) {
                    arrayList.add(this.queryNamesAndValues.get(first + 1));
                }
                if (first == last) {
                    break;
                }
                first = i;
            }
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        t08.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(result)");
        return listUnmodifiableList;
    }

    @fb8(name = "querySize")
    public final int querySize() {
        List<String> list = this.queryNamesAndValues;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @dza
    public final String redact() {
        Builder builderNewBuilder = newBuilder("/...");
        t08.checkNotNull(builderNewBuilder);
        return builderNewBuilder.username("").password("").build().toString();
    }

    @k1b
    public final HttpUrl resolve(@dza String str) {
        t08.checkNotNullParameter(str, "link");
        Builder builderNewBuilder = newBuilder(str);
        if (builderNewBuilder == null) {
            return null;
        }
        return builderNewBuilder.build();
    }

    @fb8(name = "scheme")
    @dza
    public final String scheme() {
        return this.scheme;
    }

    @dza
    public String toString() {
        return this.url;
    }

    @k1b
    public final String topPrivateDomain() {
        if (Util.canParseAsIpAddress(this.host)) {
            return null;
        }
        return PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }

    @fb8(name = a.j)
    @dza
    public final URI uri() {
        String string = newBuilder().reencodeForUri$okhttp().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new med("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                t08.checkNotNullExpressionValue(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    @fb8(name = "url")
    @dza
    public final URL url() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @fb8(name = o77.c)
    @dza
    public final String username() {
        return this.username;
    }

    @lb8
    @fb8(name = "get")
    @k1b
    public static final HttpUrl get(@dza URI uri) {
        return Companion.get(uri);
    }

    @lb8
    @fb8(name = "get")
    @k1b
    public static final HttpUrl get(@dza URL url) {
        return Companion.get(url);
    }

    @k1b
    public final Builder newBuilder(@dza String str) {
        t08.checkNotNullParameter(str, "link");
        try {
            return new Builder().parse$okhttp(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
