package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public class t9c implements uz2 {
    public static final String c = "PersistentCookieStore";
    public static final String d = "CookiePrefsFile";
    public static final String e = "cookie_";
    public final HashMap<String, ConcurrentHashMap<String, Cookie>> a;
    public final SharedPreferences b;

    public t9c(Context context) {
        Cookie cookieC;
        SharedPreferences sharedPreferences = context.getSharedPreferences(d, 0);
        this.b = sharedPreferences;
        this.a = new HashMap<>();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            if (((String) entry.getValue()) != null && !((String) entry.getValue()).startsWith(e)) {
                for (String str : TextUtils.split((String) entry.getValue(), ",")) {
                    String string = this.b.getString(e + str, null);
                    if (string != null && (cookieC = c(string)) != null) {
                        if (!this.a.containsKey(entry.getKey())) {
                            this.a.put(entry.getKey(), new ConcurrentHashMap<>());
                        }
                        this.a.get(entry.getKey()).put(str, cookieC);
                    }
                }
            }
        }
    }

    private static boolean isCookieExpired(Cookie cookie) {
        return cookie.expiresAt() < System.currentTimeMillis();
    }

    public void a(HttpUrl httpUrl, Cookie cookie) {
        String strE = e(cookie);
        if (!cookie.persistent()) {
            if (!this.a.containsKey(httpUrl.host())) {
                this.a.put(httpUrl.host(), new ConcurrentHashMap<>());
            }
            this.a.get(httpUrl.host()).put(strE, cookie);
        } else if (!this.a.containsKey(httpUrl.host())) {
            return;
        } else {
            this.a.get(httpUrl.host()).remove(strE);
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putString(httpUrl.host(), TextUtils.join(",", this.a.get(httpUrl.host()).keySet()));
        editorEdit.putString(e + strE, d(new aie(cookie)));
        editorEdit.apply();
    }

    @Override // defpackage.uz2
    public void add(HttpUrl httpUrl, List<Cookie> list) {
        Iterator<Cookie> it = list.iterator();
        while (it.hasNext()) {
            a(httpUrl, it.next());
        }
    }

    public String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString().toUpperCase(Locale.US);
    }

    public Cookie c(String str) {
        try {
            return ((aie) new ObjectInputStream(new ByteArrayInputStream(f(str))).readObject()).getCookie();
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    public String d(aie aieVar) {
        if (aieVar == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(aieVar);
            return b(byteArrayOutputStream.toByteArray());
        } catch (IOException unused) {
            return null;
        }
    }

    public String e(Cookie cookie) {
        return cookie.name() + cookie.domain();
    }

    public byte[] f(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    @Override // defpackage.uz2
    public List<Cookie> get(HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        if (this.a.containsKey(httpUrl.host())) {
            for (Cookie cookie : this.a.get(httpUrl.host()).values()) {
                if (isCookieExpired(cookie)) {
                    remove(httpUrl, cookie);
                } else {
                    arrayList.add(cookie);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.uz2
    public List<Cookie> getCookies() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(this.a.get(it.next()).values());
        }
        return arrayList;
    }

    @Override // defpackage.uz2
    public boolean remove(HttpUrl httpUrl, Cookie cookie) {
        String strE = e(cookie);
        if (!this.a.containsKey(httpUrl.host()) || !this.a.get(httpUrl.host()).containsKey(strE)) {
            return false;
        }
        this.a.get(httpUrl.host()).remove(strE);
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (this.b.contains(e + strE)) {
            editorEdit.remove(e + strE);
        }
        editorEdit.putString(httpUrl.host(), TextUtils.join(",", this.a.get(httpUrl.host()).keySet()));
        editorEdit.apply();
        return true;
    }

    @Override // defpackage.uz2
    public boolean removeAll() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.clear();
        editorEdit.apply();
        this.a.clear();
        return true;
    }
}
