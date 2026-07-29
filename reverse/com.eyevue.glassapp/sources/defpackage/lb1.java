package defpackage;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class lb1 implements zw7.a, zw7.b {
    public static final String a = "BreakpointInterceptor";
    public static final Pattern b = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");

    @nu7(from = -1)
    public static long b(@kya String str) {
        Matcher matcher = b.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @nu7(from = -1)
    public long a(@kya ge4.a aVar) {
        long j;
        String responseHeaderField = aVar.getResponseHeaderField("Content-Range");
        if (u8h.isEmpty(responseHeaderField)) {
            j = -1;
        } else {
            long jB = b(responseHeaderField);
            if (jB > 0) {
                j = jB + 1;
            } else {
                j = -1;
            }
        }
        if (j >= 0) {
            return j;
        }
        String responseHeaderField2 = aVar.getResponseHeaderField("Content-Length");
        return !u8h.isEmpty(responseHeaderField2) ? Long.parseLong(responseHeaderField2) : j;
    }

    @Override // zw7.a
    @kya
    public ge4.a interceptConnect(fe4 fe4Var) throws IOException {
        ge4.a aVarProcessConnect = fe4Var.processConnect();
        kb1 info = fe4Var.getInfo();
        if (fe4Var.getCache().isInterrupt()) {
            throw uz7.a;
        }
        if (info.getBlockCount() == 1 && !info.isChunked()) {
            long jA = a(aVarProcessConnect);
            long totalLength = info.getTotalLength();
            if (jA > 0 && jA != totalLength) {
                u8h.d(a, "SingleBlock special check: the response instance-length[" + jA + "] isn't equal to the instance length from trial-connection[" + totalLength + "]");
                boolean z = info.getBlock(0).getRangeLeft() != 0;
                l41 l41Var = new l41(0L, jA);
                info.resetBlockInfos();
                info.addBlock(l41Var);
                if (z) {
                    u8h.w(a, "Discard breakpoint because of on this special case, we have to download from beginning");
                    throw new hqd("Discard breakpoint because of on this special case, we have to download from beginning");
                }
                ajb.with().callbackDispatcher().dispatch().downloadFromBeginning(fe4Var.getTask(), info, spd.CONTENT_LENGTH_CHANGED);
            }
        }
        try {
            if (fe4Var.getDownloadStore().update(info)) {
                return aVarProcessConnect;
            }
            throw new IOException("Update store failed!");
        } catch (Exception e) {
            throw new IOException("Update store failed!", e);
        }
    }

    @Override // zw7.b
    public long interceptFetch(fe4 fe4Var) throws IOException {
        long responseContentLength = fe4Var.getResponseContentLength();
        int blockIndex = fe4Var.getBlockIndex();
        boolean z = responseContentLength != -1;
        jma outputStream = fe4Var.getOutputStream();
        long j = 0;
        while (true) {
            try {
                long jLoopFetch = fe4Var.loopFetch();
                if (jLoopFetch == -1) {
                    break;
                }
                j += jLoopFetch;
            } catch (Throwable th) {
                fe4Var.flushNoCallbackIncreaseBytes();
                if (!fe4Var.getCache().isUserCanceled()) {
                    outputStream.done(blockIndex);
                }
                throw th;
            }
        }
        fe4Var.flushNoCallbackIncreaseBytes();
        if (!fe4Var.getCache().isUserCanceled()) {
            outputStream.done(blockIndex);
        }
        if (z) {
            outputStream.inspectComplete(blockIndex);
            if (j != responseContentLength) {
                throw new IOException("Fetch-length isn't equal to the response content-length, " + j + "!= " + responseContentLength);
            }
        }
        return j;
    }
}
