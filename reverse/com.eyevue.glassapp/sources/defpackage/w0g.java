package defpackage;

import com.google.auto.value.AutoValue;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
@mkh
@nrf({"SupportAnnotationUsage"})
public final class w0g {
    public static final w0g b = new w0g();
    public final CopyOnWriteArrayList<AtomicReference<c>> a = new CopyOnWriteArrayList<>();

    @AutoValue
    public static abstract class a {
        public static a d(@l1b u61 u61Var, boolean z, int i, int i2, int i3) {
            return new kk0(u61Var, z, i, i2, i3);
        }

        @l1b
        public static a e(@l1b u61 u61Var, poh.b bVar, g15 g15Var) {
            v61 unchangedNames = g15Var.getUnchangedNames();
            if (unchangedNames == null) {
                return null;
            }
            return d(u61Var, bVar == poh.b.SUCCESS, unchangedNames.getHashCount(), unchangedNames.getBits().getBitmap().size(), unchangedNames.getBits().getPadding());
        }

        public abstract boolean a();

        public abstract int b();

        @l1b
        public abstract u61 c();

        public abstract int f();

        public abstract int g();
    }

    @AutoValue
    public static abstract class b {
        public static b b(int i, int i2, String str, String str2, @l1b a aVar) {
            return new lk0(i, i2, str, str2, aVar);
        }

        public static b e(int i, g15 g15Var, hh3 hh3Var, @l1b u61 u61Var, poh.b bVar) {
            return b(i, g15Var.getCount(), hh3Var.getProjectId(), hh3Var.getDatabaseId(), a.e(u61Var, bVar, g15Var));
        }

        @l1b
        public abstract a a();

        public abstract String c();

        public abstract int d();

        public abstract int f();

        public abstract String g();
    }

    public interface c {
        @c00
        void onExistenceFilterMismatch(@kya b bVar);
    }

    private w0g() {
    }

    @kya
    public static w0g c() {
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addExistenceFilterMismatchListener$0(AtomicReference atomicReference) {
        atomicReference.set(null);
        this.a.remove(atomicReference);
    }

    public vx8 b(@kya c cVar) {
        dqc.checkNotNull(cVar, "a null listener is not allowed");
        final AtomicReference<c> atomicReference = new AtomicReference<>(cVar);
        this.a.add(atomicReference);
        return new vx8() { // from class: v0g
            @Override // defpackage.vx8
            public final void remove() {
                this.a.lambda$addExistenceFilterMismatchListener$0(atomicReference);
            }
        };
    }

    public void d(@kya b bVar) {
        Iterator<AtomicReference<c>> it = this.a.iterator();
        while (it.hasNext()) {
            c cVar = it.next().get();
            if (cVar != null) {
                cVar.onExistenceFilterMismatch(bVar);
            }
        }
    }
}
