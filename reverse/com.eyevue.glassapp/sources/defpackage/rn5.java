package defpackage;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class rn5 implements sn5 {
    public static final String n = "generatefid.lock";
    public static final String o = "CHIME_ANDROID_SDK";
    public static final int p = 0;
    public static final int q = 1;
    public static final long r = 30;
    public static final String t = "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.";
    public static final String u = "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.";
    public static final String v = "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.";
    public static final String w = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request.";
    public final jl5 a;
    public final ln5 b;
    public final i9c c;
    public final j9h d;
    public final ik8<if7> e;
    public final k6d f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;

    @k07("this")
    public String j;

    @k07("FirebaseInstallations.this")
    public Set<vf5> k;

    @k07("lock")
    public final List<lff> l;
    public static final Object m = new Object();
    public static final ThreadFactory s = new a();

    public class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @nrf({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }
    }

    public class b implements wf5 {
        public final /* synthetic */ vf5 a;

        public b(vf5 vf5Var) {
            this.a = vf5Var;
        }

        @Override // defpackage.wf5
        public void unregister() {
            synchronized (rn5.this) {
                rn5.this.k.remove(this.a);
            }
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[feg.b.values().length];
            b = iArr;
            try {
                iArr[feg.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[feg.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[feg.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[qs7.b.values().length];
            a = iArr2;
            try {
                iArr2[qs7.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[qs7.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @nrf({"ThreadPoolCreation"})
    public rn5(final jl5 jl5Var, @kya zzc<o67> zzcVar, @kya ExecutorService executorService, @kya Executor executor) {
        this(executorService, executor, jl5Var, new ln5(jl5Var.getApplicationContext(), zzcVar), new i9c(jl5Var), j9h.getInstance(), new ik8(new zzc() { // from class: mn5
            @Override // defpackage.zzc
            public final Object get() {
                return rn5.lambda$new$0(jl5Var);
            }
        }), new k6d());
    }

    private Task<rs7> addGetAuthTokenListener() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        addStateListeners(new ir6(this.d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private Task<String> addGetIdListener() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        addStateListeners(new fs6(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private void addStateListeners(lff lffVar) {
        synchronized (this.g) {
            this.l.add(lffVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Void deleteFirebaseInstallationId() throws tn5 {
        updateCacheFid(null);
        j9c multiProcessSafePrefs = getMultiProcessSafePrefs();
        if (multiProcessSafePrefs.isRegistered()) {
            this.b.deleteFirebaseInstallation(g(), multiProcessSafePrefs.getFirebaseInstallationId(), j(), multiProcessSafePrefs.getRefreshToken());
        }
        insertOrUpdatePrefs(multiProcessSafePrefs.withNoGeneratedFid());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doNetworkCallIfNecessary, reason: merged with bridge method [inline-methods] */
    public void lambda$doRegistrationOrRefresh$3(boolean z) {
        j9c j9cVarRegisterFidWithServer;
        j9c multiProcessSafePrefs = getMultiProcessSafePrefs();
        try {
            if (multiProcessSafePrefs.isErrored() || multiProcessSafePrefs.isUnregistered()) {
                j9cVarRegisterFidWithServer = registerFidWithServer(multiProcessSafePrefs);
            } else {
                if (!z && !this.d.isAuthTokenExpired(multiProcessSafePrefs)) {
                    return;
                }
                j9cVarRegisterFidWithServer = fetchAuthTokenFromServer(multiProcessSafePrefs);
            }
            insertOrUpdatePrefs(j9cVarRegisterFidWithServer);
            updateFidListener(multiProcessSafePrefs, j9cVarRegisterFidWithServer);
            if (j9cVarRegisterFidWithServer.isRegistered()) {
                updateCacheFid(j9cVarRegisterFidWithServer.getFirebaseInstallationId());
            }
            if (j9cVarRegisterFidWithServer.isErrored()) {
                triggerOnException(new tn5(tn5.a.BAD_CONFIG));
            } else if (j9cVarRegisterFidWithServer.isNotGenerated()) {
                triggerOnException(new IOException(w));
            } else {
                triggerOnStateReached(j9cVarRegisterFidWithServer);
            }
        } catch (tn5 e) {
            triggerOnException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doRegistrationOrRefresh, reason: merged with bridge method [inline-methods] */
    public final void lambda$getToken$2(final boolean z) {
        j9c prefsWithGeneratedIdMultiProcessSafe = getPrefsWithGeneratedIdMultiProcessSafe();
        if (z) {
            prefsWithGeneratedIdMultiProcessSafe = prefsWithGeneratedIdMultiProcessSafe.withClearedAuthToken();
        }
        triggerOnStateReached(prefsWithGeneratedIdMultiProcessSafe);
        this.i.execute(new Runnable() { // from class: nn5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$doRegistrationOrRefresh$3(z);
            }
        });
    }

    private j9c fetchAuthTokenFromServer(@kya j9c j9cVar) throws tn5 {
        feg fegVarGenerateAuthToken = this.b.generateAuthToken(g(), j9cVar.getFirebaseInstallationId(), j(), j9cVar.getRefreshToken());
        int i = c.b[fegVarGenerateAuthToken.getResponseCode().ordinal()];
        if (i == 1) {
            return j9cVar.withAuthToken(fegVarGenerateAuthToken.getToken(), fegVarGenerateAuthToken.getTokenExpirationTimestamp(), this.d.currentTimeInSecs());
        }
        if (i == 2) {
            return j9cVar.withFisError("BAD CONFIG");
        }
        if (i != 3) {
            throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
        }
        updateCacheFid(null);
        return j9cVar.withNoGeneratedFid();
    }

    private synchronized String getCacheFid() {
        return this.j;
    }

    private if7 getIidStore() {
        return this.e.get();
    }

    @kya
    public static rn5 getInstance() {
        return getInstance(jl5.getInstance());
    }

    private j9c getMultiProcessSafePrefs() {
        j9c persistedInstallationEntryValue;
        synchronized (m) {
            try {
                s83 s83VarA = s83.a(this.a.getApplicationContext(), n);
                try {
                    persistedInstallationEntryValue = this.c.readPersistedInstallationEntryValue();
                    if (s83VarA != null) {
                        s83VarA.b();
                    }
                } catch (Throwable th) {
                    if (s83VarA != null) {
                        s83VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return persistedInstallationEntryValue;
    }

    private j9c getPrefsWithGeneratedIdMultiProcessSafe() {
        j9c persistedInstallationEntryValue;
        synchronized (m) {
            try {
                s83 s83VarA = s83.a(this.a.getApplicationContext(), n);
                try {
                    persistedInstallationEntryValue = this.c.readPersistedInstallationEntryValue();
                    if (persistedInstallationEntryValue.isNotGenerated()) {
                        persistedInstallationEntryValue = this.c.insertOrUpdatePersistedInstallationEntry(persistedInstallationEntryValue.withUnregisteredFid(readExistingIidOrCreateFid(persistedInstallationEntryValue)));
                    }
                    if (s83VarA != null) {
                        s83VarA.b();
                    }
                } catch (Throwable th) {
                    if (s83VarA != null) {
                        s83VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return persistedInstallationEntryValue;
    }

    private void insertOrUpdatePrefs(j9c j9cVar) {
        synchronized (m) {
            try {
                s83 s83VarA = s83.a(this.a.getApplicationContext(), n);
                try {
                    this.c.insertOrUpdatePersistedInstallationEntry(j9cVar);
                    if (s83VarA != null) {
                        s83VarA.b();
                    }
                } catch (Throwable th) {
                    if (s83VarA != null) {
                        s83VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getId$1() {
        lambda$getToken$2(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ if7 lambda$new$0(jl5 jl5Var) {
        return new if7(jl5Var);
    }

    private void preConditionChecks() {
        Preconditions.checkNotEmpty(h(), u);
        Preconditions.checkNotEmpty(j(), v);
        Preconditions.checkNotEmpty(g(), t);
        Preconditions.checkArgument(j9h.b(h()), u);
        Preconditions.checkArgument(j9h.a(g()), t);
    }

    private String readExistingIidOrCreateFid(j9c j9cVar) {
        if ((!this.a.getName().equals(o) && !this.a.isDefaultApp()) || !j9cVar.shouldAttemptMigration()) {
            return this.f.createRandomFid();
        }
        String iid = getIidStore().readIid();
        return TextUtils.isEmpty(iid) ? this.f.createRandomFid() : iid;
    }

    private j9c registerFidWithServer(j9c j9cVar) throws tn5 {
        qs7 qs7VarCreateFirebaseInstallation = this.b.createFirebaseInstallation(g(), j9cVar.getFirebaseInstallationId(), j(), h(), (j9cVar.getFirebaseInstallationId() == null || j9cVar.getFirebaseInstallationId().length() != 11) ? null : getIidStore().readToken());
        int i = c.a[qs7VarCreateFirebaseInstallation.getResponseCode().ordinal()];
        if (i == 1) {
            return j9cVar.withRegisteredFid(qs7VarCreateFirebaseInstallation.getFid(), qs7VarCreateFirebaseInstallation.getRefreshToken(), this.d.currentTimeInSecs(), qs7VarCreateFirebaseInstallation.getAuthToken().getToken(), qs7VarCreateFirebaseInstallation.getAuthToken().getTokenExpirationTimestamp());
        }
        if (i == 2) {
            return j9cVar.withFisError("BAD CONFIG");
        }
        throw new tn5("Firebase Installations Service is unavailable. Please try again later.", tn5.a.UNAVAILABLE);
    }

    private void triggerOnException(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator<lff> it = this.l.iterator();
                while (it.hasNext()) {
                    if (it.next().onException(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void triggerOnStateReached(j9c j9cVar) {
        synchronized (this.g) {
            try {
                Iterator<lff> it = this.l.iterator();
                while (it.hasNext()) {
                    if (it.next().onStateReached(j9cVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void updateCacheFid(String str) {
        this.j = str;
    }

    private synchronized void updateFidListener(j9c j9cVar, j9c j9cVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(j9cVar.getFirebaseInstallationId(), j9cVar2.getFirebaseInstallationId())) {
            Iterator<vf5> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().onFidChanged(j9cVar2.getFirebaseInstallationId());
            }
        }
    }

    @Override // defpackage.sn5
    @kya
    public Task<Void> delete() {
        return Tasks.call(this.h, new Callable() { // from class: pn5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.deleteFirebaseInstallationId();
            }
        });
    }

    @l1b
    public String g() {
        return this.a.getOptions().getApiKey();
    }

    @Override // defpackage.sn5
    @kya
    public Task<String> getId() {
        preConditionChecks();
        String cacheFid = getCacheFid();
        if (cacheFid != null) {
            return Tasks.forResult(cacheFid);
        }
        Task<String> taskAddGetIdListener = addGetIdListener();
        this.h.execute(new Runnable() { // from class: on5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$getId$1();
            }
        });
        return taskAddGetIdListener;
    }

    @Override // defpackage.sn5
    @kya
    public Task<rs7> getToken(final boolean z) {
        preConditionChecks();
        Task<rs7> taskAddGetAuthTokenListener = addGetAuthTokenListener();
        this.h.execute(new Runnable() { // from class: qn5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$getToken$2(z);
            }
        });
        return taskAddGetAuthTokenListener;
    }

    @mkh
    public String h() {
        return this.a.getOptions().getApplicationId();
    }

    @mkh
    public String i() {
        return this.a.getName();
    }

    @l1b
    public String j() {
        return this.a.getOptions().getProjectId();
    }

    @Override // defpackage.sn5
    @kya
    public synchronized wf5 registerFidListener(@kya vf5 vf5Var) {
        this.k.add(vf5Var);
        return new b(vf5Var);
    }

    @kya
    public static rn5 getInstance(@kya jl5 jl5Var) {
        Preconditions.checkArgument(jl5Var != null, "Null is not a valid value of FirebaseApp.");
        return (rn5) jl5Var.get(sn5.class);
    }

    @nrf({"ThreadPoolCreation"})
    public rn5(ExecutorService executorService, Executor executor, jl5 jl5Var, ln5 ln5Var, i9c i9cVar, j9h j9hVar, ik8<if7> ik8Var, k6d k6dVar) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = jl5Var;
        this.b = ln5Var;
        this.c = i9cVar;
        this.d = j9hVar;
        this.e = ik8Var;
        this.f = k6dVar;
        this.h = executorService;
        this.i = executor;
    }
}
