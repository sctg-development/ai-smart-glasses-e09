package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class kj1 implements at4 {
    public static final String c = "cct";
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g = "1$";
    public static final String h = "\\";
    public static final Set<it4> i;
    public static final kj1 j;
    public static final kj1 k;

    @kya
    public final String a;

    @l1b
    public final String b;

    static {
        String strA = qkf.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        d = strA;
        String strA2 = qkf.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        e = strA2;
        String strA3 = qkf.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f = strA3;
        i = Collections.unmodifiableSet(new HashSet(Arrays.asList(it4.of("proto"), it4.of("json"))));
        j = new kj1(strA, null);
        k = new kj1(strA2, strA3);
    }

    public kj1(@kya String str, @l1b String str2) {
        this.a = str;
        this.b = str2;
    }

    @kya
    public static String a(@kya byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }

    @kya
    public static byte[] b(@kya String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }

    @kya
    public static kj1 fromByteArray(@kya byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith(g)) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote(h), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new kj1(str2, str3);
    }

    @l1b
    public byte[] asByteArray() {
        String str = this.b;
        if (str == null && this.a == null) {
            return null;
        }
        String str2 = this.a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", g, str2, h, str).getBytes(Charset.forName("UTF-8"));
    }

    @l1b
    public String getAPIKey() {
        return this.b;
    }

    @kya
    public String getEndPoint() {
        return this.a;
    }

    @Override // defpackage.w04
    @l1b
    public byte[] getExtras() {
        return asByteArray();
    }

    @Override // defpackage.w04
    @kya
    public String getName() {
        return "cct";
    }

    @Override // defpackage.at4
    public Set<it4> getSupportedEncodings() {
        return i;
    }
}
