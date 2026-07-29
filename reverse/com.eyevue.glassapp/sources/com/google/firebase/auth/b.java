package com.google.firebase.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzafc;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.firebase.auth.internal.GenericIdpActivity;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.ve5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b extends ve5 {
    public final Bundle a;

    public static class a {
        public final FirebaseAuth a;

        @mkh
        public final Bundle b;
        public final Bundle c;

        @kya
        public a addCustomParameter(@kya String str, @kya String str2) {
            this.c.putString(str, str2);
            return this;
        }

        @kya
        public a addCustomParameters(@kya Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.c.putString(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @kya
        public b build() {
            return new b(this.b);
        }

        @kya
        @KeepForSdk
        public List<String> getScopes() {
            ArrayList<String> stringArrayList = this.b.getStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES");
            return stringArrayList != null ? stringArrayList : Collections.emptyList();
        }

        @kya
        public a setScopes(@kya List<String> list) {
            this.b.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
            return this;
        }

        private a(String str, FirebaseAuth firebaseAuth) {
            Bundle bundle = new Bundle();
            this.b = bundle;
            Bundle bundle2 = new Bundle();
            this.c = bundle2;
            this.a = firebaseAuth;
            bundle.putString("com.google.firebase.auth.KEY_API_KEY", firebaseAuth.getApp().getOptions().getApiKey());
            bundle.putString("com.google.firebase.auth.KEY_PROVIDER_ID", str);
            bundle.putBundle("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS", bundle2);
            bundle.putString("com.google.firebase.auth.internal.CLIENT_VERSION", zzafc.zza().zzb());
            bundle.putString("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.getTenantId());
            bundle.putString("com.google.firebase.auth.KEY_FIREBASE_APP_NAME", firebaseAuth.getApp().getName());
            bundle.putString("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.getCustomAuthDomain());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.auth.b$b, reason: collision with other inner class name */
    public static class C0258b {
        public final String a;

        @l1b
        public String b;

        @l1b
        public String c;

        @l1b
        public String d;

        @kya
        public AuthCredential build() {
            return zze.b(this.a, this.b, this.c, this.d);
        }

        @KeepForSdk
        @l1b
        public String getAccessToken() {
            return this.c;
        }

        @KeepForSdk
        @l1b
        public String getIdToken() {
            return this.b;
        }

        @kya
        public C0258b setAccessToken(@l1b String str) {
            this.c = str;
            return this;
        }

        @kya
        public C0258b setIdToken(@l1b String str) {
            this.b = str;
            return this;
        }

        @kya
        public C0258b setIdTokenWithRawNonce(@kya String str, @l1b String str2) {
            this.b = str;
            this.d = str2;
            return this;
        }

        private C0258b(String str) {
            this.a = str;
        }
    }

    @kya
    @Deprecated
    public static AuthCredential getCredential(@kya String str, @kya String str2, @kya String str3) {
        return zze.zza(str, str2, str3);
    }

    @kya
    public static a newBuilder(@kya String str) {
        return newBuilder(str, FirebaseAuth.getInstance());
    }

    @kya
    public static C0258b newCredentialBuilder(@kya String str) {
        return new C0258b(Preconditions.checkNotEmpty(str));
    }

    @l1b
    public String getProviderId() {
        Bundle bundle = this.a;
        if (bundle == null) {
            return null;
        }
        return bundle.getString("com.google.firebase.auth.KEY_PROVIDER_ID");
    }

    @Override // defpackage.ve5
    public final void zza(@kya Activity activity) {
        Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
        intent.setClass(activity, GenericIdpActivity.class);
        intent.setPackage(activity.getPackageName());
        intent.putExtras(this.a);
        activity.startActivity(intent);
    }

    @Override // defpackage.ve5
    public final void zzb(@kya Activity activity) {
        Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
        intent.setClass(activity, GenericIdpActivity.class);
        intent.setPackage(activity.getPackageName());
        intent.putExtras(this.a);
        activity.startActivity(intent);
    }

    @Override // defpackage.ve5
    public final void zzc(@kya Activity activity) {
        Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
        intent.setClass(activity, GenericIdpActivity.class);
        intent.setPackage(activity.getPackageName());
        intent.putExtras(this.a);
        activity.startActivity(intent);
    }

    private b(Bundle bundle) {
        this.a = bundle;
    }

    @kya
    public static a newBuilder(@kya String str, @kya FirebaseAuth firebaseAuth) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseAuth);
        if (!"facebook.com".equals(str) || zzagl.zza(firebaseAuth.getApp())) {
            return new a(str, firebaseAuth);
        }
        throw new IllegalArgumentException("Sign in with Facebook is not supported via this method; the Facebook TOS dictate that you must use the Facebook Android SDK for Facebook login.");
    }
}
