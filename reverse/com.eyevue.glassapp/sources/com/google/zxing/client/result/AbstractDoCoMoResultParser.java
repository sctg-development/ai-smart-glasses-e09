package com.google.zxing.client.result;

import defpackage.tqh;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractDoCoMoResultParser extends ResultParser {
    public static String[] matchDoCoMoPrefixedField(String str, String str2) {
        return ResultParser.matchPrefixedField(str, str2, tqh.l, true);
    }

    public static String matchSingleDoCoMoPrefixedField(String str, String str2, boolean z) {
        return ResultParser.matchSinglePrefixedField(str, str2, tqh.l, z);
    }
}
