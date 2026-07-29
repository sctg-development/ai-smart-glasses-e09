package com.google.android.gms.common;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;
import defpackage.l1b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AccountPicker {

    public static class AccountChooserOptions {

        @l1b
        private Account zza;

        @l1b
        private ArrayList zzb;

        @l1b
        private ArrayList zzc;
        private boolean zzd;

        @l1b
        private String zze;

        @l1b
        private Bundle zzf;

        public static class Builder {

            @l1b
            private Account zza;

            @l1b
            private ArrayList zzb;

            @l1b
            private ArrayList zzc;
            private boolean zzd = false;

            @l1b
            private String zze;

            @l1b
            private Bundle zzf;

            @kya
            public AccountChooserOptions build() {
                Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
                Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
                AccountChooserOptions accountChooserOptions = new AccountChooserOptions();
                accountChooserOptions.zzf(this.zzc);
                accountChooserOptions.zzd(this.zzb);
                accountChooserOptions.zzh(this.zzd);
                accountChooserOptions.zzl(this.zzf);
                accountChooserOptions.zzb(this.zza);
                accountChooserOptions.zzj(this.zze);
                return accountChooserOptions;
            }

            @kya
            public Builder setAllowableAccounts(@l1b List<Account> list) {
                this.zzb = list == null ? null : new ArrayList(list);
                return this;
            }

            @kya
            public Builder setAllowableAccountsTypes(@l1b List<String> list) {
                this.zzc = list == null ? null : new ArrayList(list);
                return this;
            }

            @kya
            public Builder setAlwaysShowAccountPicker(boolean z) {
                this.zzd = z;
                return this;
            }

            @kya
            public Builder setOptionsForAddingAccount(@l1b Bundle bundle) {
                this.zzf = bundle;
                return this;
            }

            @kya
            public Builder setSelectedAccount(@l1b Account account) {
                this.zza = account;
                return this;
            }

            @kya
            public Builder setTitleOverrideText(@l1b String str) {
                this.zze = str;
                return this;
            }
        }

        public final /* synthetic */ Account zza() {
            return this.zza;
        }

        public final /* synthetic */ void zzb(Account account) {
            this.zza = account;
        }

        public final /* synthetic */ ArrayList zzc() {
            return this.zzb;
        }

        public final /* synthetic */ void zzd(ArrayList arrayList) {
            this.zzb = arrayList;
        }

        public final /* synthetic */ ArrayList zze() {
            return this.zzc;
        }

        public final /* synthetic */ void zzf(ArrayList arrayList) {
            this.zzc = arrayList;
        }

        public final /* synthetic */ boolean zzg() {
            return this.zzd;
        }

        public final /* synthetic */ void zzh(boolean z) {
            this.zzd = z;
        }

        public final /* synthetic */ String zzi() {
            return this.zze;
        }

        public final /* synthetic */ void zzj(String str) {
            this.zze = str;
        }

        public final /* synthetic */ Bundle zzk() {
            return this.zzf;
        }

        public final /* synthetic */ void zzl(Bundle bundle) {
            this.zzf = bundle;
        }
    }

    private AccountPicker() {
    }

    @kya
    @Deprecated
    public static Intent newChooseAccountIntent(@l1b Account account, @l1b ArrayList<Account> arrayList, @l1b String[] strArr, boolean z, @l1b String str, @l1b String str2, @l1b String[] strArr2, @l1b Bundle bundle) {
        Intent intent = new Intent();
        Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
        intent.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        intent.setPackage("com.google.android.gms");
        intent.putExtra("allowableAccounts", arrayList);
        intent.putExtra("allowableAccountTypes", strArr);
        intent.putExtra("addAccountOptions", bundle);
        intent.putExtra("selectedAccount", account);
        intent.putExtra("alwaysPromptForAccount", z);
        intent.putExtra("descriptionTextOverride", str);
        intent.putExtra("authTokenType", str2);
        intent.putExtra("addAccountRequiredFeatures", strArr2);
        intent.putExtra("setGmsCoreAccount", false);
        intent.putExtra("overrideTheme", 0);
        intent.putExtra("overrideCustomTheme", 0);
        intent.putExtra("hostedDomainFilter", (String) null);
        return intent;
    }

    @kya
    public static Intent newChooseAccountIntent(@kya AccountChooserOptions accountChooserOptions) {
        Intent intent = new Intent();
        Preconditions.checkArgument(true, "We only support hostedDomain filter for account chip styled account picker");
        Preconditions.checkArgument(true, "Consent is only valid for account chip styled account picker");
        Preconditions.checkArgument(true, "Making the selected account non-clickable is only supported for the THEME_DAY_NIGHT_GOOGLE_MATERIAL2, THEME_LIGHT_GOOGLE_MATERIAL3, THEME_DARK_GOOGLE_MATERIAL3 or THEME_DAY_NIGHT_GOOGLE_MATERIAL3 themes");
        intent.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        intent.setPackage("com.google.android.gms");
        intent.putExtra("allowableAccounts", accountChooserOptions.zzc());
        if (accountChooserOptions.zze() != null) {
            intent.putExtra("allowableAccountTypes", (String[]) accountChooserOptions.zze().toArray(new String[0]));
        }
        intent.putExtra("addAccountOptions", accountChooserOptions.zzk());
        intent.putExtra("selectedAccount", accountChooserOptions.zza());
        intent.putExtra("selectedAccountIsNotClickable", false);
        intent.putExtra("alwaysPromptForAccount", accountChooserOptions.zzg());
        intent.putExtra("descriptionTextOverride", accountChooserOptions.zzi());
        intent.putExtra("setGmsCoreAccount", false);
        intent.putExtra("realClientPackage", (String) null);
        intent.putExtra("overrideTheme", 0);
        intent.putExtra("overrideCustomTheme", 0);
        intent.putExtra("hostedDomainFilter", (String) null);
        Bundle bundle = new Bundle();
        if (!bundle.isEmpty()) {
            intent.putExtra("first_party_options_bundle", bundle);
        }
        return intent;
    }
}
