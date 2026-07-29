package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: loaded from: classes5.dex */
@d17
@hp4
@zj7
public final class w9a {
    public static final String l = "application";
    public static final String m = "audio";
    public static final String n = "image";
    public static final String o = "text";
    public static final String p = "video";
    public static final String r = "*";
    public final String a;
    public final String b;
    public final sk7<String, String> c;

    @tv1
    @jm8
    public String d;

    @jm8
    public int e;

    @tv1
    @jm8
    public cqb<Charset> f;
    public static final String g = "charset";
    public static final sk7<String, String> h = sk7.of(g, e80.toLowerCase(StandardCharsets.UTF_8.name()));
    public static final ut1 i = ut1.ascii().and(ut1.javaIsoControl().negate()).and(ut1.isNot(' ')).and(ut1.noneOf("()<>@,;:\\\"/[]?="));
    public static final ut1 j = ut1.ascii().and(ut1.noneOf("\"\\\r"));
    public static final ut1 k = ut1.anyOf(" \t\r\n");
    public static final Map<w9a, w9a> s = lg9.newHashMap();
    public static final w9a t = createConstant("*", "*");
    public static final w9a u = createConstant("text", "*");
    public static final w9a v = createConstant("image", "*");
    public static final w9a w = createConstant("audio", "*");
    public static final w9a x = createConstant("video", "*");
    public static final w9a y = createConstant("application", "*");
    public static final String q = "font";
    public static final w9a z = createConstant(q, "*");
    public static final w9a A = createConstantUtf8("text", "cache-manifest");
    public static final w9a B = createConstantUtf8("text", "css");
    public static final w9a C = createConstantUtf8("text", "csv");
    public static final w9a D = createConstantUtf8("text", "html");
    public static final w9a E = createConstantUtf8("text", "calendar");
    public static final w9a F = createConstantUtf8("text", "markdown");
    public static final w9a G = createConstantUtf8("text", "plain");
    public static final w9a H = createConstantUtf8("text", "javascript");
    public static final w9a I = createConstantUtf8("text", "tab-separated-values");
    public static final w9a J = createConstantUtf8("text", "vcard");
    public static final w9a K = createConstantUtf8("text", "vnd.wap.wml");
    public static final w9a L = createConstantUtf8("text", "xml");
    public static final w9a M = createConstantUtf8("text", "vtt");
    public static final w9a N = createConstant("image", "bmp");
    public static final w9a O = createConstant("image", "x-canon-crw");
    public static final w9a P = createConstant("image", "gif");
    public static final w9a Q = createConstant("image", "vnd.microsoft.icon");
    public static final w9a R = createConstant("image", "jpeg");
    public static final w9a S = createConstant("image", "png");
    public static final w9a T = createConstant("image", "vnd.adobe.photoshop");
    public static final w9a U = createConstantUtf8("image", "svg+xml");
    public static final w9a V = createConstant("image", "tiff");
    public static final w9a W = createConstant("image", "webp");
    public static final w9a X = createConstant("image", "heif");
    public static final w9a Y = createConstant("image", "jp2");
    public static final w9a Z = createConstant("audio", "mp4");
    public static final w9a a0 = createConstant("audio", "mpeg");
    public static final w9a b0 = createConstant("audio", "ogg");
    public static final w9a c0 = createConstant("audio", uq9.r0);
    public static final w9a d0 = createConstant("audio", "l16");
    public static final w9a e0 = createConstant("audio", "l24");
    public static final w9a f0 = createConstant("audio", "basic");
    public static final w9a g0 = createConstant("audio", "aac");
    public static final w9a h0 = createConstant("audio", "vorbis");
    public static final w9a i0 = createConstant("audio", "x-ms-wma");
    public static final w9a j0 = createConstant("audio", "x-ms-wax");
    public static final w9a k0 = createConstant("audio", "vnd.rn-realaudio");
    public static final w9a l0 = createConstant("audio", "vnd.wave");
    public static final w9a m0 = createConstant("video", "mp4");
    public static final w9a n0 = createConstant("video", "mpeg");
    public static final w9a o0 = createConstant("video", "ogg");
    public static final w9a p0 = createConstant("video", "quicktime");
    public static final w9a q0 = createConstant("video", uq9.r0);
    public static final w9a r0 = createConstant("video", "x-ms-wmv");
    public static final w9a s0 = createConstant("video", "x-flv");
    public static final w9a t0 = createConstant("video", "3gpp");
    public static final w9a u0 = createConstant("video", "3gpp2");
    public static final w9a v0 = createConstantUtf8("application", "xml");
    public static final w9a w0 = createConstantUtf8("application", "atom+xml");
    public static final w9a x0 = createConstant("application", "x-bzip2");
    public static final w9a y0 = createConstantUtf8("application", "dart");
    public static final w9a z0 = createConstant("application", "vnd.apple.pkpass");
    public static final w9a A0 = createConstant("application", "vnd.ms-fontobject");
    public static final w9a B0 = createConstant("application", "epub+zip");
    public static final w9a C0 = createConstant("application", "x-www-form-urlencoded");
    public static final w9a D0 = createConstant("application", "pkcs12");
    public static final w9a E0 = createConstant("application", "binary");
    public static final w9a F0 = createConstant("application", "geo+json");
    public static final w9a G0 = createConstant("application", "x-gzip");
    public static final w9a H0 = createConstant("application", "hal+json");
    public static final w9a I0 = createConstantUtf8("application", "javascript");
    public static final w9a J0 = createConstant("application", "jose");
    public static final w9a K0 = createConstant("application", "jose+json");
    public static final w9a L0 = createConstantUtf8("application", "json");
    public static final w9a M0 = createConstant("application", "jwt");
    public static final w9a N0 = createConstantUtf8("application", "manifest+json");
    public static final w9a O0 = createConstant("application", "vnd.google-earth.kml+xml");
    public static final w9a P0 = createConstant("application", "vnd.google-earth.kmz");
    public static final w9a Q0 = createConstant("application", "mbox");
    public static final w9a R0 = createConstant("application", "x-apple-aspen-config");
    public static final w9a S0 = createConstant("application", "vnd.ms-excel");
    public static final w9a T0 = createConstant("application", "vnd.ms-outlook");
    public static final w9a U0 = createConstant("application", "vnd.ms-powerpoint");
    public static final w9a V0 = createConstant("application", "msword");
    public static final w9a W0 = createConstant("application", "dash+xml");
    public static final w9a X0 = createConstant("application", "wasm");
    public static final w9a Y0 = createConstant("application", "x-nacl");
    public static final w9a Z0 = createConstant("application", "x-pnacl");
    public static final w9a a1 = createConstant("application", "octet-stream");
    public static final w9a b1 = createConstant("application", "ogg");
    public static final w9a c1 = createConstant("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final w9a d1 = createConstant("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final w9a e1 = createConstant("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final w9a f1 = createConstant("application", "vnd.oasis.opendocument.graphics");
    public static final w9a g1 = createConstant("application", "vnd.oasis.opendocument.presentation");
    public static final w9a h1 = createConstant("application", "vnd.oasis.opendocument.spreadsheet");
    public static final w9a i1 = createConstant("application", "vnd.oasis.opendocument.text");
    public static final w9a j1 = createConstantUtf8("application", "opensearchdescription+xml");
    public static final w9a k1 = createConstant("application", "pdf");
    public static final w9a l1 = createConstant("application", "postscript");
    public static final w9a m1 = createConstant("application", "protobuf");
    public static final w9a n1 = createConstantUtf8("application", "rdf+xml");
    public static final w9a o1 = createConstantUtf8("application", "rtf");
    public static final w9a p1 = createConstant("application", "font-sfnt");
    public static final w9a q1 = createConstant("application", "x-shockwave-flash");
    public static final w9a r1 = createConstant("application", "vnd.sketchup.skp");
    public static final w9a s1 = createConstantUtf8("application", "soap+xml");
    public static final w9a t1 = createConstant("application", "x-tar");
    public static final w9a u1 = createConstant("application", "font-woff");
    public static final w9a v1 = createConstant("application", "font-woff2");
    public static final w9a w1 = createConstantUtf8("application", "xhtml+xml");
    public static final w9a x1 = createConstantUtf8("application", "xrd+xml");
    public static final w9a y1 = createConstant("application", ArchiveStreamFactory.ZIP);
    public static final w9a z1 = createConstant(q, "collection");
    public static final w9a A1 = createConstant(q, "otf");
    public static final w9a B1 = createConstant(q, "sfnt");
    public static final w9a C1 = createConstant(q, "ttf");
    public static final w9a D1 = createConstant(q, "woff");
    public static final w9a E1 = createConstant(q, "woff2");
    public static final g78.d F1 = g78.on("; ").withKeyValueSeparator("=");

    public static final class a {
        public final String a;
        public int b = 0;

        public a(String input) {
            this.a = input;
        }

        @vn1
        public char a(char c) {
            bqc.checkState(e());
            bqc.checkState(f() == c);
            this.b++;
            return c;
        }

        public char b(ut1 matcher) {
            bqc.checkState(e());
            char cF = f();
            bqc.checkState(matcher.matches(cF));
            this.b++;
            return cF;
        }

        public String c(ut1 matcher) {
            int i = this.b;
            String strD = d(matcher);
            bqc.checkState(this.b != i);
            return strD;
        }

        @vn1
        public String d(ut1 matcher) {
            bqc.checkState(e());
            int i = this.b;
            this.b = matcher.negate().indexIn(this.a, i);
            return e() ? this.a.substring(i, this.b) : this.a.substring(i);
        }

        public boolean e() {
            int i = this.b;
            return i >= 0 && i < this.a.length();
        }

        public char f() {
            bqc.checkState(e());
            return this.a.charAt(this.b);
        }
    }

    private w9a(String type, String subtype, sk7<String, String> parameters) {
        this.a = type;
        this.b = subtype;
        this.c = parameters;
    }

    private static w9a addKnownType(w9a mediaType) {
        s.put(mediaType, mediaType);
        return mediaType;
    }

    public static w9a b(String subtype) {
        return create("application", subtype);
    }

    public static w9a c(String subtype) {
        return create("audio", subtype);
    }

    private String computeToString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(tqh.j);
        sb.append(this.b);
        if (!this.c.isEmpty()) {
            sb.append("; ");
            F1.appendTo(sb, hna.transformValues((lw8) this.c, new bn6() { // from class: t9a
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return w9a.lambda$computeToString$0((String) obj);
                }
            }).entries());
        }
        return sb.toString();
    }

