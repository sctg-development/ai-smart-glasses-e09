package defpackage;

import java.util.Deque;

/* JADX INFO: loaded from: classes5.dex */
@d17
public final class hsg {
    public static final g78 a = g78.on("");

    @nkh
    public static uk7<String, i1d> a(String encoded) {
        uk7.d dVarBuilder = uk7.builder();
        int length = encoded.length();
        int iDoParseTrieToBuilder = 0;
        while (iDoParseTrieToBuilder < length) {
            iDoParseTrieToBuilder += doParseTrieToBuilder(t5d.newArrayDeque(), encoded, iDoParseTrieToBuilder, dVarBuilder);
        }
        return dVarBuilder.buildOrThrow();
    }

    public static uk7<String, i1d> b(CharSequence... encodedChunks) {
        return a(a.join(encodedChunks));
    }

    private static int doParseTrieToBuilder(Deque<CharSequence> stack, CharSequence encoded, int start, uk7.d<String, i1d> builder) {
        int length = encoded.length();
        char cCharAt = 0;
        int i = start;
        while (i < length && (cCharAt = encoded.charAt(i)) != '&' && cCharAt != '?' && cCharAt != '!' && cCharAt != ':' && cCharAt != ',') {
            i++;
        }
        stack.push(reverse(encoded.subSequence(start, i)));
        if (cCharAt == '!' || cCharAt == '?' || cCharAt == ':' || cCharAt == ',') {
            String strJoin = a.join(stack);
            if (strJoin.length() > 0) {
                builder.put(strJoin, i1d.a(cCharAt));
            }
        }
        int iDoParseTrieToBuilder = i + 1;
        if (cCharAt != '?' && cCharAt != ',') {
            while (iDoParseTrieToBuilder < length) {
                iDoParseTrieToBuilder += doParseTrieToBuilder(stack, encoded, iDoParseTrieToBuilder, builder);
                if (encoded.charAt(iDoParseTrieToBuilder) == '?' || encoded.charAt(iDoParseTrieToBuilder) == ',') {
                    iDoParseTrieToBuilder++;
                    break;
                }
            }
        }
        stack.pop();
        return iDoParseTrieToBuilder - start;
    }

    private static CharSequence reverse(CharSequence s) {
        return new StringBuilder(s).reverse();
    }
}
