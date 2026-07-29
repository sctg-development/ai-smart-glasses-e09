package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.widget.TextView;
import com.bumptech.glide.RequestBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ru6 extends a3 {
    public final b a;

    public class a implements c {
        public final /* synthetic */ zld a;

        public a(zld zldVar) {
            this.a = zldVar;
        }

        @Override // ru6.c
        public void cancel(@kya kxf<?> kxfVar) {
            this.a.clear(kxfVar);
        }

        @Override // ru6.c
        @kya
        public RequestBuilder<Drawable> load(@kya h90 h90Var) {
            return this.a.load(h90Var.getDestination());
        }
    }

    public static class b extends i90 {
        public final c a;
        public final Map<h90, kxf<?>> b = new HashMap(2);

        public class a extends hd3<Drawable> {
            public final h90 d;

            public a(h90 h90Var) {
                this.d = h90Var;
            }

            @Override // defpackage.kxf
            public void onLoadCleared(@l1b Drawable drawable) {
                if (this.d.isAttached()) {
                    this.d.clearResult();
                }
            }

            @Override // defpackage.hd3, defpackage.kxf
            public void onLoadFailed(@l1b Drawable drawable) {
                if (b.this.b.remove(this.d) == null || drawable == null || !this.d.isAttached()) {
                    return;
                }
                gj4.applyIntrinsicBoundsIfEmpty(drawable);
                this.d.setResult(drawable);
            }

            @Override // defpackage.hd3, defpackage.kxf
            public void onLoadStarted(@l1b Drawable drawable) {
                if (drawable == null || !this.d.isAttached()) {
                    return;
                }
                gj4.applyIntrinsicBoundsIfEmpty(drawable);
                this.d.setResult(drawable);
            }

            @Override // defpackage.kxf
            public /* bridge */ /* synthetic */ void onResourceReady(@kya Object obj, @l1b jog jogVar) {
                onResourceReady((Drawable) obj, (jog<? super Drawable>) jogVar);
            }

            public void onResourceReady(@kya Drawable drawable, @l1b jog<? super Drawable> jogVar) {
                if (b.this.b.remove(this.d) == null || !this.d.isAttached()) {
                    return;
                }
                gj4.applyIntrinsicBoundsIfEmpty(drawable);
                this.d.setResult(drawable);
            }
        }

        public b(@kya c cVar) {
            this.a = cVar;
        }

        @Override // defpackage.i90
        public void cancel(@kya h90 h90Var) {
            kxf<?> kxfVarRemove = this.b.remove(h90Var);
            if (kxfVarRemove != null) {
                this.a.cancel(kxfVarRemove);
            }
        }

        @Override // defpackage.i90
        public void load(@kya h90 h90Var) {
            a aVar = new a(h90Var);
            this.b.put(h90Var, aVar);
            this.a.load(h90Var).into(aVar);
        }

        @Override // defpackage.i90
        @l1b
        public Drawable placeholder(@kya h90 h90Var) {
            return null;
        }
    }

    public interface c {
        void cancel(@kya kxf<?> kxfVar);

        @kya
        RequestBuilder<Drawable> load(@kya h90 h90Var);
    }

    public ru6(@kya c cVar) {
        this.a = new b(cVar);
    }

    @kya
    public static ru6 create(@kya Context context) {
        return create(com.bumptech.glide.a.with(context));
    }

    @Override // defpackage.a3, defpackage.lh9
    public void afterSetText(@kya TextView textView) {
        k90.schedule(textView);
    }

    @Override // defpackage.a3, defpackage.lh9
    public void beforeSetText(@kya TextView textView, @kya Spanned spanned) {
        k90.unschedule(textView);
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureConfiguration(@kya eh9.b bVar) {
        bVar.asyncDrawableLoader(this.a);
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureSpansFactory(@kya nh9.a aVar) {
        aVar.setFactory(rf7.class, new cj7());
    }

    @kya
    public static ru6 create(@kya zld zldVar) {
        return create(new a(zldVar));
    }

    @kya
    public static ru6 create(@kya c cVar) {
        return new ru6(cVar);
    }
}
