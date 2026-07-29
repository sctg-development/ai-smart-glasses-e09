package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(26)
public final class is extends ou {
    public static final int n = 0;

    @dza
    public final ParcelFileDescriptor l;

    @k1b
    public final String m;

    public /* synthetic */ is(ParcelFileDescriptor parcelFileDescriptor, rd6 rd6Var, int i, qd6.e eVar, oo3 oo3Var) {
        this(parcelFileDescriptor, rd6Var, i, eVar);
    }

    @Override // defpackage.ou
    @k1b
    public Typeface doLoad$ui_text_release(@k1b Context context) {
        return uvg.a.createFromFileDescriptor(this.l, context, getVariationSettings());
    }

    @Override // defpackage.ou
    @k1b
    public String getCacheKey() {
        return this.m;
    }

    @dza
    public final ParcelFileDescriptor getFileDescriptor() {
        return this.l;
    }

    @dza
    public String toString() {
        return "Font(fileDescriptor=" + this.l + ", weight=" + getWeight() + ", style=" + ((Object) nd6.m3392toStringimpl(mo1790getStyle_LCdwA())) + ')';
    }

    public /* synthetic */ is(ParcelFileDescriptor parcelFileDescriptor, rd6 rd6Var, int i, qd6.e eVar, int i2, oo3 oo3Var) {
        this(parcelFileDescriptor, (i2 & 2) != 0 ? rd6.b.getNormal() : rd6Var, (i2 & 4) != 0 ? nd6.b.m3397getNormal_LCdwA() : i, eVar, null);
    }

    private is(ParcelFileDescriptor parcelFileDescriptor, rd6 rd6Var, int i, qd6.e eVar) {
        super(rd6Var, i, eVar, null);
        this.l = parcelFileDescriptor;
        setTypeface$ui_text_release(doLoad$ui_text_release(null));
    }
}
