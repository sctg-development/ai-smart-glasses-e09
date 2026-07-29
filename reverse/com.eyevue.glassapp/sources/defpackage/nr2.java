package defpackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class nr2 {
    public static final String h = "ConnectTrial";
    public static final Pattern i = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
    public static final Pattern j = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");

    @kya
    public final rf4 a;

    @kya
    public final kb1 b;
    public boolean c;

    @nu7(from = -1)
    public long d;

    @l1b
    public String e;

    @l1b
    public String f;
    public int g;

    public nr2(@kya rf4 rf4Var, @kya kb1 kb1Var) {
        this.a = rf4Var;
        this.b = kb1Var;
    }

    @l1b
    private static String findEtag(ge4.a aVar) {
        return aVar.getResponseHeaderField(u8h.g);
    }

    @l1b
    private static String findFilename(ge4.a aVar) throws IOException {
        return parseContentDisposition(aVar.getResponseHeaderField("Content-Disposition"));
    }

    private static long findInstanceLength(ge4.a aVar) {
        long contentRangeFoInstanceLength = parseContentRangeFoInstanceLength(aVar.getResponseHeaderField("Content-Range"));
        if (contentRangeFoInstanceLength != -1) {
            return contentRangeFoInstanceLength;
        }
        if (!parseTransferEncoding(aVar.getResponseHeaderField("Transfer-Encoding"))) {
            u8h.w(h, "Transfer-Encoding isn't chunked but there is no valid instance length found either!");
        }
        return -1L;
    }

    @l1b
    private static String parseContentDisposition(String str) throws IOException {
        String strGroup;
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = i.matcher(str);
            if (matcher.find()) {
                strGroup = matcher.group(1);
            } else {
                Matcher matcher2 = j.matcher(str);
                strGroup = matcher2.find() ? matcher2.group(1) : null;
            }
            if (strGroup != null && strGroup.contains("../")) {
                throw new kf4("The filename [" + strGroup + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
            }
            return strGroup;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    private static long parseContentRangeFoInstanceLength(@l1b String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split(rc4.b);
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                u8h.w(h, "parse instance length failed with " + str);
            }
        }
        return -1L;
    }

    private static boolean parseTransferEncoding(@l1b String str) {
        return str != null && str.equals(u8h.k);
    }

    public boolean a(long j2, @kya ge4.a aVar) {
        String responseHeaderField;
        if (j2 != -1) {
            return false;
        }
        String responseHeaderField2 = aVar.getResponseHeaderField("Content-Range");
        return (responseHeaderField2 == null || responseHeaderField2.length() <= 0) && !parseTransferEncoding(aVar.getResponseHeaderField("Transfer-Encoding")) && (responseHeaderField = aVar.getResponseHeaderField("Content-Length")) != null && responseHeaderField.length() > 0;
    }

    public void b() throws IOException {
        ge4 ge4VarCreate = ajb.with().connectionFactory().create(this.a.getUrl());
        ye4 ye4VarDispatch = ajb.with().callbackDispatcher().dispatch();
        try {
            ge4VarCreate.setRequestMethod("HEAD");
            Map<String, List<String>> headerMapFields = this.a.getHeaderMapFields();
            if (headerMapFields != null) {
                u8h.addUserRequestHeaderField(headerMapFields, ge4VarCreate);
            }
            ye4VarDispatch.connectTrialStart(this.a, ge4VarCreate.getRequestProperties());
            ge4.a aVarExecute = ge4VarCreate.execute();
            ye4VarDispatch.connectTrialEnd(this.a, aVarExecute.getResponseCode(), aVarExecute.getResponseHeaderFields());
            this.d = u8h.parseContentLength(aVarExecute.getResponseHeaderField("Content-Length"));
        } finally {
            ge4VarCreate.release();
        }
    }

    public void executeTrial() throws IOException {
        ajb.with().downloadStrategy().inspectNetworkOnWifi(this.a);
        ajb.with().downloadStrategy().inspectNetworkAvailable();
        ge4 ge4VarCreate = ajb.with().connectionFactory().create(this.a.getUrl());
        try {
            if (!u8h.isEmpty(this.b.getEtag())) {
                ge4VarCreate.addHeader("If-Match", this.b.getEtag());
            }
            ge4VarCreate.addHeader("Range", "bytes=0-0");
            Map<String, List<String>> headerMapFields = this.a.getHeaderMapFields();
            if (headerMapFields != null) {
                u8h.addUserRequestHeaderField(headerMapFields, ge4VarCreate);
            }
            ye4 ye4VarDispatch = ajb.with().callbackDispatcher().dispatch();
            ye4VarDispatch.connectTrialStart(this.a, ge4VarCreate.getRequestProperties());
            ge4.a aVarExecute = ge4VarCreate.execute();
            this.a.setRedirectLocation(aVarExecute.getRedirectLocation());
            u8h.d(h, "task[" + this.a.getId() + "] redirect location: " + this.a.getRedirectLocation());
            this.g = aVarExecute.getResponseCode();
            this.c = isAcceptRange(aVarExecute);
            this.d = findInstanceLength(aVarExecute);
            this.e = findEtag(aVarExecute);
            this.f = findFilename(aVarExecute);
            Map<String, List<String>> responseHeaderFields = aVarExecute.getResponseHeaderFields();
            if (responseHeaderFields == null) {
                responseHeaderFields = new HashMap<>();
            }
            ye4VarDispatch.connectTrialEnd(this.a, this.g, responseHeaderFields);
            boolean zA = a(this.d, aVarExecute);
            ge4VarCreate.release();
            if (zA) {
                b();
            }
        } catch (Throwable th) {
            ge4VarCreate.release();
            throw th;
        }
    }

    public long getInstanceLength() {
        return this.d;
    }

    public int getResponseCode() {
        return this.g;
    }

    @l1b
    public String getResponseEtag() {
        return this.e;
    }

    @l1b
    public String getResponseFilename() {
        return this.f;
    }

    public boolean isAcceptRange() {
        return this.c;
    }

    public boolean isChunked() {
        return this.d == -1;
    }

    public boolean isEtagOverdue() {
        return (this.b.getEtag() == null || this.b.getEtag().equals(this.e)) ? false : true;
    }

    private static boolean isAcceptRange(@kya ge4.a aVar) throws IOException {
        if (aVar.getResponseCode() == 206) {
            return true;
        }
        return "bytes".equals(aVar.getResponseHeaderField("Accept-Ranges"));
    }
}
