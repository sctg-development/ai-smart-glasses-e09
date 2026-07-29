package defpackage;

import android.adservices.adselection.ReportImpressionRequest;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ClassVerificationFailure"})
public final class wkd {
    public final long a;

    @dza
    public final wf b;

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    public static final class a {

        @dza
        public static final C0761a a = new C0761a(null);

        /* JADX INFO: renamed from: wkd$a$a, reason: collision with other inner class name */
        public static final class C0761a {
            public /* synthetic */ C0761a(oo3 oo3Var) {
                this();
            }

            @dza
            public final ReportImpressionRequest convertReportImpressionRequest(@dza wkd wkdVar) {
                t08.checkNotNullParameter(wkdVar, "request");
                if (t08.areEqual(wkdVar.getAdSelectionConfig(), wf.h.getEMPTY())) {
                    vkd.a();
                    return tkd.a(wkdVar.getAdSelectionId());
                }
                vkd.a();
                return ukd.a(wkdVar.getAdSelectionId(), wkdVar.getAdSelectionConfig().convertToAdServices$ads_adservices_release());
            }

            private C0761a() {
            }
        }

        private a() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    public static final class b {

        @dza
        public static final a a = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final ReportImpressionRequest convertReportImpressionRequest(@dza wkd wkdVar) {
                t08.checkNotNullParameter(wkdVar, "request");
                if (t08.areEqual(wkdVar.getAdSelectionConfig(), wf.h.getEMPTY())) {
                    throw new UnsupportedOperationException("adSelectionConfig is mandatory forAPI versions lower than ext 10");
                }
                vkd.a();
                return ukd.a(wkdVar.getAdSelectionId(), wkdVar.getAdSelectionConfig().convertToAdServices$ads_adservices_release());
            }

            private a() {
            }
        }

        private b() {
        }
    }

    public wkd(long j, @dza wf wfVar) {
        t08.checkNotNullParameter(wfVar, "adSelectionConfig");
        this.a = j;
        this.b = wfVar;
    }

    @dza
    @fpd({fpd.a.LIBRARY})
    @nrf({"NewApi"})
    public final ReportImpressionRequest convertToAdServices$ads_adservices_release() {
        ah ahVar = ah.a;
        return (ahVar.adServicesVersion() >= 10 || ahVar.extServicesVersionS() >= 10) ? a.a.convertReportImpressionRequest(this) : b.a.convertReportImpressionRequest(this);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wkd)) {
            return false;
        }
        wkd wkdVar = (wkd) obj;
        return this.a == wkdVar.a && t08.areEqual(this.b, wkdVar.b);
    }

    @dza
    public final wf getAdSelectionConfig() {
        return this.b;
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    public int hashCode() {
        return (Long.hashCode(this.a) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "ReportImpressionRequest: adSelectionId=" + this.a + ", adSelectionConfig=" + this.b;
    }

    @s55.d
    public wkd(long j) {
        this(j, wf.h.getEMPTY());
    }
}