    private static void consumeSeparator(a tokenizer, char c) {
        ut1 ut1Var = k;
        tokenizer.d(ut1Var);
        tokenizer.a(c);
        tokenizer.d(ut1Var);
    }

    public static w9a create(String type, String subtype) {
        w9a w9aVarCreate = create(type, subtype, sk7.of());
        w9aVarCreate.f = cqb.absent();
        return w9aVarCreate;
    }

    private static w9a createConstant(String type, String subtype) {
        w9a w9aVarAddKnownType = addKnownType(new w9a(type, subtype, sk7.of()));
        w9aVarAddKnownType.f = cqb.absent();
        return w9aVarAddKnownType;
    }

    private static w9a createConstantUtf8(String type, String subtype) {
        w9a w9aVarAddKnownType = addKnownType(new w9a(type, subtype, h));
        w9aVarAddKnownType.f = cqb.of(StandardCharsets.UTF_8);
        return w9aVarAddKnownType;
    }

    public static w9a d(String subtype) {
        return create(q, subtype);
    }

    public static w9a e(String subtype) {
        return create("image", subtype);
    }

    private static String escapeAndQuote(String value) {
        StringBuilder sb = new StringBuilder(value.length() + 16);
        sb.append('\"');
        for (int i2 = 0; i2 < value.length(); i2++) {
            char cCharAt = value.charAt(i2);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    public static w9a f(String subtype) {
        return create("text", subtype);
    }

    public static w9a g(String subtype) {
        return create("video", subtype);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$computeToString$0(String str) {
        return (!i.matchesAllOf(str) || str.isEmpty()) ? escapeAndQuote(str) : str;
    }

    private static String normalizeParameterValue(String attribute, String value) {
        bqc.checkNotNull(value);
        bqc.checkArgument(ut1.ascii().matchesAllOf(value), "parameter values must be ASCII: %s", value);
        return g.equals(attribute) ? e80.toLowerCase(value) : value;
    }

    private static String normalizeToken(String token) {
        bqc.checkArgument(i.matchesAllOf(token));
        bqc.checkArgument(!token.isEmpty());
        return e80.toLowerCase(token);
    }

    private Map<String, cl7<String>> parametersAsMap() {
        return lg9.transformValues(this.c.asMap(), new bn6() { // from class: u9a
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return cl7.copyOf((Collection) obj);
            }
        });
    }

    @vn1
    public static w9a parse(String input) {
        String strC;
        bqc.checkNotNull(input);
        a aVar = new a(input);
        try {
            ut1 ut1Var = i;
            String strC2 = aVar.c(ut1Var);
            consumeSeparator(aVar, tqh.j);
            String strC3 = aVar.c(ut1Var);
            sk7.a aVarBuilder = sk7.builder();
            while (aVar.e()) {
                consumeSeparator(aVar, tqh.l);
                ut1 ut1Var2 = i;
                String strC4 = aVar.c(ut1Var2);
                consumeSeparator(aVar, '=');
                if ('\"' == aVar.f()) {
                    aVar.a('\"');
                    StringBuilder sb = new StringBuilder();
                    while ('\"' != aVar.f()) {
                        if ('\\' == aVar.f()) {
                            aVar.a('\\');
                            sb.append(aVar.b(ut1.ascii()));
                        } else {
                            sb.append(aVar.c(j));
                        }
                    }
                    strC = sb.toString();
                    aVar.a('\"');
                } else {
                    strC = aVar.c(ut1Var2);
                }
                aVarBuilder.put(strC4, strC);
            }
            return create(strC2, strC3, aVarBuilder.build());
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException("Could not parse '" + input + "'", e);
        }
    }

    public cqb<Charset> charset() {
        cqb<Charset> cqbVarAbsent = this.f;
        if (cqbVarAbsent == null) {
            cqbVarAbsent = cqb.absent();
            i3h<String> it = this.c.get(g).iterator();
            String str = null;
            while (it.hasNext()) {
                String next = it.next();
                if (str == null) {
                    cqbVarAbsent = cqb.of(Charset.forName(next));
                    str = next;
                } else if (!str.equals(next)) {
                    throw new IllegalStateException("Multiple charset values defined: " + str + ", " + next);
                }
            }
            this.f = cqbVarAbsent;
        }
        return cqbVarAbsent;
    }

    public boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w9a)) {
            return false;
        }
        w9a w9aVar = (w9a) obj;
        return this.a.equals(w9aVar.a) && this.b.equals(w9aVar.b) && parametersAsMap().equals(w9aVar.parametersAsMap());
    }

    public boolean hasWildcard() {
        return "*".equals(this.a) || "*".equals(this.b);
    }

    public int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = v3b.hashCode(this.a, this.b, parametersAsMap());
        this.e = iHashCode;
        return iHashCode;
    }

    public boolean is(w9a mediaTypeRange) {
        return (mediaTypeRange.a.equals("*") || mediaTypeRange.a.equals(this.a)) && (mediaTypeRange.b.equals("*") || mediaTypeRange.b.equals(this.b)) && this.c.entries().containsAll(mediaTypeRange.c.entries());
    }

    public sk7<String, String> parameters() {
        return this.c;
    }

    public String subtype() {
        return this.b;
    }

    public String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String strComputeToString = computeToString();
        this.d = strComputeToString;
        return strComputeToString;
    }

    public String type() {
        return this.a;
    }

    public w9a withCharset(Charset charset) {
        bqc.checkNotNull(charset);
        w9a w9aVarWithParameter = withParameter(g, charset.name());
        w9aVarWithParameter.f = cqb.of(charset);
        return w9aVarWithParameter;
    }

    public w9a withParameter(String attribute, String value) {
        return withParameters(attribute, ml7.of(value));
    }

    public w9a withParameters(ena<String, String> parameters) {
        return create(this.a, this.b, parameters);
    }

    public w9a withoutParameters() {
        return this.c.isEmpty() ? this : create(this.a, this.b);
    }

    public w9a withParameters(String attribute, Iterable<String> values) {
        bqc.checkNotNull(attribute);
        bqc.checkNotNull(values);
        String strNormalizeToken = normalizeToken(attribute);
        sk7.a aVarBuilder = sk7.builder();
        i3h<Map.Entry<String, String>> it = this.c.entries().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (!strNormalizeToken.equals(key)) {
                aVarBuilder.put(key, next.getValue());
            }
        }
        Iterator<String> it2 = values.iterator();
        while (it2.hasNext()) {
            aVarBuilder.put(strNormalizeToken, normalizeParameterValue(strNormalizeToken, it2.next()));
        }
        w9a w9aVar = new w9a(this.a, this.b, aVarBuilder.build());
        if (!strNormalizeToken.equals(g)) {
            w9aVar.f = this.f;
        }
        return (w9a) tia.firstNonNull(s.get(w9aVar), w9aVar);
    }

    private static w9a create(String type, String subtype, ena<String, String> parameters) {
        bqc.checkNotNull(type);
        bqc.checkNotNull(subtype);
        bqc.checkNotNull(parameters);
        String strNormalizeToken = normalizeToken(type);
        String strNormalizeToken2 = normalizeToken(subtype);
        bqc.checkArgument(!"*".equals(strNormalizeToken) || "*".equals(strNormalizeToken2), "A wildcard type cannot be used with a non-wildcard subtype");
        sk7.a aVarBuilder = sk7.builder();
        for (Map.Entry<String, String> entry : parameters.entries()) {
            String strNormalizeToken3 = normalizeToken(entry.getKey());
            aVarBuilder.put(strNormalizeToken3, normalizeParameterValue(strNormalizeToken3, entry.getValue()));
        }
        w9a w9aVar = new w9a(strNormalizeToken, strNormalizeToken2, aVarBuilder.build());
        return (w9a) tia.firstNonNull(s.get(w9aVar), w9aVar);
    }
}
