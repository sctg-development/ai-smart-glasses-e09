package defpackage;

import android.content.Context;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes5.dex */
public final class jec implements qi7 {
    @Override // defpackage.qi7
    public void loadImage(Context context, ImageView imageView, String str) {
        Picasso.with(context).load(str).priority(Picasso.Priority.HIGH).centerInside().into(imageView);
    }
}
