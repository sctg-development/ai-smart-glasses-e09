package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class hrc implements s8d<Context, sg3<jrc>> {

    @dza
    public final String a;

    @k1b
    public final akd<jrc> b;

    @dza
    public final gm6<Context, List<yf3<jrc>>> c;

    @dza
    public final r13 d;

    @dza
    public final Object e;

    @k07("lock")
    @k1b
    public volatile sg3<jrc> f;

    public static final class a extends ah8 implements dm6<File> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ hrc b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, hrc hrcVar) {
            super(0);
            this.a = context;
            this.b = hrcVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final File invoke() {
            Context context = this.a;
            t08.checkNotNullExpressionValue(context, "applicationContext");
            return grc.preferencesDataStoreFile(context, this.b.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hrc(@dza String str, @k1b akd<jrc> akdVar, @dza gm6<? super Context, ? extends List<? extends yf3<jrc>>> gm6Var, @dza r13 r13Var) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(gm6Var, "produceMigrations");
        t08.checkNotNullParameter(r13Var, "scope");
        this.a = str;
        this.b = akdVar;
        this.c = gm6Var;
        this.d = r13Var;
        this.e = new Object();
    }

    @Override // defpackage.s8d
    public /* bridge */ /* synthetic */ sg3<jrc> getValue(Context context, pc8 pc8Var) {
        return getValue2(context, (pc8<?>) pc8Var);
    }

    @dza
    /* JADX INFO: renamed from: getValue, reason: avoid collision after fix types in other method */
    public sg3<jrc> getValue2(@dza Context context, @dza pc8<?> pc8Var) {
        sg3<jrc> sg3Var;
        t08.checkNotNullParameter(context, "thisRef");
        t08.checkNotNullParameter(pc8Var, "property");
        sg3<jrc> sg3Var2 = this.f;
        if (sg3Var2 != null) {
            return sg3Var2;
        }
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    Context applicationContext = context.getApplicationContext();
                    frc frcVar = frc.a;
                    akd<jrc> akdVar = this.b;
                    gm6<Context, List<yf3<jrc>>> gm6Var = this.c;
                    t08.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.f = frcVar.create(akdVar, gm6Var.invoke(applicationContext), this.d, new a(applicationContext, this));
                }
                sg3Var = this.f;
                t08.checkNotNull(sg3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return sg3Var;
    }
}
