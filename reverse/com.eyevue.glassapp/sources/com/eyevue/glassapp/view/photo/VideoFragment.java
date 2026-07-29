package com.eyevue.glassapp.view.photo;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.ExoPlayer;
import com.eyevue.common.R;
import com.eyevue.glassapp.utils.photo.PermissionUtils;
import com.eyevue.glassapp.view.photo.VideoFragment;
import com.watchfun.base.BaseFragment;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dxc;
import defpackage.dza;
import defpackage.f4h;
import defpackage.h1a;
import defpackage.hhc;
import defpackage.k1b;
import defpackage.kd3;
import defpackage.mcc;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.qh5;
import defpackage.qp3;
import defpackage.t08;
import defpackage.tpb;
import defpackage.ts3;
import defpackage.u1h;
import defpackage.ui6;
import defpackage.ulf;
import defpackage.yhc;
import defpackage.zlf;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
@p9f({"SMAP\nVideoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFragment.kt\ncom/eyevue/glassapp/view/photo/VideoFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,318:1\n254#2:319\n*S KotlinDebug\n*F\n+ 1 VideoFragment.kt\ncom/eyevue/glassapp/view/photo/VideoFragment\n*L\n298#1:319\n*E\n"})
@ddf(parameters = 0)
public final class VideoFragment extends BaseMediaFragment<ui6> {

    @dza
    public static final a j1 = new a(null);
    public static final int k1 = 8;

    @dza
    public final String C = "VideoFragment";
    public boolean F;
    public boolean H;

    @k1b
    public ImageView L;
    public float M;

    @k1b
    public ImageView N;
    public boolean Q;

    @k1b
    public ImageView X;

    @k1b
    public ExoPlayer Y;

    @k1b
    public dxc Z;
    public boolean g1;
    public boolean h1;

    @k1b
    public kd3 i1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final VideoFragment newInstance(@k1b String str, int i) {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putInt(com.eyevue.glassapp.view.photo.a.r, i);
            VideoFragment videoFragment = new VideoFragment();
            videoFragment.setArguments(bundle);
            return videoFragment;
        }

