package com.applovin.impl.sdk.nativeAd;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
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
import com.applovin.impl.adview.C1505k;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1527g;
import com.applovin.impl.p075b.C1531k;
import com.applovin.impl.p075b.C1532l;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.p075b.C1535o;
import com.applovin.impl.p075b.EnumC1526f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import com.google.android.material.badge.BadgeDrawable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class AppLovinVastMediaView extends AppLovinMediaView implements AppLovinCommunicatorSubscriber, AbstractC1812u.a {
    private static final String COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING = "PROGRESS_TRACKING";
    private static final long FADE_ANIMATION_DURATION_MILLIS = 250;
    private static final String TAG = "AppLovinVastMediaView";
    private final AtomicBoolean automaticPauseHandled;
    private final AtomicBoolean automaticResumeHandled;
    private final Handler countdownHandler;
    private final C1505k countdownManager;
    private ImageView industryIconImageView;
    private final AtomicBoolean initialOnAttachedToWindowHandled;
    private boolean isVideoMuted;
    private boolean isVideoPausedByUser;
    private final boolean isVideoStream;
    private long lastVideoPositionFromPauseMillis;
    private final AbstractC1792a lifecycleCallbacksAdapter;
    private final AtomicBoolean mediaErrorHandled;
    private final C0905aw mediaPlayer;
    private ImageView muteButtonImageView;
    private ImageView playPauseButtonImageView;
    private FrameLayout replayIconContainer;
    private int savedVideoPercentViewed;
    private long startTimeMillis;
    private final C1521a vastAd;
    private long videoDurationMillis;
    private final AtomicBoolean videoEndListenerNotified;
    private final Set<C1531k> videoProgressTrackers;
    private final C1462g videoView;
    private boolean videoWasCompleted;
    private LinearLayout videoWidgetLinearLayout;
    private Activity viewActivity;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return TAG;
    }

    public AppLovinVastMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, C1760n c1760n, Context context) {
        super(appLovinNativeAdImpl, c1760n, context);
        int i2;
        Handler handler = new Handler(Looper.getMainLooper());
        this.countdownHandler = handler;
        this.countdownManager = new C1505k(handler, this.sdk);
        this.videoEndListenerNotified = new AtomicBoolean();
        this.mediaErrorHandled = new AtomicBoolean();
        this.initialOnAttachedToWindowHandled = new AtomicBoolean();
        this.automaticPauseHandled = new AtomicBoolean();
        this.automaticResumeHandled = new AtomicBoolean();
        this.isVideoMuted = true;
        this.lastVideoPositionFromPauseMillis = -1L;
        HashSet hashSet = new HashSet();
        this.videoProgressTrackers = hashSet;
        this.lifecycleCallbacksAdapter = new AbstractC1792a() { // from class: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView.1
            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (!activity.equals(AppLovinVastMediaView.this.viewActivity) || AppLovinVastMediaView.this.isVideoPausedByUser) {
                    return;
                }
                AppLovinVastMediaView.this.maybeHandleResume();
            }

            @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (activity.equals(AppLovinVastMediaView.this.viewActivity)) {
                    AppLovinVastMediaView.this.maybeHandlePause();
                }
            }
        };
        C1521a vastAd = appLovinNativeAdImpl.getVastAd();
        this.vastAd = vastAd;
        boolean mo7120FF = vastAd.mo7120FF();
        this.isVideoStream = mo7120FF;
        if (AbstractC1812u.m9926a(C1709b.aMb, c1760n)) {
            checkCachedAdResourcesAsync(!mo7120FF);
        }
        if (mo7120FF) {
            AppLovinCommunicator.getInstance(context).subscribe(this, "video_caching_failed");
        }
        if (vastAd.m7138LZ()) {
            this.industryIconImageView = C1527g.m7193b(vastAd.m7137LY().m7195Mv(), context, c1760n);
            int dpToPx = AppLovinSdkUtils.dpToPx(context, ((Integer) c1760n.m9165a(C1709b.aPz)).intValue());
            this.industryIconImageView.setLayoutParams(new FrameLayout.LayoutParams(dpToPx, dpToPx, ((Integer) c1760n.m9165a(C1709b.aPB)).intValue()));
            this.industryIconImageView.setOnClickListener(new ViewOnClickListenerC1766a());
            addView(this.industryIconImageView);
        }
        if (((Boolean) c1760n.m9165a(C1709b.aPG)).booleanValue()) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.videoWidgetLinearLayout = linearLayout;
            linearLayout.setOrientation(0);
            this.videoWidgetLinearLayout.setBackgroundResource(C1872R.drawable.applovin_rounded_black_background);
            this.videoWidgetLinearLayout.setAlpha(((Float) c1760n.m9165a(C1709b.aPF)).floatValue());
            ImageView imageView = new ImageView(context);
            this.playPauseButtonImageView = imageView;
            imageView.setClickable(true);
            ViewOnClickListenerC1769d viewOnClickListenerC1769d = new ViewOnClickListenerC1769d();
            this.playPauseButtonImageView.setOnClickListener(viewOnClickListenerC1769d);
            int dpToPx2 = AppLovinSdkUtils.dpToPx(context, ((Integer) c1760n.m9165a(C1709b.aPD)).intValue());
            this.playPauseButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(dpToPx2, dpToPx2));
            populatePlayPauseImage(false);
            this.videoWidgetLinearLayout.addView(this.playPauseButtonImageView);
            this.muteButtonImageView = new ImageView(context);
            if (populateMuteImage(this.isVideoMuted)) {
                i2 = AppLovinSdkUtils.dpToPx(context, ((Integer) c1760n.m9165a(C1709b.aPC)).intValue());
                this.muteButtonImageView.setClickable(true);
                this.muteButtonImageView.setOnClickListener(viewOnClickListenerC1769d);
                this.muteButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
                this.videoWidgetLinearLayout.addView(this.muteButtonImageView);
            } else {
                i2 = 0;
            }
            int dpToPx3 = AppLovinSdkUtils.dpToPx(context, ((Integer) c1760n.m9165a(C1709b.aPE)).intValue());
            this.videoWidgetLinearLayout.setPadding(dpToPx3, dpToPx3, dpToPx3, dpToPx3);
            int i3 = dpToPx3 * 2;
            this.videoWidgetLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(dpToPx2 + i2 + i3, Math.max(dpToPx2, i2) + i3, BadgeDrawable.BOTTOM_START));
            addView(this.videoWidgetLinearLayout);
        }
        if (((Boolean) c1760n.m9165a(C1709b.aPH)).booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.replayIconContainer = frameLayout;
            frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.replayIconContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.replayIconContainer.setVisibility(4);
            this.replayIconContainer.setOnClickListener(new ViewOnClickListenerC1769d());
            ImageView imageView2 = new ImageView(getContext());
            int dpToPx4 = AppLovinSdkUtils.dpToPx(context, ((Integer) c1760n.m9165a(C1709b.aPI)).intValue());
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(dpToPx4, dpToPx4, 17));
            imageView2.setImageResource(C1872R.drawable.applovin_ic_replay_icon);
            imageView2.setAdjustViewBounds(true);
            imageView2.setMaxHeight(this.replayIconContainer.getHeight());
            imageView2.setMaxWidth(this.replayIconContainer.getWidth());
            this.replayIconContainer.addView(imageView2);
            addView(this.replayIconContainer);
        }
        C0905aw m2859cY = new C0905aw.a(getContext()).m2859cY();
        this.mediaPlayer = m2859cY;
        C1768c c1768c = new C1768c();
        m2859cY.m2830f(c1768c);
        m2859cY.mo2714u(0);
        C1462g c1462g = new C1462g(getContext());
        this.videoView = c1462g;
        c1462g.m6608nG();
        c1462g.setControllerVisibilityListener(c1768c);
        c1462g.setPlayer(m2859cY);
        c1462g.setOnTouchListener(new AppLovinTouchToClickListener(c1760n, C1709b.aLn, getContext(), new C1767b(appLovinNativeAdImpl)));
        addView(c1462g);
        bringChildToFront(this.industryIconImageView);
        bringChildToFront(this.videoWidgetLinearLayout);
        prepareMediaPlayer();
        appLovinNativeAdImpl.setVideoView(c1462g);
        hashSet.addAll(vastAd.m7146a(C1521a.c.VIDEO, C1532l.aXV));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        maybeHandleOnAttachedToWindow();
        if (this.isVideoPausedByUser) {
            return;
        }
        maybeHandleResume();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        maybeHandlePause();
        super.onDetachedFromWindow();
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinMediaView
    public void destroy() {
        finishVideo();
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.playPauseButtonImageView;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        ImageView imageView3 = this.muteButtonImageView;
        if (imageView3 != null) {
            imageView3.setOnClickListener(null);
        }
        FrameLayout frameLayout = this.replayIconContainer;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(null);
        }
        this.videoView.setOnTouchListener(null);
        this.viewActivity = null;
        this.mediaPlayer.release();
        this.vastAd.getAdEventTracker().m8433IM();
        this.countdownManager.m7027rA();
        this.countdownHandler.removeCallbacksAndMessages(null);
        if (this.isVideoStream) {
            AppLovinCommunicator.getInstance(getContext()).unsubscribe(this, "video_caching_failed");
        }
        super.destroy();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.vastAd.getAdIdNumber() && this.isVideoStream) {
                int i2 = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && i2 >= 200 && i2 < 300) || this.videoWasCompleted || this.mediaPlayer.mo2715v()) {
                    return;
                }
                handleMediaError("Video cache error during stream. ResponseCode=" + i2 + ", exception=" + string);
            }
        }
    }

    private void prepareMediaPlayer() {
        if (!AbstractC1812u.m9926a(C1709b.aMb, this.sdk)) {
            checkCachedAdResourcesImmediately(!this.isVideoStream);
        }
        C1282u m5074c = new C1282u.a(new C1371p(getContext(), C1392ai.m5858a(getContext(), "com.applovin.sdk"))).m5074c(C0884ab.m2451a(this.vastAd.mo7122FI()));
        this.mediaPlayer.m2832h(!this.isVideoMuted ? 1 : 0);
        this.mediaPlayer.m2825a(m5074c);
        this.mediaPlayer.mo2681aD();
        this.mediaPlayer.mo2711k(false);
    }

    private void maybeHandleOnAttachedToWindow() {
        if (this.initialOnAttachedToWindowHandled.compareAndSet(false, true)) {
            if (this.industryIconImageView != null && this.vastAd.m7138LZ()) {
                maybeFireTrackers(C1521a.c.INDUSTRY_ICON_IMPRESSION);
                this.industryIconImageView.setVisibility(0);
            }
            this.startTimeMillis = SystemClock.elapsedRealtime();
            maybeFireTrackers(C1521a.c.IMPRESSION);
            maybeFireTrackers(C1521a.c.VIDEO, "creativeView");
            this.vastAd.getAdEventTracker().m8432IL();
            this.vastAd.setHasShown(true);
            this.sdk.m9096BD().trackImpression(this.vastAd);
            this.viewActivity = C1793b.m9621y(AbstractC1812u.m9870A(this));
            this.sdk.m9104BM().m8420a(this.lifecycleCallbacksAdapter);
            this.mediaPlayer.mo2711k(true);
            this.countdownManager.m7026a(COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING, TimeUnit.SECONDS.toMillis(1L), new C1505k.a() { // from class: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView.2
                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rB */
                public void mo6852rB() {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis - (AppLovinVastMediaView.this.mediaPlayer.mo2690aM() - AppLovinVastMediaView.this.mediaPlayer.mo2691aN()));
                    int videoPercentViewed = AppLovinVastMediaView.this.getVideoPercentViewed();
                    HashSet hashSet = new HashSet();
                    Iterator it = new HashSet(AppLovinVastMediaView.this.videoProgressTrackers).iterator();
                    while (it.hasNext()) {
                        C1531k c1531k = (C1531k) it.next();
                        if (c1531k.m7213h(seconds, videoPercentViewed)) {
                            hashSet.add(c1531k);
                            AppLovinVastMediaView.this.videoProgressTrackers.remove(c1531k);
                        }
                    }
                    AppLovinVastMediaView.this.maybeFireTrackers(hashSet);
                    if (videoPercentViewed >= 25 && videoPercentViewed < 50) {
                        AppLovinVastMediaView.this.vastAd.getAdEventTracker().m8463IX();
                        return;
                    }
                    if (videoPercentViewed >= 50 && videoPercentViewed < 75) {
                        AppLovinVastMediaView.this.vastAd.getAdEventTracker().m8464IY();
                    } else if (videoPercentViewed >= 75) {
                        AppLovinVastMediaView.this.vastAd.getAdEventTracker().m8465IZ();
                    }
                }

                @Override // com.applovin.impl.adview.C1505k.a
                /* renamed from: rC */
                public boolean mo6853rC() {
                    return !AppLovinVastMediaView.this.videoWasCompleted;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandlePause() {
        if (this.automaticPauseHandled.compareAndSet(false, true)) {
            maybeFireTrackers(C1521a.c.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
            this.vastAd.getAdEventTracker().m8467Jb();
            pauseVideo();
            populatePlayPauseImage(true);
            this.automaticResumeHandled.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandleResume() {
        if (this.automaticResumeHandled.compareAndSet(false, true)) {
            maybeFireTrackers(C1521a.c.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
            this.vastAd.getAdEventTracker().m8468Jc();
            if (this.lastVideoPositionFromPauseMillis >= 0) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(TAG, "Resuming video at position " + this.lastVideoPositionFromPauseMillis);
                }
                this.mediaPlayer.mo2711k(true);
                this.countdownManager.start();
                this.lastVideoPositionFromPauseMillis = -1L;
            } else {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(TAG, "Invalid last video position, isVideoPlaying=" + this.mediaPlayer.mo2715v());
                }
            }
            populatePlayPauseImage(false);
            this.automaticPauseHandled.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishVideo() {
        maybeFireTrackers(C1521a.c.VIDEO, "close");
        maybeHandlePause();
        this.sdk.m9104BM().m8421b(this.lifecycleCallbacksAdapter);
        if (this.videoWasCompleted) {
            maybeFireRemainingCompletionTrackers();
            this.vastAd.getAdEventTracker().m8466Ja();
        }
        if (this.videoEndListenerNotified.compareAndSet(false, true)) {
            this.sdk.m9096BD().trackVideoEnd(this.vastAd, TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.startTimeMillis), getVideoPercentViewed(), this.isVideoStream);
        }
    }

    private void pauseVideo() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(TAG, "Pausing video");
        }
        this.savedVideoPercentViewed = getVideoPercentViewed();
        this.lastVideoPositionFromPauseMillis = this.mediaPlayer.mo2691aN();
        this.mediaPlayer.mo2711k(false);
        this.countdownManager.m7025W();
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(TAG, "Paused video at position " + this.lastVideoPositionFromPauseMillis + " ms");
        }
    }

    private void checkCachedAdResourcesImmediately(boolean z) {
        if (AbstractC1812u.m9911a(z, this.vastAd, this.sdk, getContext()).isEmpty()) {
            return;
        }
        handleUnavailableCachedResources();
    }

    private void checkCachedAdResourcesAsync(boolean z) {
        AbstractC1812u.m9924a(z, this.vastAd, this.sdk, C1760n.getApplicationContext(), this);
    }

    @Override // com.applovin.impl.sdk.utils.AbstractC1812u.a
    public void onCachedResourcesChecked(boolean z) {
        if (z) {
            return;
        }
        handleUnavailableCachedResources();
    }

    private void handleUnavailableCachedResources() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(TAG, "Video failed due to unavailable resources");
        }
        finishVideo();
        showMediaImageView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMediaError(String str) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(TAG, str);
        }
        maybeFireTrackers(C1521a.c.ERROR, EnumC1526f.MEDIA_FILE_ERROR);
        this.vastAd.getAdEventTracker().m8437dj(str);
        if (this.mediaErrorHandled.compareAndSet(false, true)) {
            finishVideo();
            showMediaImageView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMediaImageView() {
        if (this.imageView.getDrawable() == null) {
            return;
        }
        this.imageView.setVisibility(0);
        this.videoView.setVisibility(8);
        LinearLayout linearLayout = this.videoWidgetLinearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (getVideoPercentViewed() < this.vastAd.m8551GE() || this.videoProgressTrackers.isEmpty()) {
            return;
        }
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10035h(TAG, "Firing " + this.videoProgressTrackers.size() + " un-fired video progress trackers when video was completed.");
        }
        maybeFireTrackers(this.videoProgressTrackers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVideoPercentViewed() {
        long mo2691aN = this.mediaPlayer.mo2691aN();
        if (this.videoWasCompleted) {
            return 100;
        }
        if (mo2691aN > 0) {
            return (int) ((mo2691aN / this.videoDurationMillis) * 100.0f);
        }
        return this.savedVideoPercentViewed;
    }

    private void populatePlayPauseImage(boolean z) {
        if (this.playPauseButtonImageView == null) {
            return;
        }
        C1521a c1521a = this.vastAd;
        Uri Ht = z ? c1521a.m8614Ht() : c1521a.m8615Hu();
        if (Ht != null) {
            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            this.playPauseButtonImageView.setImageURI(Ht);
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return;
        }
        this.playPauseButtonImageView.setImageResource(z ? C1872R.drawable.applovin_ic_play_icon : C1872R.drawable.applovin_ic_pause_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean populateMuteImage(boolean z) {
        if (this.muteButtonImageView == null) {
            return false;
        }
        C1521a c1521a = this.vastAd;
        Uri Hv = z ? c1521a.m8616Hv() : c1521a.m8617Hw();
        if (Hv != null) {
            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            this.muteButtonImageView.setImageURI(Hv);
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return true;
        }
        if (!C1799h.m9651KX()) {
            return false;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) getContext().getDrawable(z ? C1872R.drawable.applovin_ic_unmute_to_mute : C1872R.drawable.applovin_ic_mute_to_unmute);
        if (animatedVectorDrawable == null) {
            return false;
        }
        this.muteButtonImageView.setImageDrawable(animatedVectorDrawable);
        animatedVectorDrawable.start();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(Set<C1531k> set) {
        maybeFireTrackers(set, EnumC1526f.UNSPECIFIED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(C1521a.c cVar) {
        maybeFireTrackers(cVar, EnumC1526f.UNSPECIFIED);
    }

    private void maybeFireTrackers(C1521a.c cVar, String str) {
        maybeFireTrackers(cVar, str, EnumC1526f.UNSPECIFIED);
    }

    private void maybeFireTrackers(C1521a.c cVar, EnumC1526f enumC1526f) {
        maybeFireTrackers(cVar, "", enumC1526f);
    }

    private void maybeFireTrackers(C1521a.c cVar, String str, EnumC1526f enumC1526f) {
        maybeFireTrackers(this.vastAd.m7145a(cVar, str), enumC1526f);
    }

    private void maybeFireTrackers(Set<C1531k> set, EnumC1526f enumC1526f) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.mediaPlayer.mo2691aN());
        C1535o m7135LV = this.vastAd.m7135LV();
        Uri m7248MI = m7135LV != null ? m7135LV.m7248MI() : null;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(TAG, "Firing " + set.size() + " tracker(s): " + set);
        }
        C1533m.m7225a(set, seconds, m7248MI, enumC1526f, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$c */
    class C1768c implements InterfaceC0896an.b, C1461f.d {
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

        private C1768c() {
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: Z */
        public void mo2294Z(int i2) {
            C1820x c1820x = AppLovinVastMediaView.this.logger;
            if (C1820x.m10022Fn()) {
                AppLovinVastMediaView.this.logger.m10033f(AppLovinVastMediaView.TAG, "Player state changed to state " + i2 + " and will play when ready: " + AppLovinVastMediaView.this.mediaPlayer.mo2682aE());
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    C1820x c1820x2 = AppLovinVastMediaView.this.logger;
                    if (C1820x.m10022Fn()) {
                        AppLovinVastMediaView.this.logger.m10033f(AppLovinVastMediaView.TAG, "Video completed");
                    }
                    AppLovinVastMediaView.this.videoWasCompleted = true;
                    AppLovinVastMediaView.this.finishVideo();
                    if (AppLovinVastMediaView.this.replayIconContainer != null) {
                        C1813v.m9976a(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$c$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                AppLovinVastMediaView.C1768c.this.m9189HH();
                            }
                        });
                        return;
                    } else {
                        AppLovinVastMediaView.this.showMediaImageView();
                        return;
                    }
                }
                return;
            }
            AppLovinVastMediaView.this.mediaPlayer.m2832h(!AppLovinVastMediaView.this.isVideoMuted ? 1 : 0);
            AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
            appLovinVastMediaView.videoDurationMillis = appLovinVastMediaView.mediaPlayer.mo2690aM();
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().m8473b(TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis), AbstractC1812u.m9891P(AppLovinVastMediaView.this.sdk));
            C1820x c1820x3 = AppLovinVastMediaView.this.logger;
            if (C1820x.m10022Fn()) {
                AppLovinVastMediaView.this.logger.m10033f(AppLovinVastMediaView.TAG, "MediaPlayer prepared: " + AppLovinVastMediaView.this.mediaPlayer);
            }
            AppLovinVastMediaView.this.countdownManager.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: HH */
        public /* synthetic */ void m9189HH() {
            AppLovinVastMediaView.this.mediaPlayer.mo2706b(0L);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public void mo2307a(C0893ak c0893ak) {
            AppLovinVastMediaView.this.handleMediaError("Video view error (" + AbstractC1812u.m9906a(c0893ak, AppLovinVastMediaView.this.sdk) + ")");
        }

        @Override // com.applovin.exoplayer2.p066ui.C1461f.d
        /* renamed from: eZ */
        public void mo6568eZ(int i2) {
            if (i2 == 0) {
                AppLovinVastMediaView.this.videoView.m6608nG();
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$b */
    private class C1767b implements AppLovinTouchToClickListener.OnClickListener {
        private final AppLovinNativeAdImpl aHh;

        public C1767b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.aHh = appLovinNativeAdImpl;
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            Uri mo7124FL;
            AppLovinVastMediaView.this.maybeFireTrackers(C1521a.c.VIDEO_CLICK);
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().m8472Jg();
            if (AppLovinVastMediaView.this.vastAd.mo7125Gq() && (mo7124FL = AppLovinVastMediaView.this.vastAd.mo7124FL()) != null) {
                C1820x c1820x = AppLovinVastMediaView.this.logger;
                if (C1820x.m10022Fn()) {
                    AppLovinVastMediaView.this.logger.m10033f(AppLovinVastMediaView.TAG, "Clicking through video");
                }
                AppLovinVastMediaView.this.sdk.m9096BD().maybeSubmitPersistentPostbacks(AppLovinVastMediaView.this.vastAd.m8621a(motionEvent, false));
                this.aHh.handleNativeAdClick(mo7124FL, null, motionEvent, AppLovinVastMediaView.this.getContext());
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$a */
    private class ViewOnClickListenerC1766a implements View.OnClickListener {
        private ViewOnClickListenerC1766a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Uri m7196Mw;
            C1527g m7137LY = AppLovinVastMediaView.this.vastAd.m7137LY();
            if (m7137LY == null || (m7196Mw = m7137LY.m7196Mw()) == null) {
                return;
            }
            C1820x c1820x = AppLovinVastMediaView.this.logger;
            if (C1820x.m10022Fn()) {
                AppLovinVastMediaView.this.logger.m10033f(AppLovinVastMediaView.TAG, "Industry icon clicked, opening URL: " + m7196Mw);
            }
            AppLovinVastMediaView.this.maybeFireTrackers(C1521a.c.INDUSTRY_ICON_CLICK);
            C1810s.m9858a(m7196Mw, view.getContext(), AppLovinVastMediaView.this.sdk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$d */
    class ViewOnClickListenerC1769d implements View.OnClickListener {
        private ViewOnClickListenerC1769d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == AppLovinVastMediaView.this.playPauseButtonImageView) {
                if (AppLovinVastMediaView.this.mediaPlayer.mo2715v()) {
                    AppLovinVastMediaView.this.isVideoPausedByUser = true;
                    AppLovinVastMediaView.this.maybeHandlePause();
                    return;
                } else {
                    AppLovinVastMediaView.this.isVideoPausedByUser = false;
                    AppLovinVastMediaView.this.maybeHandleResume();
                    return;
                }
            }
            if (view == AppLovinVastMediaView.this.muteButtonImageView) {
                boolean z = !AppLovinVastMediaView.this.isVideoMuted;
                AppLovinVastMediaView.this.isVideoMuted = z;
                AppLovinVastMediaView.this.mediaPlayer.m2832h(!z ? 1 : 0);
                AppLovinVastMediaView.this.populateMuteImage(z);
                return;
            }
            if (view == AppLovinVastMediaView.this.replayIconContainer) {
                C1813v.m9977b(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$d$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppLovinVastMediaView.ViewOnClickListenerC1769d.this.m9190sQ();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: sQ */
        public /* synthetic */ void m9190sQ() {
            AppLovinVastMediaView.this.videoWasCompleted = false;
            AppLovinVastMediaView.this.automaticResumeHandled.set(false);
            AppLovinVastMediaView.this.sdk.m9104BM().m8420a(AppLovinVastMediaView.this.lifecycleCallbacksAdapter);
            AppLovinVastMediaView.this.maybeHandleResume();
        }
    }
}
