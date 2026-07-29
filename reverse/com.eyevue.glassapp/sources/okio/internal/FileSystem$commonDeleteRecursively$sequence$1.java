package okio.internal;

import defpackage.a60;
import defpackage.age;
import defpackage.dza;
import defpackage.jpd;
import defpackage.k1b;
import defpackage.opd;
import defpackage.si3;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: renamed from: okio.internal.-FileSystem$commonDeleteRecursively$sequence$1, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@si3(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
public final class FileSystem$commonDeleteRecursively$sequence$1 extends jpd implements wm6<age<? super Path>, uy2<? super u1h>, Object> {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonDeleteRecursively$sequence$1(FileSystem fileSystem, Path path, uy2<? super FileSystem$commonDeleteRecursively$sequence$1> uy2Var) {
        super(2, uy2Var);
        this.$this_commonDeleteRecursively = fileSystem;
        this.$fileOrDirectory = path;
    }

    @Override // defpackage.wo0
    @dza
    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, uy2Var);
        fileSystem$commonDeleteRecursively$sequence$1.L$0 = obj;
        return fileSystem$commonDeleteRecursively$sequence$1;
    }

    @Override // defpackage.wm6
    @k1b
    public final Object invoke(@dza age<? super Path> ageVar, @k1b uy2<? super u1h> uy2Var) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            opd.throwOnFailure(obj);
            age ageVar = (age) this.L$0;
            FileSystem fileSystem = this.$this_commonDeleteRecursively;
            a60 a60Var = new a60();
            Path path = this.$fileOrDirectory;
            this.label = 1;
            if (FileSystem.collectRecursively(ageVar, fileSystem, a60Var, path, false, true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        return u1h.a;
    }
}
