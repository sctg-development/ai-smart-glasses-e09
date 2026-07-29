package defpackage;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
public final class bj5 implements aj5 {

    @k1b
    public wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> a;

    @k1b
    public wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> b;

    @k1b
    public wm6<? super Path, ? super IOException, ? extends FileVisitResult> c;

    @k1b
    public wm6<? super Path, ? super IOException, ? extends FileVisitResult> d;
    public boolean e;

    private final void checkIsNotBuilt() {
        if (this.e) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    private final void checkNotDefined(Object obj, String str) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException(str + " was already defined");
    }

    @dza
    public final FileVisitor<Path> build() {
        checkIsNotBuilt();
        this.e = true;
        return new cj5(this.a, this.b, this.c, this.d);
    }

    @Override // defpackage.aj5
    public void onPostVisitDirectory(@dza wm6<? super Path, ? super IOException, ? extends FileVisitResult> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "function");
        checkIsNotBuilt();
        checkNotDefined(this.d, "onPostVisitDirectory");
        this.d = wm6Var;
    }

    @Override // defpackage.aj5
    public void onPreVisitDirectory(@dza wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "function");
        checkIsNotBuilt();
        checkNotDefined(this.a, "onPreVisitDirectory");
        this.a = wm6Var;
    }

    @Override // defpackage.aj5
    public void onVisitFile(@dza wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "function");
        checkIsNotBuilt();
        checkNotDefined(this.b, "onVisitFile");
        this.b = wm6Var;
    }

    @Override // defpackage.aj5
    public void onVisitFileFailed(@dza wm6<? super Path, ? super IOException, ? extends FileVisitResult> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "function");
        checkIsNotBuilt();
        checkNotDefined(this.c, "onVisitFileFailed");
        this.c = wm6Var;
    }
}
