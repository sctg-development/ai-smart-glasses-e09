package com.google.firebase.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l9i;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "ActionCodeSettingsCreator")
public class ActionCodeSettings extends AbstractSafeParcelable {

    @kya
    public static final Parcelable.Creator<ActionCodeSettings> CREATOR = new l9i();

    @SafeParcelable.Field(getter = "getLocaleHeader", id = 8)
    public String C;

    @SafeParcelable.Field(getter = "getRequestType", id = 9)
    public int F;

    @SafeParcelable.Field(getter = "getDynamicLinkDomain", id = 10)
    public String H;

    @SafeParcelable.Field(getter = "getLinkDomain", id = 11)
    public final String L;

    @SafeParcelable.Field(getter = "getUrl", id = 1)
    public final String a;

    @l1b
    @SafeParcelable.Field(getter = "getIOSBundle", id = 2)
    public final String b;

    @SafeParcelable.Field(getter = "getIOSAppStoreId", id = 3)
    public final String c;

    @SafeParcelable.Field(getter = "getAndroidPackageName", id = 4)
    public final String d;

    @SafeParcelable.Field(getter = "getAndroidInstallApp", id = 5)
    public final boolean e;

    @l1b
    @SafeParcelable.Field(getter = "getAndroidMinimumVersion", id = 6)
    public final String f;

    @SafeParcelable.Field(getter = "canHandleCodeInApp", id = 7)
    public final boolean m;

    public static class a {
        public String a;

        @l1b
        public String b;
        public String c;
        public boolean d;

        @l1b
        public String e;
        public boolean f;

        @Deprecated
        public String g;
        public String h;

        @kya
        public ActionCodeSettings build() {
            if (this.a != null) {
                return new ActionCodeSettings(this);
            }
            throw new IllegalArgumentException("Cannot build ActionCodeSettings with null URL. Call #setUrl(String) before calling build()");
        }

        @kya
        @Deprecated
        public String getDynamicLinkDomain() {
            return this.g;
        }

        public boolean getHandleCodeInApp() {
            return this.f;
        }

        @l1b
        public String getIOSBundleId() {
            return this.b;
        }

        @kya
        public String getLinkDomain() {
            return this.h;
        }

        @kya
        public String getUrl() {
            return this.a;
        }

        @kya
        public a setAndroidPackageName(@kya String str, boolean z, @l1b String str2) {
            this.c = str;
            this.d = z;
            this.e = str2;
            return this;
        }

        @kya
        @Deprecated
        public a setDynamicLinkDomain(@kya String str) {
            this.g = str;
            return this;
        }

        @kya
        public a setHandleCodeInApp(boolean z) {
            this.f = z;
            return this;
        }

        @kya
        public a setIOSBundleId(@l1b String str) {
            this.b = str;
            return this;
        }

        @kya
        public a setLinkDomain(@kya String str) {
            this.h = str;
            return this;
        }

        @kya
        public a setUrl(@kya String str) {
            this.a = str;
            return this;
        }

        private a() {
            this.f = false;
        }
    }

    @kya
    public static a newBuilder() {
        return new a();
    }

    @kya
    public static ActionCodeSettings zzb() {
        return new ActionCodeSettings(new a());
    }

    public boolean canHandleCodeInApp() {
        return this.m;
    }

    public boolean getAndroidInstallApp() {
        return this.e;
    }

    @l1b
    public String getAndroidMinimumVersion() {
        return this.f;
    }

    @l1b
    public String getAndroidPackageName() {
        return this.d;
    }

    @l1b
    public String getIOSBundle() {
        return this.b;
    }

    @kya
    public String getLinkDomain() {
        return this.L;
    }

    @kya
    public String getUrl() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getUrl(), false);
        SafeParcelWriter.writeString(parcel, 2, getIOSBundle(), false);
        SafeParcelWriter.writeString(parcel, 3, this.c, false);
        SafeParcelWriter.writeString(parcel, 4, getAndroidPackageName(), false);
        SafeParcelWriter.writeBoolean(parcel, 5, getAndroidInstallApp());
        SafeParcelWriter.writeString(parcel, 6, getAndroidMinimumVersion(), false);
        SafeParcelWriter.writeBoolean(parcel, 7, canHandleCodeInApp());
        SafeParcelWriter.writeString(parcel, 8, this.C, false);
        SafeParcelWriter.writeInt(parcel, 9, this.F);
        SafeParcelWriter.writeString(parcel, 10, this.H, false);
        SafeParcelWriter.writeString(parcel, 11, getLinkDomain(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final int zza() {
        return this.F;
    }

    @kya
    @Deprecated
    public final String zzc() {
        return this.H;
    }

    @l1b
    public final String zzd() {
        return this.c;
    }

    @kya
    public final String zze() {
        return this.C;
    }

    private ActionCodeSettings(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = null;
        this.d = aVar.c;
        this.e = aVar.d;
        this.f = aVar.e;
        this.m = aVar.f;
        this.H = aVar.g;
        this.L = aVar.h;
    }

    public final void zza(@kya String str) {
        this.C = str;
    }

    public final void zza(int i) {
        this.F = i;
    }

    @SafeParcelable.Constructor
    public ActionCodeSettings(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) String str3, @SafeParcelable.Param(id = 4) String str4, @SafeParcelable.Param(id = 5) boolean z, @SafeParcelable.Param(id = 6) String str5, @SafeParcelable.Param(id = 7) boolean z2, @SafeParcelable.Param(id = 8) String str6, @SafeParcelable.Param(id = 9) int i, @SafeParcelable.Param(id = 10) String str7, @SafeParcelable.Param(id = 11) String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.m = z2;
        this.C = str6;
        this.F = i;
        this.H = str7;
        this.L = str8;
    }
}
