package com.applovin.impl.adview.activity.p074b;

import android.R;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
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
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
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
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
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
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.adview.activity.b.f */
/* loaded from: classes.dex */
public class C1494f extends AbstractC1489a implements AppLovinCommunicatorSubscriber {
    protected final ProgressBar agb;
    private final Handler ajA;
    protected final C1505k ajB;
    protected boolean ajC;
    private final AtomicBoolean ajD;
    private long ajE;
    private long ajF;
    private MediaPlayer ajL;
    protected final AppLovinVideoView ajM;
    private final b ajN;
    private final a ajO;
    private int ajP;
    private final C1486c ajt;
    protected final C1479a aju;
    protected final C1508n ajv;
    protected C1502h ajw;
    protected C1517w ajx;
    protected ProgressBar ajy;
    private final Handler countdownHandler;
    protected final C1505k countdownManager;
    protected ImageView industryIconImageView;
    protected boolean isVideoMuted;
    private final boolean isVideoStream;
    private final AtomicBoolean mediaErrorHandled;
    protected final ImageView muteButtonImageView;
    private int savedVideoPercentViewed;
    protected long videoDurationMillis;
    private boolean videoWasCompleted;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    public C1494f(AbstractC1694e abstractC1694e, Activity activity, Map<String, Object> map, C1760n c1760n, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.ajt = new C1486c(this.aiL, this.ahM, this.sdk);
        this.industryIconImageView = null;
        b bVar = new b();
        this.ajN = bVar;
        a aVar = new a();
        this.ajO = aVar;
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
        this.ajP = -1;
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
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
        this.ajM = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(bVar);
        appLovinVideoView.setOnCompletionListener(bVar);
        appLovinVideoView.setOnErrorListener(bVar);
        appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(c1760n, C1709b.aLm, activity, bVar));
        c cVar = new c();
        if (abstractC1694e.m8574Gc() >= 0) {
            C1508n c1508n = new C1508n(abstractC1694e.m8580Gj(), activity);
            this.ajv = c1508n;
            c1508n.setVisibility(8);
            c1508n.setOnClickListener(cVar);
        } else {
            this.ajv = null;
        }
        if (m6893a(this.isVideoMuted, c1760n)) {
            ImageView imageView = new ImageView(activity);
            this.muteButtonImageView = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(cVar);
            m6894av(this.isVideoMuted);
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
            c1505k.m7026a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.f.1
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    if (C1494f.this.ajw != null) {
                        long seconds = sC - TimeUnit.MILLISECONDS.toSeconds(C1494f.this.ajM.getCurrentPosition());
                        if (seconds <= 0) {
                            C1494f.this.aja = true;
                        } else if (C1494f.this.m6910tg()) {
                            C1494f.this.ajw.setProgress((int) seconds);
                        }
                    }
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return C1494f.this.m6910tg();
                }
            });
        }
        if (abstractC1694e.m8549GC()) {
            Long l2 = (Long) c1760n.m9165a(C1709b.aNm);
            final Integer num = (Integer) c1760n.m9165a(C1709b.aNn);
            ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
            this.agb = progressBar;
            m6891a(progressBar, abstractC1694e.m8550GD(), num.intValue());
            c1505k.m7026a("PROGRESS_BAR", l2.longValue(), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.f.2
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    if (C1494f.this.ajC) {
                        C1494f.this.agb.setVisibility(8);
                    } else {
                        C1494f.this.agb.setProgress((int) ((C1494f.this.ajM.getCurrentPosition() / C1494f.this.videoDurationMillis) * num.intValue()));
                    }
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return !C1494f.this.ajC;
                }
            });
            return;
        }
        this.agb = null;
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sA */
    public void mo6818sA() {
        mo6807a((ViewGroup) null);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: a */
    public void mo6807a(ViewGroup viewGroup) {
        String str;
        this.ajt.m6784a(this.muteButtonImageView, this.ajv, this.ajx, this.aju, this.agb, this.ajw, this.ajM, this.aiQ, this.agn, this.industryIconImageView, viewGroup);
        if (C1799h.m9654La() && (str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.AUDIO_FOCUS_REQUEST)) != null) {
            this.ajM.setAudioFocusRequest(Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (!AbstractC1812u.m9926a(C1709b.aMb, this.sdk)) {
            checkCachedAdResourcesImmediately(!this.isVideoStream);
        }
        this.ajM.setVideoURI(this.aiL.mo7122FI());
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        if (this.aiL.m8599Hc()) {
            this.ajh.m8692a(this.aiL, new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1494f.this.m6901sX();
                }
            });
        }
        if (this.agn != null) {
            this.agn.m7091sg();
        }
        this.ajM.start();
        if (this.isVideoStream) {
            mo6862sZ();
        }
        this.aiQ.renderAd(this.aiL);
        this.agj.m8763bT(this.isVideoStream ? 1L : 0L);
        if (this.ajv != null) {
            this.sdk.m9106BO().m8931a(new C1724ab(this.sdk, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1494f.this.m6902te();
                }
            }), C1742q.b.MAIN, this.aiL.m8575Gd(), true);
        }
        super.m6810au(this.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sX */
    public /* synthetic */ void m6901sX() {
        mo6811bE(250L);
    }

    /* renamed from: bG */
    protected void mo6860bG(long j2) {
        this.videoDurationMillis = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: te */
    public void m6902te() {
        if (this.ajD.compareAndSet(false, true)) {
            m6808a(this.ajv, this.aiL.m8574Gc(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    C1494f.this.m6905tn();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tn */
    public /* synthetic */ void m6905tn() {
        this.ajE = -1L;
        this.ajF = SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    private void m6891a(ProgressBar progressBar, int i2, int i3) {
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
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (((Boolean) this.sdk.m9165a(C1709b.aQM)).booleanValue()) {
                C1815x.m9988k(this.ajx);
                this.ajx = null;
            }
            if (this.isVideoStream) {
                AppLovinCommunicator.getInstance(this.ahM).unsubscribe(this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.ajM;
            if (appLovinVideoView != null) {
                appLovinVideoView.pause();
                this.ajM.stopPlayback();
            }
            MediaPlayer mediaPlayer = this.ajL;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.onDestroy();
    }

    /* renamed from: a */
    protected void mo6859a(MotionEvent motionEvent, Bundle bundle) {
        if (this.aiL.mo7125Gq()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri mo7124FL = this.aiL.mo7124FL();
            if (mo7124FL != null) {
                this.sdk.m9096BD().trackAndLaunchVideoClick(this.aiL, mo7124FL, motionEvent, bundle, this, this.aiQ != null ? this.aiQ.getContext() : C1760n.getApplicationContext());
                C1804m.m9733a(this.agC, this.aiL);
                this.agj.m8757JN();
                this.aje++;
                return;
            }
            return;
        }
        m6903tf();
    }

    /* renamed from: tf */
    private void m6903tf() {
        C1517w c1517w;
        C1515u m8586Gp = this.aiL.m8586Gp();
        if (m8586Gp == null || !m8586Gp.m7084sa() || this.ajC || (c1517w = this.ajx) == null) {
            return;
        }
        final boolean z = c1517w.getVisibility() == 4;
        final long m7085sb = m8586Gp.m7085sb();
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1494f.this.m6899e(z, m7085sb);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m6899e(boolean z, long j2) {
        if (z) {
            C1813v.m9976a(this.ajx, j2, null);
        } else {
            C1813v.m9977b(this.ajx, j2, null);
        }
    }

    /* renamed from: tg */
    protected boolean m6910tg() {
        return (this.aja || this.ajC || !this.ajM.isPlaying()) ? false : true;
    }

    /* renamed from: th */
    public void m6911th() {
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
        mo6861sY();
    }

    /* renamed from: sY */
    public void mo6861sY() {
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
        mo6865tc();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void pauseVideo() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Pausing video");
        }
        this.ajP = this.ajM.getCurrentPosition();
        this.ajM.pause();
        this.countdownManager.m7025W();
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Paused video at position " + this.ajP + "ms");
        }
    }

    /* renamed from: aw */
    private void m6895aw(boolean z) {
        this.savedVideoPercentViewed = getVideoPercentViewed();
        if (z) {
            this.ajM.pause();
        } else {
            this.ajM.stopPlayback();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: bE */
    public void mo6811bE(long j2) {
        m6809a(new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C1494f.this.m6904tj();
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tj */
    public void m6904tj() {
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
        if (this.ajP >= 0) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Resuming video at position " + this.ajP + "ms for MediaPlayer: " + this.ajL);
            }
            this.ajM.seekTo(this.ajP);
            this.ajM.start();
            this.countdownManager.start();
            this.ajP = -1;
            m6809a(new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    C1494f.this.m6909tr();
                }
            }, 250L);
            return;
        }
        C1820x c1820x4 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Invalid last video position");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tr */
    public /* synthetic */ void m6909tr() {
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6766qN();
            final C1479a c1479a2 = this.aju;
            Objects.requireNonNull(c1479a2);
            m6809a(new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    C1479a.this.m6767qO();
                }
            }, 2000L);
        }
    }

    /* renamed from: sZ */
    protected void mo6862sZ() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1494f.this.m6908tq();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tq */
    public /* synthetic */ void m6908tq() {
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6766qN();
        }
    }

    /* renamed from: ta */
    protected void mo6863ta() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                C1494f.this.m6907tp();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tp */
    public /* synthetic */ void m6907tp() {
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
        return getVideoPercentViewed() >= this.aiL.m8551GE();
    }

    protected int getVideoPercentViewed() {
        long currentPosition = this.ajM.getCurrentPosition();
        if (this.videoWasCompleted) {
            return 100;
        }
        if (currentPosition > 0) {
            return (int) ((currentPosition / this.videoDurationMillis) * 100.0f);
        }
        return this.savedVideoPercentViewed;
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sJ */
    protected boolean mo6827sJ() {
        return m6828sK() && !mo6826sI();
    }

    /* renamed from: tc */
    public void mo6865tc() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Showing postitial...");
        }
        m6895aw(this.aiL.m8619Hy());
        final long m8554GH = this.aiL.m8554GH();
        if (m8554GH > 0) {
            this.aiW = 0L;
            final Long l2 = (Long) this.sdk.m9165a(C1709b.aNv);
            final Integer num = (Integer) this.sdk.m9165a(C1709b.aNy);
            ProgressBar progressBar = new ProgressBar(this.ahM, null, R.attr.progressBarStyleHorizontal);
            this.ajy = progressBar;
            m6891a(progressBar, this.aiL.m8553GG(), num.intValue());
            this.ajB.m7026a("POSTITIAL_PROGRESS_BAR", l2.longValue(), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.f.3
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    C1494f.this.ajy.setProgress((int) ((C1494f.this.aiW / m8554GH) * num.intValue()));
                    C1494f.this.aiW += l2.longValue();
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return C1494f.this.aiW < m8554GH;
                }
            });
            this.ajB.start();
        }
        this.ajt.m6785a(this.aiR, this.agn, this.aiQ, this.ajy);
        m6815d("javascript:al_onPoststitialShow(" + this.ajd + "," + this.aje + ");", this.aiL.m8555GI());
        if (this.aiR != null) {
            if (this.aiL.m8576Ge() >= 0) {
                m6808a(this.aiR, this.aiL.m8576Ge(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.f$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1494f.this.m6906to();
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
    /* renamed from: to */
    public /* synthetic */ void m6906to() {
        this.aiV = SystemClock.elapsedRealtime();
    }

    /* renamed from: a */
    private static boolean m6893a(boolean z, C1760n c1760n) {
        if (!((Boolean) c1760n.m9165a(C1709b.aNe)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c1760n.m9165a(C1709b.aNf)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) c1760n.m9165a(C1709b.aNh)).booleanValue();
    }

    /* renamed from: av */
    private void m6894av(boolean z) {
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
    protected void mo6864tb() {
        MediaPlayer mediaPlayer = this.ajL;
        if (mediaPlayer == null) {
            return;
        }
        try {
            float f2 = !this.isVideoMuted ? 0 : 1;
            mediaPlayer.setVolume(f2, f2);
            boolean z = this.isVideoMuted ? false : true;
            this.isVideoMuted = z;
            m6894av(z);
            m6816d(this.isVideoMuted, 0L);
        } catch (Throwable unused) {
        }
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
        mo6861sY();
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
            m6900sT();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: rl */
    public void mo6817rl() {
        super.mo6817rl();
        m6900sT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sT */
    public void m6900sT() {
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
                if ((string == null && i2 >= 200 && i2 < 300) || this.videoWasCompleted || this.ajM.isPlaying()) {
                    return;
                }
                handleMediaError("Video cache error during stream. ResponseCode=" + i2 + ", exception=" + string);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.b.f$b */
    private class b implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, AppLovinTouchToClickListener.OnClickListener {
        private b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            C1494f.this.ajL = mediaPlayer;
            mediaPlayer.setOnInfoListener(C1494f.this.ajN);
            mediaPlayer.setOnErrorListener(C1494f.this.ajN);
            float f2 = !C1494f.this.isVideoMuted ? 1 : 0;
            mediaPlayer.setVolume(f2, f2);
            C1494f.this.aiZ = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            C1494f.this.mo6860bG(mediaPlayer.getDuration());
            C1494f.this.mo6829sL();
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "MediaPlayer prepared: " + C1494f.this.ajL);
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "MediaPlayer Info: (" + i2 + ", " + i3 + ")");
            }
            if (i2 == 701) {
                C1494f.this.mo6862sZ();
                C1494f.this.agj.m8761JR();
                return false;
            }
            if (i2 != 3) {
                if (i2 != 702) {
                    return false;
                }
                C1494f.this.mo6863ta();
                return false;
            }
            C1494f.this.countdownManager.start();
            if (C1494f.this.ajv != null) {
                C1494f.this.m6902te();
            }
            C1494f.this.mo6863ta();
            if (!C1494f.this.ajh.m8691Jy()) {
                return false;
            }
            C1494f.this.pauseVideo();
            return false;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            C1494f.this.handleMediaError("Video view error (" + i2 + "," + i3 + ")");
            C1494f.this.ajM.start();
            return true;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Video completed");
            }
            C1494f.this.videoWasCompleted = true;
            if (!C1494f.this.aiY) {
                C1494f.this.mo6865tc();
            } else if (C1494f.this.m6828sK()) {
                C1494f.this.m6900sT();
            }
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            C1494f.this.mo6859a(motionEvent, (Bundle) null);
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.b.f$c */
    private class c implements View.OnClickListener {
        private c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == C1494f.this.ajv) {
                C1494f.this.m6911th();
                return;
            }
            if (view == C1494f.this.muteButtonImageView) {
                C1494f.this.mo6864tb();
                return;
            }
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10036i("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.b.f$a */
    private class a implements C1518x.a {
        private a() {
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: a */
        public void mo6884a(C1517w c1517w) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            C1494f.this.mo6859a(c1517w.getAndClearLastClickEvent(), (Bundle) null);
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: b */
        public void mo6887b(C1517w c1517w) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            C1494f.this.dismiss();
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: c */
        public void mo6888c(C1517w c1517w) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            C1494f.this.m6911th();
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: a */
        public void mo6885a(C1517w c1517w, Bundle bundle) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            C1494f.this.mo6859a(c1517w.getAndClearLastClickEvent(), bundle);
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: a */
        public void mo6883a(Uri uri, C1517w c1517w) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            C1810s.m9856a(uri, C1494f.this.aiQ.getController(), C1494f.this.sdk);
        }

        @Override // com.applovin.impl.adview.C1518x.a
        /* renamed from: b */
        public void mo6886b(Uri uri, C1517w c1517w) {
            C1820x c1820x = C1494f.this.logger;
            if (C1820x.m10022Fn()) {
                C1494f.this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            C1810s.m9859b(uri, C1494f.this.aiQ.getController().getCurrentAd(), C1494f.this.sdk);
        }
    }
}
