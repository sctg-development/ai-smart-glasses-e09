package defpackage;

import androidx.compose.foundation.lazy.layout.e;
import vm8.a;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,85:1\n60#1,3:86\n60#1,3:89\n*S KotlinDebug\n*F\n+ 1 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n40#1:86,3\n48#1:89,3\n*E\n"})
@ddf(parameters = 2)
@u55
public abstract class vm8<Interval extends a> {
    public static final int a = 0;

    @u55
    public interface a {

        /* JADX INFO: renamed from: vm8$a$a, reason: collision with other inner class name */
        public static final class C0744a extends ah8 implements gm6 {
            public static final C0744a a = new C0744a();

            public C0744a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            @k1b
            public final Void invoke(int i) {
                return null;
            }
        }

        @k1b
        default gm6<Integer, Object> getKey() {
            return null;
        }

        @dza
        default gm6<Integer, Object> getType() {
            return C0744a.a;
        }
    }

    @k1b
    public final Object getContentType(int i) {
        d08.a<Interval> aVar = getIntervals().get(i);
        return aVar.getValue().getType().invoke(Integer.valueOf(i - aVar.getStartIndex()));
    }

    @dza
    public abstract d08<Interval> getIntervals();

    public final int getItemCount() {
        return getIntervals().getSize();
    }

    @dza
    public final Object getKey(int i) {
        Object objInvoke;
        d08.a<Interval> aVar = getIntervals().get(i);
        int startIndex = i - aVar.getStartIndex();
        gm6<Integer, Object> key = aVar.getValue().getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(startIndex))) == null) ? e.getDefaultLazyLayoutKey(i) : objInvoke;
    }

    public final <T> T withInterval(int i, @dza wm6<? super Integer, ? super Interval, ? extends T> wm6Var) {
        d08.a<Interval> aVar = getIntervals().get(i);
        return wm6Var.invoke(Integer.valueOf(i - aVar.getStartIndex()), aVar.getValue());
    }
}
