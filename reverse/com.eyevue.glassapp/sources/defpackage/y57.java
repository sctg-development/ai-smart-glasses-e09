package defpackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class y57 implements zw7.a {
    public static final String a = "HeaderInterceptor";

    @Override // zw7.a
    @kya
    public ge4.a interceptConnect(fe4 fe4Var) throws IOException {
        kb1 info = fe4Var.getInfo();
        ge4 connectionOrCreate = fe4Var.getConnectionOrCreate();
        rf4 task = fe4Var.getTask();
        Map<String, List<String>> headerMapFields = task.getHeaderMapFields();
        if (headerMapFields != null) {
            u8h.addUserRequestHeaderField(headerMapFields, connectionOrCreate);
        }
        if (headerMapFields == null || !headerMapFields.containsKey("User-Agent")) {
            u8h.addDefaultUserAgent(connectionOrCreate);
        }
        int blockIndex = fe4Var.getBlockIndex();
        l41 block = info.getBlock(blockIndex);
        if (block == null) {
            throw new IOException("No block-info found on " + blockIndex);
        }
        connectionOrCreate.addHeader("Range", ("bytes=" + block.getRangeLeft() + "-") + block.getRangeRight());
        u8h.d(a, "AssembleHeaderRange (" + task.getId() + ") block(" + blockIndex + ") downloadFrom(" + block.getRangeLeft() + ") currentOffset(" + block.getCurrentOffset() + wja.d);
        String etag = info.getEtag();
        if (!u8h.isEmpty(etag)) {
            connectionOrCreate.addHeader("If-Match", etag);
        }
        if (fe4Var.getCache().isInterrupt()) {
            throw uz7.a;
        }
        ajb.with().callbackDispatcher().dispatch().connectStart(task, blockIndex, connectionOrCreate.getRequestProperties());
        ge4.a aVarProcessConnect = fe4Var.processConnect();
        if (fe4Var.getCache().isInterrupt()) {
            throw uz7.a;
        }
        Map<String, List<String>> responseHeaderFields = aVarProcessConnect.getResponseHeaderFields();
        if (responseHeaderFields == null) {
            responseHeaderFields = new HashMap<>();
        }
        ajb.with().callbackDispatcher().dispatch().connectEnd(task, blockIndex, aVarProcessConnect.getResponseCode(), responseHeaderFields);
        ajb.with().downloadStrategy().resumeAvailableResponseCheck(aVarProcessConnect, blockIndex, info).inspect();
        String responseHeaderField = aVarProcessConnect.getResponseHeaderField("Content-Length");
        fe4Var.setResponseContentLength((responseHeaderField == null || responseHeaderField.length() == 0) ? u8h.parseContentLengthFromContentRange(aVarProcessConnect.getResponseHeaderField("Content-Range")) : u8h.parseContentLength(responseHeaderField));
        return aVarProcessConnect;
    }
}
