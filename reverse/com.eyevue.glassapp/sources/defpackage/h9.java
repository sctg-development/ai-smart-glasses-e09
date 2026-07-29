package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.watchfun.voicenotes.R;
import com.watchfun.voicenotes.widget.AiVoiceNoteLoadingView;
import com.watchfun.voicenotes.widget.toolbar.ToolBar;

/* JADX INFO: loaded from: classes6.dex */
public final class h9 implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final AiVoiceNoteLoadingView b;

    @kya
    public final ProgressBar c;

    @kya
    public final ToolBar d;

    @kya
    public final FrameLayout e;

    private h9(@kya RelativeLayout relativeLayout, @kya AiVoiceNoteLoadingView aiVoiceNoteLoadingView, @kya ProgressBar progressBar, @kya ToolBar toolBar, @kya FrameLayout frameLayout) {
        this.a = relativeLayout;
        this.b = aiVoiceNoteLoadingView;
        this.c = progressBar;
        this.d = toolBar;
        this.e = frameLayout;
    }

    @kya
    public static h9 bind(@kya View view) {
        int i = R.id.loadingView;
        AiVoiceNoteLoadingView aiVoiceNoteLoadingView = (AiVoiceNoteLoadingView) view.findViewById(i);
        if (aiVoiceNoteLoadingView != null) {
            i = R.id.progress_bar;
            ProgressBar progressBar = (ProgressBar) view.findViewById(i);
            if (progressBar != null) {
                i = R.id.title_bar;
                ToolBar toolBar = (ToolBar) view.findViewById(i);
                if (toolBar != null) {
                    i = R.id.webViewContainer;
                    FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                    if (frameLayout != null) {
                        return new h9((RelativeLayout) view, aiVoiceNoteLoadingView, progressBar, toolBar, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static h9 inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static h9 inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ai_voice_note_statement, viewGroup, false);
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
