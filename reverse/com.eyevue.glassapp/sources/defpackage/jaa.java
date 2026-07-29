package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public class jaa implements uz2 {
    public final HashMap<String, List<Cookie>> a = new HashMap<>();

    @Override // defpackage.uz2
    public void add(HttpUrl httpUrl, List<Cookie> list) {
        List<Cookie> list2 = this.a.get(httpUrl.host());
        if (list2 == null) {
            this.a.put(httpUrl.host(), list);
            return;
        }
        Iterator<Cookie> it = list.iterator();
        Iterator<Cookie> it2 = list2.iterator();
        while (it.hasNext()) {
            String strName = it.next().name();
            while (strName != null && it2.hasNext()) {
                String strName2 = it2.next().name();
                if (strName2 != null && strName.equals(strName2)) {
                    it2.remove();
                }
            }
        }
        list2.addAll(list);
    }

    @Override // defpackage.uz2
    public List<Cookie> get(HttpUrl httpUrl) {
        List<Cookie> list = this.a.get(httpUrl.host());
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.a.put(httpUrl.host(), arrayList);
        return arrayList;
    }

    @Override // defpackage.uz2
    public List<Cookie> getCookies() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(this.a.get(it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.uz2
    public boolean remove(HttpUrl httpUrl, Cookie cookie) {
        List<Cookie> list = this.a.get(httpUrl.host());
        if (cookie != null) {
            return list.remove(cookie);
        }
        return false;
    }

    @Override // defpackage.uz2
    public boolean removeAll() {
        this.a.clear();
        return true;
    }
}
