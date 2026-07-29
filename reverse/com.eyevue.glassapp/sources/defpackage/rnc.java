package defpackage;

import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class rnc extends jjb {
    public List<qnc.a> g;

    public class a implements d23.b {
        public final /* synthetic */ nm1 a;

        /* JADX INFO: renamed from: rnc$a$a, reason: collision with other inner class name */
        public class RunnableC0630a implements Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ long b;

            public RunnableC0630a(long j, long j2) {
                this.a = j;
                this.b = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                nm1 nm1Var = aVar.a;
                float f = this.a * 1.0f;
                long j = this.b;
                nm1Var.inProgress(f / j, j, rnc.this.e);
            }
        }

        public a(nm1 nm1Var) {
            this.a = nm1Var;
        }

        @Override // d23.b
        public void onRequestProgress(long j, long j2) {
            ckb.getInstance().getDelivery().execute(new RunnableC0630a(j, j2));
        }
    }

    public rnc(String str, Object obj, Map<String, String> map, Map<String, String> map2, List<qnc.a> list, int i) {
        super(str, obj, map, map2, i);
        this.g = list;
    }

    private void addParams(MultipartBody.Builder builder) {
        Map<String, String> map = this.c;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : this.c.keySet()) {
            builder.addPart(Headers.of("Content-Disposition", "form-data; name=\"" + str + "\""), RequestBody.create((MediaType) null, this.c.get(str)));
        }
    }

    private String guessMimeType(String str) {
        String contentTypeFor;
        try {
            contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            contentTypeFor = null;
        }
        return contentTypeFor == null ? "application/octet-stream" : contentTypeFor;
    }

    @Override // defpackage.jjb
    public Request b(RequestBody requestBody) {
        return this.f.post(requestBody).build();
    }

    @Override // defpackage.jjb
    public RequestBody c() {
        List<qnc.a> list = this.g;
        if (list == null || list.isEmpty()) {
            FormBody.Builder builder = new FormBody.Builder();
            addParams(builder);
            return builder.build();
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        addParams(type);
        for (int i = 0; i < this.g.size(); i++) {
            qnc.a aVar = this.g.get(i);
            type.addFormDataPart(aVar.a, aVar.b, RequestBody.create(MediaType.parse(guessMimeType(aVar.b)), aVar.c));
        }
        return type.build();
    }

    @Override // defpackage.jjb
    public RequestBody d(RequestBody requestBody, nm1 nm1Var) {
        return nm1Var == null ? requestBody : new d23(requestBody, new a(nm1Var));
    }

    private void addParams(FormBody.Builder builder) {
        Map<String, String> map = this.c;
        if (map != null) {
            for (String str : map.keySet()) {
                builder.add(str, this.c.get(str));
            }
        }
    }
}
