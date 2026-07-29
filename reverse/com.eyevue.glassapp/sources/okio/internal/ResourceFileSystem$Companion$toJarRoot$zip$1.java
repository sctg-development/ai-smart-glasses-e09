package okio.internal;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.t08;

/* JADX INFO: loaded from: classes7.dex */
public final class ResourceFileSystem$Companion$toJarRoot$zip$1 extends ah8 implements gm6<ZipEntry, Boolean> {
    public static final ResourceFileSystem$Companion$toJarRoot$zip$1 INSTANCE = new ResourceFileSystem$Companion$toJarRoot$zip$1();

    public ResourceFileSystem$Companion$toJarRoot$zip$1() {
        super(1);
    }

    @Override // defpackage.gm6
    @dza
    public final Boolean invoke(@dza ZipEntry zipEntry) {
        t08.checkNotNullParameter(zipEntry, "entry");
        return Boolean.valueOf(ResourceFileSystem.Companion.keepPath(zipEntry.getCanonicalPath()));
    }
}
