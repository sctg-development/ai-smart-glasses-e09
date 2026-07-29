package defpackage;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.bumptech.glide.request.RequestOptions;

/* JADX INFO: loaded from: classes5.dex */
public final class nu6 implements qi7 {
    @Override // defpackage.qi7
    public void loadImage(Context context, ImageView imageView, String str) {
        a.with(context).load(str).apply(new RequestOptions().priority(Priority.HIGH).fitCenter()).into(imageView);
    }
}
