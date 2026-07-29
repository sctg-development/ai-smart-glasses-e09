package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes7.dex */
public class n27 implements i27 {
    public byte[] a;
    public TreeMap<String, String> b = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // defpackage.m27
    public byte[] getContent() {
        return this.a;
    }

    @Override // defpackage.m27
    public String getFieldValue(String str) {
        String str2 = this.b.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // defpackage.m27
    public boolean hasFieldValue(String str) {
        return this.b.containsKey(str);
    }

    @Override // defpackage.m27
    public Iterator<String> iterateHttpFields() {
        return Collections.unmodifiableSet(this.b.keySet()).iterator();
    }

    @Override // defpackage.i27
    public void put(String str, String str2) {
        this.b.put(str, str2);
    }

    @Override // defpackage.i27
    public void setContent(byte[] bArr) {
        this.a = bArr;
    }
}
