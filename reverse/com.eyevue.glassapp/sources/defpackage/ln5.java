package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ln5 {
    public static final String A = "x-goog-api-key";
    public static final int B = 10000;
    public static final int D = 1;
    public static final String F = "a:";
    public static final String G = "Firebase-Installations";

    @mkh
    public static final String H = "Invalid Expiration Timestamp.";
    public static final int e = 32768;
    public static final int f = 32769;
    public static final int g = 32770;
    public static final int h = 32771;
    public static final String i = "firebaseinstallations.googleapis.com";
    public static final String j = "projects/%s/installations";
    public static final String k = "projects/%s/installations/%s/authTokens:generate";
    public static final String l = "projects/%s/installations/%s";
    public static final String m = "v1";
    public static final String n = "FIS_v2";
    public static final String o = "Content-Type";
    public static final String p = "Accept";
    public static final String q = "application/json";
    public static final String r = "Content-Encoding";
    public static final String s = "gzip";
    public static final String t = "Cache-Control";
    public static final String u = "no-cache";
    public static final String v = "fire-installations-id";
    public static final String w = "x-firebase-client";
    public static final String x = "X-Android-Package";
    public static final String y = "X-Android-Cert";
    public static final String z = "x-goog-fis-android-iid-migration-auth";
    public boolean a;
    public final Context b;
    public final zzc<o67> c;
    public final wld d = new wld();
    public static final Pattern C = Pattern.compile("[0-9]+s");
    public static final Charset E = Charset.forName("UTF-8");

    public ln5(@kya Context context, @kya zzc<o67> zzcVar) {
        this.b = context;
        this.c = zzcVar;
    }

    @mkh
    public static long a(String str) {
        Preconditions.checkArgument(C.matcher(str).matches(), H);
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    private static String availableFirebaseOptions(@l1b String str, @kya String str2, @kya String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    private static JSONObject buildCreateFirebaseInstallationRequestBody(@l1b String str, @kya String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", n);
            jSONObject.put("sdkVersion", "a:19.0.1");
            return jSONObject;
        } catch (JSONException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static JSONObject buildGenerateAuthTokenRequestBody() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:19.0.1");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private String getFingerprintHashForPackage() {
        try {
            Context context = this.b;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.b.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("ContentValues", "No such package: " + this.b.getPackageName(), e2);
            return null;
        }
    }

    private URL getFullyQualifiedRequestUri(String str) throws tn5 {
        try {
            return new URL(String.format("https://%s/%s/%s", i, m, str));
        } catch (MalformedURLException e2) {
            throw new tn5(e2.getMessage(), tn5.a.UNAVAILABLE);
        }
    }

    private static byte[] getJsonBytes(JSONObject jSONObject) throws IOException {
        return jSONObject.toString().getBytes("UTF-8");
    }

    private static boolean isSuccessfulResponseCode(int i2) {
        return i2 >= 200 && i2 < 300;
    }

    private static void logBadConfigError() {
        Log.e(G, "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    private static void logFisCommunicationError(HttpURLConnection httpURLConnection, @l1b String str, @kya String str2, @kya String str3) {
        String errorResponse = readErrorResponse(httpURLConnection);
        if (TextUtils.isEmpty(errorResponse)) {
            return;
        }
        Log.w(G, errorResponse);
        Log.w(G, availableFirebaseOptions(str, str2, str3));
    }

    private HttpURLConnection openHttpURLConnection(URL url, String str) throws tn5 {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", u);
            httpURLConnection.addRequestProperty(x, this.b.getPackageName());
            o67 o67Var = this.c.get();
            if (o67Var != null) {
                try {
                    httpURLConnection.addRequestProperty(w, (String) Tasks.await(o67Var.getHeartBeatsHeader()));
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e2);
                } catch (ExecutionException e3) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e3);
                }
            }
            httpURLConnection.addRequestProperty(y, getFingerprintHashForPackage());
            httpURLConnection.addRequestProperty(A, str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
        }
    }

    private qs7 readCreateResponse(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, E));
        feg.a aVarBuilder = feg.builder();
        qs7.a aVarBuilder2 = qs7.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                aVarBuilder2.setUri(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                aVarBuilder2.setFid(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                aVarBuilder2.setRefreshToken(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals(if7.h)) {
                        aVarBuilder.setToken(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarBuilder.setTokenExpirationTimestamp(a(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                aVarBuilder2.setAuthToken(aVarBuilder.build());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarBuilder2.setResponseCode(qs7.b.OK).build();
    }

    @l1b
    private static String readErrorResponse(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, E));
        try {
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                    return null;
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    private feg readGenerateAuthTokenResponse(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, E));
        feg.a aVarBuilder = feg.builder();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals(if7.h)) {
                aVarBuilder.setToken(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                aVarBuilder.setTokenExpirationTimestamp(a(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarBuilder.setResponseCode(feg.b.OK).build();
    }

    private void writeFIDCreateRequestBodyToOutputStream(HttpURLConnection httpURLConnection, @l1b String str, @kya String str2) throws IOException {
        writeRequestBodyToOutputStream(httpURLConnection, getJsonBytes(buildCreateFirebaseInstallationRequestBody(str, str2)));
    }

    private void writeGenerateAuthTokenRequestBodyToOutputStream(HttpURLConnection httpURLConnection) throws IOException {
        writeRequestBodyToOutputStream(httpURLConnection, getJsonBytes(buildGenerateAuthTokenRequestBody()));
    }

    private static void writeRequestBodyToOutputStream(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @kya
    public qs7 createFirebaseInstallation(@kya String str, @l1b String str2, @kya String str3, @kya String str4, @l1b String str5) throws tn5 {
        qs7 createResponse;
        if (!this.d.isRequestAllowed()) {
            throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
        }
        URL fullyQualifiedRequestUri = getFullyQualifiedRequestUri(String.format(j, str3));
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(f);
            HttpURLConnection httpURLConnectionOpenHttpURLConnection = openHttpURLConnection(fullyQualifiedRequestUri, str);
            try {
                try {
                    httpURLConnectionOpenHttpURLConnection.setRequestMethod("POST");
                    httpURLConnectionOpenHttpURLConnection.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionOpenHttpURLConnection.addRequestProperty(z, str5);
                    }
                    writeFIDCreateRequestBodyToOutputStream(httpURLConnectionOpenHttpURLConnection, str2, str4);
                    int responseCode = httpURLConnectionOpenHttpURLConnection.getResponseCode();
                    this.d.setNextRequestTime(responseCode);
                    if (isSuccessfulResponseCode(responseCode)) {
                        createResponse = readCreateResponse(httpURLConnectionOpenHttpURLConnection);
                    } else {
                        logFisCommunicationError(httpURLConnectionOpenHttpURLConnection, str4, str, str3);
                        if (responseCode == 429) {
                            throw new tn5("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", tn5.a.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            logBadConfigError();
                            createResponse = qs7.builder().setResponseCode(qs7.b.BAD_CONFIG).build();
                        }
                        httpURLConnectionOpenHttpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    httpURLConnectionOpenHttpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return createResponse;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionOpenHttpURLConnection.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
    }

    @kya
    public void deleteFirebaseInstallation(@kya String str, @kya String str2, @kya String str3, @kya String str4) throws tn5 {
        URL fullyQualifiedRequestUri = getFullyQualifiedRequestUri(String.format(l, str3, str2));
        int i2 = 0;
        while (i2 <= 1) {
            TrafficStats.setThreadStatsTag(g);
            HttpURLConnection httpURLConnectionOpenHttpURLConnection = openHttpURLConnection(fullyQualifiedRequestUri, str);
            try {
                httpURLConnectionOpenHttpURLConnection.setRequestMethod(ckb.d.b);
                httpURLConnectionOpenHttpURLConnection.addRequestProperty(mb7.n, "FIS_v2 " + str4);
                int responseCode = httpURLConnectionOpenHttpURLConnection.getResponseCode();
                if (responseCode != 200 && responseCode != 401 && responseCode != 404) {
                    logFisCommunicationError(httpURLConnectionOpenHttpURLConnection, null, str, str3);
                    if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                        logBadConfigError();
                        throw new tn5("Bad config while trying to delete FID", tn5.a.BAD_CONFIG);
                    }
                    i2++;
                    httpURLConnectionOpenHttpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                httpURLConnectionOpenHttpURLConnection.disconnect();
                TrafficStats.clearThreadStatsTag();
                return;
            } catch (IOException unused) {
            } catch (Throwable th) {
                httpURLConnectionOpenHttpURLConnection.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
    }

    @kya
    public feg generateAuthToken(@kya String str, @kya String str2, @kya String str3, @kya String str4) throws tn5 {
        feg generateAuthTokenResponse;
        if (!this.d.isRequestAllowed()) {
            throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
        }
        URL fullyQualifiedRequestUri = getFullyQualifiedRequestUri(String.format(k, str3, str2));
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(h);
            HttpURLConnection httpURLConnectionOpenHttpURLConnection = openHttpURLConnection(fullyQualifiedRequestUri, str);
            try {
                try {
                    httpURLConnectionOpenHttpURLConnection.setRequestMethod("POST");
                    httpURLConnectionOpenHttpURLConnection.addRequestProperty(mb7.n, "FIS_v2 " + str4);
                    httpURLConnectionOpenHttpURLConnection.setDoOutput(true);
                    writeGenerateAuthTokenRequestBodyToOutputStream(httpURLConnectionOpenHttpURLConnection);
                    int responseCode = httpURLConnectionOpenHttpURLConnection.getResponseCode();
                    this.d.setNextRequestTime(responseCode);
                    if (isSuccessfulResponseCode(responseCode)) {
                        generateAuthTokenResponse = readGenerateAuthTokenResponse(httpURLConnectionOpenHttpURLConnection);
                    } else {
                        logFisCommunicationError(httpURLConnectionOpenHttpURLConnection, null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            generateAuthTokenResponse = feg.builder().setResponseCode(feg.b.AUTH_ERROR).build();
                        } else {
                            if (responseCode == 429) {
                                throw new tn5("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", tn5.a.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                logBadConfigError();
                                generateAuthTokenResponse = feg.builder().setResponseCode(feg.b.BAD_CONFIG).build();
                            }
                            httpURLConnectionOpenHttpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    httpURLConnectionOpenHttpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return generateAuthTokenResponse;
                } catch (Throwable th) {
                    httpURLConnectionOpenHttpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
    }
}
