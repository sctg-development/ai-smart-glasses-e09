package defpackage;

import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@g65
public final class qo3 implements xz2 {

    @dza
    public static final qo3 a = new qo3();

    private qo3() {
    }

    @Override // defpackage.xz2
    @dza
    public yz2 copyToIgnoringExistingDirectory(@dza Path path, @dza Path path2, boolean z) {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(path2, "target");
        LinkOption[] linkOptions = fu8.a.toLinkOptions(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) && Files.isDirectory(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            u1h u1hVar = u1h.a;
        } else {
            CopyOption[] copyOptionArr = (CopyOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
            t08.checkNotNullExpressionValue(Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return yz2.CONTINUE;
    }
}
