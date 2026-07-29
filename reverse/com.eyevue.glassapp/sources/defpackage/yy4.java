package defpackage;

import com.google.gson.JsonParseException;
import java.io.EOFException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.ParseException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
public class yy4 {
    public static final int a = 401;
    public static final int b = 403;
    public static final int c = 404;
    public static final int d = 408;
    public static final int e = 500;
    public static final int f = 502;
    public static final int g = 503;
    public static final int h = 504;
    public static final int i = 406;
    public static final int j = 400;

    public static a handleException(Throwable th) {
        if (th instanceof HttpException) {
            HttpException httpException = (HttpException) th;
            a aVar = new a(th, 1003);
            if (httpException.code() == 400) {
                try {
                    String string = new JSONObject(httpException.response().errorBody().string()).getString(ax4.h);
                    if (string == null) {
                        string = "错误的请求";
                    }
                    aVar.b = string;
                } catch (IOException | JSONException unused) {
                    aVar.b = "解析错误响应时出错";
                }
            }
            return aVar;
        }
        if ((th instanceof JsonParseException) || (th instanceof JSONException) || (th instanceof ParseException)) {
            return new a(th, 1001);
        }
        if (th instanceof ConnectException) {
            return new a(th, 1002);
        }
        if (th instanceof SSLHandshakeException) {
            return new a(th, 1005);
        }
        if (th instanceof SocketTimeoutException) {
            return new a(th, 1006);
        }
        if ((th instanceof UnknownHostException) || (th instanceof SocketException)) {
            return new a(th, 1002);
        }
        if (th instanceof SSLException) {
            return new a(th, 1006);
        }
        if (!(th instanceof EOFException) && !(th instanceof NullPointerException)) {
            return new a(th, 1000);
        }
        return new a(th, 1007);
    }

    public static class a extends Exception {
        public int a;
        public String b;

        public a(Throwable th, int i) {
            super(th);
            this.a = i;
        }

        public int getCode() {
            return this.a;
        }

        @Override // java.lang.Throwable
        @l1b
        public String getMessage() {
            return this.b;
        }

        @Override // java.lang.Throwable
        @kya
        public String toString() {
            return "ResponseThrowable{code=" + this.a + ", message='" + this.b + "'}";
        }

        public a(String str, int i) {
            this.a = i;
            this.b = str;
        }
    }
}
