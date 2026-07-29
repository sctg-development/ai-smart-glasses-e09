package defpackage;

import android.content.Context;
import java.util.List;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class zg3<T> implements s8d<Context, sg3<T>> {

    @dza
    public final String a;

    @dza
    public final hkb<T> b;

    @k1b
    public final akd<T> c;

    @dza
    public final gm6<Context, List<yf3<T>>> d;

    @dza
    public final r13 e;

    @dza
    public final Object f;

    @k07("lock")
    @k1b
    public volatile sg3<T> g;

    public static final class a extends ah8 implements dm6<Path> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ zg3<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, zg3<T> zg3Var) {
            super(0);
            this.a = context;
            this.b = zg3Var;
        }

        @Override // defpackage.dm6
        @dza
        public final Path invoke() {
            Path.Companion companion = Path.Companion;
            Context context = this.a;
            t08.checkNotNullExpressionValue(context, "applicationContext");
            String absolutePath = wg3.dataStoreFile(context, this.b.a).getAbsolutePath();
            t08.checkNotNullExpressionValue(absolutePath, "applicationContext.dataS…le(fileName).absolutePath");
            return Path.Companion.get$default(companion, absolutePath, false, 1, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zg3(@dza String str, @dza hkb<T> hkbVar, @k1b akd<T> akdVar, @dza gm6<? super Context, ? extends List<? extends yf3<T>>> gm6Var, @dza r13 r13Var) {
        t08.checkNotNullParameter(str, "fileName");
        t08.checkNotNullParameter(hkbVar, "serializer");
        t08.checkNotNullParameter(gm6Var, "produceMigrations");
        t08.checkNotNullParameter(r13Var, "scope");
        this.a = str;
        this.b = hkbVar;
        this.c = akdVar;
        this.d = gm6Var;
        this.e = r13Var;
        this.f = new Object();
    }

    @Override // defpackage.s8d
    public /* bridge */ /* synthetic */ Object getValue(Context context, pc8 pc8Var) {
        return getValue2(context, (pc8<?>) pc8Var);
    }

    @dza
    /* JADX INFO: renamed from: getValue, reason: avoid collision after fix types in other method */
    public sg3<T> getValue2(@dza Context context, @dza pc8<?> pc8Var) {
        sg3<T> sg3Var;
        t08.checkNotNullParameter(context, "thisRef");
        t08.checkNotNullParameter(pc8Var, "property");
        sg3<T> sg3Var2 = this.g;
        if (sg3Var2 != null) {
            return sg3Var2;
        }
        synchronized (this.f) {
            try {
                if (this.g == null) {
                    Context applicationContext = context.getApplicationContext();
                    vg3 vg3Var = vg3.a;
                    jkb jkbVar = new jkb(FileSystem.SYSTEM, this.b, null, new a(applicationContext, this), 4, null);
                    akd<T> akdVar = this.c;
                    gm6<Context, List<yf3<T>>> gm6Var = this.d;
                    t08.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.g = vg3Var.create(jkbVar, akdVar, gm6Var.invoke(applicationContext), this.e);
                }
                sg3Var = this.g;
                t08.checkNotNull(sg3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return sg3Var;
    }
}
