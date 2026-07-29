package okhttp3.internal.tls;

import defpackage.d92;
import defpackage.dza;
import defpackage.hoe;
import defpackage.jo7;
import defpackage.t08;
import defpackage.t82;
import defpackage.ulf;
import defpackage.zlf;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okio.Utf8;

/* JADX INFO: loaded from: classes7.dex */
public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;

    @dza
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    private final String asciiToLowercase(String str) {
        if (!isAscii(str)) {
            return str;
        }
        Locale locale = Locale.US;
        t08.checkNotNullExpressionValue(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    private final List<String> getSubjectAltNames(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return t82.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && t08.areEqual(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return t82.emptyList();
        }
    }

    private final boolean isAscii(String str) {
        return str.length() == ((int) Utf8.size$default(str, 0, 0, 3, null));
    }

    private final boolean verifyHostname(String str, X509Certificate x509Certificate) {
        String strAsciiToLowercase = asciiToLowercase(str);
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 2);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        Iterator<T> it = subjectAltNames.iterator();
        while (it.hasNext()) {
            if (INSTANCE.verifyHostname(strAsciiToLowercase, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean verifyIpAddress(String str, X509Certificate x509Certificate) {
        String canonicalHost = HostnamesKt.toCanonicalHost(str);
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        Iterator<T> it = subjectAltNames.iterator();
        while (it.hasNext()) {
            if (t08.areEqual(canonicalHost, HostnamesKt.toCanonicalHost((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final List<String> allSubjectAltNames(@dza X509Certificate x509Certificate) {
        t08.checkNotNullParameter(x509Certificate, "certificate");
        return d92.plus((Collection) getSubjectAltNames(x509Certificate, 7), (Iterable) getSubjectAltNames(x509Certificate, 2));
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(@dza String str, @dza SSLSession sSLSession) {
        t08.checkNotNullParameter(str, "host");
        t08.checkNotNullParameter(sSLSession, hoe.b);
        if (!isAscii(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return verify(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }

    public final boolean verify(@dza String str, @dza X509Certificate x509Certificate) {
        t08.checkNotNullParameter(str, "host");
        t08.checkNotNullParameter(x509Certificate, "certificate");
        return Util.canParseAsIpAddress(str) ? verifyIpAddress(str, x509Certificate) : verifyHostname(str, x509Certificate);
    }

    private final boolean verifyHostname(String str, String str2) {
        if (str != null && str.length() != 0 && !ulf.startsWith$default(str, ".", false, 2, null) && !ulf.endsWith$default(str, "..", false, 2, null) && str2 != null && str2.length() != 0 && !ulf.startsWith$default(str2, ".", false, 2, null) && !ulf.endsWith$default(str2, "..", false, 2, null)) {
            if (!ulf.endsWith$default(str, ".", false, 2, null)) {
                str = t08.stringPlus(str, ".");
            }
            String str3 = str;
            if (!ulf.endsWith$default(str2, ".", false, 2, null)) {
                str2 = t08.stringPlus(str2, ".");
            }
            String strAsciiToLowercase = asciiToLowercase(str2);
            if (!zlf.contains$default((CharSequence) strAsciiToLowercase, (CharSequence) "*", false, 2, (Object) null)) {
                return t08.areEqual(str3, strAsciiToLowercase);
            }
            if (!ulf.startsWith$default(strAsciiToLowercase, "*.", false, 2, null) || zlf.indexOf$default((CharSequence) strAsciiToLowercase, '*', 1, false, 4, (Object) null) != -1 || str3.length() < strAsciiToLowercase.length() || t08.areEqual("*.", strAsciiToLowercase)) {
                return false;
            }
            String strSubstring = strAsciiToLowercase.substring(1);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (!ulf.endsWith$default(str3, strSubstring, false, 2, null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || zlf.lastIndexOf$default((CharSequence) str3, jo7.c, length + (-1), false, 4, (Object) null) == -1;
        }
        return false;
    }
}
