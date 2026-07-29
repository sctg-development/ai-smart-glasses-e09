package defpackage;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes7.dex */
public final class cj5 extends SimpleFileVisitor<Path> {

    @k1b
    public final wm6<Path, BasicFileAttributes, FileVisitResult> a;

    @k1b
    public final wm6<Path, BasicFileAttributes, FileVisitResult> b;

    @k1b
    public final wm6<Path, IOException, FileVisitResult> c;

    @k1b
    public final wm6<Path, IOException, FileVisitResult> d;

    /* JADX WARN: Multi-variable type inference failed */
    public cj5(@k1b wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> wm6Var, @k1b wm6<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> wm6Var2, @k1b wm6<? super Path, ? super IOException, ? extends FileVisitResult> wm6Var3, @k1b wm6<? super Path, ? super IOException, ? extends FileVisitResult> wm6Var4) {
        this.a = wm6Var;
        this.b = wm6Var2;
        this.c = wm6Var3;
        this.d = wm6Var4;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    @dza
    public FileVisitResult postVisitDirectory(@dza Path path, @k1b IOException iOException) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        t08.checkNotNullParameter(path, "dir");
        wm6<Path, IOException, FileVisitResult> wm6Var = this.d;
        if (wm6Var != null && (fileVisitResultInvoke = wm6Var.invoke(path, iOException)) != null) {
            return fileVisitResultInvoke;
        }
        FileVisitResult fileVisitResultPostVisitDirectory = super.postVisitDirectory(path, iOException);
        t08.checkNotNullExpressionValue(fileVisitResultPostVisitDirectory, "postVisitDirectory(...)");
        return fileVisitResultPostVisitDirectory;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    @dza
    public FileVisitResult preVisitDirectory(@dza Path path, @dza BasicFileAttributes basicFileAttributes) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        t08.checkNotNullParameter(path, "dir");
        t08.checkNotNullParameter(basicFileAttributes, "attrs");
        wm6<Path, BasicFileAttributes, FileVisitResult> wm6Var = this.a;
        if (wm6Var != null && (fileVisitResultInvoke = wm6Var.invoke(path, basicFileAttributes)) != null) {
            return fileVisitResultInvoke;
        }
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        t08.checkNotNullExpressionValue(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    @dza
    public FileVisitResult visitFile(@dza Path path, @dza BasicFileAttributes basicFileAttributes) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        t08.checkNotNullParameter(path, "file");
        t08.checkNotNullParameter(basicFileAttributes, "attrs");
        wm6<Path, BasicFileAttributes, FileVisitResult> wm6Var = this.b;
        if (wm6Var != null && (fileVisitResultInvoke = wm6Var.invoke(path, basicFileAttributes)) != null) {
            return fileVisitResultInvoke;
        }
        FileVisitResult fileVisitResultVisitFile = super.visitFile(path, basicFileAttributes);
        t08.checkNotNullExpressionValue(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    @dza
    public FileVisitResult visitFileFailed(@dza Path path, @dza IOException iOException) throws IOException {
        FileVisitResult fileVisitResultInvoke;
        t08.checkNotNullParameter(path, "file");
        t08.checkNotNullParameter(iOException, "exc");
        wm6<Path, IOException, FileVisitResult> wm6Var = this.c;
        if (wm6Var != null && (fileVisitResultInvoke = wm6Var.invoke(path, iOException)) != null) {
            return fileVisitResultInvoke;
        }
        FileVisitResult fileVisitResultVisitFileFailed = super.visitFileFailed(path, iOException);
        t08.checkNotNullExpressionValue(fileVisitResultVisitFileFailed, "visitFileFailed(...)");
        return fileVisitResultVisitFileFailed;
    }
}
