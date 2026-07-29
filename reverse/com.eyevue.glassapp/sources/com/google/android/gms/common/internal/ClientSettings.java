package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.SignInOptions;
import defpackage.c70;
import defpackage.i1b;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vn1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class ClientSettings {

    @i1b
    private final Account zaa;
    private final Set zab;
    private final Set zac;
    private final Map zad;
    private final int zae;

    @i1b
    private final View zaf;
    private final String zag;
    private final String zah;
    private final SignInOptions zai;
    private Integer zaj;

    @KeepForSdk
    public static final class Builder {

        @i1b
        private Account zaa;
        private c70 zab;
        private String zac;
        private String zad;
        private final SignInOptions zae = SignInOptions.zaa;

        @kya
        @KeepForSdk
        public ClientSettings build() {
            return new ClientSettings(this.zaa, this.zab, null, 0, null, this.zac, this.zad, this.zae, false);
        }

        @vn1
        @kya
        @KeepForSdk
        public Builder setRealClientPackageName(@kya String str) {
            this.zac = str;
            return this;
        }

        @vn1
        @kya
        public final Builder zaa(@kya Collection collection) {
            if (this.zab == null) {
                this.zab = new c70();
            }
            this.zab.addAll(collection);
            return this;
        }

        @vn1
        @kya
        public final Builder zab(@i1b Account account) {
            this.zaa = account;
            return this;
        }

        @vn1
        @kya
        public final Builder zac(@kya String str) {
            this.zad = str;
            return this;
        }
    }

    @KeepForSdk
    public ClientSettings(@kya Account account, @kya Set<Scope> set, @kya Map<Api<?>, zab> map, int i, @i1b View view, @kya String str, @kya String str2, @i1b SignInOptions signInOptions) {
        this(account, set, map, i, view, str, str2, signInOptions, false);
    }

    @kya
    @KeepForSdk
    public static ClientSettings createDefault(@kya Context context) {
        return new GoogleApiClient.Builder(context).zaa();
    }

    @KeepForSdk
    @l1b
    public Account getAccount() {
        return this.zaa;
    }

    @KeepForSdk
    @l1b
    @Deprecated
    public String getAccountName() {
        Account account = this.zaa;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @kya
    @KeepForSdk
    public Account getAccountOrDefault() {
        Account account = this.zaa;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    @kya
    @KeepForSdk
    public Set<Scope> getAllRequestedScopes() {
        return this.zac;
    }

    @kya
    @KeepForSdk
    public Set<Scope> getApplicableScopes(@kya Api<?> api) {
        zab zabVar = (zab) this.zad.get(api);
        if (zabVar == null || zabVar.zaa.isEmpty()) {
            return this.zab;
        }
        HashSet hashSet = new HashSet(this.zab);
        hashSet.addAll(zabVar.zaa);
        return hashSet;
    }

    @KeepForSdk
    public int getGravityForPopups() {
        return this.zae;
    }

    @kya
    @KeepForSdk
    public String getRealClientPackageName() {
        return this.zag;
    }

    @kya
    @KeepForSdk
    public Set<Scope> getRequiredScopes() {
        return this.zab;
    }

    @KeepForSdk
    @l1b
    public View getViewForPopups() {
        return this.zaf;
    }

    @kya
    public final SignInOptions zaa() {
        return this.zai;
    }

    @l1b
    public final Integer zab() {
        return this.zaj;
    }

    @l1b
    public final String zac() {
        return this.zah;
    }

    @kya
    public final Map zad() {
        return this.zad;
    }

    public final void zae(@kya Integer num) {
        this.zaj = num;
    }

    public ClientSettings(@i1b Account account, @kya Set set, @kya Map map, int i, @i1b View view, @kya String str, @kya String str2, @i1b SignInOptions signInOptions, boolean z) {
        this.zaa = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.zab = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.zad = map;
        this.zaf = view;
        this.zae = i;
        this.zag = str;
        this.zah = str2;
        this.zai = signInOptions == null ? SignInOptions.zaa : signInOptions;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((zab) it.next()).zaa);
        }
        this.zac = Collections.unmodifiableSet(hashSet);
    }
}
