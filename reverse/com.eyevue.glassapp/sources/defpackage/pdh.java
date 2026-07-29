package defpackage;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.a;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class pdh extends heh<ParcelFileDescriptor> {
    public pdh(Context context) {
        this(a.get(context).getBitmapPool());
    }

    public pdh(y11 y11Var) {
        super(y11Var, new heh.g());
    }
}
