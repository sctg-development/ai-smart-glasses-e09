package okio.internal;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.zvb;
import java.util.List;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: loaded from: classes7.dex */
public final class ResourceFileSystem$roots$2 extends ah8 implements dm6<List<? extends zvb<? extends FileSystem, ? extends Path>>> {
    final /* synthetic */ ClassLoader $classLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceFileSystem$roots$2(ClassLoader classLoader) {
        super(0);
        this.$classLoader = classLoader;
    }

    @Override // defpackage.dm6
    @dza
    public final List<? extends zvb<? extends FileSystem, ? extends Path>> invoke() {
        return ResourceFileSystem.Companion.toClasspathRoots(this.$classLoader);
    }
}
