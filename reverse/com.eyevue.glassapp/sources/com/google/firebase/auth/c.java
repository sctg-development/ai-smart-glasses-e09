package com.google.firebase.auth;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.internal.zzam;
import defpackage.kya;
import defpackage.l1b;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final FirebaseAuth a;
    public Long b;
    public PhoneAuthProvider.a c;
    public Executor d;

    @l1b
    public String e;
    public Activity f;

    @l1b
    public PhoneAuthProvider.ForceResendingToken g;

    @l1b
    public MultiFactorSession h;

    @l1b
    public PhoneMultiFactorInfo i;
    public boolean j;
    public boolean k;
    public boolean l;

    public static final class a {
        public final FirebaseAuth a;
        public String b;
        public Long c;
        public PhoneAuthProvider.a d;
        public Executor e;
        public Activity f;

        @l1b
        public PhoneAuthProvider.ForceResendingToken g;
        public MultiFactorSession h;
        public PhoneMultiFactorInfo i;
        public boolean j;

        public a(@kya FirebaseAuth firebaseAuth) {
            this.a = (FirebaseAuth) Preconditions.checkNotNull(firebaseAuth);
        }

        @kya
        public final c build() {
            Preconditions.checkNotNull(this.a, "FirebaseAuth instance cannot be null");
            Preconditions.checkNotNull(this.c, "You must specify an auto-retrieval timeout; please call #setTimeout()");
            Preconditions.checkNotNull(this.d, "You must specify callbacks on your PhoneAuthOptions. Please call #setCallbacks()");
            this.e = this.a.A;
            if (this.c.longValue() < 0 || this.c.longValue() > 120) {
                throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
            }
            MultiFactorSession multiFactorSession = this.h;
            if (multiFactorSession == null) {
                Preconditions.checkNotEmpty(this.b, "The given phoneNumber is empty. Please set a non-empty phone number with #setPhoneNumber()");
                Preconditions.checkArgument(!this.j, "You cannot require sms validation without setting a multi-factor session.");
                Preconditions.checkArgument(this.i == null, "A phoneMultiFactorInfo must be set for second factor sign-in.");
            } else if (multiFactorSession == null || !((zzam) multiFactorSession).zzd()) {
                Preconditions.checkArgument(this.i != null, "A phoneMultiFactorInfo must be set for second factor sign-in.");
                Preconditions.checkArgument(this.b == null, "A phone number must not be set for MFA sign-in. A PhoneMultiFactorInfo should be set instead.");
            } else {
                Preconditions.checkNotEmpty(this.b);
                Preconditions.checkArgument(this.i == null, "Invalid MultiFactorSession - use the getSession method in MultiFactorResolver to get a valid sign-in session.");
            }
            return new c(this.a, this.c, this.d, this.e, this.b, this.f, this.g, this.h, this.i, this.j);
        }

        @kya
        public final a requireSmsValidation(boolean z) {
            this.j = z;
            return this;
        }

        @kya
        public final a setActivity(@kya Activity activity) {
            this.f = activity;
            return this;
        }

        @kya
        public final a setCallbacks(@kya PhoneAuthProvider.a aVar) {
            this.d = aVar;
            return this;
        }

        @kya
        public final a setForceResendingToken(@kya PhoneAuthProvider.ForceResendingToken forceResendingToken) {
            this.g = forceResendingToken;
            return this;
        }

        @kya
        public final a setMultiFactorHint(@kya PhoneMultiFactorInfo phoneMultiFactorInfo) {
            this.i = phoneMultiFactorInfo;
            return this;
        }

        @kya
        public final a setMultiFactorSession(@kya MultiFactorSession multiFactorSession) {
            this.h = multiFactorSession;
            return this;
        }

        @kya
        public final a setPhoneNumber(@kya String str) {
            this.b = str;
            return this;
        }

        @kya
        public final a setTimeout(@kya Long l, @kya TimeUnit timeUnit) {
            this.c = Long.valueOf(TimeUnit.SECONDS.convert(l.longValue(), timeUnit));
            return this;
        }
    }

    @kya
    public static a newBuilder() {
        return new a(FirebaseAuth.getInstance());
    }

    @l1b
    public final Activity zza() {
        return this.f;
    }

    @kya
    public final FirebaseAuth zzb() {
        return this.a;
    }

    @l1b
    public final MultiFactorSession zzc() {
        return this.h;
    }

    @l1b
    public final PhoneAuthProvider.ForceResendingToken zzd() {
        return this.g;
    }

    @kya
    public final PhoneAuthProvider.a zze() {
        return this.c;
    }

    @l1b
    public final PhoneMultiFactorInfo zzf() {
        return this.i;
    }

    @kya
    public final Long zzg() {
        return this.b;
    }

    @l1b
    public final String zzh() {
        return this.e;
    }

    @kya
    public final Executor zzi() {
        return this.d;
    }

    public final boolean zzj() {
        return this.k;
    }

    public final boolean zzk() {
        return this.j;
    }

    public final boolean zzl() {
        return this.l;
    }

    public final boolean zzm() {
        return this.h != null;
    }

    private c(FirebaseAuth firebaseAuth, Long l, PhoneAuthProvider.a aVar, Executor executor, @l1b String str, @kya Activity activity, @l1b PhoneAuthProvider.ForceResendingToken forceResendingToken, @l1b MultiFactorSession multiFactorSession, @l1b PhoneMultiFactorInfo phoneMultiFactorInfo, boolean z) {
        this.a = firebaseAuth;
        this.e = str;
        this.b = l;
        this.c = aVar;
        this.f = activity;
        this.d = executor;
        this.g = forceResendingToken;
        this.h = multiFactorSession;
        this.i = phoneMultiFactorInfo;
        this.j = z;
    }

    @kya
    public static a newBuilder(@kya FirebaseAuth firebaseAuth) {
        return new a(firebaseAuth);
    }

    public final void zza(boolean z) {
        this.k = true;
    }

    public final void zzb(boolean z) {
        this.l = true;
    }
}
