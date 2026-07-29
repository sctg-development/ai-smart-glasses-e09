package defpackage;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/DirectoryEntriesReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class w64 extends SimpleFileVisitor<Path> {
    public final boolean a;

    @k1b
    public s2c b;

    @dza
    public a60<s2c> c = new a60<>();

    public w64(boolean z) {
        this.a = z;
    }

    public final boolean getFollowLinks() {
        return this.a;
    }

    @dza
    public final List<s2c> readEntries(@dza s2c s2cVar) throws IOException {
        t08.checkNotNullParameter(s2cVar, "directoryNode");
        this.b = s2cVar;
        Files.walkFileTree(s2cVar.getPath(), fu8.a.toVisitOptions(this.a), 1, this);
        this.c.removeFirst();
        a60<s2c> a60Var = this.c;
        this.c = new a60<>();
        return a60Var;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    @dza
    public FileVisitResult preVisitDirectory(@dza Path path, @dza BasicFileAttributes basicFileAttributes) throws IOException {
        t08.checkNotNullParameter(path, "dir");
        t08.checkNotNullParameter(basicFileAttributes, "attrs");
        this.c.add(new s2c(path, basicFileAttributes.fileKey(), this.b));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        t08.checkNotNullExpressionValue(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    @dza
    public FileVisitResult visitFile(@dza Path path, @dza BasicFileAttributes basicFileAttributes) throws IOException {
        t08.checkNotNullParameter(path, "file");
        t08.checkNotNullParameter(basicFileAttributes, "attrs");
        this.c.add(new s2c(path, null, this.b));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(path, basicFileAttributes);
        t08.checkNotNullExpressionValue(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }
}
