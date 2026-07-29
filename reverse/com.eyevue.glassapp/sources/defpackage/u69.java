package defpackage;

import com.eyevue.common.bean.login.UserBean;
import com.eyevue.common.bean.login.UserInfoBean;
import com.eyevue.common.bean.login.UserTokenBean;

/* JADX INFO: loaded from: classes4.dex */
public interface u69 {

    public interface a extends kr0<b> {
        void requestData(String mobile);
    }

    public interface b extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(String status, boolean isCache, boolean isRefresh);
    }

    public interface c extends kr0<d> {
        void requestData(UserBean userBean);
    }

    public interface d extends us0 {
        void onGetDataFail(String msg);

        void onGetDataSuccess(String s);
    }

    public interface e extends kr0<f> {
        void requestData(String mobile, String code);
    }

    public interface f extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(UserTokenBean userInfo, boolean isCache, boolean isRefresh);
    }

    public interface g extends kr0<h> {
        void requestData();
    }

    public interface h extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(int code);
    }

    public interface i extends kr0<j> {
        void requestData();
    }

    public interface j extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(UserTokenBean userTokenVO, boolean isCache, boolean isRefresh);
    }

    public interface k extends kr0<l> {
        void requestData(UserBean userBean);
    }

    public interface l extends us0 {
        void onGetDataFail(int code, String msg);

        void onGetDataSuccess(int code, UserTokenBean userTokenVO);
    }

    public interface m extends kr0<n> {
        void requestData();
    }

    public interface n extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(String status, boolean isCache, boolean isRefresh);
    }

    public interface o extends kr0<p> {
        void requestData(String mobile);
    }

    public interface p extends us0 {
        void onGetDataFail();

        void onGetDataSuccess(String status, boolean isCache, boolean isRefresh);
    }

    public interface q extends kr0<r> {
        void requestData(UserInfoBean userInfo);
    }

    public interface r extends us0 {
        void onGetDataFail(int code);

        void onGetDataSuccess(String string, boolean isCache, boolean isRefresh);
    }

    public interface s extends kr0<t> {
        void requestData();
    }

    public interface t extends us0 {
        void onGetDataFail(int code);

        void onGetDataSuccess(UserInfoBean userInfo, boolean isCache, boolean isRefresh);
    }
}
