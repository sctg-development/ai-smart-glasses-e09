package defpackage;

import com.eyevue.common.bean.GuideVideoBean;
import com.eyevue.common.bean.ProjectInfoBean;
import com.eyevue.common.bean.SupportDeviceBean;
import com.eyevue.common.bean.adconfig.AdConfigDataBean;
import com.eyevue.common.bean.adconfig.AdConfigInfoBean;
import com.eyevue.common.bean.authcode.AuthCode;
import com.eyevue.common.bean.authcode.CheckDeviceNameBean;
import com.eyevue.common.bean.feedback.FeedbackTypeBean;
import com.eyevue.common.bean.feedback.SaveFeedbackBean;
import com.eyevue.common.bean.login.UserBean;
import com.eyevue.common.bean.login.UserInfoBean;
import com.eyevue.common.bean.login.UserTokenBean;
import com.eyevue.common.bean.update.VersionData;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
public interface h10 {
    @GET(e10.c)
    Observable<jp0<List<AdConfigDataBean>>> getAdConfigData();

    @GET(e10.d)
    Observable<jp0<AdConfigInfoBean>> getAdConfigInfo(@Query("id") int id);

    @POST(e10.x)
    Observable<jp0<CheckDeviceNameBean>> getCheckDeviceNameData(@Body AuthCode authcode);

    @GET(e10.f)
    Observable<jp0<VersionData>> getCheckVersionInfo();

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST(e10.m)
    Observable<jp0<UserTokenBean>> getEmailLoginData(@Body UserBean userBean);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST(e10.q)
    Observable<jp0<String>> getEmailsCodeData(@Body UserBean userBean);

    @GET(e10.g)
    Observable<jp0<List<FeedbackTypeBean>>> getFeedbackTypeData();

    @GET(e10.H)
    Observable<jp0<List<GuideVideoBean>>> getGuideVideoList(@Query("videoCode") String videoCode);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST(e10.i)
    Observable<jp0<UserTokenBean>> getLoginData(@Body UserBean userBean);

    @GET(e10.b)
    Observable<jp0<ProjectInfoBean>> getProjectData(@Query("equipmentCode") String equipmentCode);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST(e10.j)
    Observable<jp0<String>> getSmsCodeData(@Body UserBean userBean);

    @GET(e10.G)
    Observable<jp0<List<SupportDeviceBean>>> getSupportDeviceList();

    @GET(e10.l)
    Observable<jp0<UserInfoBean>> getUserInfoData();

    @POST(e10.p)
    Observable<jp0<String>> postAccountLogout();

    @POST(e10.o)
    Observable<jp0<String>> postFindPassword(@Body UserBean userBean);

    @POST(e10.e)
    Observable<jp0<String>> postRegisterTourist();

    @POST(e10.n)
    Observable<jp0<UserTokenBean>> postRegisterUser(@Body UserBean userBean);

    @Headers({"Content-type:application/json;charset=UTF-8"})
    @POST(e10.k)
    Observable<jp0<UserTokenBean>> refreshToken(@Body UserBean userBean);

    @POST(e10.h)
    Observable<jp0<String>> submitFeedbackData(@Body SaveFeedbackBean saveFeedbackBean);

    @POST(e10.w)
    Observable<jp0<String>> submitQRCodeData(@Body AuthCode authcode);

    @POST(e10.r)
    Observable<jp0<String>> updateUserInfoData(@Body UserInfoBean userInfo);
}
