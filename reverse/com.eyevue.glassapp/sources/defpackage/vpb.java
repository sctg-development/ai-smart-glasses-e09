package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public class vpb implements Interceptor {
    public static final String i = "OptimizedNetInterceptor";
    public static final long j = 5000;
    public static final int[] k = {8080, 8000, 8888};
    public final boolean a;
    public final boolean b;
    public final Context c;
    public final Map<String, String> d;
    public final wc4 e;
    public final Map<String, String> f;
    public long g;
    public OkHttpClient h;

    public vpb(Context context, boolean z, boolean z2) {
        this(context, z, z2, 30000L);
    }

    private void LogForRequest(Request request) {
        MediaType mediaTypeContentType;
        StringBuilder sb = new StringBuilder();
        try {
            String string = request.url().toString();
            sb.append("\n========Request(Start)=======\n");
            sb.append("Request->Method: ");
            sb.append(request.method());
            sb.append("\n");
            sb.append("Request->URL:");
            sb.append(string);
            sb.append("\n");
            Headers headers = request.headers();
            if (headers.size() > 0) {
                sb.append("Request->headers:\n");
                sb.append(headers);
            }
            RequestBody requestBodyBody = request.body();
            if (requestBodyBody != null && (mediaTypeContentType = requestBodyBody.contentType()) != null) {
                if (isText(mediaTypeContentType)) {
                    sb.append("Request->parameter:");
                    sb.append(bodyToString(requestBodyBody, mediaTypeContentType));
                    sb.append("\n");
                } else {
                    sb.append("Request->parameter: RequestBody's content : maybe [file part] , too large too print , ignored! \n\n");
                }
            }
            sb.append("========Request(End)=======");
            r59.d(i, "LogForRequest " + sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Response LogForResponse(Response response) {
        return response;
    }

    private void applyBackoffStrategy(int i2) {
        if (i2 <= 0) {
            return;
        }
        try {
            long jMin = Math.min((1 << (i2 - 1)) * 50, 500L);
            r59.d(i, "Applying backoff delay: " + jMin + "ms before retry " + i2);
            Thread.sleep(jMin);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            r59.w(i, "Backoff delay interrupted");
            throw new RuntimeException("Interrupted during backoff delay", e);
        }
    }

    private String bodyToString(RequestBody requestBody, MediaType mediaType) {
        try {
            Buffer buffer = new Buffer();
            requestBody.writeTo(buffer);
            Charset charset = mediaType.charset(StandardCharsets.UTF_8);
            return charset != null ? buffer.readString(charset) : "";
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    private List<String> buildDomainCandidates(Request request, List<String> list, vua.d dVar) {
        ArrayList arrayList = ((dVar == null || !dVar.shouldReplaceDefaultDomains()) && list != null) ? new ArrayList(list) : new ArrayList();
        if (dVar != null && !dVar.getPreferredDomains().isEmpty()) {
            List<String> preferredDomains = dVar.getPreferredDomains();
            for (int size = preferredDomains.size() - 1; size >= 0; size--) {
                prioritizeCandidate(arrayList, preferredDomains.get(size));
            }
            if (dVar.shouldReplaceDefaultDomains()) {
                return arrayList;
            }
        }
        String strHost = request.url().host();
        if (!isLocalAddressHost(strHost)) {
            return arrayList;
        }
        for (int length = k.length - 1; length >= 0; length--) {
            prioritizeCandidate(arrayList, formatLocalHttpDomain(strHost, k[length]));
        }
        int iPort = request.url().port();
        if (iPort > 0 && iPort != 80 && iPort != 443) {
            prioritizeCandidate(arrayList, formatLocalHttpDomain(strHost, iPort));
        }
        prioritizeCandidate(arrayList, formatLocalHttpDomain(strHost, 80));
        String str = this.f.get(strHost);
        if (!TextUtils.isEmpty(str)) {
            prioritizeCandidate(arrayList, str);
        }
        return arrayList;
    }

    private String buildHostHeader(HttpUrl httpUrl) {
        if (httpUrl == null) {
            return "";
        }
        int iPort = httpUrl.port();
        if (("http".equals(httpUrl.scheme()) && iPort == 80) || ("https".equals(httpUrl.scheme()) && iPort == 443)) {
            return httpUrl.host();
        }
        return httpUrl.host() + j9h.c + iPort;
    }

    private void cacheLocalDomainIfNeeded(String str, String str2) {
        if (!isLocalAddressHost(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f.put(str, str2);
    }

    private OkHttpClient createBaseClient() {
        OkHttpClient.Builder builderRetryOnConnectionFailure = new OkHttpClient.Builder().retryOnConnectionFailure(false);
        long j2 = this.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builderRetryOnConnectionFailure.connectTimeout(j2, timeUnit).readTimeout(this.g, timeUnit).writeTimeout(this.g, timeUnit).build();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0293  */
    /* JADX WARN: Code duplicated, block: B:52:0x0298  */
    private Response executeRequestWithDomainFallback(Interceptor.Chain chain, Request request, String str, boolean z, vua.d dVar) throws IOException {
        String message;
        z = z;
        List<String> listBuildDomainCandidates = buildDomainCandidates(request, this.e.getAvailableDomains(str), dVar);
        if (listBuildDomainCandidates == null || listBuildDomainCandidates.isEmpty()) {
            vua.logAllDomainsFailed(str, listBuildDomainCandidates, "No available domains");
            throw new IOException("No available domains for host: " + str);
        }
        r59.d(i, "Available domains for " + str + ": " + listBuildDomainCandidates + " Fast switch mode: " + z);
        int size = listBuildDomainCandidates.size() * 2;
        Map<String, Integer> map = new HashMap<>();
        Iterator<String> it = listBuildDomainCandidates.iterator();
        while (it.hasNext()) {
            map.put(it.next(), 0);
        }
        IOException e = null;
        String strSelectBestDomain = null;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2;
            map = map;
            strSelectBestDomain = selectBestDomain(str, request.url().host(), listBuildDomainCandidates, map, i3);
            if (map.get(strSelectBestDomain).intValue() >= 2) {
                r59.d(i, "Domain " + strSelectBestDomain + " has too many failures, skipping");
                i2 = i3 + 1;
                map = map;
            } else {
                boolean z2 = z && i3 == 0;
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Retry ");
                    int i4 = i3 + 1;
                    sb.append(i4);
                    sb.append(rc4.b);
                    sb.append(size);
                    sb.append(", using domain: ");
                    sb.append(strSelectBestDomain);
                    sb.append(", useFastTimeout: ");
                    sb.append(z2);
                    sb.append(", failure count: ");
                    sb.append(map.get(strSelectBestDomain));
                    r59.d(i, sb.toString());
                    Request requestRebuildRequestWithDomain = rebuildRequestWithDomain(request, strSelectBestDomain);
                    if (this.a) {
                        LogForRequest(requestRebuildRequestWithDomain);
                    }
                    Response responseExecuteWithCustomTimeout = z2 ? executeWithCustomTimeout(requestRebuildRequestWithDomain, 5000L) : executeWithCustomTimeout(requestRebuildRequestWithDomain, this.g);
                    if (responseExecuteWithCustomTimeout == null) {
                        throw new IOException("Response is null");
                    }
                    if (responseExecuteWithCustomTimeout.isSuccessful()) {
                        this.e.reportDomainSuccess(strSelectBestDomain);
                        map.put(strSelectBestDomain, 0);
                        cacheLocalDomainIfNeeded(request.url().host(), strSelectBestDomain);
                        r59.i(i, "Request succeeded with domain: " + strSelectBestDomain);
                        return processResponse(responseExecuteWithCustomTimeout);
                    }
                    responseExecuteWithCustomTimeout.close();
                    if (!shouldSwitchDomainByHttpCode(responseExecuteWithCustomTimeout.code())) {
                        throw new IOException("HTTP error: " + responseExecuteWithCustomTimeout.code());
                    }
                    String string = requestRebuildRequestWithDomain.url().toString();
                    StringBuilder sb2 = new StringBuilder();
                    IOException iOException = e;
                    sb2.append("HTTP_");
                    sb2.append(responseExecuteWithCustomTimeout.code());
                    vua.logRequestFailure(string, sb2.toString(), responseExecuteWithCustomTimeout.code());
                    r59.d(i, "HTTP error " + responseExecuteWithCustomTimeout.code() + " for domain: " + strSelectBestDomain);
                    wc4 wc4Var = this.e;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("HTTP ");
                    sb3.append(responseExecuteWithCustomTimeout.code());
                    wc4Var.reportDomainFailure(strSelectBestDomain, new IOException(sb3.toString()));
                    map.put(strSelectBestDomain, Integer.valueOf(map.get(strSelectBestDomain).intValue() + 1));
                    handleDomainFailure(strSelectBestDomain, str);
                    try {
                        applyBackoffStrategy(i4);
                        i2 = i4;
                        e = iOException;
                    } catch (IOException e2) {
                        e = e2;
                        i2 = i4;
                        this.e.reportDomainFailure(strSelectBestDomain, e);
                        map.put(strSelectBestDomain, Integer.valueOf(map.get(strSelectBestDomain).intValue() + 1));
                        handleDomainFailure(strSelectBestDomain, str);
                        logDomainSwitchException(request, str, e);
                        r59.d(i, "Domain " + strSelectBestDomain + " failed (attempt " + map.get(strSelectBestDomain) + "): " + e.getClass().getSimpleName() + " - " + e.getMessage());
                        if (!shouldSwitchDomain(e) || (i2 = i2 + 1) >= size) {
                            if (e != null) {
                                message = e.getMessage();
                            } else {
                                message = "Unknown error";
                            }
                            vua.logAllDomainsFailed(str, listBuildDomainCandidates, message);
                            throw new IOException("All domains failed for host: " + str + " after " + i2 + " retries, last tried: " + strSelectBestDomain, e);
                        }
                        r59.w(i, "Will retry with another domain... (" + i2 + rc4.b + size + wja.d);
                        applyBackoffStrategy(i2);
                    }
                } catch (IOException e3) {
                    e = e3;
                    i2 = i3;
                }
            }
        }
        if (e != null) {
            message = e.getMessage();
        } else {
            message = "Unknown error";
        }
        vua.logAllDomainsFailed(str, listBuildDomainCandidates, message);
        throw new IOException("All domains failed for host: " + str + " after " + i2 + " retries, last tried: " + strSelectBestDomain, e);
    }

    private Response executeWithCustomTimeout(Request request, long j2) throws IOException {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        try {
            OkHttpClient.Builder builderNewBuilder = this.h.newBuilder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Response responseExecute = builderNewBuilder.connectTimeout(j2, timeUnit).readTimeout(j2, timeUnit).writeTimeout(j2, timeUnit).build().newCall(request).execute();
            r59.d(i, "Request completed, code: " + responseExecute.code());
            return responseExecute;
        } catch (ConnectException e) {
            vua.logRequestFailure(request.url().toString(), "ConnectException", 0);
            r59.w(i, "Connection error, switching domain");
            throw new xc4("Connection failed", e);
        } catch (SocketTimeoutException e2) {
            vua.logRequestTimeout(request.url().toString(), 0);
            r59.w(i, "Request timeout after " + j2 + "ms, switching domain");
            throw new xc4("Timeout after " + j2 + "ms", e2);
        } catch (UnknownHostException e3) {
            vua.logRequestFailure(request.url().toString(), "UnknownHostException", 0);
            r59.w(i, "DNS error, switching domain");
            throw new xc4("DNS resolution failed", e3);
        } catch (SSLHandshakeException e4) {
            vua.logRequestFailure(request.url().toString(), "SSLHandshakeException", 0);
            r59.w(i, "SSL error, switching domain");
            throw new xc4("SSL handshake failed", e4);
        } catch (IOException e5) {
            if (!isNetworkRelatedException(e5)) {
                throw e5;
            }
            vua.logRequestFailure(request.url().toString(), "NetworkIOException", 0);
            r59.w(i, "Network IO error, switching domain");
            throw new xc4("Network error", e5);
        } catch (Exception e6) {
            r59.e(i, "Unexpected error in executeWithCustomTimeout", e6);
            vua.logRequestFailure(request.url().toString(), "UnexpectedException", 0);
            throw new IOException("Unexpected error: " + e6.getMessage(), e6);
        }
    }

    private String formatLocalHttpDomain(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i2 <= 0 || i2 == 80) {
            return "http://" + str + rc4.b;
        }
        return "http://" + str + j9h.c + i2 + rc4.b;
    }

    private String getCurrentDomainWithFallback(String str) {
        String currentDomain = this.e.getCurrentDomain();
        if (this.e.getAvailableDomains(str).contains(currentDomain)) {
            return currentDomain;
        }
        this.e.resetToDefault();
        return this.e.getCurrentDomain();
    }

    private void handleDomainFailure(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            r59.w(i, "Invalid parameters for handleDomainFailure");
            return;
        }
        try {
            List<String> availableDomains = this.e.getAvailableDomains(str2);
            if (availableDomains != null && availableDomains.size() >= 2) {
                String str3 = availableDomains.get(0);
                String str4 = availableDomains.get(1);
                String currentDomain = this.e.getCurrentDomain(str2);
                if (str.equals(str3) && currentDomain.equals(str3)) {
                    this.e.switchToBackup(str2);
                    r59.i(i, "Primary domain failed, switched to backup: " + str4);
                } else if (str.equals(str4) && currentDomain.equals(str4)) {
                    this.e.switchToPrimary(str2);
                    r59.i(i, "Backup domain failed, switched back to primary: " + str3);
                }
            }
        } catch (Exception e) {
            r59.e(i, "Error in handleDomainFailure", e);
        }
    }

    private boolean isFastSwitchApi(Request request) {
        String strEncodedPath = request.url().encodedPath();
        for (String str : b10.o) {
            if (!TextUtils.isEmpty(str) && strEncodedPath.contains(str)) {
                r59.d(i, "Found fast switch API: " + strEncodedPath);
                return true;
            }
        }
        return false;
    }

    private boolean isIpv4Address(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 4) {
            return false;
        }
        for (String str2 : strArrSplit) {
            int ipPart = parseIpPart(str2);
            if (ipPart < 0 || ipPart > 255) {
                return false;
            }
        }
        return true;
    }

    private boolean isLocalAddressHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if ("localhost".equals(lowerCase) || "127.0.0.1".equals(lowerCase) || "::1".equals(lowerCase)) {
            return true;
        }
        if (!isIpv4Address(lowerCase)) {
            return lowerCase.startsWith("fe80:") || lowerCase.startsWith("fc") || lowerCase.startsWith("fd");
        }
        String[] strArrSplit = lowerCase.split("\\.");
        int ipPart = parseIpPart(strArrSplit[0]);
        int ipPart2 = parseIpPart(strArrSplit[1]);
        if (ipPart < 0 || ipPart2 < 0) {
            return false;
        }
        return ipPart == 10 || (ipPart == 172 && ipPart2 >= 16 && ipPart2 <= 31) || ((ipPart == 192 && ipPart2 == 168) || ((ipPart == 169 && ipPart2 == 254) || ipPart == 127));
    }

    private boolean isNetworkAvailable() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
        } catch (Exception e) {
            r59.e(i, "Network availability check failed", e);
            return false;
        }
    }

    private boolean isNetworkRelatedException(IOException iOException) {
        String message = iOException.getMessage();
        if (message == null) {
            return false;
        }
        String lowerCase = message.toLowerCase();
        return lowerCase.contains("network") || lowerCase.contains("connection") || lowerCase.contains(p02.g.b) || lowerCase.contains("unreachable") || lowerCase.contains("reset") || lowerCase.contains("refused") || lowerCase.contains("socket") || lowerCase.contains("handshake") || lowerCase.contains("certificate") || lowerCase.contains("ssl") || lowerCase.contains("tls");
    }

    private boolean isText(MediaType mediaType) {
        return mediaType.type().equals("text") || mediaType.subtype().equals("json") || mediaType.subtype().equals("xml") || mediaType.subtype().equals("html") || mediaType.subtype().equals("webviewhtml");
    }

    private void logDomainSwitchException(Request request, String str, Exception exc) {
        try {
            String strEncodedPath = request.url().encodedPath();
            String message = exc != null ? exc.getMessage() : "unknown";
            sua.logFailure(str, strEncodedPath, new xc4((message == null || message.length() == 0) ? "Domain switch triggered" : message, exc));
            r59.w(i, "Domain switch exception recorded for: " + strEncodedPath + ", reason: " + message + ", switchedNow: " + this.e.isDomainSwitched(str));
        } catch (Exception e) {
            r59.e(i, "Failed to log domain switch exception", e);
        }
    }

    private void logResponseDetails(Response response, String str) {
        MediaType mediaTypeContentType;
        try {
            r59.d(i, "========Response(Start)=======");
            r59.d(i, "url : " + response.request().url());
            r59.d(i, "code : " + response.code());
            r59.d(i, "protocol : " + response.protocol());
            if (!TextUtils.isEmpty(response.message())) {
                r59.d(i, "message : " + response.message());
            }
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody != null && (mediaTypeContentType = responseBodyBody.contentType()) != null) {
                r59.d(i, "responseBody's contentType : " + mediaTypeContentType);
                if (isText(mediaTypeContentType)) {
                    r59.d(i, "responseBody's content: " + str);
                    r59.dOnlyEvent("responseBody's content: " + str);
                } else {
                    r59.d(i, "responseBody's content : maybe [file part] , too large too print , ignored!");
                }
            }
            r59.d(i, "========Response(End)=======");
        } catch (Exception e) {
            r59.e(i, "Failed to log response details", e);
        }
    }

    private int parseIpPart(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    private void printResponseLog(String str) {
        if (this.b) {
            r59.d(i, "printResponseLog  msg" + str);
        }
    }

    private void prioritizeCandidate(List<String> list, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        list.remove(str);
        list.add(0, str);
    }

    private Response processResponse(Response response) throws IOException {
        if (response == null) {
            r59.dOnlyEvent("Response is null");
            throw new IOException("Response is null");
        }
        try {
            ResponseBody responseBodyBody = response.body();
            try {
                if (responseBodyBody == null) {
                    r59.w(i, "Original response body is null");
                    Response responseBuild = response.newBuilder().build();
                    if (responseBodyBody != null) {
                        responseBodyBody.close();
                    }
                    return responseBuild;
                }
                Response responseBuild2 = response.newBuilder().build();
                ResponseBody responseBodyBody2 = responseBuild2.body();
                String string = response.request().url().toString();
                String strHost = response.request().url().host();
                int iCode = response.code();
                String strMessage = response.message();
                if (responseBodyBody2 == null) {
                    r59.w(i, "Response body is null");
                    r59.dOnlyEvent(" reqHost=" + strHost + " reqUrl=" + string + " reqProtol = https resCode=" + iCode + " resultCode=" + response.code() + " resMsg=" + strMessage);
                    responseBodyBody.close();
                    return responseBuild2;
                }
                try {
                    MediaType mediaTypeContentType = responseBodyBody2.contentType();
                    String strString = responseBodyBody2.string();
                    if (TextUtils.isEmpty(strString) || !sc4.shouldSwitchDomainByResponse(strString)) {
                        if (this.b) {
                            logResponseDetails(responseBuild2, strString);
                        }
                        if (mediaTypeContentType == null || strString == null) {
                            responseBodyBody.close();
                            return responseBuild2;
                        }
                        Response responseBuild3 = responseBuild2.newBuilder().body(ResponseBody.create(strString, mediaTypeContentType)).build();
                        responseBodyBody.close();
                        return responseBuild3;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("App error detected in response, switching domain. Content: ");
                    if (strString.length() > 200) {
                        strString = strString.substring(0, 200) + "...";
                    }
                    sb.append(strString);
                    r59.w(i, sb.toString());
                    throw new xc4("App layer error detected");
                } catch (IOException e) {
                    r59.w(i, "Failed to read response body", e);
                    responseBodyBody.close();
                    return responseBuild2;
                }
            } catch (Throwable th) {
                if (responseBodyBody != null) {
                    try {
                        responseBodyBody.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            r59.dOnlyEvent("Failed to process response body");
            throw new IOException("Failed to process response body", e2);
        }
        r59.dOnlyEvent("Failed to process response body");
        throw new IOException("Failed to process response body", e2);
    }

    private Request rebuildRequestWithDomain(Request request, String str) {
        if (request == null) {
            throw new IllegalArgumentException("Original request cannot be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Domain cannot be empty");
        }
        try {
            HttpUrl httpUrl = HttpUrl.parse(str);
            if (httpUrl == null) {
                throw new IllegalArgumentException("Invalid domain: " + str);
            }
            HttpUrl httpUrlUrl = request.url();
            if (httpUrlUrl == null) {
                throw new IllegalArgumentException("Original URL is null");
            }
            HttpUrl httpUrlBuild = httpUrlUrl.newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build();
            r59.d(i, "New URL: " + httpUrlBuild.toString());
            Request.Builder builderHeader = request.newBuilder().url(httpUrlBuild).header(mb7.w, buildHostHeader(httpUrlBuild));
            e67.buildWebsocketHeader(builderHeader);
            return builderHeader.build();
        } catch (Exception e) {
            r59.e(i, "Failed to rebuild request with domain: " + str, e);
            throw new RuntimeException("Failed to rebuild request with domain: " + str, e);
        }
    }

    private String selectBestDomain(String str, String str2, List<String> list, Map<String, Integer> map, int i2) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        if (i2 == 0 && isLocalAddressHost(str2)) {
            String str3 = list.get(0);
            if (map.getOrDefault(str3, 0).intValue() < 2) {
                r59.d(i, "Selected local domain by priority: " + str3);
                return str3;
            }
        }
        if (i2 == 0) {
            String currentDomain = this.e.getCurrentDomain(str);
            if (list.contains(currentDomain) && map.get(currentDomain).intValue() < 2) {
                return currentDomain;
            }
        }
        String str4 = list.get(0);
        int i3 = Integer.MAX_VALUE;
        for (String str5 : list) {
            int iIntValue = map.getOrDefault(str5, 0).intValue();
            if (iIntValue < i3) {
                str4 = str5;
                i3 = iIntValue;
            }
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (map.getOrDefault(it.next(), 0).intValue() != i3) {
                r59.d(i, "Selected domain: " + str4 + " (failures: " + i3 + wja.d);
                return str4;
            }
        }
        if (list.size() > 1) {
            str4 = list.get(i2 % list.size());
        }
        r59.d(i, "Selected domain: " + str4 + " (failures: " + i3 + wja.d);
        return str4;
    }

    private boolean shouldSwitchDomain(IOException iOException) {
        return (iOException instanceof xc4) || (iOException instanceof SocketTimeoutException) || (iOException instanceof ConnectException) || (iOException instanceof SSLHandshakeException) || (iOException instanceof UnknownHostException) || isNetworkRelatedException(iOException);
    }

    private boolean shouldSwitchDomainByHttpCode(int i2) {
        r59.d(i, "根据HTTP状态码判断: httpCode " + i2);
        return sc4.shouldSwitchDomainByHttpCode(i2);
    }

    @Override // okhttp3.Interceptor
    @kya
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        boolean zIsNetworkAvailable = isNetworkAvailable();
        String strHost = request.url().host();
        String strResolveOriginalHost = this.e.resolveOriginalHost(strHost);
        vua.d dVarResolveRequestPolicy = vua.resolveRequestPolicy(strHost, request.url().port(), request.url().encodedPath(), request.url().scheme(), zIsNetworkAvailable);
        boolean zShouldContinueRequestWhenNoNetwork = vua.shouldContinueRequestWhenNoNetwork();
        boolean zShouldContinueWhenNoNetwork = dVarResolveRequestPolicy.shouldContinueWhenNoNetwork();
        boolean zIsLocalAddressHost = isLocalAddressHost(strHost);
        boolean z = zShouldContinueRequestWhenNoNetwork || zShouldContinueWhenNoNetwork || zIsLocalAddressHost;
        if (!z && !zIsNetworkAvailable) {
            vua.logAllDomainsFailed(strResolveOriginalHost, this.e.getAvailableDomains(strResolveOriginalHost), "Network unavailable");
            throw new vwa("Network unavailable");
        }
        if (z && !zIsNetworkAvailable) {
            r59.i(i, "Skip strict network check. requestHost: " + strHost + ", byApp: " + zShouldContinueRequestWhenNoNetwork + ", byPolicy: " + zShouldContinueWhenNoNetwork + ", localHost: " + zIsLocalAddressHost);
        }
        r59.w(i, "requestHost : " + strHost + ", resolved originalHost : " + strResolveOriginalHost);
        boolean zIsFastSwitchApi = isFastSwitchApi(request);
        StringBuilder sb = new StringBuilder();
        sb.append("Is fast switch API: ");
        sb.append(zIsFastSwitchApi);
        r59.d(i, sb.toString());
        return executeRequestWithDomainFallback(chain, request, strResolveOriginalHost, zIsFastSwitchApi, dVarResolveRequestPolicy);
    }

    public vpb(Context context, boolean z, boolean z2, long j2) {
        this.d = new HashMap();
        this.f = new ConcurrentHashMap();
        this.c = context;
        this.a = z;
        this.b = z2;
        this.e = wc4.getInstance();
        this.g = fua.getDynamicTimeout(context);
        this.h = createBaseClient();
    }
}
