package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public final class q38 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    private q38(@kya RelativeLayout relativeLayout, @kya ImageView imageView) {
        this.a = relativeLayout;
        this.b = imageView;
    }

    @kya
    public static q38 bind(@kya View view) {
        int i = R.id.iv_volume;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            return new q38((RelativeLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static q38 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static q38 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_meeting_volume_level, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
