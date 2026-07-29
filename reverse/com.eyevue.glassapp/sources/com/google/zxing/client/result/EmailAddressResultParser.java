package com.google.zxing.client.result;

import com.google.zxing.Result;
import defpackage.od9;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class EmailAddressResultParser extends ResultParser {
    private static final Pattern COMMA = Pattern.compile(",");

    @Override // com.google.zxing.client.result.ResultParser
    public EmailAddressParsedResult parse(Result result) {
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String str;
        String str2;
        String str3;
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.startsWith(od9.b) && !massagedText.startsWith("MAILTO:")) {
            if (EmailDoCoMoResultParser.isBasicallyValidEmailAddress(massagedText)) {
                return new EmailAddressParsedResult(massagedText);
            }
            return null;
        }
        String strSubstring = massagedText.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            String strUrlDecode = ResultParser.urlDecode(strSubstring);
            String[] strArrSplit = !strUrlDecode.isEmpty() ? COMMA.split(strUrlDecode) : null;
            Map<String, String> nameValuePairs = ResultParser.parseNameValuePairs(massagedText);
            if (nameValuePairs != null) {
                if (strArrSplit == null && (str3 = nameValuePairs.get("to")) != null) {
                    strArrSplit = COMMA.split(str3);
                }
                String str4 = nameValuePairs.get(od9.f);
                String[] strArrSplit2 = str4 != null ? COMMA.split(str4) : null;
                String str5 = nameValuePairs.get(od9.g);
                String[] strArrSplit3 = str5 != null ? COMMA.split(str5) : null;
                String str6 = nameValuePairs.get(od9.h);
                str2 = nameValuePairs.get("body");
                strArr = strArrSplit;
                strArr3 = strArrSplit3;
                strArr2 = strArrSplit2;
                str = str6;
            } else {
                strArr = strArrSplit;
                strArr2 = null;
                strArr3 = null;
                str = null;
                str2 = null;
            }
            return new EmailAddressParsedResult(strArr, strArr2, strArr3, str, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
