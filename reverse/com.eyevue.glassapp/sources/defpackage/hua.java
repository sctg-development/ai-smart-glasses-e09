package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public class hua implements Interceptor {
    public static final String e = "NetInterceptor";
    public static final int f = 5;
    public static final ExecutorService g = Executors.newFixedThreadPool(5);
    public static final int h = 1;
    public static final long i = 1000;
    public final boolean a;
    public final Map<String, String> b = new HashMap();
    public final boolean c;
    public final Context d;

    public hua(Context context, boolean z, boolean z2) {
        this.d = context;
        this.a = z;
        this.c = z2;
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private Response LogForResponse(Response response) {
        MediaType mediaTypeContentType;
        try {
            printResponseLog("========Response(Start)=======");
            Response responseBuild = response.newBuilder().build();
            printResponseLog("url : " + responseBuild.request().url());
            printResponseLog("code : " + responseBuild.code());
            printResponseLog("protocol : " + responseBuild.protocol());
            if (!TextUtils.isEmpty(responseBuild.message())) {
                printResponseLog("message : " + responseBuild.message());
            }
            ResponseBody responseBodyBody = responseBuild.body();
            if (responseBodyBody != null && (mediaTypeContentType = responseBodyBody.contentType()) != null) {
                printResponseLog("responseBody's contentType : " + mediaTypeContentType);
                if (isText(mediaTypeContentType)) {
                    String strString = responseBodyBody.string();
                    printResponseLog("responseBody's content: " + strString);
                    ResponseBody responseBodyCreate = ResponseBody.create(strString, mediaTypeContentType);
                    printResponseLog("========Response(End)=======");
                    return response.newBuilder().body(responseBodyCreate).build();
                }
                printResponseLog("responseBody's content :  maybe [file part] , too large too print , ignored!");
            }
            printResponseLog("========Response(End)=======");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return response;
    }

    private String bodyToString(RequestBody requestBody, MediaType mediaType) {
        try {
            Buffer buffer = new Buffer();
            requestBody.writeTo(buffer);
            Charset charset = mediaType.charset(StandardCharsets.UTF_8);
            return charset != null ? buffer.readString(charset) : "";
        } catch (IOException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[EDGE_INSN: B:39:0x00cf->B:31:0x00cf BREAK  A[LOOP:0: B:3:0x0006->B:40:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    private Response executeRequest(Interceptor.Chain chain, Request request) throws IOException {
        IOException iOException;
        int i2 = 0;
        IOException iOException2 = null;
        while (i2 <= 1) {
            try {
                Response responseProceed = chain.proceed(request);
                if (responseProceed == null) {
                    throw new IOException("chain.proceed() returned null response");
                }
                if (responseProceed.isSuccessful()) {
                    return responseProceed;
                }
                throw new IOException("HTTP " + responseProceed.code() + ": " + responseProceed.message());
            } catch (SocketTimeoutException e2) {
                iOException = new IOException("Timeout after " + i2 + " retries", e2);
                Log.e(e, "Timeout retrying...", e2);
                iOException2 = iOException;
                if (i2 < 1) {
                    if (iOException2 != null) {
                        throw iOException2;
                    }
                    throw new IOException("All retries failed");
                }
                i2++;
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Retrying request (");
                    sb.append(i2);
                    sb.append(rc4.b);
                    sb.append(1);
                    sb.append(")...");
                    TimeUnit.MILLISECONDS.sleep(1000L);
                } catch (InterruptedException e3) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Retry interrupted", e3);
                }
            } catch (IOException e4) {
                iOException = new IOException("I/O error after " + i2 + " retries", e4);
                Log.e(e, "I/O error retrying...", e4);
                iOException2 = iOException;
                if (i2 < 1) {
                    if (iOException2 != null) {
                        throw iOException2;
                    }
                    throw new IOException("All retries failed");
                }
                i2++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Retrying request (");
                sb2.append(i2);
                sb2.append(rc4.b);
                sb2.append(1);
                sb2.append(")...");
                TimeUnit.MILLISECONDS.sleep(1000L);
            } catch (Exception e5) {
                iOException2 = new IOException("Unexpected error", e5);
                Log.e(e, "Non-retryable error", e5);
            }
        }
        if (iOException2 != null) {
            throw iOException2;
        }
        throw new IOException("All retries failed");
    }

    private boolean isText(MediaType mediaType) {
        return mediaType.type().equals("text") || mediaType.subtype().equals("json") || mediaType.subtype().equals("xml") || mediaType.subtype().equals("html") || mediaType.subtype().equals("webviewhtml");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Response lambda$intercept$0(Interceptor.Chain chain, Request request) throws Exception {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("Executing request on thread: ");
            sb.append(Thread.currentThread().getName());
            Response responseExecuteRequest = executeRequest(chain, request);
            if (responseExecuteRequest != null) {
                return responseExecuteRequest;
            }
            throw new IOException("executeRequest() returned null");
        } catch (Exception e2) {
            Log.e(e, "Async task failed for URL: " + request.url(), e2);
            throw e2;
        }
    }

    private void printResponseLog(String str) {
        if (this.c) {
            Log.i(e, str);
        }
    }

    private Response processResponse(Response response) throws IOException {
        if (response == null) {
            throw new IOException("Response is null");
        }
        try {
            Response responseBuild = response.newBuilder().build();
            ResponseBody responseBodyBody = responseBuild.body();
            if (responseBodyBody == null) {
                Log.w(e, "Response body is null");
                return responseBuild;
            }
            return LogForResponse(responseBuild.newBuilder().body(ResponseBody.create(responseBodyBody.string(), responseBodyBody.contentType())).build());
        } catch (IOException e2) {
            throw new IOException("Failed to process response body", e2);
        }
    }

    private Request updateRequest(String str, Request.Builder builder, String str2) {
        RequestBody requestBodyBody = builder.build().body();
        return requestBodyBody != null ? builder.get().url(str).addHeader(mb7.w, str2).post(requestBodyBody).build() : builder.get().url(str).addHeader(mb7.w, str2).build();
    }

    @Override // okhttp3.Interceptor
    @kya
    public Response intercept(final Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String string = request.url().toString();
        Request.Builder builderNewBuilder = request.newBuilder();
        e67.buildWebsocketHeader(builderNewBuilder);
        final Request requestUpdateRequest = updateRequest(string, builderNewBuilder, request.url().host());
        LogForRequest(requestUpdateRequest);
        ExecutorService executor = b30.getExecutor();
        if (executor.isShutdown() || executor.isTerminated()) {
            throw new IOException("Thread pool is unavailable");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Submitting request to thread pool. Active tasks: ");
        sb.append(((ThreadPoolExecutor) executor).getActiveCount());
        try {
            return processResponse((Response) executor.submit(new Callable() { // from class: gua
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$intercept$0(chain, requestUpdateRequest);
                }
            }).get());
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw new IOException("Request interrupted", e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            throw new IOException("Request failed", cause);
        }
    }
}
