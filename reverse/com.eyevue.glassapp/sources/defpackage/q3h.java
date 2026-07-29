package defpackage;

import android.net.Uri;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class q3h extends b1c {
    public final Uri c;
    public final qk7<y7f> d;

    @Deprecated
    @xp7(imports = {"com.google.common.collect.ImmutableList"}, replacement = "this(message, uri, ImmutableList.of())")
    public q3h(String str, Uri uri) {
        this(str, uri, qk7.of());
    }

    public q3h(String str, Uri uri, List<? extends y7f> list) {
        super(str, null, false, 1);
        this.c = uri;
        this.d = qk7.copyOf((Collection) list);
    }
}
