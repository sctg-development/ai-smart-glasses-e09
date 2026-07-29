package defpackage;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import defpackage.bk5;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class lk5<T extends bk5<T>> implements f1c.a<T> {
    public final f1c.a<? extends T> a;

    @l1b
    public final List<StreamKey> b;

    public lk5(f1c.a<? extends T> aVar, @l1b List<StreamKey> list) {
        this.a = aVar;
        this.b = list;
    }

    @Override // f1c.a
    public T parse(Uri uri, InputStream inputStream) throws IOException {
        T t = this.a.parse(uri, inputStream);
        List<StreamKey> list = this.b;
        return (list == null || list.isEmpty()) ? t : (T) t.copy(this.b);
    }
}
