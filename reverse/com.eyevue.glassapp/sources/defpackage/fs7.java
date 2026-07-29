package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class fs7 {
    public final ArrayList<String> a = new ArrayList<>();

    public fs7 append(@i1b Object obj) {
        this.a.add(String.valueOf(obj));
        return this;
    }

    public fs7 appendKeyValue(String str, @i1b Object obj) {
        this.a.add(str + "=" + obj);
        return this;
    }

    public String toString() {
        return this.a.toString();
    }
}
