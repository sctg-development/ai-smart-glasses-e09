package defpackage;

import java.util.Map;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class wnc extends jjb {
    public static MediaType i = MediaType.parse("text/plain;charset=utf-8");
    public String g;
    public MediaType h;

    public wnc(String str, Object obj, Map<String, String> map, Map<String, String> map2, String str2, MediaType mediaType, int i2) {
        super(str, obj, map, map2, i2);
        this.g = str2;
        this.h = mediaType;
        if (str2 == null) {
            gz4.illegalArgument("the content can not be null !", new Object[0]);
        }
        if (this.h == null) {
            this.h = i;
        }
    }

    @Override // defpackage.jjb
    public Request b(RequestBody requestBody) {
        return this.f.post(requestBody).build();
    }

    @Override // defpackage.jjb
    public RequestBody c() {
        return RequestBody.create(this.h, this.g);
    }
}
