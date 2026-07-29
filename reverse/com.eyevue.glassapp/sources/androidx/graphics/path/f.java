package androidx.graphics.path;

import android.graphics.PointF;
import defpackage.dza;
import defpackage.fb8;
import defpackage.p9f;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPathSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathSegment.kt\nandroidx/graphics/path/PathSegmentUtilities\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,138:1\n26#2:139\n26#2:140\n*S KotlinDebug\n*F\n+ 1 PathSegment.kt\nandroidx/graphics/path/PathSegmentUtilities\n*L\n130#1:139\n137#1:140\n*E\n"})
@fb8(name = "PathSegmentUtilities")
public final class f {

    @dza
    public static final e a = new e(e.a.Done, new PointF[0], 0.0f);

    @dza
    public static final e b = new e(e.a.Close, new PointF[0], 0.0f);

    @dza
    public static final e getCloseSegment() {
        return b;
    }

    @dza
    public static final e getDoneSegment() {
        return a;
    }
}
