package com.applovin.impl.adview.activity.p074b;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.adview.C1505k;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1527g;
import com.applovin.impl.p075b.C1531k;
import com.applovin.impl.p075b.C1532l;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.p075b.C1534n;
import com.applovin.impl.p075b.C1535o;
import com.applovin.impl.p075b.EnumC1526f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.C1682d;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.adview.activity.b.d */
/* loaded from: classes.dex */
public class C1492d extends C1494f {
    private final C1521a ajq;
    private final Set<C1531k> videoProgressTrackers;

    public C1492d(AbstractC1694e abstractC1694e, final Activity activity, Map<String, Object> map, final C1760n c1760n, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.videoProgressTrackers = hashSet;
        C1521a c1521a = (C1521a) abstractC1694e;
        this.ajq = c1521a;
        if (c1521a.m7138LZ()) {
            this.industryIconImageView = C1527g.m7193b(c1521a.m7137LY().m7195Mv(), activity, c1760n);
            this.industryIconImageView.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.activity.b.d$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1492d.this.m6855a(activity, c1760n, view);
                }
            });
        }
        hashSet.addAll(c1521a.m7146a(C1521a.c.VIDEO, C1532l.aXV));
        maybeFireTrackers(C1521a.c.IMPRESSION);
        maybeFireTrackers(C1521a.c.VIDEO, "creativeView");
        c1521a.getAdEventTracker().m8432IL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m6855a(Activity activity, C1760n c1760n, View view) {
        Uri m7196Mw = this.ajq.m7137LY().m7196Mw();
        if (m7196Mw != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + m7196Mw);
            }
            maybeFireTrackers(C1521a.c.INDUSTRY_ICON_CLICK);
            C1810s.m9858a(m7196Mw, activity, c1760n);
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void onPause() {
        super.onPause();
        maybeFireTrackers(this.ajC ? C1521a.c.COMPANION : C1521a.c.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
        this.ajq.getAdEventTracker().m8467Jb();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void onResume() {
        super.onResume();
        maybeFireTrackers(this.ajC ? C1521a.c.COMPANION : C1521a.c.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
        this.ajq.getAdEventTracker().m8468Jc();
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f, com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void dismiss() {
        if (this.ajq != null) {
            maybeFireTrackers(C1521a.c.VIDEO, "close");
            maybeFireTrackers(C1521a.c.COMPANION, "close");
        }
        super.dismiss();
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f, com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sA */
    public void mo6818sA() {
        mo6807a((ViewGroup) null);
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f, com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: a */
    public void mo6807a(ViewGroup viewGroup) {
        super.mo6807a(viewGroup);
        if (m6858td()) {
            maybeFireTrackers(C1521a.c.INDUSTRY_ICON_IMPRESSION);
            this.industryIconImageView.setVisibility(0);
        }
        this.countdownManager.m7026a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new C1505k.a() { // from class: com.applovin.impl.adview.activity.b.d.1
            @Override // com.applovin.impl.adview.C1505k.a
            /* renamed from: rB */
            public void mo6852rB() {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(C1492d.this.videoDurationMillis - (C1492d.this.ajM.getDuration() - C1492d.this.ajM.getCurrentPosition()));
                int videoPercentViewed = C1492d.this.getVideoPercentViewed();
                HashSet hashSet = new HashSet();
                for (C1531k c1531k : new HashSet(C1492d.this.videoProgressTrackers)) {
                    if (c1531k.m7213h(seconds, videoPercentViewed)) {
                        hashSet.add(c1531k);
                        C1492d.this.videoProgressTrackers.remove(c1531k);
                    }
                }
                C1492d.this.maybeFireTrackers(hashSet);
                if (videoPercentViewed >= 25 && videoPercentViewed < 50) {
                    C1492d.this.ajq.getAdEventTracker().m8463IX();
                    return;
                }
                if (videoPercentViewed >= 50 && videoPercentViewed < 75) {
                    C1492d.this.ajq.getAdEventTracker().m8464IY();
                } else if (videoPercentViewed >= 75) {
                    C1492d.this.ajq.getAdEventTracker().m8465IZ();
                }
            }

            @Override // com.applovin.impl.adview.C1505k.a
            /* renamed from: rC */
            public boolean mo6853rC() {
                return !C1492d.this.ajC;
            }
        });
        ArrayList arrayList = new ArrayList();
        if (this.aju != null) {
            arrayList.add(new C1682d(this.aju, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        if (this.ajv != null) {
            arrayList.add(new C1682d(this.ajv, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        if (this.ajw != null) {
            arrayList.add(new C1682d(this.ajw, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        if (this.agb != null) {
            arrayList.add(new C1682d(this.agb, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        if (this.ajy != null) {
            arrayList.add(new C1682d(this.ajy, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        if (this.muteButtonImageView != null) {
            arrayList.add(new C1682d(this.muteButtonImageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        if (this.ajx != null) {
            arrayList.add(new C1682d(this.ajx, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
        }
        if (this.agn != null && this.agn.m7092sh()) {
            arrayList.add(new C1682d(this.agn, FriendlyObstructionPurpose.NOT_VISIBLE, this.agn.getIdentifier()));
        }
        this.ajq.getAdEventTracker().m8434a(this.ajM, arrayList);
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: bG */
    protected void mo6860bG(long j2) {
        super.mo6860bG(j2);
        this.ajq.getAdEventTracker().m8473b(TimeUnit.MILLISECONDS.toSeconds(j2), AbstractC1812u.m9891P(this.sdk));
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: a */
    public void mo6859a(MotionEvent motionEvent, Bundle bundle) {
        maybeFireTrackers(C1521a.c.VIDEO_CLICK);
        this.ajq.getAdEventTracker().m8472Jg();
        super.mo6859a(motionEvent, bundle);
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f, com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void pauseVideo() {
        this.countdownManager.m7025W();
        super.pauseVideo();
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: sY */
    public void mo6861sY() {
        maybeFireTrackers(C1521a.c.VIDEO, "skip");
        this.ajq.getAdEventTracker().m8471Jf();
        super.mo6861sY();
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: sZ */
    protected void mo6862sZ() {
        super.mo6862sZ();
        C1521a c1521a = this.ajq;
        if (c1521a != null) {
            c1521a.getAdEventTracker().m8469Jd();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: ta */
    protected void mo6863ta() {
        super.mo6863ta();
        C1521a c1521a = this.ajq;
        if (c1521a != null) {
            c1521a.getAdEventTracker().m8470Je();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    public void handleMediaError(String str) {
        maybeFireTrackers(C1521a.c.ERROR, EnumC1526f.MEDIA_FILE_ERROR);
        this.ajq.getAdEventTracker().m8437dj(str);
        super.handleMediaError(str);
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: tb */
    public void mo6864tb() {
        super.mo6864tb();
        maybeFireTrackers(C1521a.c.VIDEO, this.isVideoMuted ? CampaignEx.JSON_NATIVE_VIDEO_MUTE : CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
        this.ajq.getAdEventTracker().m8474bc(this.isVideoMuted);
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f
    /* renamed from: tc */
    public void mo6865tc() {
        maybeFireRemainingCompletionTrackers();
        if (C1533m.m7229c(this.ajq)) {
            if (this.ajC) {
                return;
            }
            maybeFireTrackers(C1521a.c.COMPANION, "creativeView");
            this.ajq.getAdEventTracker().m8466Ja();
            super.mo6865tc();
            return;
        }
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
        }
        dismiss();
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (!mo6826sI() || this.videoProgressTrackers.isEmpty()) {
            return;
        }
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("AppLovinFullscreenActivity", "Firing " + this.videoProgressTrackers.size() + " un-fired video progress trackers when video was completed.");
        }
        maybeFireTrackers(this.videoProgressTrackers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(Set<C1531k> set) {
        maybeFireTrackers(set, EnumC1526f.UNSPECIFIED);
    }

    private void maybeFireTrackers(C1521a.c cVar) {
        maybeFireTrackers(cVar, EnumC1526f.UNSPECIFIED);
    }

    private void maybeFireTrackers(C1521a.c cVar, String str) {
        maybeFireTrackers(cVar, str, EnumC1526f.UNSPECIFIED);
    }

    private void maybeFireTrackers(C1521a.c cVar, EnumC1526f enumC1526f) {
        maybeFireTrackers(cVar, "", enumC1526f);
    }

    private void maybeFireTrackers(C1521a.c cVar, String str, EnumC1526f enumC1526f) {
        maybeFireTrackers(this.ajq.m7145a(cVar, str), enumC1526f);
    }

    private void maybeFireTrackers(Set<C1531k> set, EnumC1526f enumC1526f) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.ajM.getCurrentPosition());
        C1535o m7135LV = this.ajq.m7135LV();
        Uri m7248MI = m7135LV != null ? m7135LV.m7248MI() : null;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        C1533m.m7225a(set, seconds, m7248MI, enumC1526f, this.sdk);
    }

    @Override // com.applovin.impl.adview.activity.p074b.C1494f, com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sL */
    protected void mo6829sL() {
        long GU;
        int Ge;
        long j2 = 0;
        if (this.ajq.m8566GT() >= 0 || this.ajq.m8567GU() >= 0) {
            if (this.ajq.m8566GT() >= 0) {
                GU = this.ajq.m8566GT();
            } else {
                C1521a c1521a = this.ajq;
                C1534n m7134LU = c1521a.m7134LU();
                if (m7134LU != null && m7134LU.m7238MH() > 0) {
                    j2 = 0 + TimeUnit.SECONDS.toMillis(m7134LU.m7238MH());
                } else if (this.videoDurationMillis > 0) {
                    j2 = 0 + this.videoDurationMillis;
                }
                if (c1521a.m8568GV() && (Ge = (int) c1521a.m8576Ge()) > 0) {
                    j2 += TimeUnit.SECONDS.toMillis(Ge);
                }
                GU = (long) (j2 * (this.ajq.m8567GU() / 100.0d));
            }
            m6812bF(GU);
        }
    }

    /* renamed from: td */
    private boolean m6858td() {
        return this.industryIconImageView != null && this.ajq.m7138LZ();
    }
}
