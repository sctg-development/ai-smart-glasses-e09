package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ai9 {
    public final List<pp0<qpe, Path>> a;
    public final List<pp0<Integer, Integer>> b;
    public final List<wh9> c;

    public ai9(List<wh9> list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.a.add(list.get(i).getMaskPath().createAnimation());
            this.b.add(list.get(i).getOpacity().createAnimation());
        }
    }

    public List<pp0<qpe, Path>> getMaskAnimations() {
        return this.a;
    }

    public List<wh9> getMasks() {
        return this.c;
    }

    public List<pp0<Integer, Integer>> getOpacityAnimations() {
        return this.b;
    }
}
