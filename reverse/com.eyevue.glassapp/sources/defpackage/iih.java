package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class iih<T> implements rw8.b<T>, e4f {
    public int[] a;
    public a b;

    public static final class a extends rd3<View, Object> {
        public a(@kya View view) {
            super(view);
        }

        @Override // defpackage.rd3
        public void a(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onLoadFailed(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onResourceReady(@kya Object obj, @l1b jog<? super Object> jogVar) {
        }
    }

    public iih() {
    }

    @Override // rw8.b
    @l1b
    public int[] getPreloadSize(@kya T t, int i, int i2) {
        int[] iArr = this.a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // defpackage.e4f
    public void onSizeReady(int i, int i2) {
        this.a = new int[]{i, i2};
        this.b = null;
    }

    public void setView(@kya View view) {
        if (this.a == null && this.b == null) {
            a aVar = new a(view);
            this.b = aVar;
            aVar.getSize(this);
        }
    }

    public iih(@kya View view) {
        a aVar = new a(view);
        this.b = aVar;
        aVar.getSize(this);
    }
}
