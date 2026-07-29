package defpackage;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/core/graphics/PathKt\n*L\n1#1,80:1\n43#1,3:81\n*S KotlinDebug\n*F\n+ 1 Path.kt\nandroidx/core/graphics/PathKt\n*L\n60#1:81,3\n*E\n"})
@nrf({"ClassVerificationFailure"})
public final class n2c {
    @dza
    public static final Path and(@dza Path path, @dza Path path2) {
        Path path3 = new Path();
        path3.op(path, path2, Path.Op.INTERSECT);
        return path3;
    }

    @smd(26)
    @dza
    public static final Iterable<d3c> flatten(@dza Path path, float f) {
        return i3c.flatten(path, f);
    }

    public static /* synthetic */ Iterable flatten$default(Path path, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.5f;
        }
        return flatten(path, f);
    }

    @dza
    public static final Path minus(@dza Path path, @dza Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.DIFFERENCE);
        return path3;
    }

    @dza
    public static final Path or(@dza Path path, @dza Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.UNION);
        return path3;
    }

    @dza
    public static final Path plus(@dza Path path, @dza Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.UNION);
        return path3;
    }

    @dza
    public static final Path xor(@dza Path path, @dza Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.XOR);
        return path3;
    }
}
