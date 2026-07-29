package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.cb8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.hyc;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.rtg;
import defpackage.smd;
import defpackage.t08;
import defpackage.wd2;
import defpackage.zvb;
import java.time.Instant;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class Timestamp implements Comparable<Timestamp>, Parcelable {
    public final long a;
    public final int b;

    @dza
    public static final b c = new b(null);

    @dza
    @cb8
    public static final Parcelable.Creator<Timestamp> CREATOR = new a();

    public static final class a implements Parcelable.Creator<Timestamp> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Timestamp createFromParcel(Parcel parcel) {
            t08.checkNotNullParameter(parcel, "source");
            return new Timestamp(parcel.readLong(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Timestamp[] newArray(int i) {
            return new Timestamp[i];
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final zvb<Long, Integer> toPreciseTime(Date date) {
            long j = 1000;
            long time = date.getTime() / j;
            int time2 = (int) ((date.getTime() % j) * ((long) 1000000));
            return time2 < 0 ? rtg.to(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000)) : rtg.to(Long.valueOf(time), Integer.valueOf(time2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateRange(long j, int i) {
            if (i < 0 || i >= 1000000000) {
                throw new IllegalArgumentException(("Timestamp nanoseconds out of range: " + i).toString());
            }
            if (-62135596800L > j || j >= 253402300800L) {
                throw new IllegalArgumentException(("Timestamp seconds out of range: " + j).toString());
            }
        }

        @lb8
        @dza
        public final Timestamp now() {
            return new Timestamp(new Date());
        }

        private b() {
        }
    }

    public Timestamp(long j, int i) {
        c.validateRange(j, i);
        this.a = j;
        this.b = i;
    }

    @lb8
    @dza
    public static final Timestamp now() {
        return c.now();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@k1b Object obj) {
        return obj == this || ((obj instanceof Timestamp) && compareTo((Timestamp) obj) == 0);
    }

    public final int getNanoseconds() {
        return this.b;
    }

    public final long getSeconds() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.b;
    }

    @dza
    public final Date toDate() {
        return new Date((this.a * ((long) 1000)) + ((long) (this.b / 1000000)));
    }

    @smd(26)
    @dza
    public final Instant toInstant() {
        Instant instantOfEpochSecond = Instant.ofEpochSecond(this.a, this.b);
        t08.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
        return instantOfEpochSecond;
    }

    @dza
    public String toString() {
        return "Timestamp(seconds=" + this.a + ", nanoseconds=" + this.b + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        t08.checkNotNullParameter(parcel, "dest");
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
    }

    @Override // java.lang.Comparable
    public int compareTo(@dza Timestamp timestamp) {
        t08.checkNotNullParameter(timestamp, "other");
        return wd2.compareValuesBy(this, timestamp, (gm6<? super Timestamp, ? extends Comparable<?>>[]) new gm6[]{new hyc() { // from class: com.google.firebase.Timestamp.c
            @Override // defpackage.hyc, defpackage.rc8
            public Object get(Object obj) {
                return Long.valueOf(((Timestamp) obj).getSeconds());
            }
        }, new hyc() { // from class: com.google.firebase.Timestamp.d
            @Override // defpackage.hyc, defpackage.rc8
            public Object get(Object obj) {
                return Integer.valueOf(((Timestamp) obj).getNanoseconds());
            }
        }});
    }

    public Timestamp(@dza Date date) {
        t08.checkNotNullParameter(date, "date");
        b bVar = c;
        zvb preciseTime = bVar.toPreciseTime(date);
        long jLongValue = ((Number) preciseTime.component1()).longValue();
        int iIntValue = ((Number) preciseTime.component2()).intValue();
        bVar.validateRange(jLongValue, iIntValue);
        this.a = jLongValue;
        this.b = iIntValue;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @smd(26)
    public Timestamp(@dza Instant instant) {
        this(instant.getEpochSecond(), instant.getNano());
        t08.checkNotNullParameter(instant, androidx.appcompat.widget.a.s);
    }
}
