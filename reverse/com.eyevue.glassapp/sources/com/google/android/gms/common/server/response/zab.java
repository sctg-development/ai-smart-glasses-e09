package com.google.android.gms.common.server.response;

import defpackage.l1b;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zab implements zai {
    @Override // com.google.android.gms.common.server.response.zai
    @l1b
    public final /* synthetic */ Object zaa(FastParser fastParser, BufferedReader bufferedReader) throws FastParser.ParseException, IOException {
        return Long.valueOf(fastParser.zan(bufferedReader));
    }
}
