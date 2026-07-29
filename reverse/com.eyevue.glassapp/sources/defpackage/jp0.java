package defpackage;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public class jp0<T> {

    @SerializedName(ax4.e)
    public int a;

    @SerializedName(ax4.h)
    public String b;

    @SerializedName("data")
    public T c;

    public int getCode() {
        return this.a;
    }

    public T getData() {
        return this.c;
    }

    public String getMsg() {
        return this.b;
    }

    public boolean isSuccess() {
        return this.a == 200;
    }

    public void setCode(int i) {
        this.a = i;
    }

    public void setData(T t) {
        this.c = t;
    }

    public void setMsg(String str) {
        this.b = str;
    }

    @kya
    public String toString() {
        return "BaseHttpResult{code=" + this.a + ", msg='" + this.b + "', data=" + this.c + '}';
    }
}
