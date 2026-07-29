package defpackage;

import android.adservices.adselection.ReportEventRequest;
import android.util.Log;
import android.view.InputEvent;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@s55.d
public final class nkd {

    @dza
    public static final a f = new a(null);
    public static final int g = 1;
    public static final int h = 2;
    public final long a;

    @dza
    public final String b;

    @dza
    public final String c;
    public final int d;

    @k1b
    public final InputEvent e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    public static final class b {

        @dza
        public static final a a = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final ReportEventRequest convertReportEventRequest(@dza nkd nkdVar) {
                t08.checkNotNullParameter(nkdVar, "request");
                rkd.a();
                ReportEventRequest reportEventRequestBuild = qkd.a(nkdVar.getAdSelectionId(), nkdVar.getEventKey(), nkdVar.getEventData(), nkdVar.getReportingDestinations()).setInputEvent(nkdVar.getInputEvent()).build();
                t08.checkNotNullExpressionValue(reportEventRequestBuild, "Builder(\n               …                 .build()");
                return reportEventRequestBuild;
            }

            private a() {
            }
        }

        private b() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    public static final class c {

        @dza
        public static final a a = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final ReportEventRequest convertReportEventRequest(@dza nkd nkdVar) {
                t08.checkNotNullParameter(nkdVar, "request");
                if (nkdVar.getInputEvent() != null) {
                    Log.w("ReportEventRequest", "inputEvent is ignored. Min version to use inputEvent is API 31 ext 10");
                }
                rkd.a();
                ReportEventRequest reportEventRequestBuild = qkd.a(nkdVar.getAdSelectionId(), nkdVar.getEventKey(), nkdVar.getEventData(), nkdVar.getReportingDestinations()).build();
                t08.checkNotNullExpressionValue(reportEventRequestBuild, "Builder(\n               …                 .build()");
                return reportEventRequestBuild;
            }

            private a() {
            }
        }

        private c() {
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface d {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public nkd(long j, @dza String str, @dza String str2, int i) {
        this(j, str, str2, i, null, 16, null);
        t08.checkNotNullParameter(str, "eventKey");
        t08.checkNotNullParameter(str2, "eventData");
    }

    @s55.a
    public static /* synthetic */ void getInputEvent$annotations() {
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    @nrf({"NewApi"})
    public final ReportEventRequest convertToAdServices$ads_adservices_release() {
        ah ahVar = ah.a;
        return (ahVar.adServicesVersion() >= 10 || ahVar.extServicesVersionS() >= 10) ? b.a.convertReportEventRequest(this) : c.a.convertReportEventRequest(this);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkd)) {
            return false;
        }
        nkd nkdVar = (nkd) obj;
        return this.a == nkdVar.a && t08.areEqual(this.b, nkdVar.b) && t08.areEqual(this.c, nkdVar.c) && this.d == nkdVar.d && t08.areEqual(this.e, nkdVar.e);
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    @dza
    public final String getEventData() {
        return this.c;
    }

    @dza
    public final String getEventKey() {
        return this.b;
    }

    @k1b
    public final InputEvent getInputEvent() {
        return this.e;
    }

    public final int getReportingDestinations() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31;
        InputEvent inputEvent = this.e;
        return iHashCode + (inputEvent != null ? inputEvent.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "ReportEventRequest: adSelectionId=" + this.a + ", eventKey=" + this.b + ", eventData=" + this.c + ", reportingDestinations=" + this.d + "inputEvent=" + this.e;
    }

    @gb8
    public nkd(long j, @dza String str, @dza String str2, int i, @k1b InputEvent inputEvent) {
        t08.checkNotNullParameter(str, "eventKey");
        t08.checkNotNullParameter(str2, "eventData");
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = inputEvent;
        if (i <= 0 || i > 3) {
            throw new IllegalArgumentException("Invalid reporting destinations bitfield.");
        }
    }

    public /* synthetic */ nkd(long j, String str, String str2, int i, InputEvent inputEvent, int i2, oo3 oo3Var) {
        this(j, str, str2, i, (i2 & 16) != 0 ? null : inputEvent);
    }
}
