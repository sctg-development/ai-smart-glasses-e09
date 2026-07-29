package defpackage;

import java.io.File;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class pnc extends jjb {
    public static MediaType i = MediaType.parse("application/octet-stream");
    public File g;
    public MediaType h;

    public class a implements d23.b {
        public final /* synthetic */ nm1 a;

        /* JADX INFO: renamed from: pnc$a$a, reason: collision with other inner class name */
        public class RunnableC0599a implements Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ long b;

            public RunnableC0599a(long j, long j2) {
                this.a = j;
                this.b = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                nm1 nm1Var = aVar.a;
                float f = this.a * 1.0f;
                long j = this.b;
                nm1Var.inProgress(f / j, j, pnc.this.e);
            }
        }

        public a(nm1 nm1Var) {
            this.a = nm1Var;
        }

        @Override // d23.b
        public void onRequestProgress(long j, long j2) {
            ckb.getInstance().getDelivery().execute(new RunnableC0599a(j, j2));
        }
    }

    public pnc(String str, Object obj, Map<String, String> map, Map<String, String> map2, File file, MediaType mediaType, int i2) {
        super(str, obj, map, map2, i2);
        this.g = file;
        this.h = mediaType;
        if (file == null) {
            gz4.illegalArgument("the file can not be null !", new Object[0]);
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

    @Override // defpackage.jjb
    public RequestBody d(RequestBody requestBody, nm1 nm1Var) {
        return nm1Var == null ? requestBody : new d23(requestBody, new a(nm1Var));
    }
}
