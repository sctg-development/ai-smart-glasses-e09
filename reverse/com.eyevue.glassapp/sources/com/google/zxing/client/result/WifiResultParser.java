package com.google.zxing.client.result;

import com.google.zxing.Result;
import defpackage.tqh;

/* JADX INFO: loaded from: classes5.dex */
public final class WifiResultParser extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public WifiParsedResult parse(Result result) {
        String strSubstring;
        String strMatchSinglePrefixedField;
        String str;
        boolean z;
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.startsWith("WIFI:") || (strMatchSinglePrefixedField = ResultParser.matchSinglePrefixedField("S:", (strSubstring = massagedText.substring(5)), tqh.l, false)) == null || strMatchSinglePrefixedField.isEmpty()) {
            return null;
        }
        String strMatchSinglePrefixedField2 = ResultParser.matchSinglePrefixedField("P:", strSubstring, tqh.l, false);
        String strMatchSinglePrefixedField3 = ResultParser.matchSinglePrefixedField("T:", strSubstring, tqh.l, false);
        if (strMatchSinglePrefixedField3 == null) {
            strMatchSinglePrefixedField3 = "nopass";
        }
        String str2 = strMatchSinglePrefixedField3;
        String strMatchSinglePrefixedField4 = ResultParser.matchSinglePrefixedField("PH2:", strSubstring, tqh.l, false);
        String strMatchSinglePrefixedField5 = ResultParser.matchSinglePrefixedField("H:", strSubstring, tqh.l, false);
        if (strMatchSinglePrefixedField5 != null) {
            if (strMatchSinglePrefixedField4 != null || "true".equalsIgnoreCase(strMatchSinglePrefixedField5) || "false".equalsIgnoreCase(strMatchSinglePrefixedField5)) {
                str = strMatchSinglePrefixedField4;
                z = Boolean.parseBoolean(strMatchSinglePrefixedField5);
            } else {
                str = strMatchSinglePrefixedField5;
            }
            return new WifiParsedResult(str2, strMatchSinglePrefixedField, strMatchSinglePrefixedField2, z, ResultParser.matchSinglePrefixedField("I:", strSubstring, tqh.l, false), ResultParser.matchSinglePrefixedField("A:", strSubstring, tqh.l, false), ResultParser.matchSinglePrefixedField("E:", strSubstring, tqh.l, false), str);
        }
        str = strMatchSinglePrefixedField4;
        z = false;
        return new WifiParsedResult(str2, strMatchSinglePrefixedField, strMatchSinglePrefixedField2, z, ResultParser.matchSinglePrefixedField("I:", strSubstring, tqh.l, false), ResultParser.matchSinglePrefixedField("A:", strSubstring, tqh.l, false), ResultParser.matchSinglePrefixedField("E:", strSubstring, tqh.l, false), str);
    }
}
