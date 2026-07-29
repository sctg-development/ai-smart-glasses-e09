package androidx.activity.result;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.BaseGmsClient;
import defpackage.aqd;
import defpackage.cb8;
import defpackage.dza;
import defpackage.k1b;
import defpackage.mz;
import defpackage.nrf;
import defpackage.oo3;
import defpackage.t08;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@nrf({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {

    @dza
    public final IntentSender a;

    @k1b
    public final Intent b;
    public final int c;
    public final int d;

    @dza
    public static final c e = new c(null);

    @dza
    @cb8
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new b();

    public static final class a {

        @dza
        public final IntentSender a;

        @k1b
        public Intent b;
        public int c;
        public int d;

        /* JADX INFO: renamed from: androidx.activity.result.IntentSenderRequest$a$a, reason: collision with other inner class name */
        @Retention(RetentionPolicy.SOURCE)
        @aqd(mz.SOURCE)
        public @interface InterfaceC0017a {
        }

        public a(@dza IntentSender intentSender) {
            t08.checkNotNullParameter(intentSender, "intentSender");
            this.a = intentSender;
        }

        @dza
        public final IntentSenderRequest build() {
            return new IntentSenderRequest(this.a, this.b, this.c, this.d);
        }

        @dza
        public final a setFillInIntent(@k1b Intent intent) {
            this.b = intent;
            return this;
        }

        @dza
        public final a setFlags(int i, int i2) {
            this.d = i;
            this.c = i2;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@dza PendingIntent pendingIntent) {
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            IntentSender intentSender = pendingIntent.getIntentSender();
            t08.checkNotNullExpressionValue(intentSender, "pendingIntent.intentSender");
            this(intentSender);
        }
    }

    public static final class b implements Parcelable.Creator<IntentSenderRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public IntentSenderRequest createFromParcel(@dza Parcel parcel) {
            t08.checkNotNullParameter(parcel, "inParcel");
            return new IntentSenderRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @dza
        public IntentSenderRequest[] newArray(int i) {
            return new IntentSenderRequest[i];
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ void getCREATOR$annotations() {
        }

        private c() {
        }
    }

    public IntentSenderRequest(@dza IntentSender intentSender, @k1b Intent intent, int i, int i2) {
        t08.checkNotNullParameter(intentSender, "intentSender");
        this.a = intentSender;
        this.b = intent;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @k1b
    public final Intent getFillInIntent() {
        return this.b;
    }

    public final int getFlagsMask() {
        return this.c;
    }

    public final int getFlagsValues() {
        return this.d;
    }

    @dza
    public final IntentSender getIntentSender() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@dza Parcel parcel, int i) {
        t08.checkNotNullParameter(parcel, "dest");
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public /* synthetic */ IntentSenderRequest(IntentSender intentSender, Intent intent, int i, int i2, int i3, oo3 oo3Var) {
        this(intentSender, (i3 & 2) != 0 ? null : intent, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IntentSenderRequest(@dza Parcel parcel) {
        t08.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        t08.checkNotNull(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
