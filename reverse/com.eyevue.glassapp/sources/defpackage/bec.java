package defpackage;

import com.watchfun.transcommon.bean.photo.PhotoTransBean;
import com.watchfun.transcommon.net.AiApiService;
import com.watchfun.transcommon.utils.MD5Util;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class bec implements aec.a {
    public static final String b = "PhotoTransPresenter";
    public final aec.b a;

    public class a extends wq0<PhotoTransBean> {
        public a(String str, boolean z, boolean z2) {
            super(str, z, z2);
        }

        @Override // defpackage.wq0
        public void onCompleted() {
        }

        @Override // defpackage.wq0
        public void onDisposable(p84 p84Var) {
            if (bec.this.a != null) {
                bec.this.a.addNetDisposable(p84Var);
                bec.this.a.onDisposable(p84Var);
            }
        }

        @Override // defpackage.wq0
        public void onFail(yy4.a aVar) {
            bec.this.a.loadFail();
        }

        @Override // defpackage.wq0
        public void onSuccess(jp0<PhotoTransBean> jp0Var, boolean z) {
            if (!jp0Var.isSuccess()) {
                bec.this.a.loadFail();
            } else if (jp0Var.getData() == null) {
                bec.this.a.loadFail();
            } else if (bec.this.a != null) {
                bec.this.a.setDataSuccess(jp0Var.getData(), false);
            }
        }
    }

    public bec(aec.b bVar) {
        this.a = bVar;
    }

    private Map<String, String> buildHttpHeader() {
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strStringToMD5 = MD5Util.stringToMD5(b10.e + b10.f + strValueOf);
        StringBuilder sb = new StringBuilder();
        sb.append("buildHttpHeader -----------------=");
        sb.append(b10.e);
        map.put("x-request-appid", b10.e);
        map.put("x-request-timestamp", strValueOf);
        map.put("x-request-sign", strStringToMD5);
        String string = kxd.getInstance().getString("SP_KEY_LOCATION_LATITUDE");
        String string2 = kxd.getInstance().getString("SP_KEY_LOCATION_LONGITUDE");
        map.put("latitude", string);
        map.put("longitude", string2);
        map.put("isInChina", u33.l);
        return map;
    }

    private MultipartBody.Part createMultipartBody(File file, String str) {
        return MultipartBody.Part.createFormData("file", str, RequestBody.create(MediaType.parse(jqe.l), file));
    }

    public void loadData(String str, String str2, String str3) {
        File file = new File(str);
        MultipartBody.Part partCreateMultipartBody = createMultipartBody(file, file.getName());
        gqd.clearCache();
        ((AiApiService) gqd.getService(AiApiService.class, b10.i)).postOldPhotoTranslate(partCreateMultipartBody, str2, str3, buildHttpHeader()).subscribeOn(v6e.io()).observeOn(yu.mainThread()).subscribe(new a("", false, false));
    }

    @Override // aec.a
    public void refreshData() {
    }
}
