package defpackage;

import android.adservices.adselection.AdSelectionConfig;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ClassVerificationFailure"})
public final class wf {

    @dza
    public static final a h = new a(null);

    @dza
    public static final wf i;

    @dza
    public final ch a;

    @dza
    public final Uri b;

    @dza
    public final List<ch> c;

    @dza
    public final zg d;

    @dza
    public final zg e;

    @dza
    public final Map<ch, zg> f;

    @dza
    public final Uri g;

    @fpd({fpd.a.LIBRARY})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final wf getEMPTY() {
            return wf.i;
        }

        private a() {
        }
    }

    static {
        ch chVar = new ch("");
        Uri uri = Uri.EMPTY;
        t08.checkNotNullExpressionValue(uri, "EMPTY");
        List listEmptyList = t82.emptyList();
        zg zgVar = new zg("");
        zg zgVar2 = new zg("");
        Map mapEmptyMap = pg9.emptyMap();
        t08.checkNotNullExpressionValue(uri, "EMPTY");
        i = new wf(chVar, uri, listEmptyList, zgVar, zgVar2, mapEmptyMap, uri);
    }

    public wf(@dza ch chVar, @dza Uri uri, @dza List<ch> list, @dza zg zgVar, @dza zg zgVar2, @dza Map<ch, zg> map, @dza Uri uri2) {
        t08.checkNotNullParameter(chVar, "seller");
        t08.checkNotNullParameter(uri, "decisionLogicUri");
        t08.checkNotNullParameter(list, "customAudienceBuyers");
        t08.checkNotNullParameter(zgVar, "adSelectionSignals");
        t08.checkNotNullParameter(zgVar2, "sellerSignals");
        t08.checkNotNullParameter(map, "perBuyerSignals");
        t08.checkNotNullParameter(uri2, "trustedScoringSignalsUri");
        this.a = chVar;
        this.b = uri;
        this.c = list;
        this.d = zgVar;
        this.e = zgVar2;
        this.f = map;
        this.g = uri2;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @fpd({fpd.a.LIBRARY})
    private final List<AdTechIdentifier> convertToAdServices(List<ch> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ch> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().convertToAdServices$ads_adservices_release());
        }
        return arrayList;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final AdSelectionConfig convertToAdServices$ads_adservices_release() {
        AdSelectionConfig adSelectionConfigBuild = vf.a().setAdSelectionSignals(this.d.convertToAdServices$ads_adservices_release()).setCustomAudienceBuyers(convertToAdServices(this.c)).setDecisionLogicUri(this.b).setSeller(this.a.convertToAdServices$ads_adservices_release()).setPerBuyerSignals(convertToAdServices(this.f)).setSellerSignals(this.e.convertToAdServices$ads_adservices_release()).setTrustedScoringSignalsUri(this.g).build();
        t08.checkNotNullExpressionValue(adSelectionConfigBuild, "Builder()\n            .s…Uri)\n            .build()");
        return adSelectionConfigBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf)) {
            return false;
        }
        wf wfVar = (wf) obj;
        return t08.areEqual(this.a, wfVar.a) && t08.areEqual(this.b, wfVar.b) && t08.areEqual(this.c, wfVar.c) && t08.areEqual(this.d, wfVar.d) && t08.areEqual(this.e, wfVar.e) && t08.areEqual(this.f, wfVar.f) && t08.areEqual(this.g, wfVar.g);
    }

    @dza
    public final zg getAdSelectionSignals() {
        return this.d;
    }

    @dza
    public final List<ch> getCustomAudienceBuyers() {
        return this.c;
    }

    @dza
    public final Uri getDecisionLogicUri() {
        return this.b;
    }

    @dza
    public final Map<ch, zg> getPerBuyerSignals() {
        return this.f;
    }

    @dza
    public final ch getSeller() {
        return this.a;
    }

    @dza
    public final zg getSellerSignals() {
        return this.e;
    }

    @dza
    public final Uri getTrustedScoringSignalsUri() {
        return this.g;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @dza
    public String toString() {
        return "AdSelectionConfig: seller=" + this.a + ", decisionLogicUri='" + this.b + "', customAudienceBuyers=" + this.c + ", adSelectionSignals=" + this.d + ", sellerSignals=" + this.e + ", perBuyerSignals=" + this.f + ", trustedScoringSignalsUri=" + this.g;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @fpd({fpd.a.LIBRARY})
    private final Map<AdTechIdentifier, AdSelectionSignals> convertToAdServices(Map<ch, zg> map) {
        HashMap map2 = new HashMap();
        for (ch chVar : map.keySet()) {
            AdTechIdentifier adTechIdentifierConvertToAdServices$ads_adservices_release = chVar.convertToAdServices$ads_adservices_release();
            zg zgVar = map.get(chVar);
            map2.put(adTechIdentifierConvertToAdServices$ads_adservices_release, zgVar != null ? zgVar.convertToAdServices$ads_adservices_release() : null);
        }
        return map2;
    }
}
