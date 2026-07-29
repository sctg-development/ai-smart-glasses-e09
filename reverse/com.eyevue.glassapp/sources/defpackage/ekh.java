package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.view.photo.AdvancedPhotoView;
import com.eyevue.glassapp.view.photo.CropOverlayView;

/* JADX INFO: loaded from: classes4.dex */
public final class ekh implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final CropOverlayView b;

    @kya
    public final AdvancedPhotoView c;

    @kya
    public final AdvancedPhotoView d;

    private ekh(@kya ConstraintLayout rootView, @kya CropOverlayView covPhotoView, @kya AdvancedPhotoView filterPhotoView, @kya AdvancedPhotoView originPhotoView) {
        this.a = rootView;
        this.b = covPhotoView;
        this.c = filterPhotoView;
        this.d = originPhotoView;
    }

    @kya
    public static ekh bind(@kya View rootView) {
        int i = R.id.cov_photo_view;
        CropOverlayView cropOverlayView = (CropOverlayView) sfh.findChildViewById(rootView, i);
        if (cropOverlayView != null) {
            i = R.id.filter_photo_view;
            AdvancedPhotoView advancedPhotoView = (AdvancedPhotoView) sfh.findChildViewById(rootView, i);
            if (advancedPhotoView != null) {
                i = R.id.origin_photo_view;
                AdvancedPhotoView advancedPhotoView2 = (AdvancedPhotoView) sfh.findChildViewById(rootView, i);
                if (advancedPhotoView2 != null) {
                    return new ekh((ConstraintLayout) rootView, cropOverlayView, advancedPhotoView, advancedPhotoView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ekh inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ekh inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.viewstub_fm_image_item1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
