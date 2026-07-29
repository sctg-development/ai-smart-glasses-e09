package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class mw2 {
    public final Map<String, Object> a = new HashMap();
    public final List<String> b = new ArrayList();

    @vn1
    private mw2 checkAndSet(String str, Object obj) {
        this.a.put((String) r80.checkNotNull(str), r80.checkNotNull(obj));
        this.b.remove(str);
        return this;
    }

    public static mw2 setContentLength(mw2 mw2Var, long j) {
        return mw2Var.set(lw2.c, j);
    }

    public static mw2 setRedirectedUri(mw2 mw2Var, @l1b Uri uri) {
        return uri == null ? mw2Var.remove(lw2.b) : mw2Var.set(lw2.b, uri.toString());
    }

    public Map<String, Object> getEditedValues() {
        HashMap map = new HashMap(this.a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List<String> getRemovedValues() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    @vn1
    public mw2 remove(String str) {
        this.b.add(str);
        this.a.remove(str);
        return this;
    }

    @vn1
    public mw2 set(String str, String str2) {
        return checkAndSet(str, str2);
    }

    @vn1
    public mw2 set(String str, long j) {
        return checkAndSet(str, Long.valueOf(j));
    }

    @vn1
    public mw2 set(String str, byte[] bArr) {
        return checkAndSet(str, Arrays.copyOf(bArr, bArr.length));
    }
}
