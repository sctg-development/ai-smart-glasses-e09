package okhttp3.internal.ws;

import defpackage.dza;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public final class MessageDeflaterKt {

    @dza
    private static final ByteString EMPTY_DEFLATE_BLOCK = ByteString.Companion.decodeHex("000000ffff");
    private static final int LAST_OCTETS_COUNT_TO_REMOVE_AFTER_DEFLATION = 4;
}
