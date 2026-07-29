package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class goe implements poe {
    public static final String j = "existing_instance_identifier";
    public static final String k = "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings";
    public final Context a;
    public final qoe b;
    public final ioe c;
    public final q93 d;
    public final kl1 e;
    public final roe f;
    public final df3 g;
    public final AtomicReference<zne> h;
    public final AtomicReference<TaskCompletionSource<zne>> i;

    public class a implements SuccessContinuation<Void, Void> {
        public final /* synthetic */ a53 a;

        public a(a53 a53Var) {
            this.a = a53Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ JSONObject lambda$then$0() throws Exception {
            return goe.this.f.invoke(goe.this.b, true);
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @kya
        public Task<Void> then(@l1b Void r5) throws Exception {
            JSONObject jSONObject = (JSONObject) this.a.d.getExecutor().submit(new Callable() { // from class: foe
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$then$0();
                }
            }).get();
            if (jSONObject != null) {
                zne settingsJson = goe.this.c.parseSettingsJson(jSONObject);
                goe.this.e.writeCachedSettings(settingsJson.c, jSONObject);
                goe.this.logSettings(jSONObject, "Loaded settings: ");
                goe goeVar = goe.this;
                goeVar.setStoredBuildInstanceIdentifier(goeVar.b.f);
                goe.this.h.set(settingsJson);
                ((TaskCompletionSource) goe.this.i.get()).trySetResult(settingsJson);
            }
            return Tasks.forResult(null);
        }
    }

    public goe(Context context, qoe qoeVar, q93 q93Var, ioe ioeVar, kl1 kl1Var, roe roeVar, df3 df3Var) {
        AtomicReference<zne> atomicReference = new AtomicReference<>();
        this.h = atomicReference;
        this.i = new AtomicReference<>(new TaskCompletionSource());
        this.a = context;
        this.b = qoeVar;
        this.d = q93Var;
        this.c = ioeVar;
        this.e = kl1Var;
        this.f = roeVar;
        this.g = df3Var;
        atomicReference.set(dt3.a(q93Var));
    }

    public static goe create(Context context, String str, le7 le7Var, rb7 rb7Var, String str2, String str3, mi5 mi5Var, df3 df3Var) {
        String installerPackageName = le7Var.getInstallerPackageName();
        duf dufVar = new duf();
        return new goe(context, new qoe(str, le7Var.getModelName(), le7Var.getOsBuildVersionString(), le7Var.getOsDisplayVersionString(), le7Var, pc2.createInstanceIdFrom(pc2.getMappingFileId(context), str, str3, str2), str3, str2, zy3.determineFrom(installerPackageName).getId()), dufVar, new ioe(dufVar), new kl1(mi5Var), new et3(String.format(Locale.US, k, str), rb7Var), df3Var);
    }

    private zne getCachedSettingsData(coe coeVar) throws Throwable {
        zne zneVar = null;
        try {
            if (!coe.SKIP_CACHE_LOOKUP.equals(coeVar)) {
                JSONObject cachedSettings = this.e.readCachedSettings();
                if (cachedSettings != null) {
                    zne settingsJson = this.c.parseSettingsJson(cachedSettings);
                    if (settingsJson != null) {
                        logSettings(cachedSettings, "Loaded cached settings: ");
                        long currentTimeMillis = this.d.getCurrentTimeMillis();
                        if (coe.IGNORE_CACHE_EXPIRATION.equals(coeVar) || !settingsJson.isExpired(currentTimeMillis)) {
                            try {
                                w59.getLogger().v("Returning cached settings.");
                                zneVar = settingsJson;
                            } catch (Exception e) {
                                e = e;
                                zneVar = settingsJson;
                                w59.getLogger().e("Failed to get cached settings", e);
                            }
                        } else {
                            w59.getLogger().v("Cached settings have expired.");
                        }
                    } else {
                        w59.getLogger().e("Failed to parse cached settings data.", null);
                    }
                } else {
                    w59.getLogger().d("No cached settings data found.");
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return zneVar;
    }

    private String getStoredBuildInstanceIdentifier() {
        return pc2.getSharedPrefs(this.a).getString(j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logSettings(JSONObject jSONObject, String str) {
        w59.getLogger().d(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"CommitPrefEdits"})
    public boolean setStoredBuildInstanceIdentifier(String str) {
        SharedPreferences.Editor editorEdit = pc2.getSharedPrefs(this.a).edit();
        editorEdit.putString(j, str);
        editorEdit.apply();
        return true;
    }

    @Override // defpackage.poe
    public Task<zne> getSettingsAsync() {
        return this.i.get().getTask();
    }

    @Override // defpackage.poe
    public zne getSettingsSync() {
        return this.h.get();
    }

    public boolean i() {
        return !getStoredBuildInstanceIdentifier().equals(this.b.f);
    }

    public Task<Void> loadSettingsData(a53 a53Var) {
        return loadSettingsData(coe.USE_CACHE, a53Var);
    }

    public Task<Void> loadSettingsData(coe coeVar, a53 a53Var) throws Throwable {
        zne cachedSettingsData;
        if (!i() && (cachedSettingsData = getCachedSettingsData(coeVar)) != null) {
            this.h.set(cachedSettingsData);
            this.i.get().trySetResult(cachedSettingsData);
            return Tasks.forResult(null);
        }
        zne cachedSettingsData2 = getCachedSettingsData(coe.IGNORE_CACHE_EXPIRATION);
        if (cachedSettingsData2 != null) {
            this.h.set(cachedSettingsData2);
            this.i.get().trySetResult(cachedSettingsData2);
        }
        return this.g.waitForDataCollectionPermission().onSuccessTask(a53Var.a, new a(a53Var));
    }
}
