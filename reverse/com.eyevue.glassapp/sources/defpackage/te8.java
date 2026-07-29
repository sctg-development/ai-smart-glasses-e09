package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class te8 {

    @kya
    public final HashMap<String, Integer> a;

    @kya
    public final SparseArray<String> b;

    public te8() {
        this(new HashMap(), new SparseArray());
    }

    public String a(@kya rf4 rf4Var) {
        return rf4Var.getUrl() + rf4Var.getUri() + rf4Var.getFilename();
    }

    public void add(@kya rf4 rf4Var, int i) {
        String strA = a(rf4Var);
        this.a.put(strA, Integer.valueOf(i));
        this.b.put(i, strA);
    }

    @l1b
    public Integer get(@kya rf4 rf4Var) {
        Integer num = this.a.get(a(rf4Var));
        if (num != null) {
            return num;
        }
        return null;
    }

    public void remove(int i) {
        String str = this.b.get(i);
        if (str != null) {
            this.a.remove(str);
            this.b.remove(i);
        }
    }

    public te8(@kya HashMap<String, Integer> map, @kya SparseArray<String> sparseArray) {
        this.a = map;
        this.b = sparseArray;
    }
}
