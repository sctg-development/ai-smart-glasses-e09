package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class ob1 {
    public final SharedPreferences a;

    public ob1(Context context) {
        this.a = context.getSharedPreferences("upload_breakpoints", 0);
    }

    public void clear(String str) {
        this.a.edit().remove(str).apply();
    }

    public void clearAll() {
        this.a.edit().clear().apply();
    }

    public long getUploadedSize(String str) {
        return this.a.getLong(str, 0L);
    }

    public void saveUploadedSize(String str, long j) {
        this.a.edit().putLong(str, j).apply();
    }
}
