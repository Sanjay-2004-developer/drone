package com.applovin.impl.adview.activity.p074b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C0893ak;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C0905aw;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.C1282u;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p062k.C1371p;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p066ui.C1461f;
import com.applovin.exoplayer2.p066ui.C1462g;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.C1479a;
import com.applovin.impl.adview.C1502h;
import com.applovin.impl.adview.C1505k;
import com.applovin.impl.adview.C1508n;
import com.applovin.impl.adview.C1515u;
import com.applovin.impl.adview.C1517w;
import com.applovin.impl.adview.C1518x;
import com.applovin.impl.adview.activity.p073a.C1486c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.C1682d;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p101ad.InterfaceC1697h;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.impl.sdk.utils.C1815x;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.adview.activity.b.e */
/* loaded from: classes.dex */
public class C1493e extends AbstractC1489a implements AppLovinCommunicatorSubscriber {
    protected final ProgressBar agb;
    private final Handler ajA;
    protected final C1505k ajB;
    protected boolean ajC;
    private final AtomicBoolean ajD;
    private long ajE;
    private long ajF;
    private final C1486c ajt;
    protected final C1479a aju;
    protected final C1508n ajv;
    protected C1502h ajw;
    protected C1517w ajx;
    protected ProgressBar ajy;
    private final a ajz;
    private final Handler countdownHandler;
    protected final C1505k countdownManager;
    protected boolean isVideoMuted;
    private final boolean isVideoStream;
    private long lastVideoPositionFromPauseMillis;
    private final AtomicBoolean mediaErrorHandled;
    protected final C0905aw mediaPlayer;
    protected final ImageView muteButtonImageView;
    protected int savedVideoPercentViewed;
    protected long videoDurationMillis;
    protected final C1462g videoView;
    protected boolean videoWasCompleted;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdExoPlayerPresenter";
    }

    public C1493e(AbstractC1694e abstractC1694e, Activity activity, Map<String, Object> map, C1760n c1760n, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.ajt = new C1486c(this.aiL, this.ahM, this.sdk);
        a aVar = new a();
        this.ajz = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.countdownHandler = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.ajA = handler2;
        C1505k c1505k = new C1505k(handler, this.sdk);
        this.countdownManager = c1505k;
        this.ajB = new C1505k(handler2, this.sdk);
        boolean mo7120FF = this.aiL.mo7120FF();
        this.isVideoStream = mo7120FF;
        this.isVideoMuted = AbstractC1812u.m9891P(this.sdk);
        this.lastVideoPositionFromPauseMillis = -1L;
        this.mediaErrorHandled = new AtomicBoolean();
        this.ajD = new AtomicBoolean();
        this.ajE = -2L;
        this.ajF = 0L;
        if (!abstractC1694e.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        if (AbstractC1812u.m9926a(C1709b.aMb, c1760n)) {
            checkCachedAdResourcesAsync(!mo7120FF);
        }
        c cVar = new c();
        if (abstractC1694e.m8574Gc() >= 0) {
            C1508n c1508n = new C1508n(abstractC1694e.m8580Gj(), activity);
            this.ajv = c1508n;
            c1508n.setVisibility(8);
            c1508n.setOnClickListener(cVar);
        } else {
            this.ajv = null;
        }
        if (m6868a(this.isVideoMuted, c1760n)) {
            ImageView imageView = new ImageView(activity);
            this.muteButtonImageView = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(cVar);
            m6877av(this.isVideoMuted);
        } else {
            this.muteButtonImageView = null;
        }
        String m8585Go = abstractC1694e.m8585Go();
        if (StringUtils.isValidString(m8585Go)) {
            C1518x c1518x = new C1518x(c1760n);
            c1518x.m7095a(new WeakReference<>(aVar));
            C1517w c1517w = new C1517w(c1518x, activity);
            this.ajx = c1517w;
            c1517w.m7093bs(m8585Go);
        } else {
            this.ajx = null;
        }
        if (mo7120FF) {
            C1479a c1479a = new C1479a(activity, ((Integer) c1760n.m9165a(C1709b.aNp)).intValue(), R.attr.progressBarStyleLarge);
            this.aju = c1479a;
            c1479a.setColor(Color.parseColor("#75FFFFFF"));
            c1479a.setBackgroundColor(Color.parseColor("#00000000"));
            c1479a.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.aju = null;
        }
        final int sC = m6820sC();
        boolean z = ((Boolean) c1760n.m9165a(C1709b.aMZ)).booleanValue() && sC > 0;
        if (this.ajw == null && z) {
            this.ajw = new C1502h(activity);
            int m8590Gu = abstractC1694e.m8590Gu();
            this.ajw.setTextColor(m8590Gu);
            this.ajw.setTextSize(((Integer) c1760n.m9165a(C1709b.aMY)).intValue());
            this.ajw.setFinishedStrokeColor(m8590Gu);
            this.ajw.setFinishedStrokeWidth(((Integer) c1760n.m9165a(C1709b.aMX)).intValue());
            this.ajw.setMax(sC);
            this.ajw.setProgress(sC);
            c1505k.m7026a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.e.1
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    if (C1493e.this.ajw != null) {
                        long seconds = sC - TimeUnit.MILLISECONDS.toSeconds(C1493e.this.videoView.getPlayer().mo2691aN());
                        if (seconds <= 0) {
                            C1493e.this.aja = true;
                        } else if (C1493e.this.m6879tg()) {
                            C1493e.this.ajw.setProgress((int) seconds);
                        }
                    }
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return C1493e.this.m6879tg();
                }
            });
        }
        if (abstractC1694e.m8549GC()) {
            Long l2 = (Long) c1760n.m9165a(C1709b.aNm);
            final Integer num = (Integer) c1760n.m9165a(C1709b.aNn);
            ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
            this.agb = progressBar;
            m6866a(progressBar, abstractC1694e.m8550GD(), num.intValue());
            c1505k.m7026a("PROGRESS_BAR", l2.longValue(), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.e.2
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    if (C1493e.this.ajC) {
                        C1493e.this.agb.setVisibility(8);
                    } else {
                        C1493e.this.agb.setProgress((int) ((C1493e.this.mediaPlayer.mo2691aN() / C1493e.this.videoDurationMillis) * num.intValue()));
                    }
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return !C1493e.this.ajC;
                }
            });
        } else {
            this.agb = null;
        }
        C0905aw m2859cY = new C0905aw.a(activity).m2859cY();
        this.mediaPlayer = m2859cY;
        b bVar = new b();
        m2859cY.m2830f(bVar);
        m2859cY.mo2714u(0);
        C1462g c1462g = new C1462g(activity);
        this.videoView = c1462g;
        c1462g.m6608nG();
        c1462g.setControllerVisibilityListener(bVar);
        c1462g.setPlayer(m2859cY);
        c1462g.setOnTouchListener(new AppLovinTouchToClickListener(c1760n, C1709b.aLm, activity, bVar));
        prepareMediaPlayer();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sA */
    public void mo6818sA() {
        mo6807a((ViewGroup) null);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: a */
    public void mo6807a(ViewGroup viewGroup) {
        this.ajt.m6784a(this.muteButtonImageView, this.ajv, this.ajx, this.aju, this.agb, this.ajw, this.videoView, this.aiQ, this.agn, null, viewGroup);
        if (this.agn != null) {
            this.agn.m7091sg();
        }
        this.mediaPlayer.mo2711k(true);
        if (this.aiL.m8599Hc()) {
            this.ajh.m8692a(this.aiL, new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C1493e.this.m6871sX();
                }
            });
        }
        if (this.isVideoStream) {
            mo6848sZ();
        }
        this.aiQ.renderAd(this.aiL);
        this.agj.m8763bT(this.isVideoStream ? 1L : 0L);
        if (this.ajv != null) {
            this.sdk.m9106BO().m8931a(new C1724ab(this.sdk, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    C1493e.this.m6878te();
                }
            }), C1742q.b.MAIN, this.aiL.m8575Gd(), true);
        }
        super.m6810au(this.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sX */
    public /* synthetic */ void m6871sX() {
        mo6811bE(250L);
    }

    /* renamed from: bG */
    protected void mo6846bG(long j2) {
        this.videoDurationMillis = j2;
    }

    protected void prepareMediaPlayer() {
        if (!AbstractC1812u.m9926a(C1709b.aMb, this.sdk)) {
            checkCachedAdResourcesImmediately(!this.isVideoStream);
        }
        C1282u m5074c = new C1282u.a(new C1371p(this.ahM, C1392ai.m5858a(this.ahM, "com.applovin.sdk"))).m5074c(C0884ab.m2451a(this.aiL.mo7122FI()));
        this.mediaPlayer.m2832h(!this.isVideoMuted ? 1 : 0);
        this.mediaPlayer.m2825a(m5074c);
        this.mediaPlayer.mo2681aD();
        this.mediaPlayer.mo2711k(false);
    }

    /* renamed from: te */
    protected void m6878te() {
        if (this.ajD.compareAndSet(false, true)) {
            m6808a(this.ajv, this.aiL.m8574Gc(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1493e.this.m6876tn();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tn */
    public /* synthetic */ void m6876tn() {
        this.ajE = -1L;
        this.ajF = SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    private void m6866a(ProgressBar progressBar, int i2, int i3) {
        progressBar.setMax(i3);
        progressBar.setPadding(0, 0, 0, 0);
        if (C1799h.m9651KX()) {
            progressBar.setProgressTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            mo6811bE(0L);
            if (this.ajC) {
                this.ajB.start();
                return;
            }
            return;
        }
        if (this.ajC) {
            this.ajB.m7025W();
        } else {
            pauseVideo();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void dismiss() {
        this.countdownManager.m7027rA();
        this.ajB.m7027rA();
        this.countdownHandler.removeCallbacksAndMessages(null);
        this.ajA.removeCallbacksAndMessages(null);
        mo6821sD();
        super.dismiss();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void onDestroy() {
        if (((Boolean) this.sdk.m9165a(C1709b.aQM)).booleanValue()) {
            C1815x.m9988k(this.ajx);
            this.ajx = null;
        }
        this.mediaPlayer.release();
        if (this.isVideoStream) {
            AppLovinCommunicator.getInstance(this.ahM).unsubscribe(this, "video_caching_failed");
        }
        super.onDestroy();
    }

    /* renamed from: a */
    protected void mo6845a(MotionEvent motionEvent, Bundle bundle) {
        Context applicationContext;
        if (this.aiL.mo7125Gq()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri mo7124FL = this.aiL.mo7124FL();
            if (mo7124FL != null) {
                if (this.aiQ != null) {
                    applicationContext = this.aiQ.getContext();
                } else {
                    C1760n c1760n = this.sdk;
                    applicationContext = C1760n.getApplicationContext();
                }
                this.sdk.m9096BD().trackAndLaunchVideoClick(this.aiL, mo7124FL, motionEvent, bundle, this, applicationContext);
                C1804m.m9733a(this.agC, this.aiL);
                this.agj.m8757JN();
                this.aje++;
                return;
            }
            return;
        }
        m6872tf();
    }

    /* renamed from: tf */
    private void m6872tf() {
        C1517w c1517w;
        C1515u m8586Gp = this.aiL.m8586Gp();
        if (m8586Gp == null || !m8586Gp.m7084sa() || this.ajC || (c1517w = this.ajx) == null) {
            return;
        }
        final boolean z = c1517w.getVisibility() == 4;
        final long m7085sb = m8586Gp.m7085sb();
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C1493e.this.m6869e(z, m7085sb);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m6869e(boolean z, long j2) {
        if (z) {
            C1813v.m9976a(this.ajx, j2, null);
        } else {
            C1813v.m9977b(this.ajx, j2, null);
        }
    }

    /* renamed from: tg */
    protected boolean m6879tg() {
        return (this.aja || this.ajC || !this.videoView.getPlayer().mo2715v()) ? false : true;
    }

    /* renamed from: th */
    public void m6880th() {
        this.ajE = SystemClock.elapsedRealtime() - this.ajF;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.ajE + "ms");
        }
        if (mo6827sJ()) {
            pauseVideo();
            m6824sG();
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
            }
            this.ajh.m8690Jx();
            return;
        }
        mo6847sY();
    }

    /* renamed from: sY */
    public void mo6847sY() {
        this.ajd++;
        this.agj.m8760JQ();
        if (this.aiL.m8581Gk()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            dismiss();
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Skipping video...");
        }
        mo6851tc();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void pauseVideo() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Pausing video");
        }
        if (this.mediaPlayer.mo2715v()) {
            this.lastVideoPositionFromPauseMillis = this.mediaPlayer.mo2691aN();
            this.mediaPlayer.mo2711k(false);
            this.countdownManager.m7025W();
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Paused video at position " + this.lastVideoPositionFromPauseMillis + "ms");
                return;
            }
            return;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Nothing to pause");
        }
    }

    /* renamed from: ti */
    protected void m6881ti() {
        this.savedVideoPercentViewed = getVideoPercentViewed();
        this.mediaPlayer.mo2711k(false);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: bE */
    public void mo6811bE(long j2) {
        m6809a(new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1493e.this.m6882tj();
            }
        }, j2);
    }

    /* renamed from: tj */
    protected void m6882tj() {
        if (this.ajC) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
                return;
            }
            return;
        }
        if (this.sdk.m9142Ce().isApplicationPaused()) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("AppLovinFullscreenActivity", "Skip video resume - app paused");
                return;
            }
            return;
        }
        long j2 = this.lastVideoPositionFromPauseMillis;
        if (j2 >= 0) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Resuming video at position " + j2 + "ms for MediaPlayer: " + this.mediaPlayer);
            }
            this.mediaPlayer.mo2711k(true);
            this.countdownManager.start();
            this.lastVideoPositionFromPauseMillis = -1L;
            if (this.mediaPlayer.mo2715v()) {
                return;
            }
            mo6848sZ();
            return;
        }
        C1820x c1820x4 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Invalid last video position, isVideoPlaying=" + this.mediaPlayer.mo2715v());
        }
    }

    /* renamed from: sZ */
    protected void mo6848sZ() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                C1493e.this.m6875tm();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tm */
    public /* synthetic */ void m6875tm() {
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6766qN();
        }
    }

    /* renamed from: ta */
    protected void mo6849ta() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1493e.this.m6874tl();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tl */
    public /* synthetic */ void m6874tl() {
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6767qO();
        }
    }

    protected void handleMediaError(String str) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinFullscreenActivity", "Encountered media error: " + str + " for ad: " + this.aiL);
        }
        if (this.mediaErrorHandled.compareAndSet(false, true)) {
            if (AbstractC1812u.m9926a(C1709b.aLV, this.sdk)) {
                this.sdk.m9140Cc().m9596c(this.aiL, C1760n.getApplicationContext());
            }
            if (this.agA instanceof InterfaceC1697h) {
                ((InterfaceC1697h) this.agA).onAdDisplayFailed(str);
            }
            dismiss();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sI */
    protected boolean mo6826sI() {
        return this.aiL != null && getVideoPercentViewed() >= this.aiL.m8551GE();
    }

    protected int getVideoPercentViewed() {
        C0905aw c0905aw = this.mediaPlayer;
        if (c0905aw == null) {
            return 0;
        }
        long mo2691aN = c0905aw.mo2691aN();
        if (this.videoWasCompleted) {
            return 100;
        }
        if (mo2691aN > 0) {
            return (int) ((mo2691aN / this.videoDurationMillis) * 100.0f);
        }
        return this.savedVideoPercentViewed;
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sJ */
    protected boolean mo6827sJ() {
        return m6828sK() && !mo6826sI();
    }

    /* renamed from: tc */
    public void mo6851tc() {
        m6881ti();
        final long m8554GH = this.aiL.m8554GH();
        if (m8554GH > 0) {
            this.aiW = 0L;
            final Long l2 = (Long) this.sdk.m9165a(C1709b.aNv);
            final Integer num = (Integer) this.sdk.m9165a(C1709b.aNy);
            ProgressBar progressBar = new ProgressBar(this.ahM, null, R.attr.progressBarStyleHorizontal);
            this.ajy = progressBar;
            m6866a(progressBar, this.aiL.m8553GG(), num.intValue());
            this.ajB.m7026a("POSTITIAL_PROGRESS_BAR", l2.longValue(), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.e.3
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    C1493e.this.ajy.setProgress((int) ((C1493e.this.aiW / m8554GH) * num.intValue()));
                    C1493e.this.aiW += l2.longValue();
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return C1493e.this.aiW < m8554GH;
                }
            });
            this.ajB.start();
        }
        this.ajt.m6785a(this.aiR, this.agn, this.aiQ, this.ajy);
        m6815d("javascript:al_onPoststitialShow(" + this.ajd + "," + this.aje + ");", this.aiL.m8555GI());
        if (this.aiR != null) {
            if (this.aiL.m8576Ge() >= 0) {
                m6808a(this.aiR, this.aiL.m8576Ge(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.e$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1493e.this.m6873tk();
                    }
                });
            } else {
                this.aiR.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (this.aiR != null) {
            arrayList.add(new C1682d(this.aiR, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        if (this.agn != null && this.agn.m7092sh()) {
            arrayList.add(new C1682d(this.agn, FriendlyObstructionPurpose.NOT_VISIBLE, this.agn.getIdentifier()));
        }
        ProgressBar progressBar2 = this.ajy;
        if (progressBar2 != null) {
            arrayList.add(new C1682d(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.aiL.getAdEventTracker().m8434a(this.aiQ, arrayList);
        m6830sM();
        this.ajC = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tk */
    public /* synthetic */ void m6873tk() {
        this.aiV = SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    private static boolean m6868a(boolean z, C1760n c1760n) {
        if (!((Boolean) c1760n.m9165a(C1709b.aNe)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c1760n.m9165a(C1709b.aNf)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) c1760n.m9165a(C1709b.aNh)).booleanValue();
    }

    /* renamed from: av */
    protected void m6877av(boolean z) {
        if (C1799h.m9651KX()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.ahM.getDrawable(z ? C1872R.drawable.applovin_ic_unmute_to_mute : C1872R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.muteButtonImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                this.muteButtonImageView.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        Uri m8616Hv = z ? this.aiL.m8616Hv() : this.aiL.m8617Hw();
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        this.muteButtonImageView.setImageURI(m8616Hv);
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    /* renamed from: tb */
    protected void mo6850tb() {
        boolean z = !this.isVideoMuted;
        this.isVideoMuted = z;
        this.mediaPlayer.m2832h(!z ? 1 : 0);
        m6877av(this.isVideoMuted);
        m6816d(this.isVideoMuted, 0L);
    }

    @Override // com.applovin.impl.sdk.p102b.C1705b.a
    /* renamed from: sR */
    public void mo6840sR() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    @Override // com.applovin.impl.sdk.p102b.C1705b.a
    /* renamed from: sS */
    public void mo6841sS() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        mo6847sY();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sD */
    protected void mo6821sD() {
        super.m6806a(getVideoPercentViewed(), this.isVideoStream, mo6826sI(), this.ajE);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sL */
    protected void mo6829sL() {
        long m8567GU;
        long millis;
        if (this.aiL.m8566GT() >= 0 || this.aiL.m8567GU() >= 0) {
            if (this.aiL.m8566GT() >= 0) {
                m8567GU = this.aiL.m8566GT();
            } else {
                C1690a c1690a = (C1690a) this.aiL;
                long j2 = this.videoDurationMillis;
                long j3 = j2 > 0 ? 0 + j2 : 0L;
                if (c1690a.m8568GV()) {
                    int m8513FM = (int) ((C1690a) this.aiL).m8513FM();
                    if (m8513FM > 0) {
                        millis = TimeUnit.SECONDS.toMillis(m8513FM);
                    } else {
                        int Ge = (int) c1690a.m8576Ge();
                        if (Ge > 0) {
                            millis = TimeUnit.SECONDS.toMillis(Ge);
                        }
                    }
                    j3 += millis;
                }
                m8567GU = (long) (j3 * (this.aiL.m8567GU() / 100.0d));
            }
            m6812bF(m8567GU);
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sN */
    public void mo6831sN() {
        super.mo6831sN();
        this.ajt.mo6777k(this.ajx);
        this.ajt.mo6777k(this.ajv);
        if (!m6828sK() || this.ajC) {
            m6870sT();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: rl */
    public void mo6817rl() {
        super.mo6817rl();
        m6870sT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sT */
    public void m6870sT() {
        this.ajt.mo6775a(this.aiS);
        this.aiV = SystemClock.elapsedRealtime();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.aiL.getAdIdNumber() && this.isVideoStream) {
                int i2 = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && i2 >= 200 && i2 < 300) || this.videoWasCompleted || this.mediaPlayer.mo2715v()) {
                    return;
                }
                handleMediaError("Video cache error during stream. ResponseCode=" + i2 + ", exception=" + string);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.b.e$b */
    private class b implements InterfaceC0896an.b, C1461f.d, AppLovinTouchToClickListener.OnClickListener {
        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2305a(C0884ab c0884ab, int i2) {
            InterfaceC0896an.b.CC.$default$a(this, c0884ab, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2306a(C0885ac c0885ac) {
            InterfaceC0896an.b.CC.$default$a(this, c0885ac);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2308a(InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, int i2) {
            InterfaceC0896an.b.CC.$default$a(this, eVar, eVar2, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2310a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.c cVar) {
            InterfaceC0896an.b.CC.$default$a(this, interfaceC0896an, cVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2313a(C1259ad c1259ad, C1349h c1349h) {
            InterfaceC0896an.b.CC.$default$a(this, c1259ad, c1349h);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: aa */
        public /* synthetic */ void mo2321aa(int i2) {
            InterfaceC0896an.b.CC.$default$aa(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ab */
        public /* synthetic */ void mo2322ab(int i2) {
            InterfaceC0896an.b.CC.$default$ab(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ac */
        public /* synthetic */ void mo2323ac(int i2) {
            InterfaceC0896an.b.CC.$default$ac(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2328b(C0893ak c0893ak) {
            InterfaceC0896an.b.CC.$default$b(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2329b(C0895am c0895am) {
            InterfaceC0896an.b.CC.$default$b(this, c0895am);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2330b(AbstractC0935ba abstractC0935ba, int i2) {
            InterfaceC0896an.b.CC.$default$b(this, abstractC0935ba, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: cD */
        public /* synthetic */ void mo2340cD() {
            InterfaceC0896an.b.CC.$default$cD(this);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2343d(InterfaceC0896an.a aVar) {
            InterfaceC0896an.b.CC.$default$d(this, aVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2345d(boolean z, int i2) {
            InterfaceC0896an.b.CC.$default$d(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: e */
        public /* synthetic */ void mo2350e(boolean z, int i2) {
            InterfaceC0896an.b.CC.$default$e(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: w */
        public /* synthetic */ void mo2356w(boolean z) {
            InterfaceC0896an.b.CC.$default$w(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: x */
        public /* synthetic */ void mo2357x(boolean z) {
            InterfaceC0896an.b.CC.$default$x(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: y */
        public /* synthetic */ void mo2359y(boolean z) {
            InterfaceC0896an.b.CC.$default$y(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: z */
        public /* synthetic */ void mo2361z(boolean z) {
            InterfaceC0896an.b.CC.$default$z(this, z);
        }

        private b() {
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: Z */
        public void mo2294Z(int i2) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Player state changed to state " + i2 + " and will play when ready: " + C1493e.this.mediaPlayer.mo2682aE());
            }
            if (i2 == 2) {
                C1493e.this.mo6848sZ();
                C1493e.this.agj.m8761JR();
                return;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    C1820x c1820x2 = C1493e.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Video completed");
                    }
                    C1493e.this.videoWasCompleted = true;
                    if (!C1493e.this.aiY) {
                        C1493e.this.mo6851tc();
                        return;
                    } else {
                        if (C1493e.this.m6828sK()) {
                            C1493e.this.m6870sT();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            C1493e.this.mediaPlayer.m2832h(!C1493e.this.isVideoMuted ? 1 : 0);
            C1493e.this.aiZ = (int) TimeUnit.MILLISECONDS.toSeconds(C1493e.this.mediaPlayer.mo2690aM());
            C1493e c1493e = C1493e.this;
            c1493e.mo6846bG(c1493e.mediaPlayer.mo2690aM());
            C1493e.this.mo6829sL();
            C1820x c1820x3 = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "MediaPlayer prepared: " + C1493e.this.mediaPlayer);
            }
            C1493e.this.countdownManager.start();
            if (C1493e.this.ajv != null) {
                C1493e.this.m6878te();
            }
            C1493e.this.mo6849ta();
            if (C1493e.this.ajh.m8691Jy()) {
                C1493e.this.pauseVideo();
            }
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public void mo2307a(C0893ak c0893ak) {
            C1493e.this.handleMediaError("Video view error (" + AbstractC1812u.m9906a(c0893ak, C1493e.this.sdk) + ")");
            C1493e.this.dismiss();
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            C1493e.this.mo6845a(motionEvent, (Bundle) null);
        }

        @Override // com.applovin.exoplayer2.p066ui.C1461f.d
        /* renamed from: eZ */
        public void mo6568eZ(int i2) {
            if (i2 == 0) {
                C1493e.this.videoView.m6608nG();
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.b.e$c */
    private class c implements View.OnClickListener {
        private c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == C1493e.this.ajv) {
                C1493e.this.m6880th();
                return;
            }
            if (view == C1493e.this.muteButtonImageView) {
                C1493e.this.mo6850tb();
                return;
            }
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10036i("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.b.e$a */
    private class a implements C1518x.a {
        private a() {
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: a */
        public void mo6884a(C1517w c1517w) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            C1493e.this.mo6845a(c1517w.getAndClearLastClickEvent(), (Bundle) null);
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: b */
        public void mo6887b(C1517w c1517w) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            C1493e.this.dismiss();
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: c */
        public void mo6888c(C1517w c1517w) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            C1493e.this.m6880th();
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: a */
        public void mo6885a(C1517w c1517w, Bundle bundle) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            C1493e.this.mo6845a(c1517w.getAndClearLastClickEvent(), bundle);
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: a */
        public void mo6883a(Uri uri, C1517w c1517w) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            C1810s.m9856a(uri, C1493e.this.aiQ.getController(), C1493e.this.sdk);
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: b */
        public void mo6886b(Uri uri, C1517w c1517w) {
            C1820x c1820x = C1493e.this.logger;
            if (C1820x.m10022Fn()) {
                C1493e.this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            C1810s.m9859b(uri, C1493e.this.aiQ.getController().getCurrentAd(), C1493e.this.sdk);
        }
    }
}
