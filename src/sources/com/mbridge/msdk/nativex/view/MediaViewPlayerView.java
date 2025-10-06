package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.nativex.listener.InterfaceC7890a;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.view.MyImageView;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class MediaViewPlayerView extends LinearLayout implements VideoPlayerStatusListener {

    /* renamed from: F */
    private static Handler f22060F = new Handler();

    /* renamed from: A */
    private String f22061A;

    /* renamed from: B */
    private String f22062B;

    /* renamed from: C */
    private CampaignEx f22063C;

    /* renamed from: D */
    private InterfaceC7890a f22064D;

    /* renamed from: E */
    private Timer f22065E;

    /* renamed from: G */
    private C8522a f22066G;

    /* renamed from: H */
    private VideoNativePlayer f22067H;

    /* renamed from: I */
    private C7925a f22068I;

    /* renamed from: J */
    private AdSession f22069J;

    /* renamed from: K */
    private MediaEvents f22070K;

    /* renamed from: L */
    private boolean f22071L;

    /* renamed from: a */
    private boolean f22072a;

    /* renamed from: b */
    private boolean f22073b;

    /* renamed from: c */
    private boolean f22074c;

    /* renamed from: d */
    private boolean f22075d;

    /* renamed from: e */
    private boolean f22076e;

    /* renamed from: f */
    private boolean f22077f;

    /* renamed from: g */
    private boolean f22078g;

    /* renamed from: h */
    private boolean f22079h;

    /* renamed from: i */
    private boolean f22080i;

    /* renamed from: j */
    private boolean f22081j;

    /* renamed from: k */
    private boolean f22082k;

    /* renamed from: l */
    private volatile int f22083l;

    /* renamed from: m */
    private boolean f22084m;

    /* renamed from: n */
    private boolean f22085n;

    /* renamed from: o */
    private TextureView f22086o;

    /* renamed from: p */
    private LinearLayout f22087p;

    /* renamed from: q */
    private Surface f22088q;

    /* renamed from: r */
    private ProgressBar f22089r;

    /* renamed from: s */
    private MyImageView f22090s;

    /* renamed from: t */
    private ImageView f22091t;

    /* renamed from: u */
    private ImageView f22092u;

    /* renamed from: v */
    private ImageView f22093v;

    /* renamed from: w */
    private ImageView f22094w;

    /* renamed from: x */
    private View f22095x;

    /* renamed from: y */
    private AnimationDrawable f22096y;

    /* renamed from: z */
    private AlphaAnimation f22097z;

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingEnd() {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingStart(String str) {
    }

    public void setMediaViewPlayListener(C7925a c7925a) {
        this.f22068I = c7925a;
    }

    public MediaViewPlayerView(Context context) {
        super(context);
        this.f22072a = false;
        this.f22073b = false;
        this.f22074c = false;
        this.f22075d = false;
        this.f22076e = false;
        this.f22077f = false;
        this.f22078g = false;
        this.f22079h = true;
        this.f22080i = false;
        this.f22081j = true;
        this.f22082k = false;
        this.f22083l = -1;
        this.f22084m = true;
        this.f22085n = true;
        this.f22069J = null;
        this.f22070K = null;
        this.f22071L = false;
        m27205a();
    }

    public MediaViewPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22072a = false;
        this.f22073b = false;
        this.f22074c = false;
        this.f22075d = false;
        this.f22076e = false;
        this.f22077f = false;
        this.f22078g = false;
        this.f22079h = true;
        this.f22080i = false;
        this.f22081j = true;
        this.f22082k = false;
        this.f22083l = -1;
        this.f22084m = true;
        this.f22085n = true;
        this.f22069J = null;
        this.f22070K = null;
        this.f22071L = false;
        m27205a();
    }

    /* renamed from: a */
    private void m27205a() {
        try {
            m27212c();
            m27209b();
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    /* renamed from: b */
    private void m27209b() {
        VideoNativePlayer videoNativePlayer = new VideoNativePlayer();
        this.f22067H = videoNativePlayer;
        videoNativePlayer.setSelfVideoFeedsPlayerListener(this);
    }

    /* renamed from: c */
    private void m27212c() {
        try {
            View inflate = LayoutInflater.from(getContext()).inflate(C7745t.m26412a(getContext(), "mbridge_nativex_playerview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            if (inflate != null) {
                this.f22087p = (LinearLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_ll_loading", "id"));
                TextureView textureView = (TextureView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_textureview", "id"));
                this.f22086o = textureView;
                textureView.setKeepScreenOn(true);
                this.f22086o.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC7926b());
                this.f22089r = (ProgressBar) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_progress", "id"));
                this.f22090s = (MyImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_iv_playend_pic", "id"));
                this.f22091t = (ImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_iv_play", "id"));
                this.f22092u = (ImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_iv_pause", "id"));
                this.f22093v = (ImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_iv_sound", "id"));
                this.f22095x = inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_view_cover", "id"));
                ImageView imageView = (ImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_iv_sound_animation", "id"));
                this.f22094w = imageView;
                AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
                this.f22096y = animationDrawable;
                animationDrawable.start();
                m27214d();
                addView(inflate, -1, -1);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public boolean initPlayerViewData(String str, CampaignEx campaignEx, boolean z, VideoPlayerStatusListener videoPlayerStatusListener, C8522a c8522a, String str2) {
        try {
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
            this.f22072a = false;
        }
        if (TextUtils.isEmpty(str) || campaignEx == null) {
            return false;
        }
        this.f22062B = str;
        this.f22073b = z;
        this.f22063C = campaignEx;
        this.f22066G = c8522a;
        this.f22061A = str2;
        this.f22067H.initParameter(campaignEx.getVideoUrlEncode(), true, this.f22081j, this.f22090s, videoPlayerStatusListener);
        try {
            CampaignEx campaignEx2 = this.f22063C;
            if (campaignEx2 != null) {
                String imageUrl = campaignEx2.getImageUrl();
                if (!C7722ak.m26317a(imageUrl) && getContext() != null) {
                    if (C7617b.m25692a(getContext()).m25706b(imageUrl)) {
                        Bitmap m25702a = C7617b.m25692a(C7535b.m25216d().m25238g()).m25702a(imageUrl);
                        MyImageView myImageView = this.f22090s;
                        if (myImageView != null && m25702a != null) {
                            myImageView.setImageUrl(imageUrl);
                            this.f22090s.setImageBitmap(m25702a);
                            this.f22090s.setVisibility(0);
                        }
                    } else {
                        C7617b.m25692a(getContext()).m25705a(imageUrl, new InterfaceC7618c() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.6
                            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                            public final void onFailedLoad(String str3, String str4) {
                            }

                            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                            public final void onSuccessLoad(Bitmap bitmap, String str3) {
                                if (MediaViewPlayerView.this.f22090s == null || bitmap == null) {
                                    return;
                                }
                                MediaViewPlayerView.this.f22090s.setImageUrl(str3);
                                MediaViewPlayerView.this.f22090s.setImageBitmap(bitmap);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
        this.f22072a = true;
        return true;
    }

    public void playVideo() {
        MediaEvents mediaEvents;
        try {
            if (this.f22072a && this.f22067H != null) {
                if (!this.f22078g) {
                    m27217e();
                    return;
                }
                if ((!TextUtils.isEmpty(this.f22062B) && this.f22062B.startsWith("http")) || this.f22062B.startsWith("https")) {
                    this.f22062B = m27234m();
                }
                m27221f();
                this.f22067H.play(getContext(), this.f22062B, this.f22088q);
                if ((this.f22077f || this.f22076e) && (mediaEvents = this.f22070K) != null) {
                    this.f22077f = false;
                    mediaEvents.resume();
                }
                if (this.f22082k) {
                    this.f22067H.openSound();
                } else {
                    this.f22067H.closeSound();
                }
                this.f22074c = false;
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public void startOrPlayVideo() {
        MediaEvents mediaEvents;
        try {
            if (!this.f22078g) {
                m27217e();
                return;
            }
            if (!hasPrepare()) {
                playVideo();
                return;
            }
            try {
                if (this.f22067H == null) {
                    return;
                }
                m27221f();
                if (this.f22080i) {
                    this.f22067H.start(this.f22088q);
                    this.f22080i = false;
                } else {
                    this.f22067H.start();
                }
                if ((this.f22077f || this.f22076e) && (mediaEvents = this.f22070K) != null) {
                    this.f22077f = false;
                    mediaEvents.resume();
                }
            } catch (Throwable th) {
                C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void pause() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                videoNativePlayer.pause();
                this.f22077f = true;
            }
            MediaEvents mediaEvents = this.f22070K;
            if (mediaEvents != null) {
                mediaEvents.pause();
            }
            m27224h();
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public void stop() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                videoNativePlayer.stop();
            }
            m27224h();
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void release() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                videoNativePlayer.releasePlayer();
                this.f22067H = null;
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public boolean hasPrepare() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                return videoNativePlayer.hasPrepare();
            }
            return false;
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean isComplete() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                return videoNativePlayer.isComplete();
            }
            return false;
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean isPlaying() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                return videoNativePlayer.isPlaying();
            }
            return false;
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public void openSound() {
        this.f22082k = true;
        try {
            if (this.f22067H != null) {
                this.f22093v.setImageResource(C7745t.m26412a(getContext(), "mbridge_nativex_sound_open", "drawable"));
                this.f22067H.openSound();
            }
            try {
                MediaEvents mediaEvents = this.f22070K;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(1.0f);
                }
            } catch (IllegalArgumentException e2) {
                C7712aa.m26192a("OMSDK", e2.getMessage());
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public void closeSound() {
        this.f22082k = false;
        try {
            if (this.f22067H != null) {
                this.f22093v.setImageResource(C7745t.m26412a(getContext(), "mbridge_nativex_sound_close", "drawable"));
                this.f22067H.closeSound();
            }
            try {
                MediaEvents mediaEvents = this.f22070K;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(0.0f);
                }
            } catch (IllegalArgumentException e2) {
                C7712aa.m26192a("OMSDK", e2.getMessage());
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setIsFrontDesk(boolean z) {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                videoNativePlayer.setIsFrontDesk(z);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public boolean halfLoadingViewisVisible() {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                return videoNativePlayer.loadingViewIsVisible();
            }
            return false;
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public void setIsComplete(boolean z) {
        try {
            VideoNativePlayer videoNativePlayer = this.f22067H;
            if (videoNativePlayer != null) {
                videoNativePlayer.setIsComplete(z);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setEnterFullScreen() {
        try {
            C7712aa.m26195b("MediaViewPlayerView", "setEnterFullScreen");
            this.f22075d = true;
            this.f22079h = true;
            this.f22093v.setVisibility(0);
            m27224h();
        } catch (Throwable th) {
            C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void setExitFullScreen() {
        try {
            this.f22075d = false;
            this.f22074c = false;
            this.f22093v.setVisibility(8);
            m27222g();
            m27221f();
        } catch (Throwable th) {
            C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public boolean curIsFullScreen() {
        return this.f22075d;
    }

    public void setIsActivePause(boolean z) {
        this.f22076e = z;
    }

    public boolean getIsActiviePause() {
        return this.f22076e;
    }

    public Campaign getCampaign() {
        return this.f22063C;
    }

    public void setAllowLoopPlay(boolean z) {
        this.f22081j = z;
    }

    public void setOnMediaViewPlayerViewListener(InterfaceC7890a interfaceC7890a) {
        this.f22064D = interfaceC7890a;
    }

    /* renamed from: d */
    private void m27214d() {
        this.f22093v.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    if (MediaViewPlayerView.this.f22082k) {
                        MediaViewPlayerView.this.closeSound();
                        if (MediaViewPlayerView.this.f22064D != null) {
                            MediaViewPlayerView.this.f22064D.mo27092a();
                        }
                    } else {
                        MediaViewPlayerView.this.openSound();
                        if (MediaViewPlayerView.this.f22064D != null) {
                            MediaViewPlayerView.this.f22064D.mo27094b();
                        }
                    }
                } catch (Throwable th) {
                    C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
                }
            }
        });
        this.f22092u.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    MediaViewPlayerView.this.pause();
                    MediaViewPlayerView.this.f22091t.setVisibility(0);
                    MediaViewPlayerView.this.m27227i();
                    MediaViewPlayerView.this.m27230k();
                    if (MediaViewPlayerView.this.f22064D != null) {
                        MediaViewPlayerView.this.f22064D.mo27096c();
                    }
                    MediaViewPlayerView.this.f22076e = true;
                } catch (Throwable th) {
                    C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
                }
            }
        });
        this.f22091t.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaViewPlayerView.this.onClickPlayButton();
            }
        });
    }

    public void onClickPlayButton() {
        InterfaceC7890a interfaceC7890a;
        try {
            m27221f();
            m27228j();
            setIsComplete(false);
            if (this.f22077f) {
                this.f22067H.play();
            } else if (hasPrepare() && !this.f22074c) {
                C7712aa.m26195b("MediaViewPlayerView", "startOrPlayVideo() hasPrepare():" + hasPrepare() + " mIsNeedToRepeatPrepare:" + this.f22074c);
                startOrPlayVideo();
            } else {
                C7712aa.m26195b("MediaViewPlayerView", "点击播放 playVideo()");
                this.f22067H.replaySameSource(getContext(), this.f22062B, this.f22088q);
            }
            if (this.f22076e && (interfaceC7890a = this.f22064D) != null) {
                interfaceC7890a.mo27097d();
            }
            this.f22076e = false;
        } catch (Throwable th) {
            C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void onClickPlayerView() {
        ImageView imageView;
        try {
            MyImageView myImageView = this.f22090s;
            if ((myImageView == null || myImageView.getVisibility() != 0) && isPlaying() && (imageView = this.f22092u) != null) {
                if (imageView.getVisibility() == 0) {
                    gonePauseView();
                    m27232l();
                    return;
                }
                AlphaAnimation alphaAnimation = this.f22097z;
                if (alphaAnimation != null) {
                    alphaAnimation.cancel();
                }
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                this.f22097z = alphaAnimation2;
                alphaAnimation2.setDuration(300L);
                this.f22097z.setInterpolator(new DecelerateInterpolator());
                this.f22097z.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.4
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        MediaViewPlayerView.this.f22092u.setVisibility(0);
                        MediaViewPlayerView.m27223g(MediaViewPlayerView.this);
                    }
                });
                m27227i();
                this.f22095x.startAnimation(this.f22097z);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    public void showPlayView() {
        this.f22091t.setVisibility(0);
    }

    public void gonePauseView() {
        Handler handler = f22060F;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        MediaViewPlayerView.this.m27230k();
                        MediaViewPlayerView.this.m27228j();
                    } catch (Exception e2) {
                        C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m27217e() {
        try {
            this.f22090s.setVisibility(0);
            this.f22091t.setVisibility(0);
            m27227i();
            m27230k();
            this.f22089r.setVisibility(8);
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    /* renamed from: f */
    private void m27221f() {
        try {
            this.f22090s.setVisibility(8);
            this.f22091t.setVisibility(8);
            m27228j();
            showProgressView(this.f22085n);
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    /* renamed from: g */
    private void m27222g() {
        ImageView imageView;
        if (this.f22075d || (imageView = this.f22094w) == null || imageView.getVisibility() == 0 || !this.f22084m) {
            return;
        }
        this.f22094w.setVisibility(0);
    }

    /* renamed from: h */
    private void m27224h() {
        if (this.f22094w.getVisibility() == 0) {
            this.f22094w.setVisibility(8);
        }
    }

    public void showProgressView(boolean z) {
        this.f22085n = z;
        ProgressBar progressBar = this.f22089r;
        if (progressBar != null) {
            progressBar.setVisibility(z ? 0 : 4);
        }
    }

    public void showSoundIndicator(boolean z) {
        this.f22084m = z;
        if (z) {
            m27222g();
        } else {
            m27224h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m27227i() {
        this.f22095x.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m27228j() {
        if (this.f22091t.getVisibility() != 0) {
            this.f22095x.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m27230k() {
        this.f22092u.setVisibility(8);
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i2) {
        if (this.f22064D == null || TextUtils.isEmpty(this.f22062B)) {
            return;
        }
        this.f22064D.mo27093a(this.f22062B);
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i2, int i3) {
        try {
            m27221f();
            m27222g();
            this.f22076e = false;
            this.f22074c = false;
            this.f22083l = i2;
        } catch (Throwable th) {
            C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayCompleted() {
        if (this.f22064D != null && !TextUtils.isEmpty(this.f22062B)) {
            this.f22064D.mo27095b(this.f22062B);
        }
        C7925a c7925a = this.f22068I;
        if (c7925a != null) {
            c7925a.mo27202a();
            return;
        }
        try {
            if (this.f22081j) {
                return;
            }
            this.f22074c = true;
            m27217e();
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayError(String str) {
        try {
            this.f22074c = true;
            m27217e();
            if (this.f22071L) {
                return;
            }
            this.f22067H.play(getContext(), this.f22062B, this.f22088q);
            this.f22071L = true;
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlaySetDataSourceError(String str) {
        try {
            this.f22074c = true;
            try {
                if (!URLUtil.isNetworkUrl(this.f22062B)) {
                    String videoUrlEncode = this.f22063C.getVideoUrlEncode();
                    if (C7722ak.m26318b(videoUrlEncode)) {
                        this.f22062B = videoUrlEncode;
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    /* renamed from: l */
    private void m27232l() {
        try {
            Handler handler = f22060F;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Timer timer = this.f22065E;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
    }

    /* renamed from: m */
    private String m27234m() {
        CampaignEx campaignEx;
        String str;
        try {
            campaignEx = this.f22063C;
        } catch (Exception e2) {
            C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
        }
        if (campaignEx == null) {
            return null;
        }
        try {
            if (this.f22066G == null) {
                if (campaignEx.getAdType() != 287 && this.f22063C.getAdType() != 94) {
                    str = this.f22063C.getId() + this.f22063C.getVideoUrlEncode() + this.f22063C.getBidToken();
                    this.f22066G = C8524c.getInstance().m28919a(this.f22061A, str);
                }
                str = this.f22063C.getRequestId() + this.f22063C.getId() + this.f22063C.getVideoUrlEncode();
                this.f22066G = C8524c.getInstance().m28919a(this.f22061A, str);
            }
        } catch (Exception e3) {
            C7712aa.m26198d("MediaViewPlayerView", e3.getMessage());
        }
        C8522a c8522a = this.f22066G;
        if (c8522a != null && c8522a.m28905j() == 5) {
            String m28903h = this.f22066G.m28903h();
            if (new File(m28903h).exists()) {
                return m28903h;
            }
        }
        String videoUrlEncode = this.f22063C.getVideoUrlEncode();
        if (C7722ak.m26318b(videoUrlEncode)) {
            return videoUrlEncode;
        }
        return null;
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MediaViewPlayerView$a */
    public static class C7925a {

        /* renamed from: a */
        private MediaViewPlayerView f22105a;

        public C7925a(MediaViewPlayerView mediaViewPlayerView) {
            this.f22105a = mediaViewPlayerView;
        }

        /* renamed from: a */
        public void mo27202a() {
            try {
                MediaViewPlayerView mediaViewPlayerView = this.f22105a;
                if (mediaViewPlayerView == null || mediaViewPlayerView.f22081j) {
                    return;
                }
                C7712aa.m26195b("MediaViewPlayerView", "play end and display endcardView");
                this.f22105a.m27217e();
            } catch (Exception e2) {
                C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
            }
        }
    }

    /* renamed from: com.mbridge.msdk.nativex.view.MediaViewPlayerView$b */
    private class TextureViewSurfaceTextureListenerC7926b implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        private TextureViewSurfaceTextureListenerC7926b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
            try {
                MediaViewPlayerView.this.f22088q = new Surface(surfaceTexture);
                MediaViewPlayerView.this.f22078g = true;
                MediaViewPlayerView.this.f22080i = true;
                if (MediaViewPlayerView.this.f22075d) {
                    if (MediaViewPlayerView.this.f22079h) {
                        MediaViewPlayerView.this.f22074c = false;
                        MediaViewPlayerView.this.f22079h = false;
                    }
                    if (!MediaViewPlayerView.this.isComplete() && !MediaViewPlayerView.this.f22076e) {
                        MediaViewPlayerView.this.startOrPlayVideo();
                        return;
                    }
                    MediaViewPlayerView.this.m27217e();
                    return;
                }
                if (MediaViewPlayerView.this.f22073b) {
                    if (MediaViewPlayerView.this.hasPrepare() && MediaViewPlayerView.this.isComplete()) {
                        MediaViewPlayerView.this.m27217e();
                        return;
                    }
                    MediaViewPlayerView.this.startOrPlayVideo();
                    return;
                }
                if (MediaViewPlayerView.this.hasPrepare() && !MediaViewPlayerView.this.isComplete()) {
                    MediaViewPlayerView.this.startOrPlayVideo();
                    return;
                }
                MediaViewPlayerView.this.m27217e();
            } catch (Exception e2) {
                C7712aa.m26198d("MediaViewPlayerView", e2.getMessage());
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            C7712aa.m26195b("MediaViewPlayerView", "onSurfaceTextureSizeChanged ");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            try {
                if (MediaViewPlayerView.this.f22067H != null && MediaViewPlayerView.this.f22067H.isPlayIng()) {
                    MediaViewPlayerView.this.pause();
                }
                MediaViewPlayerView.this.f22074c = true;
                MediaViewPlayerView.this.f22078g = false;
            } catch (Throwable th) {
                C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
            }
            return true;
        }
    }

    public void registerView(AdSession adSession) {
        this.f22069J = adSession;
        if (adSession != null) {
            adSession.registerAdView(this);
            adSession.addFriendlyObstruction(this.f22087p, FriendlyObstructionPurpose.OTHER, null);
            adSession.addFriendlyObstruction(this.f22089r, FriendlyObstructionPurpose.OTHER, null);
            adSession.addFriendlyObstruction(this.f22090s, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            adSession.addFriendlyObstruction(this.f22091t, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            adSession.addFriendlyObstruction(this.f22092u, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            adSession.addFriendlyObstruction(this.f22093v, FriendlyObstructionPurpose.OTHER, null);
        }
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f22070K = mediaEvents;
    }

    public void unregisterView() {
        AdSession adSession = this.f22069J;
        if (adSession != null) {
            adSession.removeAllFriendlyObstructions();
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgressMS(int i2, int i3) {
        try {
            ProgressBar progressBar = this.f22089r;
            if (progressBar == null || progressBar.getVisibility() != 0) {
                return;
            }
            if (i3 > 0) {
                this.f22089r.setMax(i3);
            }
            if (i2 >= 0) {
                this.f22089r.setProgress(i2 + 1);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MediaViewPlayerView", th.getMessage());
        }
    }

    /* renamed from: g */
    static /* synthetic */ void m27223g(MediaViewPlayerView mediaViewPlayerView) {
        mediaViewPlayerView.m27232l();
        mediaViewPlayerView.f22065E = new Timer();
        mediaViewPlayerView.f22065E.schedule(new TimerTask() { // from class: com.mbridge.msdk.nativex.view.MediaViewPlayerView.7
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    MediaViewPlayerView.this.gonePauseView();
                } catch (Throwable th) {
                    C7712aa.m26196b("MediaViewPlayerView", th.getMessage(), th);
                }
            }
        }, 2000L);
    }
}
