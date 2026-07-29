package com.polidea.rxandroidble3.scan;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.g85;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class ScanSettings implements Parcelable, g85<ScanSettings> {
    public static final int C = -1;
    public static final Parcelable.Creator<ScanSettings> CREATOR = new a();
    public static final int F = 0;
    public static final int H = 1;
    public static final int L = 2;
    public static final int M = 1;
    public static final int N = 2;
    public static final int Q = 4;
    public static final int X = 1;
    public static final int Y = 2;
    public static final int Z = 3;
    public static final int g1 = 1;
    public static final int h1 = 2;
    public int a;
    public int b;
    public long c;
    public int d;
    public int e;
    public boolean f;
    public boolean m;

    public class a implements Parcelable.Creator<ScanSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanSettings createFromParcel(Parcel parcel) {
            return new ScanSettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanSettings[] newArray(int i) {
            return new ScanSettings[i];
        }
    }

    public static final class b implements g85.a {
        public int a = 0;
        public int b = 1;
        public long c = 0;
        public int d = 1;
        public int e = 3;
        public boolean f = true;
        public boolean g = true;

        private static boolean isValidCallbackType(int i) {
            return i == 1 || i == 2 || i == 4 || i == 6;
        }

        public ScanSettings build() {
            return new ScanSettings(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        public b setCallbackType(int i) {
            if (isValidCallbackType(i)) {
                this.b = i;
                return this;
            }
            throw new IllegalArgumentException("invalid callback type - " + i);
        }

        public b setLegacy(boolean z) {
            this.f = z;
            return this;
        }

        public b setScanMode(int i) {
            if (i >= -1 && i <= 2) {
                this.a = i;
                return this;
            }
            throw new IllegalArgumentException("invalid scan mode " + i);
        }

        @Override // g85.a
        public b setShouldCheckLocationServicesState(boolean z) {
            this.g = z;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public ScanSettings(int i, int i2, long j, int i3, int i4, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.e = i4;
        this.d = i3;
        this.f = z;
        this.m = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCallbackType() {
        return this.b;
    }

    public boolean getLegacy() {
        return this.f;
    }

    public int getMatchMode() {
        return this.d;
    }

    public int getNumOfMatches() {
        return this.e;
    }

    public long getReportDelayMillis() {
        return this.c;
    }

    public int getScanMode() {
        return this.a;
    }

    @Override // defpackage.g85
    public boolean shouldCheckLocationProviderState() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f ? 1 : 0);
        parcel.writeInt(this.m ? 1 : 0);
    }

    @Override // defpackage.g85
    public ScanSettings copyWithCallbackType(int i) {
        return new ScanSettings(this.a, i, this.c, this.d, this.e, this.f, this.m);
    }

    public ScanSettings(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readLong();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt() != 0;
        this.m = parcel.readInt() != 0;
    }
}
