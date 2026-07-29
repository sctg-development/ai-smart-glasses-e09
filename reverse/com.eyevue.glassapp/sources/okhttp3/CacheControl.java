package okhttp3;

import defpackage.bkd;
import defpackage.cb8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.ln5;
import defpackage.mb7;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.zlf;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
public final class CacheControl {

    @k1b
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();

    @dza
    @cb8
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j) {
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j;
        }

        @dza
        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        @dza
        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        @dza
        public final Builder maxAge(int i, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "timeUnit");
            if (i < 0) {
                throw new IllegalArgumentException(t08.stringPlus("maxAge < 0: ", Integer.valueOf(i)).toString());
            }
            this.maxAgeSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }

        @dza
        public final Builder maxStale(int i, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "timeUnit");
            if (i < 0) {
                throw new IllegalArgumentException(t08.stringPlus("maxStale < 0: ", Integer.valueOf(i)).toString());
            }
            this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }

        @dza
        public final Builder minFresh(int i, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "timeUnit");
            if (i < 0) {
                throw new IllegalArgumentException(t08.stringPlus("minFresh < 0: ", Integer.valueOf(i)).toString());
            }
            this.minFreshSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }

        @dza
        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        @dza
        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        @dza
        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        @dza
        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private final int indexOfElement(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 1;
                if (zlf.contains$default((CharSequence) str2, str.charAt(i), false, 2, (Object) null)) {
                    return i;
                }
                i = i2;
            }
            return str.length();
        }

        public static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.indexOfElement(str, str2, i);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004d  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:42:0x0105  */
        /* JADX WARN: Code duplicated, block: B:54:0x0143  */
        /* JADX WARN: Code duplicated, block: B:57:0x0151  */
        /* JADX WARN: Code duplicated, block: B:75:0x00d5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:0x00e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x017a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x00dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x010d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x011c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x012b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x015a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x016a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x00f1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x00ec A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x00ff A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x013b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x014b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x0172 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0162 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x0133 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x0123 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x0114 A[SYNTHETIC] */
        @lb8
        @dza
        public final CacheControl parse(@dza Headers headers) {
            int iIndexOfElement;
            int iIndexOfElement2;
            String string;
            String string2;
            Headers headers2 = headers;
            t08.checkNotNullParameter(headers2, "headers");
            int size = headers.size();
            boolean z = true;
            boolean z2 = true;
            int i = 0;
            String str = null;
            boolean z3 = false;
            boolean z4 = false;
            int nonNegativeInt = -1;
            int nonNegativeInt2 = -1;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            int nonNegativeInt3 = -1;
            int nonNegativeInt4 = -1;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            while (i < size) {
                int i2 = i + 1;
                String strName = headers2.name(i);
                String strValue = headers2.value(i);
                if (ulf.equals(strName, "Cache-Control", z)) {
                    if (str == null) {
                        str = strValue;
                    }
                    iIndexOfElement = 0;
                    while (iIndexOfElement < strValue.length()) {
                        iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                        String strSubstring = strValue.substring(iIndexOfElement, iIndexOfElement2);
                        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = zlf.trim((CharSequence) strSubstring).toString();
                        if (iIndexOfElement2 != strValue.length() || strValue.charAt(iIndexOfElement2) == ',' || strValue.charAt(iIndexOfElement2) == ';') {
                            iIndexOfElement = iIndexOfElement2 + 1;
                            string2 = null;
                        } else {
                            int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                            if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                                iIndexOfElement = indexOfElement(strValue, ",;", iIndexOfNonWhitespace);
                                String strSubstring2 = strValue.substring(iIndexOfNonWhitespace, iIndexOfElement);
                                t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                string2 = zlf.trim((CharSequence) strSubstring2).toString();
                            } else {
                                int i3 = iIndexOfNonWhitespace + 1;
                                int iIndexOf$default = zlf.indexOf$default((CharSequence) strValue, '\"', i3, false, 4, (Object) null);
                                string2 = strValue.substring(i3, iIndexOf$default);
                                t08.checkNotNullExpressionValue(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                                iIndexOfElement = iIndexOf$default + 1;
                            }
                        }
                        if (ulf.equals(ln5.u, string, true)) {
                            z = true;
                            z3 = true;
                        } else if (ulf.equals("no-store", string, true)) {
                            z = true;
                            z4 = true;
                        } else {
                            if (ulf.equals("max-age", string, true)) {
                                nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                            } else if (ulf.equals("s-maxage", string, true)) {
                                nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                            } else if (ulf.equals("private", string, true)) {
                                z = true;
                                z5 = true;
                            } else if (ulf.equals("public", string, true)) {
                                z = true;
                                z6 = true;
                            } else if (ulf.equals("must-revalidate", string, true)) {
                                z = true;
                                z7 = true;
                            } else if (ulf.equals("max-stale", string, true)) {
                                nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                            } else if (ulf.equals("min-fresh", string, true)) {
                                nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                            } else if (ulf.equals("only-if-cached", string, true)) {
                                z = true;
                                z8 = true;
                            } else if (ulf.equals("no-transform", string, true)) {
                                z = true;
                                z9 = true;
                            } else if (ulf.equals("immutable", string, true)) {
                                z = true;
                                z10 = true;
                            }
                            z = true;
                        }
                    }
                    headers2 = headers;
                    i = i2;
                } else {
                    if (ulf.equals(strName, mb7.e, z)) {
                    }
                    headers2 = headers;
                    i = i2;
                }
                z2 = false;
                iIndexOfElement = 0;
                while (iIndexOfElement < strValue.length()) {
                    iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                    String strSubstring3 = strValue.substring(iIndexOfElement, iIndexOfElement2);
                    t08.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = zlf.trim((CharSequence) strSubstring3).toString();
                    if (iIndexOfElement2 != strValue.length()) {
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    } else {
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    }
                    if (ulf.equals(ln5.u, string, true)) {
                        z = true;
                        z3 = true;
                    } else if (ulf.equals("no-store", string, true)) {
                        z = true;
                        z4 = true;
                    } else {
                        if (ulf.equals("max-age", string, true)) {
                            nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                        } else if (ulf.equals("s-maxage", string, true)) {
                            nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                        } else if (ulf.equals("private", string, true)) {
                            z = true;
                            z5 = true;
                        } else if (ulf.equals("public", string, true)) {
                            z = true;
                            z6 = true;
                        } else if (ulf.equals("must-revalidate", string, true)) {
                            z = true;
                            z7 = true;
                        } else if (ulf.equals("max-stale", string, true)) {
                            nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                        } else if (ulf.equals("min-fresh", string, true)) {
                            nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                        } else if (ulf.equals("only-if-cached", string, true)) {
                            z = true;
                            z8 = true;
                        } else if (ulf.equals("no-transform", string, true)) {
                            z = true;
                            z9 = true;
                        } else if (ulf.equals("immutable", string, true)) {
                            z = true;
                            z10 = true;
                        }
                        z = true;
                    }
                }
                headers2 = headers;
                i = i2;
            }
            return new CacheControl(z3, z4, nonNegativeInt, nonNegativeInt2, z5, z6, z7, nonNegativeInt3, nonNegativeInt4, z8, z9, z10, !z2 ? null : str, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, oo3 oo3Var) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }

    @lb8
    @dza
    public static final CacheControl parse(@dza Headers headers) {
        return Companion.parse(headers);
    }

    @fb8(name = "-deprecated_immutable")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "immutable", imports = {}))
    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m3623deprecated_immutable() {
        return this.immutable;
    }

    @fb8(name = "-deprecated_maxAgeSeconds")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "maxAgeSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m3624deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @fb8(name = "-deprecated_maxStaleSeconds")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "maxStaleSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m3625deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @fb8(name = "-deprecated_minFreshSeconds")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "minFreshSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m3626deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @fb8(name = "-deprecated_mustRevalidate")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "mustRevalidate", imports = {}))
    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m3627deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    @fb8(name = "-deprecated_noCache")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "noCache", imports = {}))
    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m3628deprecated_noCache() {
        return this.noCache;
    }

    @fb8(name = "-deprecated_noStore")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "noStore", imports = {}))
    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m3629deprecated_noStore() {
        return this.noStore;
    }

    @fb8(name = "-deprecated_noTransform")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "noTransform", imports = {}))
    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m3630deprecated_noTransform() {
        return this.noTransform;
    }

    @fb8(name = "-deprecated_onlyIfCached")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "onlyIfCached", imports = {}))
    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m3631deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    @fb8(name = "-deprecated_sMaxAgeSeconds")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "sMaxAgeSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m3632deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @fb8(name = "immutable")
    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    @fb8(name = "maxAgeSeconds")
    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @fb8(name = "maxStaleSeconds")
    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @fb8(name = "minFreshSeconds")
    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @fb8(name = "mustRevalidate")
    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    @fb8(name = "noCache")
    public final boolean noCache() {
        return this.noCache;
    }

    @fb8(name = "noStore")
    public final boolean noStore() {
        return this.noStore;
    }

    @fb8(name = "noTransform")
    public final boolean noTransform() {
        return this.noTransform;
    }

    @fb8(name = "onlyIfCached")
    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    @fb8(name = "sMaxAgeSeconds")
    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @dza
    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (noCache()) {
            sb.append("no-cache, ");
        }
        if (noStore()) {
            sb.append("no-store, ");
        }
        if (maxAgeSeconds() != -1) {
            sb.append("max-age=");
            sb.append(maxAgeSeconds());
            sb.append(", ");
        }
        if (sMaxAgeSeconds() != -1) {
            sb.append("s-maxage=");
            sb.append(sMaxAgeSeconds());
            sb.append(", ");
        }
        if (isPrivate()) {
            sb.append("private, ");
        }
        if (isPublic()) {
            sb.append("public, ");
        }
        if (mustRevalidate()) {
            sb.append("must-revalidate, ");
        }
        if (maxStaleSeconds() != -1) {
            sb.append("max-stale=");
            sb.append(maxStaleSeconds());
            sb.append(", ");
        }
        if (minFreshSeconds() != -1) {
            sb.append("min-fresh=");
            sb.append(minFreshSeconds());
            sb.append(", ");
        }
        if (onlyIfCached()) {
            sb.append("only-if-cached, ");
        }
        if (noTransform()) {
            sb.append("no-transform, ");
        }
        if (immutable()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = string;
        return string;
    }

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.noCache = z;
        this.noStore = z2;
        this.maxAgeSeconds = i;
        this.sMaxAgeSeconds = i2;
        this.isPrivate = z3;
        this.isPublic = z4;
        this.mustRevalidate = z5;
        this.maxStaleSeconds = i3;
        this.minFreshSeconds = i4;
        this.onlyIfCached = z6;
        this.noTransform = z7;
        this.immutable = z8;
        this.headerValue = str;
    }
}
