package com.google.firebase.auth;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.internal.p002firebaseauthapi.zzacq;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.internal.p002firebaseauthapi.zzaeu;
import com.google.android.gms.internal.p002firebaseauthapi.zzafd;
import com.google.android.gms.internal.p002firebaseauthapi.zzagb;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;
import com.google.android.gms.internal.p002firebaseauthapi.zzahs;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.android.gms.internal.p002firebaseauthapi.zzaij;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.internal.zzaf;
import com.google.firebase.auth.internal.zzam;
import com.google.firebase.auth.internal.zzz;
import defpackage.a51;
import defpackage.aei;
import defpackage.bei;
import defpackage.cm5;
import defpackage.eci;
import defpackage.eq4;
import defpackage.ete;
import defpackage.fm0;
import defpackage.gbi;
import defpackage.gz7;
import defpackage.hx7;
import defpackage.iei;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lei;
import defpackage.mci;
import defpackage.mkh;
import defpackage.nci;
import defpackage.ne7;
import defpackage.nz7;
import defpackage.o67;
import defpackage.om5;
import defpackage.p9i;
import defpackage.pei;
import defpackage.pm5;
import defpackage.q9i;
import defpackage.qbi;
import defpackage.r8;
import defpackage.rci;
import defpackage.rei;
import defpackage.s8;
import defpackage.sbi;
import defpackage.sci;
import defpackage.sfg;
import defpackage.ufg;
import defpackage.ula;
import defpackage.us8;
import defpackage.vai;
import defpackage.vbc;
import defpackage.ve5;
import defpackage.vei;
import defpackage.wei;
import defpackage.wzg;
import defpackage.xdi;
import defpackage.xs6;
import defpackage.zzc;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseAuth implements hx7 {

    @kya
    public final Executor A;
    public String B;
    public final jl5 a;

    @kya
    public final List<b> b;

    @kya
    public final List<a> c;

    @kya
    public final List<ne7> d;
    public final zzacq e;

    @l1b
    public FirebaseUser f;
    public final q9i g;
    public final Object h;
    public String i;
    public final Object j;
    public String k;
    public eci l;
    public final RecaptchaAction m;
    public final RecaptchaAction n;
    public final RecaptchaAction o;
    public final RecaptchaAction p;

    @mkh
    public final RecaptchaAction q;

    @mkh
    public final RecaptchaAction r;
    public final nci s;
    public final sci t;
    public final gbi u;
    public final zzc<nz7> v;
    public final zzc<o67> w;
    public mci x;
    public final Executor y;
    public final Executor z;

    public interface a {
        void onAuthStateChanged(@kya FirebaseAuth firebaseAuth);
    }

    public interface b {
        void onIdTokenChanged(@kya FirebaseAuth firebaseAuth);
    }

    @mkh
    public class c implements bei {
        public final /* synthetic */ FirebaseAuth a;

        public c(FirebaseAuth firebaseAuth) {
            Objects.requireNonNull(firebaseAuth);
            this.a = firebaseAuth;
        }

        @Override // defpackage.bei
        public final void zza(zzahv zzahvVar, FirebaseUser firebaseUser) {
            Preconditions.checkNotNull(zzahvVar);
            Preconditions.checkNotNull(firebaseUser);
            firebaseUser.zza(zzahvVar);
            this.a.zza(firebaseUser, zzahvVar, true);
        }
    }

    public class e extends c implements vai, bei {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FirebaseAuth firebaseAuth) {
            super(firebaseAuth);
            Objects.requireNonNull(firebaseAuth);
        }

        @Override // defpackage.vai
        public final void zza(Status status) {
        }
    }

    public FirebaseAuth(@kya jl5 jl5Var, @kya zzc<nz7> zzcVar, @kya zzc<o67> zzcVar2, @fm0 @kya Executor executor, @a51 @kya Executor executor2, @us8 @kya Executor executor3, @us8 @kya ScheduledExecutorService scheduledExecutorService, @kya @wzg Executor executor4) {
        this(jl5Var, new zzacq(jl5Var, executor2, scheduledExecutorService), new nci(jl5Var.getApplicationContext(), jl5Var.getPersistenceKey()), sci.zzc(), gbi.zza(), zzcVar, zzcVar2, executor, executor2, executor3, executor4);
    }

    @kya
    @Keep
    public static FirebaseAuth getInstance() {
        return (FirebaseAuth) jl5.getInstance().get(FirebaseAuth.class);
    }

    private static mci zzf(FirebaseAuth firebaseAuth) {
        if (firebaseAuth.x == null) {
            firebaseAuth.x = new mci((jl5) Preconditions.checkNotNull(firebaseAuth.a));
        }
        return firebaseAuth.x;
    }

    @mkh
    private final synchronized mci zzi() {
        return zzf(this);
    }

    public void addAuthStateListener(@kya a aVar) {
        this.c.add(aVar);
        this.A.execute(new m(this, aVar));
    }

    public void addIdTokenListener(@kya b bVar) {
        this.b.add(bVar);
        this.A.execute(new g(this, bVar));
    }

    @kya
    public Task<Void> applyActionCode(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return this.e.zza(this.a, str, this.k);
    }

    @mkh
    public final PhoneAuthProvider.a c(com.google.firebase.auth.c cVar, PhoneAuthProvider.a aVar, xdi xdiVar) {
        return cVar.zzj() ? aVar : new i(this, cVar, xdiVar, aVar);
    }

    @kya
    public Task<r8> checkActionCode(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return this.e.zzb(this.a, str, this.k);
    }

    @kya
    public Task<Void> confirmPasswordReset(@kya String str, @kya String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return this.e.zza(this.a, str, str2, this.k);
    }

    @kya
    public Task<AuthResult> createUserWithEmailAndPassword(@kya String str, @kya String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return new k(this, str, str2).zza(this, this.k, this.o, "EMAIL_PASSWORD_PROVIDER");
    }

    @mkh
    public final void d(FirebaseUser firebaseUser, zzahv zzahvVar, boolean z, boolean z2) {
        zza(this, firebaseUser, zzahvVar, true, z2);
    }

    @kya
    @Deprecated
    public Task<ete> fetchSignInMethodsForEmail(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return this.e.zzc(this.a, str, this.k);
    }

    @Override // defpackage.hx7, defpackage.fz7
    @kya
    public Task<xs6> getAccessToken(boolean z) {
        return zza(this.f, z);
    }

    @kya
    public jl5 getApp() {
        return this.a;
    }

    @l1b
    public FirebaseUser getCurrentUser() {
        return this.f;
    }

    @l1b
    public String getCustomAuthDomain() {
        return this.B;
    }

    @kya
    public cm5 getFirebaseAuthSettings() {
        return this.g;
    }

    @l1b
    public String getLanguageCode() {
        String str;
        synchronized (this.h) {
            str = this.i;
        }
        return str;
    }

    @l1b
    public Task<AuthResult> getPendingAuthResult() {
        return this.t.zza();
    }

    @l1b
    public String getTenantId() {
        String str;
        synchronized (this.j) {
            str = this.k;
        }
        return str;
    }

    @Override // defpackage.hx7, defpackage.fz7
    @l1b
    public String getUid() {
        FirebaseUser firebaseUser = this.f;
        if (firebaseUser == null) {
            return null;
        }
        return firebaseUser.getUid();
    }

    @mkh
    public final boolean i() {
        return zzaeu.zza(getApp().getApplicationContext());
    }

    @kya
    public Task<Void> initializeRecaptchaConfig() {
        if (this.l == null) {
            this.l = new eci(this.a, this);
        }
        return this.l.zza(this.k, Boolean.FALSE).continueWithTask(new p9i(this));
    }

    public boolean isSignInWithEmailLink(@kya String str) {
        return EmailAuthCredential.zza(str);
    }

    public void removeAuthStateListener(@kya a aVar) {
        this.c.remove(aVar);
    }

    public void removeIdTokenListener(@kya b bVar) {
        this.b.remove(bVar);
    }

    @kya
    public Task<Void> revokeAccessToken(@kya String str) {
        Preconditions.checkNotEmpty(str);
        FirebaseUser currentUser = getCurrentUser();
        Preconditions.checkNotNull(currentUser);
        return currentUser.getIdToken(false).continueWithTask(new vei(this, str));
    }

    @kya
    public Task<Void> sendPasswordResetEmail(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return sendPasswordResetEmail(str, null);
    }

    @kya
    public Task<Void> sendSignInLinkToEmail(@kya String str, @kya ActionCodeSettings actionCodeSettings) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(actionCodeSettings);
        if (!actionCodeSettings.canHandleCodeInApp()) {
            throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
        }
        String str2 = this.i;
        if (str2 != null) {
            actionCodeSettings.zza(str2);
        }
        return new iei(this, str, actionCodeSettings).zza(this, this.k, this.m, "EMAIL_PASSWORD_PROVIDER");
    }

    public void setCustomAuthDomain(@kya String str) {
        String str2;
        Preconditions.checkNotEmpty(str);
        if (str.startsWith("chrome-extension://")) {
            this.B = str;
            return;
        }
        if (str.contains("://")) {
            str2 = str;
        } else {
            str2 = "http://" + str;
        }
        try {
            this.B = (String) Preconditions.checkNotNull(new URI(str2).getHost());
        } catch (URISyntaxException e2) {
            if (Log.isLoggable("FirebaseAuth", 4)) {
                Log.i("FirebaseAuth", "Error parsing URL: '" + str + "', " + e2.getMessage());
            }
            this.B = str;
        }
    }

    @kya
    public Task<Void> setFirebaseUIVersion(@l1b String str) {
        return this.e.zza(str);
    }

    public void setLanguageCode(@kya String str) {
        Preconditions.checkNotEmpty(str);
        synchronized (this.h) {
            this.i = str;
        }
    }

    public void setTenantId(@kya String str) {
        Preconditions.checkNotEmpty(str);
        synchronized (this.j) {
            this.k = str;
        }
    }

    @kya
    public Task<AuthResult> signInAnonymously() {
        FirebaseUser firebaseUser = this.f;
        if (firebaseUser == null || !firebaseUser.isAnonymous()) {
            return this.e.zza(this.a, new c(this), this.k);
        }
        zzaf zzafVar = (zzaf) this.f;
        zzafVar.zza(false);
        return Tasks.forResult(new zzz(zzafVar));
    }

    @kya
    public Task<AuthResult> signInWithCredential(@kya AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialZza = authCredential.zza();
        if (!(authCredentialZza instanceof EmailAuthCredential)) {
            if (authCredentialZza instanceof PhoneAuthCredential) {
                return this.e.zza(this.a, (PhoneAuthCredential) authCredentialZza, this.k, (bei) new c(this));
            }
            return this.e.zza(this.a, authCredentialZza, this.k, new c(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialZza;
        if (emailAuthCredential.zzf()) {
            return zzb(Preconditions.checkNotEmpty(emailAuthCredential.zze())) ? Tasks.forException(zzaen.zza(new Status(17072))) : zza(emailAuthCredential, (FirebaseUser) null, false);
        }
        return zza(emailAuthCredential.zzc(), (String) Preconditions.checkNotNull(emailAuthCredential.zzd()), this.k, (FirebaseUser) null, false);
    }

    @kya
    public Task<AuthResult> signInWithCustomToken(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return this.e.zza(this.a, str, this.k, new c(this));
    }

    @kya
    public Task<AuthResult> signInWithEmailAndPassword(@kya String str, @kya String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return zza(str, str2, this.k, (FirebaseUser) null, false);
    }

    @kya
    public Task<AuthResult> signInWithEmailLink(@kya String str, @kya String str2) {
        return signInWithCredential(eq4.getCredentialWithLink(str, str2));
    }

    public void signOut() {
        zzg();
        mci mciVar = this.x;
        if (mciVar != null) {
            mciVar.zza();
        }
    }

    @kya
    public Task<AuthResult> startActivityForSignInWithProvider(@kya Activity activity, @kya ve5 ve5Var) {
        Preconditions.checkNotNull(ve5Var);
        Preconditions.checkNotNull(activity);
        TaskCompletionSource<AuthResult> taskCompletionSource = new TaskCompletionSource<>();
        if (!this.t.zza(activity, taskCompletionSource, this)) {
            return Tasks.forException(zzaen.zza(new Status(17057)));
        }
        sbi.zza(activity.getApplicationContext(), this);
        ve5Var.zzc(activity);
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.firebase.auth.FirebaseAuth$e, rci] */
    @kya
    public Task<Void> updateCurrentUser(@kya FirebaseUser firebaseUser) {
        String str;
        if (firebaseUser == null) {
            throw new IllegalArgumentException("Cannot update current user with null user!");
        }
        String tenantId = firebaseUser.getTenantId();
        if ((tenantId != null && !tenantId.equals(this.k)) || ((str = this.k) != null && !str.equals(tenantId))) {
            return Tasks.forException(zzaen.zza(new Status(17072)));
        }
        String apiKey = firebaseUser.zza().getOptions().getApiKey();
        String apiKey2 = this.a.getOptions().getApiKey();
        if (!firebaseUser.zzc().zzg() || !apiKey2.equals(apiKey)) {
            return zza(firebaseUser, (rci) new e(this));
        }
        zza(zzaf.zza(this.a, firebaseUser), firebaseUser.zzc(), true);
        return Tasks.forResult(null);
    }

    public void useAppLanguage() {
        synchronized (this.h) {
            this.i = zzafd.zza();
        }
    }

    public void useEmulator(@kya String str, int i) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkArgument(i >= 0 && i <= 65535, "Port number must be in the range 0-65535");
        zzagl.zza(this.a, str, i);
    }

    @kya
    public Task<String> verifyPasswordResetCode(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return this.e.zzd(this.a, str, this.k);
    }

    @kya
    public final Task<Void> zza(@kya FirebaseUser firebaseUser, @kya ula ulaVar, @l1b String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(ulaVar);
        if (ulaVar instanceof vbc) {
            return this.e.zza(this.a, (vbc) ulaVar, firebaseUser, str, new c(this));
        }
        return ulaVar instanceof sfg ? this.e.zza(this.a, (sfg) ulaVar, firebaseUser, str, this.k, new c(this)) : Tasks.forException(zzaen.zza(new Status(om5.y)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<Void> zzb(@kya FirebaseUser firebaseUser, @kya AuthCredential authCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialZza = authCredential.zza();
        if (!(authCredentialZza instanceof EmailAuthCredential)) {
            return authCredentialZza instanceof PhoneAuthCredential ? this.e.zza(this.a, firebaseUser, (PhoneAuthCredential) authCredentialZza, this.k, (rci) new d(this)) : this.e.zzb(this.a, firebaseUser, authCredentialZza, firebaseUser.getTenantId(), (rci) new d(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialZza;
        if ("password".equals(emailAuthCredential.getSignInMethod())) {
            return zza(firebaseUser, emailAuthCredential, false);
        }
        return zzb(Preconditions.checkNotEmpty(emailAuthCredential.zze())) ? Tasks.forException(zzaen.zza(new Status(17072))) : zza(firebaseUser, emailAuthCredential, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<AuthResult> zzc(@kya FirebaseUser firebaseUser, @kya AuthCredential authCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialZza = authCredential.zza();
        if (!(authCredentialZza instanceof EmailAuthCredential)) {
            return authCredentialZza instanceof PhoneAuthCredential ? this.e.zzb(this.a, firebaseUser, (PhoneAuthCredential) authCredentialZza, this.k, (rci) new d(this)) : this.e.zzc(this.a, firebaseUser, authCredentialZza, firebaseUser.getTenantId(), new d(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialZza;
        if ("password".equals(emailAuthCredential.getSignInMethod())) {
            return zza(emailAuthCredential.zzc(), Preconditions.checkNotEmpty(emailAuthCredential.zzd()), firebaseUser.getTenantId(), firebaseUser, true);
        }
        return zzb(Preconditions.checkNotEmpty(emailAuthCredential.zze())) ? Tasks.forException(zzaen.zza(new Status(17072))) : zza(emailAuthCredential, firebaseUser, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<Void> zzd(@kya FirebaseUser firebaseUser, @kya String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotEmpty(str);
        return this.e.zzd(this.a, firebaseUser, str, new d(this));
    }

    @kya
    public final Executor zze() {
        return this.y;
    }

    public final void zzg() {
        Preconditions.checkNotNull(this.s);
        FirebaseUser firebaseUser = this.f;
        if (firebaseUser != null) {
            this.s.zzb(firebaseUser);
            this.f = null;
        }
        this.s.zzb();
        zzb(this, (FirebaseUser) null);
        zza(this, (FirebaseUser) null);
    }

    @Override // defpackage.hx7
    @KeepForSdk
    public void removeIdTokenListener(@kya ne7 ne7Var) {
        Preconditions.checkNotNull(ne7Var);
        this.d.remove(ne7Var);
        zzi().zza(this.d.size());
    }

    @kya
    @Keep
    public static FirebaseAuth getInstance(@kya jl5 jl5Var) {
        return (FirebaseAuth) jl5Var.get(FirebaseAuth.class);
    }

    @Override // defpackage.hx7
    @KeepForSdk
    public void addIdTokenListener(@kya ne7 ne7Var) {
        Preconditions.checkNotNull(ne7Var);
        this.d.add(ne7Var);
        zzi().zza(this.d.size());
    }

    @kya
    public Task<Void> sendPasswordResetEmail(@kya String str, @l1b ActionCodeSettings actionCodeSettings) {
        Preconditions.checkNotEmpty(str);
        if (actionCodeSettings == null) {
            actionCodeSettings = ActionCodeSettings.zzb();
        }
        String str2 = this.i;
        if (str2 != null) {
            actionCodeSettings.zza(str2);
        }
        actionCodeSettings.zza(1);
        return new lei(this, str, actionCodeSettings).zza(this, this.k, this.m, "EMAIL_PASSWORD_PROVIDER");
    }

    @mkh
    public class d implements vai, bei {
        public final /* synthetic */ FirebaseAuth a;

        public d(FirebaseAuth firebaseAuth) {
            Objects.requireNonNull(firebaseAuth);
            this.a = firebaseAuth;
        }

        @Override // defpackage.bei
        public final void zza(zzahv zzahvVar, FirebaseUser firebaseUser) {
            Preconditions.checkNotNull(zzahvVar);
            Preconditions.checkNotNull(firebaseUser);
            firebaseUser.zza(zzahvVar);
            this.a.d(firebaseUser, zzahvVar, true, true);
        }

        @Override // defpackage.vai
        public final void zza(Status status) {
            if (status.getStatusCode() == 17011 || status.getStatusCode() == 17021 || status.getStatusCode() == 17005 || status.getStatusCode() == 17091) {
                this.a.signOut();
            }
        }
    }

    @kya
    public final zzc<o67> zzd() {
        return this.w;
    }

    @kya
    public final Executor zzf() {
        return this.z;
    }

    @mkh
    private FirebaseAuth(jl5 jl5Var, zzacq zzacqVar, nci nciVar, sci sciVar, gbi gbiVar, zzc<nz7> zzcVar, zzc<o67> zzcVar2, @fm0 Executor executor, @a51 Executor executor2, @us8 Executor executor3, @wzg Executor executor4) {
        zzahv zzahvVarZza;
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.h = new Object();
        this.j = new Object();
        this.m = RecaptchaAction.custom("getOobCode");
        this.n = RecaptchaAction.custom("signInWithPassword");
        this.o = RecaptchaAction.custom("signUpPassword");
        this.p = RecaptchaAction.custom("sendVerificationCode");
        this.q = RecaptchaAction.custom("mfaSmsEnrollment");
        this.r = RecaptchaAction.custom("mfaSmsSignIn");
        this.a = (jl5) Preconditions.checkNotNull(jl5Var);
        this.e = (zzacq) Preconditions.checkNotNull(zzacqVar);
        nci nciVar2 = (nci) Preconditions.checkNotNull(nciVar);
        this.s = nciVar2;
        this.g = new q9i();
        sci sciVar2 = (sci) Preconditions.checkNotNull(sciVar);
        this.t = sciVar2;
        this.u = (gbi) Preconditions.checkNotNull(gbiVar);
        this.v = zzcVar;
        this.w = zzcVar2;
        this.y = executor2;
        this.z = executor3;
        this.A = executor4;
        FirebaseUser firebaseUserZza = nciVar2.zza();
        this.f = firebaseUserZza;
        if (firebaseUserZza != null && (zzahvVarZza = nciVar2.zza(firebaseUserZza)) != null) {
            zza(this, this.f, zzahvVarZza, false, false);
        }
        sciVar2.zza(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [rci, wei] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<xs6> zza(@l1b FirebaseUser firebaseUser, boolean z) {
        if (firebaseUser == null) {
            return Tasks.forException(zzaen.zza(new Status(om5.x)));
        }
        zzahv zzahvVarZzc = firebaseUser.zzc();
        if (zzahvVarZzc.zzg() && !z) {
            return Tasks.forResult(qbi.zza(zzahvVarZzc.zzc()));
        }
        return this.e.zza(this.a, firebaseUser, zzahvVarZzc.zzd(), (rci) new wei(this));
    }

    @kya
    public final Task<AuthResult> zzb(@kya Activity activity, @kya ve5 ve5Var, @kya FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(ve5Var);
        Preconditions.checkNotNull(firebaseUser);
        TaskCompletionSource<AuthResult> taskCompletionSource = new TaskCompletionSource<>();
        if (!this.t.zza(activity, taskCompletionSource, this, firebaseUser)) {
            return Tasks.forException(zzaen.zza(new Status(17057)));
        }
        sbi.zza(activity.getApplicationContext(), this, firebaseUser);
        ve5Var.zzb(activity);
        return taskCompletionSource.getTask();
    }

    @kya
    public final Task<zzahr> zza() {
        return this.e.zza();
    }

    @kya
    public final Task<zzahs> zza(@kya String str) {
        return this.e.zza(this.k, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<Void> zzc(@kya FirebaseUser firebaseUser, @kya String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotEmpty(str);
        return this.e.zzc(this.a, firebaseUser, str, new d(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<AuthResult> zza(@kya FirebaseUser firebaseUser, @kya AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        if (authCredential instanceof EmailAuthCredential) {
            return new l(this, firebaseUser, (EmailAuthCredential) authCredential.zza()).zza(this, firebaseUser.getTenantId(), this.o, "EMAIL_PASSWORD_PROVIDER");
        }
        return this.e.zza(this.a, firebaseUser, authCredential.zza(), (String) null, (rci) new d(this));
    }

    @kya
    public final zzc<nz7> zzc() {
        return this.v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<AuthResult> zzb(@kya FirebaseUser firebaseUser, @kya String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseUser);
        return this.e.zzb(this.a, firebaseUser, str, new d(this));
    }

    private final Task<Void> zza(FirebaseUser firebaseUser, rci rciVar) {
        Preconditions.checkNotNull(firebaseUser);
        return this.e.zza(this.a, firebaseUser, rciVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    @kya
    public final Task<Void> zza(@kya FirebaseUser firebaseUser) {
        return zza(firebaseUser, (rci) new d(this));
    }

    public final synchronized eci zzb() {
        return this.l;
    }

    private static void zzb(FirebaseAuth firebaseAuth, @l1b FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            String uid = firebaseUser.getUid();
            StringBuilder sb = new StringBuilder("Notifying id token listeners about user ( ");
            sb.append(uid);
            sb.append(" ).");
        }
        firebaseAuth.A.execute(new n(firebaseAuth, new gz7(firebaseUser != null ? firebaseUser.zzd() : null)));
    }

    public final Task<AuthResult> zza(ula ulaVar, zzam zzamVar, @l1b FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(ulaVar);
        Preconditions.checkNotNull(zzamVar);
        if (ulaVar instanceof vbc) {
            return this.e.zza(this.a, firebaseUser, (vbc) ulaVar, Preconditions.checkNotEmpty(zzamVar.zzc()), new c(this));
        }
        if (ulaVar instanceof sfg) {
            return this.e.zza(this.a, firebaseUser, (sfg) ulaVar, Preconditions.checkNotEmpty(zzamVar.zzc()), this.k, new c(this));
        }
        throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
    }

    private final boolean zzb(String str) {
        s8 link = s8.parseLink(str);
        return (link == null || TextUtils.equals(this.k, link.zza())) ? false : true;
    }

    @kya
    public final Task<Void> zza(@l1b ActionCodeSettings actionCodeSettings, @kya String str) {
        Preconditions.checkNotEmpty(str);
        if (this.i != null) {
            if (actionCodeSettings == null) {
                actionCodeSettings = ActionCodeSettings.zzb();
            }
            actionCodeSettings.zza(this.i);
        }
        return this.e.zza(this.a, actionCodeSettings, str);
    }

    @kya
    public final Task<AuthResult> zza(@kya Activity activity, @kya ve5 ve5Var, @kya FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(ve5Var);
        Preconditions.checkNotNull(firebaseUser);
        TaskCompletionSource<AuthResult> taskCompletionSource = new TaskCompletionSource<>();
        if (!this.t.zza(activity, taskCompletionSource, this, firebaseUser)) {
            return Tasks.forException(zzaen.zza(new Status(17057)));
        }
        sbi.zza(activity.getApplicationContext(), this, firebaseUser);
        ve5Var.zza(activity);
        return taskCompletionSource.getTask();
    }

    public final Task<ufg> zza(zzam zzamVar) {
        Preconditions.checkNotNull(zzamVar);
        return this.e.zza(zzamVar, this.k).continueWithTask(new rei(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<Void> zza(@kya FirebaseUser firebaseUser, @kya String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotEmpty(str);
        return this.e.zza(this.a, firebaseUser, str, this.k, (rci) new d(this)).continueWithTask(new pei(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<Void> zza(@kya FirebaseUser firebaseUser, @kya PhoneAuthCredential phoneAuthCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(phoneAuthCredential);
        return this.e.zza(this.a, firebaseUser, (PhoneAuthCredential) phoneAuthCredential.zza(), (rci) new d(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.firebase.auth.FirebaseAuth$d, rci] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @kya
    public final Task<Void> zza(@kya FirebaseUser firebaseUser, @kya UserProfileChangeRequest userProfileChangeRequest) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(userProfileChangeRequest);
        return this.e.zza(this.a, firebaseUser, userProfileChangeRequest, (rci) new d(this));
    }

    @kya
    public final Task<Void> zza(@kya String str, @kya String str2, @l1b ActionCodeSettings actionCodeSettings) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        if (actionCodeSettings == null) {
            actionCodeSettings = ActionCodeSettings.zzb();
        }
        String str3 = this.i;
        if (str3 != null) {
            actionCodeSettings.zza(str3);
        }
        return this.e.zza(str, str2, actionCodeSettings);
    }

    private final Task<Void> zza(FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, boolean z) {
        return new com.google.firebase.auth.d(this, z, firebaseUser, emailAuthCredential).zza(this, this.k, z ? this.m : this.n, "EMAIL_PASSWORD_PROVIDER");
    }

    private final Task<AuthResult> zza(String str, String str2, @l1b String str3, @l1b FirebaseUser firebaseUser, boolean z) {
        return new p(this, str, z, firebaseUser, str2, str3).zza(this, str3, this.n, "EMAIL_PASSWORD_PROVIDER");
    }

    private final Task<AuthResult> zza(EmailAuthCredential emailAuthCredential, @l1b FirebaseUser firebaseUser, boolean z) {
        return new com.google.firebase.auth.e(this, z, firebaseUser, emailAuthCredential).zza(this, this.k, this.m, "EMAIL_PASSWORD_PROVIDER");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoneAuthProvider.a zza(@l1b String str, PhoneAuthProvider.a aVar) {
        return (this.g.zzd() && str != null && str.equals(this.g.zza())) ? new j(this, aVar) : aVar;
    }

    public static void zza(@kya final pm5 pm5Var, @kya com.google.firebase.auth.c cVar, @kya String str) {
        Log.e("FirebaseAuth", "Invoking verification failure callback for phone number/uid - " + str);
        final PhoneAuthProvider.a aVarZza = zzagb.zza(str, cVar.zze(), null);
        cVar.zzi().execute(new Runnable() { // from class: qdi
            @Override // java.lang.Runnable
            public final void run() {
                aVarZza.onVerificationFailed(pm5Var);
            }
        });
    }

    public final synchronized void zza(eci eciVar) {
        this.l = eciVar;
    }

    public final void zza(FirebaseUser firebaseUser, zzahv zzahvVar, boolean z) {
        d(firebaseUser, zzahvVar, true, false);
    }

    private static void zza(FirebaseAuth firebaseAuth, @l1b FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            String uid = firebaseUser.getUid();
            StringBuilder sb = new StringBuilder("Notifying auth state listeners about user ( ");
            sb.append(uid);
            sb.append(" ).");
        }
        firebaseAuth.A.execute(new o(firebaseAuth));
    }

    @mkh
    private static void zza(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser, zzahv zzahvVar, boolean z, boolean z2) {
        boolean z3;
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzahvVar);
        boolean z4 = true;
        boolean z5 = firebaseAuth.f != null && firebaseUser.getUid().equals(firebaseAuth.f.getUid());
        if (z5 || !z2) {
            FirebaseUser firebaseUser2 = firebaseAuth.f;
            if (firebaseUser2 == null) {
                z3 = true;
            } else {
                boolean z6 = (z5 && firebaseUser2.zzc().zzc().equals(zzahvVar.zzc())) ? false : true;
                z3 = z5 ? false : true;
                z4 = z6;
            }
            Preconditions.checkNotNull(firebaseUser);
            if (firebaseAuth.f != null && firebaseUser.getUid().equals(firebaseAuth.getUid())) {
                firebaseAuth.f.zza(firebaseUser.getProviderData());
                if (!firebaseUser.isAnonymous()) {
                    firebaseAuth.f.zzb();
                }
                List<MultiFactorInfo> enrolledFactors = firebaseUser.getMultiFactor().getEnrolledFactors();
                List<zzan> listZzf = firebaseUser.zzf();
                firebaseAuth.f.zzc(enrolledFactors);
                firebaseAuth.f.zzb(listZzf);
            } else {
                firebaseAuth.f = firebaseUser;
            }
            if (z) {
                firebaseAuth.s.zzc(firebaseAuth.f);
            }
            if (z4) {
                FirebaseUser firebaseUser3 = firebaseAuth.f;
                if (firebaseUser3 != null) {
                    firebaseUser3.zza(zzahvVar);
                }
                zzb(firebaseAuth, firebaseAuth.f);
            }
            if (z3) {
                zza(firebaseAuth, firebaseAuth.f);
            }
            if (z) {
                firebaseAuth.s.zza(firebaseUser, zzahvVar);
            }
            FirebaseUser firebaseUser4 = firebaseAuth.f;
            if (firebaseUser4 != null) {
                zzf(firebaseAuth).zza(firebaseUser4.zzc());
            }
        }
    }

    public static void zza(@kya com.google.firebase.auth.c cVar) {
        String strCheckNotEmpty;
        String phoneNumber;
        if (cVar.zzm()) {
            FirebaseAuth firebaseAuthZzb = cVar.zzb();
            zzam zzamVar = (zzam) Preconditions.checkNotNull(cVar.zzc());
            if (zzamVar.zzd()) {
                phoneNumber = Preconditions.checkNotEmpty(cVar.zzh());
                strCheckNotEmpty = phoneNumber;
            } else {
                PhoneMultiFactorInfo phoneMultiFactorInfo = (PhoneMultiFactorInfo) Preconditions.checkNotNull(cVar.zzf());
                strCheckNotEmpty = Preconditions.checkNotEmpty(phoneMultiFactorInfo.getUid());
                phoneNumber = phoneMultiFactorInfo.getPhoneNumber();
            }
            if (cVar.zzd() == null || !zzagb.zza(strCheckNotEmpty, cVar.zze(), cVar.zza(), cVar.zzi())) {
                firebaseAuthZzb.u.zza(firebaseAuthZzb, phoneNumber, cVar.zza(), firebaseAuthZzb.i(), cVar.zzj(), cVar.zzl(), zzamVar.zzd() ? firebaseAuthZzb.q : firebaseAuthZzb.r).addOnCompleteListener(new h(firebaseAuthZzb, cVar, strCheckNotEmpty));
                return;
            }
            return;
        }
        FirebaseAuth firebaseAuthZzb2 = cVar.zzb();
        String strCheckNotEmpty2 = Preconditions.checkNotEmpty(cVar.zzh());
        if (cVar.zzd() == null && zzagb.zza(strCheckNotEmpty2, cVar.zze(), cVar.zza(), cVar.zzi())) {
            return;
        }
        firebaseAuthZzb2.u.zza(firebaseAuthZzb2, strCheckNotEmpty2, cVar.zza(), firebaseAuthZzb2.i(), cVar.zzj(), cVar.zzl(), firebaseAuthZzb2.p).addOnCompleteListener(new aei(firebaseAuthZzb2, cVar, strCheckNotEmpty2));
    }

    public final void zza(com.google.firebase.auth.c cVar, xdi xdiVar) {
        long jLongValue = cVar.zzg().longValue();
        if (jLongValue >= 0 && jLongValue <= 120) {
            String strCheckNotEmpty = Preconditions.checkNotEmpty(cVar.zzh());
            String strZzc = xdiVar.zzc();
            String strZzb = xdiVar.zzb();
            String strZzd = xdiVar.zzd();
            if (zzac.zzc(strZzc) && zzb() != null && zzb().zza("PHONE_PROVIDER")) {
                strZzc = "NO_RECAPTCHA";
            }
            String str = strZzc;
            zzaij zzaijVar = new zzaij(strCheckNotEmpty, jLongValue, cVar.zzd() != null, this.i, this.k, strZzd, strZzb, str, i());
            PhoneAuthProvider.a aVarZza = zza(strCheckNotEmpty, cVar.zze());
            if (TextUtils.isEmpty(xdiVar.zzd())) {
                aVarZza = c(cVar, aVarZza, xdi.zza().zzc(strZzd).zzb(str).zza(strZzb).zza());
            }
            this.e.zza(this.a, zzaijVar, aVarZza, cVar.zza(), cVar.zzi());
            return;
        }
        throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
    }
}
