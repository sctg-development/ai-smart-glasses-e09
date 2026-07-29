package okhttp3;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.pg9;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import defpackage.w9a;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class Challenge {

    @dza
    private final Map<String, String> authParams;

    @dza
    private final String scheme;

    public Challenge(@dza String str, @dza Map<String, String> map) {
        String lowerCase;
        t08.checkNotNullParameter(str, "scheme");
        t08.checkNotNullParameter(map, "authParams");
        this.scheme = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                lowerCase = null;
            } else {
                Locale locale = Locale.US;
                t08.checkNotNullExpressionValue(locale, "US");
                lowerCase = key.toLowerCase(locale);
                t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        t08.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.authParams = mapUnmodifiableMap;
    }

    @fb8(name = "-deprecated_authParams")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "authParams", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_authParams, reason: not valid java name */
    public final Map<String, String> m3633deprecated_authParams() {
        return this.authParams;
    }

    @fb8(name = "-deprecated_charset")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = w9a.g, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_charset, reason: not valid java name */
    public final Charset m3634deprecated_charset() {
        return charset();
    }

    @fb8(name = "-deprecated_realm")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "realm", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_realm, reason: not valid java name */
    public final String m3635deprecated_realm() {
        return realm();
    }

    @fb8(name = "-deprecated_scheme")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "scheme", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m3636deprecated_scheme() {
        return this.scheme;
    }

    @fb8(name = "authParams")
    @dza
    public final Map<String, String> authParams() {
        return this.authParams;
    }

    @fb8(name = w9a.g)
    @dza
    public final Charset charset() {
        String str = this.authParams.get(w9a.g);
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                t08.checkNotNullExpressionValue(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        t08.checkNotNullExpressionValue(charset, "ISO_8859_1");
        return charset;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof Challenge) {
            Challenge challenge = (Challenge) obj;
            if (t08.areEqual(challenge.scheme, this.scheme) && t08.areEqual(challenge.authParams, this.authParams)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.scheme.hashCode()) * 31) + this.authParams.hashCode();
    }

    @fb8(name = "realm")
    @k1b
    public final String realm() {
        return this.authParams.get("realm");
    }

    @fb8(name = "scheme")
    @dza
    public final String scheme() {
        return this.scheme;
    }

    @dza
    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }

    @dza
    public final Challenge withCharset(@dza Charset charset) {
        t08.checkNotNullParameter(charset, w9a.g);
        Map mutableMap = pg9.toMutableMap(this.authParams);
        String strName = charset.name();
        t08.checkNotNullExpressionValue(strName, "charset.name()");
        mutableMap.put(w9a.g, strName);
        return new Challenge(this.scheme, (Map<String, String>) mutableMap);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Challenge(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "scheme");
        t08.checkNotNullParameter(str2, "realm");
        Map mapSingletonMap = Collections.singletonMap("realm", str2);
        t08.checkNotNullExpressionValue(mapSingletonMap, "singletonMap(\"realm\", realm)");
        this(str, (Map<String, String>) mapSingletonMap);
    }
}
