package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ni7 {
    public final List<ImageHeaderParser> a = new ArrayList();

    public synchronized void add(@kya ImageHeaderParser imageHeaderParser) {
        this.a.add(imageHeaderParser);
    }

    @kya
    public synchronized List<ImageHeaderParser> getParsers() {
        return this.a;
    }
}
