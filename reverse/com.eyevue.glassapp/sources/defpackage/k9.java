package defpackage;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class k9 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final TextureView c;

    @kya
    public final ToolBar d;

    private k9(@kya RelativeLayout rootView, @kya ImageView btnCamera, @kya TextureView textureView, @kya ToolBar toolbar) {
        this.a = rootView;
        this.b = btnCamera;
        this.c = textureView;
        this.d = toolbar;
    }

    @kya
    public static k9 bind(@kya View rootView) {
        int i = R.id.btn_camera;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.textureView;
            TextureView textureView = (TextureView) sfh.findChildViewById(rootView, i);
            if (textureView != null) {
                i = R.id.toolbar;
                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                if (toolBar != null) {
                    return new k9((RelativeLayout) rootView, imageView, textureView, toolBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static k9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static k9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_camera_preview, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
