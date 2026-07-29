package defpackage;

import android.text.TextUtils;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: loaded from: classes6.dex */
public class nrb extends jjb {
    public static MediaType j = MediaType.parse("text/plain;charset=utf-8");
    public RequestBody g;
    public String h;
    public String i;

    public nrb(RequestBody requestBody, String str, String str2, String str3, Object obj, Map<String, String> map, Map<String, String> map2, int i) {
        super(str3, obj, map, map2, i);
        this.g = requestBody;
        this.h = str2;
        this.i = str;
    }

    @Override // defpackage.jjb
    public Request b(RequestBody requestBody) {
        if (this.h.equals(ckb.d.c)) {
            this.f.put(requestBody);
        } else if (this.h.equals(ckb.d.b)) {
            if (requestBody == null) {
                this.f.delete();
            } else {
                this.f.delete(requestBody);
            }
        } else if (this.h.equals("HEAD")) {
            this.f.head();
        } else if (this.h.equals(ckb.d.d)) {
            this.f.patch(requestBody);
        }
        return this.f.build();
    }

    @Override // defpackage.jjb
    public RequestBody c() {
        if (this.g == null && TextUtils.isEmpty(this.i) && HttpMethod.requiresRequestBody(this.h)) {
            gz4.illegalArgument("requestBody and content can not be null in method:" + this.h, new Object[0]);
        }
        if (this.g == null && !TextUtils.isEmpty(this.i)) {
            this.g = RequestBody.create(j, this.i);
        }
        return this.g;
    }
}
