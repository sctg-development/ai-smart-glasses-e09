package defpackage;

import com.eyevue.common.bean.ota.OtaBean;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
public interface hrb {
    @GET(e10.C)
    Observable<jp0<OtaBean>> checkoutOtaVersion(@Query("deviceVersion") String version, @Query(ax4.e) String code);
}
