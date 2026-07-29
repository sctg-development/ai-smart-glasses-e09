package defpackage;

import android.content.ContentResolver;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class x02 implements ld5<ContentResolver> {
    public final c0d<Context> a;

    public x02(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static x02 create(c0d<Context> c0dVar) {
        return new x02(c0dVar);
    }

    public static ContentResolver provideContentResolver(Context context) {
        return (ContentResolver) ypc.checkNotNullFromProvides(p02.d.m(context));
    }

    @Override // defpackage.c0d
    public ContentResolver get() {
        return provideContentResolver(this.a.get());
    }
}
