package okhttp3.internal.cache;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.t08;
import defpackage.u1h;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class DiskLruCache$Editor$newSink$1$1 extends ah8 implements gm6<IOException, u1h> {
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache.Editor this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Editor$newSink$1$1(DiskLruCache diskLruCache, DiskLruCache.Editor editor) {
        super(1);
        this.this$0 = diskLruCache;
        this.this$1 = editor;
    }

    @Override // defpackage.gm6
    public /* bridge */ /* synthetic */ u1h invoke(IOException iOException) {
        invoke2(iOException);
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@dza IOException iOException) {
        t08.checkNotNullParameter(iOException, "it");
        DiskLruCache diskLruCache = this.this$0;
        DiskLruCache.Editor editor = this.this$1;
        synchronized (diskLruCache) {
            editor.detach$okhttp();
            u1h u1hVar = u1h.a;
        }
    }
}
