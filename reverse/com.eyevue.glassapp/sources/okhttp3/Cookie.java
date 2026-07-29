package okhttp3;

import com.haibin.calendarview.b;
import defpackage.bkd;
import defpackage.cf7;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.mb7;
import defpackage.med;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.rc4;
import defpackage.t08;
import defpackage.t82;
import defpackage.tqh;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.zlf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes7.dex */
public final class Cookie {

    @dza
    private final String domain;
    private final long expiresAt;
    private final boolean hostOnly;
    private final boolean httpOnly;

    @dza
    private final String name;

    @dza
    private final String path;
    private final boolean persistent;
    private final boolean secure;

    @dza
    private final String value;

    @dza
    public static final Companion Companion = new Companion(null);
    private static final Pattern YEAR_PATTERN = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern MONTH_PATTERN = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern DAY_OF_MONTH_PATTERN = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public static final class Builder {

        @k1b
        private String domain;
        private boolean hostOnly;
        private boolean httpOnly;

        @k1b
        private String name;
        private boolean persistent;
        private boolean secure;

        @k1b
        private String value;
        private long expiresAt = DatesKt.MAX_DATE;

        @dza
        private String path = rc4.b;

        @dza
        public final Cookie build() {
            String str = this.name;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.value;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j = this.expiresAt;
            String str3 = this.domain;
            if (str3 != null) {
                return new Cookie(str, str2, j, str3, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        @dza
        public final Builder domain(@dza String str) {
            t08.checkNotNullParameter(str, "domain");
            return domain(str, false);
        }

        @dza
        public final Builder expiresAt(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > DatesKt.MAX_DATE) {
                j = 253402300799999L;
            }
            this.expiresAt = j;
            this.persistent = true;
            return this;
        }

        @dza
        public final Builder hostOnlyDomain(@dza String str) {
            t08.checkNotNullParameter(str, "domain");
            return domain(str, true);
        }

        @dza
        public final Builder httpOnly() {
            this.httpOnly = true;
            return this;
        }

        @dza
        public final Builder name(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            if (!t08.areEqual(zlf.trim((CharSequence) str).toString(), str)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.name = str;
            return this;
        }

        @dza
        public final Builder path(@dza String str) {
            t08.checkNotNullParameter(str, "path");
            if (!ulf.startsWith$default(str, rc4.b, false, 2, null)) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.path = str;
            return this;
        }

        @dza
        public final Builder secure() {
            this.secure = true;
            return this;
        }

        @dza
        public final Builder value(@dza String str) {
            t08.checkNotNullParameter(str, "value");
            if (!t08.areEqual(zlf.trim((CharSequence) str).toString(), str)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.value = str;
            return this;
        }

        private final Builder domain(String str, boolean z) {
            String canonicalHost = HostnamesKt.toCanonicalHost(str);
            if (canonicalHost == null) {
                throw new IllegalArgumentException(t08.stringPlus("unexpected domain: ", str));
            }
            this.domain = canonicalHost;
            this.hostOnly = z;
            return this;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private final int dateCharacterOffset(String str, int i, int i2, boolean z) {
            while (i < i2) {
                int i3 = i + 1;
                char cCharAt = str.charAt(i);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt <= '9' && '0' <= cCharAt) || ((cCharAt <= 'z' && 'a' <= cCharAt) || ((cCharAt <= 'Z' && 'A' <= cCharAt) || cCharAt == ':'))) == (!z)) {
                    return i;
                }
                i = i3;
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean domainMatch(String str, String str2) {
            if (t08.areEqual(str, str2)) {
                return true;
            }
            return ulf.endsWith$default(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.canParseAsIpAddress(str);
        }

        private final String parseDomain(String str) {
            if (ulf.endsWith$default(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String canonicalHost = HostnamesKt.toCanonicalHost(zlf.removePrefix(str, (CharSequence) "."));
            if (canonicalHost != null) {
                return canonicalHost;
            }
            throw new IllegalArgumentException();
        }

        private final long parseExpires(String str, int i, int i2) {
            int iDateCharacterOffset = dateCharacterOffset(str, i, i2, false);
            Matcher matcher = Cookie.TIME_PATTERN.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int iIndexOf$default = -1;
            int i6 = -1;
            int i7 = -1;
            while (iDateCharacterOffset < i2) {
                int iDateCharacterOffset2 = dateCharacterOffset(str, iDateCharacterOffset + 1, i2, true);
                matcher.region(iDateCharacterOffset, iDateCharacterOffset2);
                if (i4 == -1 && matcher.usePattern(Cookie.TIME_PATTERN).matches()) {
                    String strGroup = matcher.group(1);
                    t08.checkNotNullExpressionValue(strGroup, "matcher.group(1)");
                    i4 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    t08.checkNotNullExpressionValue(strGroup2, "matcher.group(2)");
                    i6 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    t08.checkNotNullExpressionValue(strGroup3, "matcher.group(3)");
                    i7 = Integer.parseInt(strGroup3);
                } else if (i5 == -1 && matcher.usePattern(Cookie.DAY_OF_MONTH_PATTERN).matches()) {
                    String strGroup4 = matcher.group(1);
                    t08.checkNotNullExpressionValue(strGroup4, "matcher.group(1)");
                    i5 = Integer.parseInt(strGroup4);
                } else if (iIndexOf$default == -1 && matcher.usePattern(Cookie.MONTH_PATTERN).matches()) {
                    String strGroup5 = matcher.group(1);
                    t08.checkNotNullExpressionValue(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    t08.checkNotNullExpressionValue(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = Cookie.MONTH_PATTERN.pattern();
                    t08.checkNotNullExpressionValue(strPattern, "MONTH_PATTERN.pattern()");
                    iIndexOf$default = zlf.indexOf$default((CharSequence) strPattern, lowerCase, 0, false, 6, (Object) null) / 4;
                } else if (i3 == -1 && matcher.usePattern(Cookie.YEAR_PATTERN).matches()) {
                    String strGroup6 = matcher.group(1);
                    t08.checkNotNullExpressionValue(strGroup6, "matcher.group(1)");
                    i3 = Integer.parseInt(strGroup6);
                }
                iDateCharacterOffset = dateCharacterOffset(str, iDateCharacterOffset2 + 1, i2, false);
            }
            if (70 <= i3 && i3 < 100) {
                i3 += b.T0;
            }
            if (i3 >= 0 && i3 < 70) {
                i3 += 2000;
            }
            if (i3 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iIndexOf$default == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i5 || i5 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i4 < 0 || i4 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i6 < 0 || i6 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i7 < 0 || i7 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, iIndexOf$default - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i6);
            gregorianCalendar.set(13, i7);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long parseMaxAge(String str) {
            try {
                long j = Long.parseLong(str);
                if (j <= 0) {
                    return Long.MIN_VALUE;
                }
                return j;
            } catch (NumberFormatException e) {
                if (new med("-?\\d+").matches(str)) {
                    return ulf.startsWith$default(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean pathMatch(HttpUrl httpUrl, String str) {
            String strEncodedPath = httpUrl.encodedPath();
            if (t08.areEqual(strEncodedPath, str)) {
                return true;
            }
            return ulf.startsWith$default(strEncodedPath, str, false, 2, null) && (ulf.endsWith$default(str, rc4.b, false, 2, null) || strEncodedPath.charAt(str.length()) == '/');
        }

        @lb8
        @k1b
        public final Cookie parse(@dza HttpUrl httpUrl, @dza String str) {
            t08.checkNotNullParameter(httpUrl, "url");
            t08.checkNotNullParameter(str, "setCookie");
            return parse$okhttp(System.currentTimeMillis(), httpUrl, str);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00d7 A[PHI: r1
          0x00d7: PHI (r1v23 long) = (r1v7 long), (r1v11 long) binds: [B:42:0x00d5, B:53:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
        @k1b
        public final Cookie parse$okhttp(long j, @dza HttpUrl httpUrl, @dza String str) {
            long j2;
            long j3;
            Cookie cookie;
            String str2;
            String str3;
            t08.checkNotNullParameter(httpUrl, "url");
            t08.checkNotNullParameter(str, "setCookie");
            int iDelimiterOffset$default = Util.delimiterOffset$default(str, tqh.l, 0, 0, 6, (Object) null);
            int iDelimiterOffset$default2 = Util.delimiterOffset$default(str, '=', 0, iDelimiterOffset$default, 2, (Object) null);
            if (iDelimiterOffset$default2 == iDelimiterOffset$default) {
                return null;
            }
            String strTrimSubstring$default = Util.trimSubstring$default(str, 0, iDelimiterOffset$default2, 1, null);
            if (strTrimSubstring$default.length() == 0 || Util.indexOfControlOrNonAscii(strTrimSubstring$default) != -1) {
                return null;
            }
            String strTrimSubstring = Util.trimSubstring(str, iDelimiterOffset$default2 + 1, iDelimiterOffset$default);
            if (Util.indexOfControlOrNonAscii(strTrimSubstring) != -1) {
                return null;
            }
            int i = iDelimiterOffset$default + 1;
            int length = str.length();
            String domain = null;
            String str4 = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = true;
            long maxAge = -1;
            long expires = DatesKt.MAX_DATE;
            while (i < length) {
                int iDelimiterOffset = Util.delimiterOffset(str, tqh.l, i, length);
                int iDelimiterOffset2 = Util.delimiterOffset(str, '=', i, iDelimiterOffset);
                String strTrimSubstring2 = Util.trimSubstring(str, i, iDelimiterOffset2);
                String strTrimSubstring3 = iDelimiterOffset2 < iDelimiterOffset ? Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset) : "";
                if (ulf.equals(strTrimSubstring2, "expires", true)) {
                    try {
                        expires = parseExpires(strTrimSubstring3, 0, strTrimSubstring3.length());
                        z3 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (ulf.equals(strTrimSubstring2, "max-age", true)) {
                    maxAge = parseMaxAge(strTrimSubstring3);
                    z3 = true;
                } else if (ulf.equals(strTrimSubstring2, "domain", true)) {
                    domain = parseDomain(strTrimSubstring3);
                    z4 = false;
                } else if (ulf.equals(strTrimSubstring2, "path", true)) {
                    str4 = strTrimSubstring3;
                } else if (ulf.equals(strTrimSubstring2, "secure", true)) {
                    z = true;
                } else if (ulf.equals(strTrimSubstring2, "httponly", true)) {
                    z2 = true;
                }
                i = iDelimiterOffset + 1;
            }
            long j4 = Long.MIN_VALUE;
            if (maxAge == Long.MIN_VALUE) {
                j2 = j4;
            } else if (maxAge != -1) {
                j4 = j + (maxAge <= 9223372036854775L ? maxAge * ((long) 1000) : Long.MAX_VALUE);
                if (j4 >= j) {
                    j3 = DatesKt.MAX_DATE;
                    if (j4 <= DatesKt.MAX_DATE) {
                        j2 = j4;
                    }
                } else {
                    j3 = DatesKt.MAX_DATE;
                }
                j2 = j3;
            } else {
                j2 = expires;
            }
            String strHost = httpUrl.host();
            if (domain == null) {
                str2 = strHost;
                cookie = null;
            } else {
                if (!domainMatch(strHost, domain)) {
                    return null;
                }
                cookie = null;
                str2 = domain;
            }
            if (strHost.length() != str2.length() && PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(str2) == null) {
                return cookie;
            }
            String strSubstring = rc4.b;
            String str5 = str4;
            if (str5 == null || !ulf.startsWith$default(str5, rc4.b, false, 2, cookie)) {
                String strEncodedPath = httpUrl.encodedPath();
                int iLastIndexOf$default = zlf.lastIndexOf$default((CharSequence) strEncodedPath, tqh.j, 0, false, 6, (Object) null);
                if (iLastIndexOf$default != 0) {
                    strSubstring = strEncodedPath.substring(0, iLastIndexOf$default);
                    t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str3 = strSubstring;
            } else {
                str3 = str5;
            }
            return new Cookie(strTrimSubstring$default, strTrimSubstring, j2, str2, str3, z, z2, z3, z4, null);
        }

        @lb8
        @dza
        public final List<Cookie> parseAll(@dza HttpUrl httpUrl, @dza Headers headers) {
            t08.checkNotNullParameter(httpUrl, "url");
            t08.checkNotNullParameter(headers, "headers");
            List<String> listValues = headers.values(mb7.F0);
            int size = listValues.size();
            ArrayList arrayList = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                Cookie cookie = parse(httpUrl, listValues.get(i));
                if (cookie != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(cookie);
                }
                i = i2;
            }
            if (arrayList == null) {
                return t82.emptyList();
            }
            List<Cookie> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            t08.checkNotNullExpressionValue(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, oo3 oo3Var) {
        this(str, str2, j, str3, str4, z, z2, z3, z4);
    }

    @lb8
    @k1b
    public static final Cookie parse(@dza HttpUrl httpUrl, @dza String str) {
        return Companion.parse(httpUrl, str);
    }

    @lb8
    @dza
    public static final List<Cookie> parseAll(@dza HttpUrl httpUrl, @dza Headers headers) {
        return Companion.parseAll(httpUrl, headers);
    }

    @fb8(name = "-deprecated_domain")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "domain", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_domain, reason: not valid java name */
    public final String m3641deprecated_domain() {
        return this.domain;
    }

    @fb8(name = "-deprecated_expiresAt")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "expiresAt", imports = {}))
    /* JADX INFO: renamed from: -deprecated_expiresAt, reason: not valid java name */
    public final long m3642deprecated_expiresAt() {
        return this.expiresAt;
    }

    @fb8(name = "-deprecated_hostOnly")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "hostOnly", imports = {}))
    /* JADX INFO: renamed from: -deprecated_hostOnly, reason: not valid java name */
    public final boolean m3643deprecated_hostOnly() {
        return this.hostOnly;
    }

    @fb8(name = "-deprecated_httpOnly")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "httpOnly", imports = {}))
    /* JADX INFO: renamed from: -deprecated_httpOnly, reason: not valid java name */
    public final boolean m3644deprecated_httpOnly() {
        return this.httpOnly;
    }

    @fb8(name = "-deprecated_name")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "name", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_name, reason: not valid java name */
    public final String m3645deprecated_name() {
        return this.name;
    }

    @fb8(name = "-deprecated_path")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "path", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_path, reason: not valid java name */
    public final String m3646deprecated_path() {
        return this.path;
    }

    @fb8(name = "-deprecated_persistent")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "persistent", imports = {}))
    /* JADX INFO: renamed from: -deprecated_persistent, reason: not valid java name */
    public final boolean m3647deprecated_persistent() {
        return this.persistent;
    }

    @fb8(name = "-deprecated_secure")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "secure", imports = {}))
    /* JADX INFO: renamed from: -deprecated_secure, reason: not valid java name */
    public final boolean m3648deprecated_secure() {
        return this.secure;
    }

    @fb8(name = "-deprecated_value")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "value", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_value, reason: not valid java name */
    public final String m3649deprecated_value() {
        return this.value;
    }

    @fb8(name = "domain")
    @dza
    public final String domain() {
        return this.domain;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof Cookie) {
            Cookie cookie = (Cookie) obj;
            if (t08.areEqual(cookie.name, this.name) && t08.areEqual(cookie.value, this.value) && cookie.expiresAt == this.expiresAt && t08.areEqual(cookie.domain, this.domain) && t08.areEqual(cookie.path, this.path) && cookie.secure == this.secure && cookie.httpOnly == this.httpOnly && cookie.persistent == this.persistent && cookie.hostOnly == this.hostOnly) {
                return true;
            }
        }
        return false;
    }

    @fb8(name = "expiresAt")
    public final long expiresAt() {
        return this.expiresAt;
    }

    @cf7
    public int hashCode() {
        return ((((((((((((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + Long.hashCode(this.expiresAt)) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.secure)) * 31) + Boolean.hashCode(this.httpOnly)) * 31) + Boolean.hashCode(this.persistent)) * 31) + Boolean.hashCode(this.hostOnly);
    }

    @fb8(name = "hostOnly")
    public final boolean hostOnly() {
        return this.hostOnly;
    }

    @fb8(name = "httpOnly")
    public final boolean httpOnly() {
        return this.httpOnly;
    }

    public final boolean matches(@dza HttpUrl httpUrl) {
        t08.checkNotNullParameter(httpUrl, "url");
        if ((this.hostOnly ? t08.areEqual(httpUrl.host(), this.domain) : Companion.domainMatch(httpUrl.host(), this.domain)) && Companion.pathMatch(httpUrl, this.path)) {
            return !this.secure || httpUrl.isHttps();
        }
        return false;
    }

    @fb8(name = "name")
    @dza
    public final String name() {
        return this.name;
    }

    @fb8(name = "path")
    @dza
    public final String path() {
        return this.path;
    }

    @fb8(name = "persistent")
    public final boolean persistent() {
        return this.persistent;
    }

    @fb8(name = "secure")
    public final boolean secure() {
        return this.secure;
    }

    @dza
    public String toString() {
        return toString$okhttp(false);
    }

    @dza
    public final String toString$okhttp(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(name());
        sb.append('=');
        sb.append(value());
        if (persistent()) {
            if (expiresAt() == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(DatesKt.toHttpDateString(new Date(expiresAt())));
            }
        }
        if (!hostOnly()) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(domain());
        }
        sb.append("; path=");
        sb.append(path());
        if (secure()) {
            sb.append("; secure");
        }
        if (httpOnly()) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString()");
        return string;
    }

    @fb8(name = "value")
    @dza
    public final String value() {
        return this.value;
    }

    private Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.name = str;
        this.value = str2;
        this.expiresAt = j;
        this.domain = str3;
        this.path = str4;
        this.secure = z;
        this.httpOnly = z2;
        this.persistent = z3;
        this.hostOnly = z4;
    }
}
