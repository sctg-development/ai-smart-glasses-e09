package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class qa implements qfh {

    @kya
    public final ToolBar C;

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final SeekBar e;

    @kya
    public final SeekBar f;

    @kya
    public final SeekBar m;

    private qa(@kya LinearLayout rootView, @kya ImageView ivCall, @kya ImageView ivMedia, @kya ImageView ivSystem, @kya SeekBar pbCall, @kya SeekBar pbMedia, @kya SeekBar pbSystem, @kya ToolBar toolbar) {
        this.a = rootView;
        this.b = ivCall;
        this.c = ivMedia;
        this.d = ivSystem;
        this.e = pbCall;
        this.f = pbMedia;
        this.m = pbSystem;
        this.C = toolbar;
    }

    @kya
    public static qa bind(@kya View rootView) {
        int i = R.id.iv_call;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.iv_media;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.iv_system;
                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.pb_call;
                    SeekBar seekBar = (SeekBar) sfh.findChildViewById(rootView, i);
                    if (seekBar != null) {
                        i = R.id.pb_media;
                        SeekBar seekBar2 = (SeekBar) sfh.findChildViewById(rootView, i);
                        if (seekBar2 != null) {
                            i = R.id.pb_system;
                            SeekBar seekBar3 = (SeekBar) sfh.findChildViewById(rootView, i);
                            if (seekBar3 != null) {
                                i = R.id.toolbar;
                                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                                if (toolBar != null) {
                                    return new qa((LinearLayout) rootView, imageView, imageView2, imageView3, seekBar, seekBar2, seekBar3, toolBar);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static qa inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static qa inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_quick_volume, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
