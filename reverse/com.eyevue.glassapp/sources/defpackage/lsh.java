package defpackage;

import io.reactivex.Observable;
import okhttp3.ResponseBody;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes4.dex */
public interface lsh {
    @GET
    Observable<String> deleteFile(@Url String fullFileUrl);

    @GET
    Observable<ResponseBody> getAllDeviceThumbnailList(@Url String fullFileUrl);

    @GET(e10.y)
    Observable<String> getDevicePhotoList();

    @GET(e10.z)
    Observable<String> getDevicePhotoList_Ap();

    @GET
    Observable<String> setData(@Url String fullUrl);

    @GET
    Observable<String> setTime(@Url String fullUrl);

    @GET
    Observable<String> startLive(@Url String fullUrl);
}
