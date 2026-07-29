package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class cs4 extends zga {

    @dza
    public static final cs4 b = new cs4();
    public static final int c = 0;

    private cs4() {
        super(null);
    }

    @Override // defpackage.zga
    public boolean contains$ui_release(@dza tga<?> tgaVar) {
        return false;
    }

    @Override // defpackage.zga
    public <T> T get$ui_release(@dza tga<T> tgaVar) {
        throw new IllegalStateException("");
    }

    @Override // defpackage.zga
    /* JADX INFO: renamed from: set$ui_release, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo1089set$ui_release(tga tgaVar, Object obj) {
        set$ui_release((tga<Object>) tgaVar, obj);
    }

    @dza
    public <T> Void set$ui_release(@dza tga<T> tgaVar, T t) {
        throw new IllegalStateException("");
    }
}
