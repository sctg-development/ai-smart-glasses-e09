package com.google.firebase.auth;

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.android.gms.tasks.Task;
import defpackage.bai;
import defpackage.j7h;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nei;
import defpackage.tla;
import defpackage.ve5;
import defpackage.x9i;
import defpackage.xs6;
import defpackage.z9i;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FirebaseUser extends AbstractSafeParcelable implements j7h {
    @kya
    public Task<Void> delete() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(zza());
        Preconditions.checkNotNull(this);
        return firebaseAuth.e.zza(this, new nei(firebaseAuth, this));
    }

    @Override // defpackage.j7h
    @l1b
    public abstract String getDisplayName();

    @Override // defpackage.j7h
    @l1b
    public abstract String getEmail();

    @kya
    public Task<xs6> getIdToken(boolean z) {
        return FirebaseAuth.getInstance(zza()).zza(this, z);
    }

    @l1b
    public abstract FirebaseUserMetadata getMetadata();

    @kya
    public abstract tla getMultiFactor();

    @Override // defpackage.j7h
    @l1b
    public abstract String getPhoneNumber();

    @Override // defpackage.j7h
    @l1b
    public abstract Uri getPhotoUrl();

    @kya
    public abstract List<? extends j7h> getProviderData();

    @Override // defpackage.j7h
    @kya
    public abstract String getProviderId();

    @l1b
    public abstract String getTenantId();

    @Override // defpackage.j7h
    @kya
    public abstract String getUid();

    public abstract boolean isAnonymous();

    @kya
    public Task<AuthResult> linkWithCredential(@kya AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        return FirebaseAuth.getInstance(zza()).zza(this, authCredential);
    }

    @kya
    public Task<Void> reauthenticate(@kya AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        return FirebaseAuth.getInstance(zza()).zzb(this, authCredential);
    }

    @kya
    public Task<AuthResult> reauthenticateAndRetrieveData(@kya AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        return FirebaseAuth.getInstance(zza()).zzc(this, authCredential);
    }

    @kya
    public Task<Void> reload() {
        return FirebaseAuth.getInstance(zza()).zza(this);
    }

    @kya
    public Task<Void> sendEmailVerification() {
        return FirebaseAuth.getInstance(zza()).zza(this, false).continueWithTask(new z9i(this));
    }

    @kya
    public Task<AuthResult> startActivityForLinkWithProvider(@kya Activity activity, @kya ve5 ve5Var) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(ve5Var);
        return FirebaseAuth.getInstance(zza()).zza(activity, ve5Var, this);
    }

    @kya
    public Task<AuthResult> startActivityForReauthenticateWithProvider(@kya Activity activity, @kya ve5 ve5Var) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(ve5Var);
        return FirebaseAuth.getInstance(zza()).zzb(activity, ve5Var, this);
    }

    @kya
    public Task<AuthResult> unlink(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return FirebaseAuth.getInstance(zza()).zzb(this, str);
    }

    @kya
    @Deprecated
    public Task<Void> updateEmail(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return FirebaseAuth.getInstance(zza()).zzc(this, str);
    }

    @kya
    public Task<Void> updatePassword(@kya String str) {
        Preconditions.checkNotEmpty(str);
        return FirebaseAuth.getInstance(zza()).zzd(this, str);
    }

    @kya
    public Task<Void> updatePhoneNumber(@kya PhoneAuthCredential phoneAuthCredential) {
        return FirebaseAuth.getInstance(zza()).zza(this, phoneAuthCredential);
    }

    @kya
    public Task<Void> updateProfile(@kya UserProfileChangeRequest userProfileChangeRequest) {
        Preconditions.checkNotNull(userProfileChangeRequest);
        return FirebaseAuth.getInstance(zza()).zza(this, userProfileChangeRequest);
    }

    @kya
    public Task<Void> verifyBeforeUpdateEmail(@kya String str) {
        return verifyBeforeUpdateEmail(str, null);
    }

    @kya
    public abstract FirebaseUser zza(@kya List<? extends j7h> list);

    @kya
    public abstract jl5 zza();

    public abstract void zza(@kya zzahv zzahvVar);

    @kya
    public abstract FirebaseUser zzb();

    public abstract void zzb(@l1b List<zzan> list);

    @kya
    public abstract zzahv zzc();

    public abstract void zzc(@kya List<MultiFactorInfo> list);

    @kya
    public abstract String zzd();

    @kya
    public abstract String zze();

    @kya
    public abstract List<zzan> zzf();

    @l1b
    public abstract List<String> zzg();

    @kya
    public Task<Void> verifyBeforeUpdateEmail(@kya String str, @l1b ActionCodeSettings actionCodeSettings) {
        return FirebaseAuth.getInstance(zza()).zza(this, false).continueWithTask(new bai(this, str, actionCodeSettings));
    }

    @kya
    public Task<Void> sendEmailVerification(@kya ActionCodeSettings actionCodeSettings) {
        return FirebaseAuth.getInstance(zza()).zza(this, false).continueWithTask(new x9i(this, actionCodeSettings));
    }
}
