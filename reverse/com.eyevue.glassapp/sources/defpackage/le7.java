package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class le7 implements os7 {
    public static final int g = 10000;
    public static final String h = "0.0";
    public static final String i = "crashlytics.advertising.id";
    public static final String j = "crashlytics.installation.id";
    public static final String k = "firebase.installation.id";
    public static final String l = "crashlytics.installation.id";
    public static final String n = "SYN_";
    public final ts7 a;
    public final Context b;
    public final String c;
    public final sn5 d;
    public final df3 e;
    public os7.a f;
    public static final Pattern m = Pattern.compile("[^\\p{Alnum}]");
    public static final String o = Pattern.quote(rc4.b);

    public le7(Context context, String str, sn5 sn5Var, df3 df3Var) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.b = context;
        this.c = str;
        this.d = sn5Var;
        this.e = df3Var;
        this.a = new ts7();
    }

    public static String a() {
        return n + UUID.randomUUID().toString();
    }

    public static boolean b(String str) {
        return str != null && str.startsWith(n);
    }

    @kya
    private synchronized String createAndCacheCrashlyticsInstallId(String str, SharedPreferences sharedPreferences) {
        String id;
        id = formatId(UUID.randomUUID().toString());
        w59.getLogger().v("Created new Crashlytics installation ID: " + id + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", id).putString(k, str).apply();
        return id;
    }

    @kya
    private static String formatId(@kya String str) {
        return m.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    private String readCachedCrashlyticsInstallId(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String removeForwardSlashesIn(String str) {
        return str.replaceAll(o, "");
    }

    private boolean shouldRefresh() {
        os7.a aVar = this.f;
        return aVar == null || (aVar.getFirebaseInstallationId() == null && this.e.isAutomaticDataCollectionEnabled());
    }

    @kya
    public kn5 fetchTrueFid(boolean z) {
        String token;
        a53.checkNotMainThread();
        String str = null;
        if (z) {
            try {
                token = ((rs7) Tasks.await(this.d.getToken(false), 10000L, TimeUnit.MILLISECONDS)).getToken();
            } catch (Exception e) {
                w59.getLogger().w("Error getting Firebase authentication token.", e);
                token = null;
            }
        } else {
            token = null;
        }
        try {
            str = (String) Tasks.await(this.d.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            w59.getLogger().w("Error getting Firebase installation id.", e2);
        }
        return new kn5(str, token);
    }

    public String getAppIdentifier() {
        return this.c;
    }

    @Override // defpackage.os7
    @kya
    public synchronized os7.a getInstallIds() {
        if (!shouldRefresh()) {
            return this.f;
        }
        w59.getLogger().v("Determining Crashlytics installation ID...");
        SharedPreferences sharedPrefs = pc2.getSharedPrefs(this.b);
        String string = sharedPrefs.getString(k, null);
        w59.getLogger().v("Cached Firebase Installation ID: " + string);
        if (this.e.isAutomaticDataCollectionEnabled()) {
            kn5 kn5VarFetchTrueFid = fetchTrueFid(false);
            w59.getLogger().v("Fetched Firebase Installation ID: " + kn5VarFetchTrueFid.getFid());
            if (kn5VarFetchTrueFid.getFid() == null) {
                kn5VarFetchTrueFid = new kn5(string == null ? a() : string, null);
            }
            if (Objects.equals(kn5VarFetchTrueFid.getFid(), string)) {
                this.f = os7.a.a(readCachedCrashlyticsInstallId(sharedPrefs), kn5VarFetchTrueFid);
            } else {
                this.f = os7.a.a(createAndCacheCrashlyticsInstallId(kn5VarFetchTrueFid.getFid(), sharedPrefs), kn5VarFetchTrueFid);
            }
        } else if (b(string)) {
            this.f = os7.a.createWithoutFid(readCachedCrashlyticsInstallId(sharedPrefs));
        } else {
            this.f = os7.a.createWithoutFid(createAndCacheCrashlyticsInstallId(a(), sharedPrefs));
        }
        w59.getLogger().v("Install IDs: " + this.f);
        return this.f;
    }

    public String getInstallerPackageName() {
        return this.a.a(this.b);
    }

    public String getModelName() {
        return String.format(Locale.US, "%s/%s", removeForwardSlashesIn(Build.MANUFACTURER), removeForwardSlashesIn(Build.MODEL));
    }

    public String getOsBuildVersionString() {
        return removeForwardSlashesIn(Build.VERSION.INCREMENTAL);
    }

    public String getOsDisplayVersionString() {
        return removeForwardSlashesIn(Build.VERSION.RELEASE);
    }
}
