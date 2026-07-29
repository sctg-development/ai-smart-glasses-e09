package okhttp3;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.vwc;
import defpackage.w9a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class MediaType {

    @dza
    private static final String QUOTED = "\"([^\"]*)\"";

    @dza
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    @dza
    private final String mediaType;

    @dza
    private final String[] parameterNamesAndValues;

    @dza
    private final String subtype;

    @dza
    private final String type;

    @dza
    public static final Companion Companion = new Companion(null);
    private static final Pattern TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private static final Pattern PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @fb8(name = "-deprecated_get")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "mediaType.toMediaType()", imports = {"okhttp3.MediaType.Companion.toMediaType"}))
        @dza
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final MediaType m3687deprecated_get(@dza String str) {
            t08.checkNotNullParameter(str, "mediaType");
            return get(str);
        }

        @fb8(name = "-deprecated_parse")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "mediaType.toMediaTypeOrNull()", imports = {"okhttp3.MediaType.Companion.toMediaTypeOrNull"}))
        @k1b
        /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
        public final MediaType m3688deprecated_parse(@dza String str) {
            t08.checkNotNullParameter(str, "mediaType");
            return parse(str);
        }

        @lb8
        @fb8(name = "get")
        @dza
        public final MediaType get(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            Matcher matcher = MediaType.TYPE_SUBTYPE.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String strGroup = matcher.group(1);
            t08.checkNotNullExpressionValue(strGroup, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase = strGroup.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            t08.checkNotNullExpressionValue(strGroup2, "typeSubtype.group(2)");
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase2 = strGroup2.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = MediaType.PARAMETER.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (ulf.startsWith$default(strGroup4, "'", false, 2, null) && ulf.endsWith$default(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        t08.checkNotNullExpressionValue(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new MediaType(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        @lb8
        @fb8(name = "parse")
        @k1b
        public final MediaType parse(@dza String str) {
            t08.checkNotNullParameter(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ MediaType(String str, String str2, String str3, String[] strArr, oo3 oo3Var) {
        this(str, str2, str3, strArr);
    }

    public static /* synthetic */ Charset charset$default(MediaType mediaType, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return mediaType.charset(charset);
    }

    @lb8
    @fb8(name = "get")
    @dza
    public static final MediaType get(@dza String str) {
        return Companion.get(str);
    }

    @lb8
    @fb8(name = "parse")
    @k1b
    public static final MediaType parse(@dza String str) {
        return Companion.parse(str);
    }

    @fb8(name = "-deprecated_subtype")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "subtype", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_subtype, reason: not valid java name */
    public final String m3685deprecated_subtype() {
        return this.subtype;
    }

    @fb8(name = "-deprecated_type")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "type", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_type, reason: not valid java name */
    public final String m3686deprecated_type() {
        return this.type;
    }

    @gb8
    @k1b
    public final Charset charset() {
        return charset$default(this, null, 1, null);
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof MediaType) && t08.areEqual(((MediaType) obj).mediaType, this.mediaType);
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }

    @k1b
    public final String parameter(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        int i = 0;
        int progressionLastElement = vwc.getProgressionLastElement(0, this.parameterNamesAndValues.length - 1, 2);
        if (progressionLastElement < 0) {
            return null;
        }
        while (true) {
            int i2 = i + 2;
            if (ulf.equals(this.parameterNamesAndValues[i], str, true)) {
                return this.parameterNamesAndValues[i + 1];
            }
            if (i == progressionLastElement) {
                return null;
            }
            i = i2;
        }
    }

    @fb8(name = "subtype")
    @dza
    public final String subtype() {
        return this.subtype;
    }

    @dza
    public String toString() {
        return this.mediaType;
    }

    @fb8(name = "type")
    @dza
    public final String type() {
        return this.type;
    }

    private MediaType(String str, String str2, String str3, String[] strArr) {
        this.mediaType = str;
        this.type = str2;
        this.subtype = str3;
        this.parameterNamesAndValues = strArr;
    }

    @gb8
    @k1b
    public final Charset charset(@k1b Charset charset) {
        String strParameter = parameter(w9a.g);
        if (strParameter == null) {
            return charset;
        }
        try {
            return Charset.forName(strParameter);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
