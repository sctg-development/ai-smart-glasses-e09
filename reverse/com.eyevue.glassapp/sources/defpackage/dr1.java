package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class dr1 implements lqg {
    public static final String A = "fingerprint";
    public static final String B = "locale";
    public static final String C = "country";
    public static final String D = "mcc_mnc";
    public static final String E = "tz-offset";
    public static final String F = "application_build";
    public static final String h = "CctTransportBackend";
    public static final int i = 30000;
    public static final int j = 130000;
    public static final int k = -1;
    public static final String l = "Accept-Encoding";
    public static final String m = "Content-Encoding";
    public static final String n = "gzip";
    public static final String o = "Content-Type";
    public static final String p = "X-Goog-Api-Key";
    public static final String q = "application/json";

    @mkh
    public static final String r = "net-type";

    @mkh
    public static final String s = "mobile-subtype";
    public static final String t = "sdk-version";
    public static final String u = "model";
    public static final String v = "hardware";
    public static final String w = "device";
    public static final String x = "product";
    public static final String y = "os-uild";
    public static final String z = "manufacturer";
    public final jf3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final t22 e;
    public final t22 f;
    public final int g;

    public static final class a {
        public final URL a;
        public final xu0 b;

        @l1b
        public final String c;

        public a(URL url, xu0 xu0Var, @l1b String str) {
            this.a = url;
            this.b = xu0Var;
            this.c = str;
        }

        public a a(URL url) {
            return new a(url, this.b, this.c);
        }
    }

    public static final class b {
        public final int a;

        @l1b
        public final URL b;
        public final long c;

        public b(int i, @l1b URL url, long j) {
            this.a = i;
            this.b = url;
            this.c = j;
        }
    }

    public dr1(Context context, t22 t22Var, t22 t22Var2, int i2) {
        this.a = xu0.createDataEncoder();
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = parseUrlOrThrow(kj1.d);
        this.e = t22Var2;
        this.f = t22Var;
        this.g = i2;
    }

    @mkh
    public static long c() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b doSend(a aVar) throws IOException {
        l69.i(h, "Making request to: %s", aVar.a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.c;
        if (str != null) {
            httpURLConnection.setRequestProperty(p, str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.a.encode(aVar.b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    l69.i(h, "Status Code: %d", Integer.valueOf(responseCode));
                    l69.d(h, "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    l69.d(h, "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamMaybeUnGzip = maybeUnGzip(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, g59.fromJson(new BufferedReader(new InputStreamReader(inputStreamMaybeUnGzip))).getNextRequestWaitMillis());
                            if (inputStreamMaybeUnGzip != null) {
                                inputStreamMaybeUnGzip.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamMaybeUnGzip != null) {
                                try {
                                    inputStreamMaybeUnGzip.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (ConnectException e) {
            e = e;
            l69.e(h, "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            l69.e(h, "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            l69.e(h, "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (lt4 e4) {
            e = e4;
            l69.e(h, "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static String getMccMncOrEmpty(Context context) {
        String simOperator = getTelephonyManager(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    private static int getNetSubtypeValue(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return nua.b.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return nua.b.COMBINED.getValue();
        }
        if (nua.b.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int getNetTypeValue(NetworkInfo networkInfo) {
        return networkInfo == null ? nua.c.NONE.getValue() : networkInfo.getType();
    }

    private static int getPackageVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            l69.e(h, "Unable to find version code for package", e);
            return -1;
        }
    }

    private xu0 getRequestBody(bm0 bm0Var) {
        v49.a aVarProtoBuilder;
        HashMap map = new HashMap();
        for (ux4 ux4Var : bm0Var.getEvents()) {
            String transportName = ux4Var.getTransportName();
            if (map.containsKey(transportName)) {
                ((List) map.get(transportName)).add(ux4Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ux4Var);
                map.put(transportName, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            ux4 ux4Var2 = (ux4) ((List) entry.getValue()).get(0);
            f59.a clientInfo = f59.builder().setQosTier(b2d.DEFAULT).setRequestTimeMs(this.f.getTime()).setRequestUptimeMs(this.e.getTime()).setClientInfo(r12.builder().setClientType(r12.b.ANDROID_FIREBASE).setAndroidClientInfo(dq.builder().setSdkVersion(Integer.valueOf(ux4Var2.getInteger(t))).setModel(ux4Var2.get("model")).setHardware(ux4Var2.get(v)).setDevice(ux4Var2.get(w)).setProduct(ux4Var2.get(x)).setOsBuild(ux4Var2.get(y)).setManufacturer(ux4Var2.get(z)).setFingerprint(ux4Var2.get(A)).setCountry(ux4Var2.get(C)).setLocale(ux4Var2.get(B)).setMccMnc(ux4Var2.get(D)).setApplicationBuild(ux4Var2.get(F)).build()).build());
            try {
                clientInfo.setSource(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                clientInfo.setSource((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (ux4 ux4Var3 : (List) entry.getValue()) {
                ct4 encodedPayload = ux4Var3.getEncodedPayload();
                it4 encoding = encodedPayload.getEncoding();
                if (encoding.equals(it4.of("proto"))) {
                    aVarProtoBuilder = v49.protoBuilder(encodedPayload.getBytes());
                } else if (encoding.equals(it4.of("json"))) {
                    aVarProtoBuilder = v49.jsonBuilder(new String(encodedPayload.getBytes(), Charset.forName("UTF-8")));
                } else {
                    l69.w(h, "Received event of unsupported encoding %s. Skipping...", encoding);
                }
                aVarProtoBuilder.setEventTimeMs(ux4Var3.getEventMillis()).setEventUptimeMs(ux4Var3.getUptimeMillis()).setTimezoneOffsetSeconds(ux4Var3.getLong(E)).setNetworkConnectionInfo(nua.builder().setNetworkType(nua.c.forNumber(ux4Var3.getInteger(r))).setMobileSubtype(nua.b.forNumber(ux4Var3.getInteger(s))).build());
                if (ux4Var3.getCode() != null) {
                    aVarProtoBuilder.setEventCode(ux4Var3.getCode());
                }
                if (ux4Var3.getProductId() != null) {
                    aVarProtoBuilder.setComplianceData(gj2.builder().setPrivacyContext(e85.builder().setPrequest(c85.builder().setOriginAssociatedProductId(ux4Var3.getProductId()).build()).build()).setProductIdOrigin(gj2.b.EVENT_OVERRIDE).build());
                }
                if (ux4Var3.getExperimentIdsClear() != null || ux4Var3.getExperimentIdsEncrypted() != null) {
                    y45.a aVarBuilder = y45.builder();
                    if (ux4Var3.getExperimentIdsClear() != null) {
                        aVarBuilder.setClearBlob(ux4Var3.getExperimentIdsClear());
                    }
                    if (ux4Var3.getExperimentIdsEncrypted() != null) {
                        aVarBuilder.setEncryptedBlob(ux4Var3.getExperimentIdsEncrypted());
                    }
                    aVarProtoBuilder.setExperimentIds(aVarBuilder.build());
                }
                arrayList3.add(aVarProtoBuilder.build());
            }
            clientInfo.setLogEvents(arrayList3);
            arrayList2.add(clientInfo.build());
        }
        return xu0.create(arrayList2);
    }

    private static TelephonyManager getTelephonyManager(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a lambda$send$0(a aVar, b bVar) {
        URL url = bVar.b;
        if (url == null) {
            return null;
        }
        l69.d(h, "Following redirect to: %s", url);
        return aVar.a(bVar.b);
    }

    private static InputStream maybeUnGzip(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL parseUrlOrThrow(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    @Override // defpackage.lqg
    public ux4 decorate(ux4 ux4Var) {
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        return ux4Var.toBuilder().addMetadata(t, Build.VERSION.SDK_INT).addMetadata("model", Build.MODEL).addMetadata(v, Build.HARDWARE).addMetadata(w, Build.DEVICE).addMetadata(x, Build.PRODUCT).addMetadata(y, Build.ID).addMetadata(z, Build.MANUFACTURER).addMetadata(A, Build.FINGERPRINT).addMetadata(E, c()).addMetadata(r, getNetTypeValue(activeNetworkInfo)).addMetadata(s, getNetSubtypeValue(activeNetworkInfo)).addMetadata(C, Locale.getDefault().getCountry()).addMetadata(B, Locale.getDefault().getLanguage()).addMetadata(D, getMccMncOrEmpty(this.c)).addMetadata(F, Integer.toString(getPackageVersionCode(this.c))).build();
    }

    @Override // defpackage.lqg
    public cm0 send(bm0 bm0Var) {
        xu0 requestBody = getRequestBody(bm0Var);
        URL urlOrThrow = this.d;
        String aPIKey = null;
        if (bm0Var.getExtras() != null) {
            try {
                kj1 kj1VarFromByteArray = kj1.fromByteArray(bm0Var.getExtras());
                aPIKey = kj1VarFromByteArray.getAPIKey() != null ? kj1VarFromByteArray.getAPIKey() : null;
                if (kj1VarFromByteArray.getEndPoint() != null) {
                    urlOrThrow = parseUrlOrThrow(kj1VarFromByteArray.getEndPoint());
                }
            } catch (IllegalArgumentException unused) {
                return cm0.fatalError();
            }
        }
        try {
            b bVar = (b) cqd.retry(5, new a(urlOrThrow, requestBody, aPIKey), new xm6() { // from class: br1
                @Override // defpackage.xm6
                public final Object apply(Object obj) {
                    return this.a.doSend((dr1.a) obj);
                }
            }, new oqd() { // from class: cr1
                @Override // defpackage.oqd
                public final Object shouldRetry(Object obj, Object obj2) {
                    return dr1.lambda$send$0((dr1.a) obj, (dr1.b) obj2);
                }
            });
            int i2 = bVar.a;
            if (i2 == 200) {
                return cm0.ok(bVar.c);
            }
            if (i2 < 500 && i2 != 404) {
                return i2 == 400 ? cm0.invalidPayload() : cm0.fatalError();
            }
            return cm0.transientError();
        } catch (IOException e) {
            l69.e(h, "Could not make request to the backend", e);
            return cm0.transientError();
        }
    }

    public dr1(Context context, t22 t22Var, t22 t22Var2) {
        this(context, t22Var, t22Var2, j);
    }
}
