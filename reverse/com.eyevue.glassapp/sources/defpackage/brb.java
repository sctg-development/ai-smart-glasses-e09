package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class brb {
    public static final String b = "ota_cfg.sp";
    public static final String c = "address";

    @kya
    public final SharedPreferences a;

    public brb(@kya Context context) {
        this.a = context.getSharedPreferences(b, 0);
    }

    private String a(int i, int i2, int i3, int i4) {
        return "address_" + i + j43.m + i2 + j43.m + i3 + j43.m + i4;
    }

    public String getAddress(int i, int i2, int i3, int i4) {
        return this.a.getString(a(i, i2, i3, i4), "");
    }

    public void removeAddress(int i, int i2) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(a(i, i2, 0, 0));
        editorEdit.remove(a(i, i2, 0, 1));
        editorEdit.remove(a(i, i2, 1, 0));
        editorEdit.apply();
    }

    public void saveAddress(int i, int i2, int i3, int i4, String str) {
        if (mj1.checkBluetoothAddress(str)) {
            this.a.edit().putString(a(i, i2, i3, i4), str).apply();
        }
    }
}
