package defpackage;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class hq3 implements o67, p67 {
    public final zzc<v67> a;
    public final Context b;
    public final zzc<d7h> c;
    public final Set<m67> d;
    public final Executor e;

    private hq3(final Context context, final String str, Set<m67> set, zzc<d7h> zzcVar, Executor executor) {
        this(new ik8(new zzc() { // from class: dq3
            @Override // defpackage.zzc
            public final Object get() {
                return hq3.lambda$new$2(context, str);
            }
        }), set, executor, zzcVar, context);
    }

    @kya
    public static oj2<hq3> component() {
        final f2d f2dVarQualified = f2d.qualified(fm0.class, Executor.class);
        return oj2.builder(hq3.class, o67.class, p67.class).add(iz3.required((Class<?>) Context.class)).add(iz3.required((Class<?>) jl5.class)).add(iz3.setOf((Class<?>) m67.class)).add(iz3.requiredProvider((Class<?>) d7h.class)).add(iz3.required((f2d<?>) f2dVarQualified)).factory(new dk2() { // from class: fq3
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return hq3.lambda$component$3(f2dVarQualified, wj2Var);
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ hq3 lambda$component$3(f2d f2dVar, wj2 wj2Var) {
        return new hq3((Context) wj2Var.get(Context.class), ((jl5) wj2Var.get(jl5.class)).getPersistenceKey(), (Set<m67>) wj2Var.setOf(m67.class), (zzc<d7h>) wj2Var.getProvider(d7h.class), (Executor) wj2Var.get(f2dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getHeartBeatsHeader$1() throws Exception {
        String string;
        synchronized (this) {
            try {
                v67 v67Var = this.a.get();
                List<w67> listF = v67Var.f();
                v67Var.e();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listF.size(); i++) {
                    w67 w67Var = listF.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", w67Var.getUserAgent());
                    jSONObject.put("dates", new JSONArray((Collection) w67Var.getUsedDates()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", b15.Y4);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ v67 lambda$new$2(Context context, String str) {
        return new v67(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$registerHeartBeat$0() throws Exception {
        synchronized (this) {
            this.a.get().m(System.currentTimeMillis(), this.c.get().getUserAgent());
        }
        return null;
    }

    @Override // defpackage.p67
    @kya
    public synchronized p67.a getHeartBeatCode(@kya String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        v67 v67Var = this.a.get();
        if (!v67Var.k(jCurrentTimeMillis)) {
            return p67.a.NONE;
        }
        v67Var.j();
        return p67.a.GLOBAL;
    }

    @Override // defpackage.o67
    public Task<String> getHeartBeatsHeader() {
        return !k7h.isUserUnlocked(this.b) ? Tasks.forResult("") : Tasks.call(this.e, new Callable() { // from class: eq3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$getHeartBeatsHeader$1();
            }
        });
    }

    public Task<Void> registerHeartBeat() {
        if (this.d.size() > 0 && k7h.isUserUnlocked(this.b)) {
            return Tasks.call(this.e, new Callable() { // from class: gq3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$registerHeartBeat$0();
                }
            });
        }
        return Tasks.forResult(null);
    }

    @mkh
    public hq3(zzc<v67> zzcVar, Set<m67> set, Executor executor, zzc<d7h> zzcVar2, Context context) {
        this.a = zzcVar;
        this.d = set;
        this.e = executor;
        this.c = zzcVar2;
        this.b = context;
    }
}
