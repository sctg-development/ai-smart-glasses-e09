package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class d88 {

    @dza
    public final fp4 a;
    public boolean b;

    public /* synthetic */ class a extends eo6 implements wm6<hhe, Integer, Boolean> {
        public a(Object obj) {
            super(2, obj, d88.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean invoke(hhe hheVar, int i) {
            t08.checkNotNullParameter(hheVar, "p0");
            return Boolean.valueOf(((d88) this.receiver).readIfAbsent(hheVar, i));
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Boolean invoke(hhe hheVar, Integer num) {
            return invoke(hheVar, num.intValue());
        }
    }

    public d88(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        this.a = new fp4(hheVar, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readIfAbsent(hhe hheVar, int i) {
        boolean z = !hheVar.isElementOptional(i) && hheVar.getElementDescriptor(i).isNullable();
        this.b = z;
        return z;
    }

    public final boolean isUnmarkedNull$kotlinx_serialization_json() {
        return this.b;
    }

    public final void mark$kotlinx_serialization_json(int i) {
        this.a.mark(i);
    }

    public final int nextUnmarkedIndex$kotlinx_serialization_json() {
        return this.a.nextUnmarkedIndex();
    }
}