        private a() {
        }
    }

    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoFragment videoFragment = VideoFragment.this;
            videoFragment.H = !videoFragment.H;
            ExoPlayer exoPlayer = VideoFragment.this.Y;
            t08.checkNotNull(exoPlayer);
            exoPlayer.setPlayWhenReady(VideoFragment.this.H);
            ExoPlayer exoPlayer2 = VideoFragment.this.Y;
            t08.checkNotNull(exoPlayer2);
            exoPlayer2.getPlaybackState();
            ImageView imageView = VideoFragment.this.L;
            t08.checkNotNull(imageView);
            imageView.setImageResource(VideoFragment.this.H ? R.drawable.ic_control_pause : R.drawable.ic_control_play);
            String str = VideoFragment.this.C;
            StringBuilder sb = new StringBuilder();
            sb.append("当前进度:::");
            ExoPlayer exoPlayer3 = VideoFragment.this.Y;
            t08.checkNotNull(exoPlayer3);
            sb.append(exoPlayer3.getCurrentPosition());
            sb.append(":::");
            sb.append(VideoFragment.this.g1);
            sb.append("::::");
            sb.append(VideoFragment.this.h1);
            com.blankj.utilcode.util.f.e(str, sb.toString());
            ExoPlayer exoPlayer4 = VideoFragment.this.Y;
            t08.checkNotNull(exoPlayer4);
            if (exoPlayer4.getCurrentPosition() == 1 || !VideoFragment.this.h1) {
                ExoPlayer exoPlayer5 = VideoFragment.this.Y;
                t08.checkNotNull(exoPlayer5);
                exoPlayer5.seekTo(200L);
            }
            if (VideoFragment.this.F) {
                VideoFragment.this.F = false;
                ExoPlayer exoPlayer6 = VideoFragment.this.Y;
                t08.checkNotNull(exoPlayer6);
                exoPlayer6.seekTo(0L);
                ExoPlayer exoPlayer7 = VideoFragment.this.Y;
                t08.checkNotNull(exoPlayer7);
                exoPlayer7.setPlayWhenReady(true);
                VideoFragment.this.H = true;
            }
        }
    }

    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!VideoFragment.this.Q) {
                VideoFragment videoFragment = VideoFragment.this;
                ExoPlayer exoPlayer = videoFragment.Y;
                t08.checkNotNull(exoPlayer);
                videoFragment.M = exoPlayer.getVolume();
            }
            VideoFragment videoFragment2 = VideoFragment.this;
            videoFragment2.Q = !videoFragment2.Q;
            ExoPlayer exoPlayer2 = VideoFragment.this.Y;
            t08.checkNotNull(exoPlayer2);
            exoPlayer2.setVolume(VideoFragment.this.Q ? 0.0f : VideoFragment.this.M);
            ImageView imageView = VideoFragment.this.N;
            t08.checkNotNull(imageView);
            imageView.setImageResource(VideoFragment.this.Q ? R.drawable.ic_control_mute : R.drawable.ic_control_unmute);
        }
    }

    public static final class d implements View.OnClickListener {
        public d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1h onClick$lambda$0(VideoFragment videoFragment) {
            videoFragment.e();
            return u1h.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            kd3 kd3Var = VideoFragment.this.i1;
            if (kd3Var != null) {
                kd3Var.dismiss();
            }
            VideoFragment videoFragment = VideoFragment.this;
            FragmentActivity fragmentActivityRequireActivity = VideoFragment.this.requireActivity();
            t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            kd3.a aVar = new kd3.a(fragmentActivityRequireActivity);
            String string = VideoFragment.this.getString(R.string.tips);
            t08.checkNotNullExpressionValue(string, "getString(...)");
            kd3.a dialogTitle = aVar.setDialogTitle(string);
            String string2 = VideoFragment.this.getString(R.string.confirm_delete);
            t08.checkNotNullExpressionValue(string2, "getString(...)");
            kd3.a dialogContent = dialogTitle.setDialogContent(string2);
            String string3 = VideoFragment.this.getString(R.string.cancel);
            t08.checkNotNullExpressionValue(string3, "getString(...)");
            kd3.a dialogLeftButton$default = kd3.a.setDialogLeftButton$default(dialogContent, string3, null, 2, null);
            String string4 = VideoFragment.this.getString(R.string.string_delete);
            t08.checkNotNullExpressionValue(string4, "getString(...)");
            final VideoFragment videoFragment2 = VideoFragment.this;
            videoFragment.i1 = dialogLeftButton$default.setDialogRightButton(string4, new dm6() { // from class: meh
                @Override // defpackage.dm6
                public final Object invoke() {
                    return VideoFragment.d.onClick$lambda$0(videoFragment2);
                }
            }).create();
            kd3 kd3Var2 = VideoFragment.this.i1;
            t08.checkNotNull(kd3Var2);
            kd3Var2.show();
        }
    }

    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PermissionUtils.checkStoragePermission(VideoFragment.this.getContext())) {
                VideoFragment.this.g();
            } else {
                PermissionUtils.requestStoragePermission(VideoFragment.this.getActivity());
            }
        }
    }

    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoFragment.this.requireActivity().finish();
        }
    }

    public static final class g implements yhc.g {
        public g() {
        }

        @Override // yhc.g
        public void onIsPlayingChanged(boolean z) {
            super.onIsPlayingChanged(z);
            if (!z) {
                VideoFragment.this.H = false;
                if (((BaseFragment) VideoFragment.this).binding != null) {
                    ImageView imageView = VideoFragment.this.L;
                    t08.checkNotNull(imageView);
                    imageView.setImageResource(R.drawable.ic_control_play);
                    return;
                }
                return;
            }
            VideoFragment.this.F = false;
            VideoFragment.this.H = true;
            if (((BaseFragment) VideoFragment.this).binding != null) {
                ImageView imageView2 = VideoFragment.this.L;
                t08.checkNotNull(imageView2);
                imageView2.setImageResource(R.drawable.ic_control_pause);
            }
        }

        @Override // yhc.g
        public void onPlaybackStateChanged(int i) {
            super.onPlaybackStateChanged(i);
            if (i == 3) {
                VideoFragment.this.h1 = true;
                return;
            }
            if (i != 4) {
                return;
            }
            VideoFragment.this.F = true;
            VideoFragment.this.H = false;
            if (((BaseFragment) VideoFragment.this).binding != null) {
                ImageView imageView = VideoFragment.this.L;
                t08.checkNotNull(imageView);
                imageView.setImageResource(R.drawable.ic_control_play);
            }
        }

        @Override // yhc.g
        public void onPlayerError(hhc hhcVar) {
            t08.checkNotNullParameter(hhcVar, "error");
            super.onPlayerError(hhcVar);
            com.blankj.utilcode.util.f.e(VideoFragment.this.C, "错误！！！：" + hhcVar.getErrorCodeName() + ":::" + hhcVar.getMessage());
            VideoFragment.this.g1 = true;
        }

        @Override // yhc.g
        public void onPlayerErrorChanged(hhc hhcVar) {
            super.onPlayerErrorChanged(hhcVar);
            if (hhcVar != null) {
                com.blankj.utilcode.util.f.e(VideoFragment.this.C, "2222错误！！！：" + hhcVar.getErrorCodeName() + ":::" + hhcVar.getMessage());
            }
        }
    }

    private final void initMListener() {
        T t = this.binding;
        t08.checkNotNull(t);
        View viewFindViewById = ((ui6) t).f.findViewById(com.eyevue.glassapp.R.id.layout_player_control_view);
        this.L = (ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.iv_video_play);
        this.N = (ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.iv_mute);
        this.X = (ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.iv_delete);
        ImageView imageView = this.L;
        t08.checkNotNull(imageView);
        imageView.setOnClickListener(new b());
        ImageView imageView2 = this.N;
        t08.checkNotNull(imageView2);
        imageView2.setOnClickListener(new c());
        ImageView imageView3 = this.X;
        t08.checkNotNull(imageView3);
        imageView3.setOnClickListener(new d());
        ((ui6) this.binding).d.setOnClickListener(new e());
        T t2 = this.binding;
        t08.checkNotNull(t2);
        ((ui6) t2).c.setOnClickListener(new f());
    }

    @tpb(markerClass = {f4h.class})
    private final void previewVideo(String str) {
        Locale locale = Locale.getDefault();
        t08.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (zlf.contains$default((CharSequence) lowerCase, (CharSequence) "thumbnail", false, 2, (Object) null)) {
            T t = this.binding;
            t08.checkNotNull(t);
            ((ui6) t).b.setVisibility(0);
            T t2 = this.binding;
            t08.checkNotNull(t2);
            ((ui6) t2).d.setVisibility(8);
        } else {
            T t3 = this.binding;
            t08.checkNotNull(t3);
            ((ui6) t3).b.setVisibility(8);
            T t4 = this.binding;
            t08.checkNotNull(t4);
            ((ui6) t4).d.setVisibility(0);
        }
        T t5 = this.binding;
        t08.checkNotNull(t5);
        ((ui6) t5).f.setVisibility(0);
        T t6 = this.binding;
        t08.checkNotNull(t6);
        ((ui6) t6).f.setUseController(true);
        T t7 = this.binding;
        t08.checkNotNull(t7);
        ((ui6) t7).f.showController();
        this.c = Uri.parse(str);
        qh5.a aVar = new qh5.a();
        qp3 mp4ExtractorFlags = new qp3().setMp4ExtractorFlags(1);
        t08.checkNotNullExpressionValue(mp4ExtractorFlags, "setMp4ExtractorFlags(...)");
        this.Z = new dxc.b(aVar, mp4ExtractorFlags).createMediaSource(h1a.fromUri(this.c));
        this.Y = new ExoPlayer.b(requireContext()).setHandleAudioBecomingNoisy(true).setRenderersFactory(new ts3(requireContext()).setEnableDecoderFallback(true)).build();
        T t8 = this.binding;
        t08.checkNotNull(t8);
        ((ui6) t8).f.setPlayer(this.Y);
        T t9 = this.binding;
        t08.checkNotNull(t9);
        ((ui6) t9).f.setUseArtwork(false);
        T t10 = this.binding;
        t08.checkNotNull(t10);
        ((ui6) t10).f.setDefaultArtwork(null);
        ExoPlayer exoPlayer = this.Y;
        t08.checkNotNull(exoPlayer);
        dxc dxcVar = this.Z;
        t08.checkNotNull(dxcVar);
        exoPlayer.setMediaSource(dxcVar);
        ExoPlayer exoPlayer2 = this.Y;
        t08.checkNotNull(exoPlayer2);
        exoPlayer2.prepare();
        ExoPlayer exoPlayer3 = this.Y;
        t08.checkNotNull(exoPlayer3);
        exoPlayer3.addListener(new g());
        T t11 = this.binding;
        t08.checkNotNull(t11);
        ((ui6) t11).f.setPlayer(this.Y);
        ((ui6) this.binding).C.setText(this.c.getLastPathSegment());
        resetOperationEnable();
    }

    private final void resetOperationEnable() {
        CopyOnWriteArrayList<Uri> filterPhotoListLiveData = mcc.a.getFilterPhotoListLiveData();
        if (filterPhotoListLiveData != null) {
            Iterator<Uri> it = filterPhotoListLiveData.iterator();
            t08.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String string = it.next().toString();
                String str = this.b;
                t08.checkNotNullExpressionValue(str, "curFileUri");
                if (t08.areEqual(string, ulf.replace$default(str, "_filter", "", false, 4, (Object) null))) {
                    ((ui6) this.binding).d.setVisibility(8);
                    ImageView imageView = this.X;
                    t08.checkNotNull(imageView);
                    imageView.setVisibility(8);
                    return;
                }
            }
        }
        FrameLayout frameLayout = ((ui6) this.binding).b;
        t08.checkNotNullExpressionValue(frameLayout, "flThumbnail");
        if (frameLayout.getVisibility() == 0) {
            ((ui6) this.binding).d.setVisibility(8);
        } else {
            ((ui6) this.binding).d.setVisibility(0);
        }
        ImageView imageView2 = this.X;
        t08.checkNotNull(imageView2);
        imageView2.setVisibility(0);
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void f(int i) {
        super.f(i);
        if (i < 0 || i >= 100) {
            T t = this.binding;
            t08.checkNotNull(t);
            ((ui6) t).b.setVisibility(8);
            T t2 = this.binding;
            t08.checkNotNull(t2);
            ((ui6) t2).d.setVisibility(0);
        } else {
            T t3 = this.binding;
            t08.checkNotNull(t3);
            ((ui6) t3).b.setVisibility(0);
            T t4 = this.binding;
            t08.checkNotNull(t4);
            ((ui6) t4).d.setVisibility(8);
        }
        T t5 = this.binding;
        t08.checkNotNull(t5);
        ((ui6) t5).m.setCurrent(i);
    }

    @Override // com.watchfun.base.BaseFragment
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ui6 provideViewBinding(@k1b ViewGroup viewGroup) {
        ui6 ui6VarInflate = ui6.inflate(getLayoutInflater(), viewGroup, false);
        t08.checkNotNullExpressionValue(ui6VarInflate, "inflate(...)");
        return ui6VarInflate;
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        initMListener();
        String str = this.b;
        t08.checkNotNullExpressionValue(str, "curFileUri");
        previewVideo(str);
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ExoPlayer exoPlayer = this.Y;
        if (exoPlayer != null) {
            t08.checkNotNull(exoPlayer);
            exoPlayer.setPlayWhenReady(false);
            ExoPlayer exoPlayer2 = this.Y;
            t08.checkNotNull(exoPlayer2);
            exoPlayer2.stop();
            ExoPlayer exoPlayer3 = this.Y;
            t08.checkNotNull(exoPlayer3);
            exoPlayer3.release();
            this.Y = null;
        }
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ExoPlayer exoPlayer = this.Y;
        if (exoPlayer != null) {
            t08.checkNotNull(exoPlayer);
            exoPlayer.setPlayWhenReady(false);
            this.H = false;
            ImageView imageView = this.L;
            t08.checkNotNull(imageView);
            imageView.setImageResource(R.drawable.ic_control_play);
        }
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        ExoPlayer exoPlayer;
        super.onStart();
        com.blankj.utilcode.util.f.e(this.C, "onStart");
        if (this.Z == null || (exoPlayer = this.Y) == null) {
            return;
        }
        t08.checkNotNull(exoPlayer);
        dxc dxcVar = this.Z;
        t08.checkNotNull(dxcVar);
        exoPlayer.setMediaSource(dxcVar);
        ExoPlayer exoPlayer2 = this.Y;
        t08.checkNotNull(exoPlayer2);
        exoPlayer2.prepare();
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void setCurrentPosition(int i) {
        this.d = i;
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void updateMedia(@dza String str) {
        t08.checkNotNullParameter(str, "filePath");
        super.updateMedia(str);
        this.b = str;
        previewVideo(str);
    }
}
