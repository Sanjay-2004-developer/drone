package com.applovin.impl.adview.activity.p074b;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.applovin.impl.adview.C1479a;
import com.applovin.impl.adview.C1508n;
import com.applovin.impl.adview.InterfaceC1501g;
import com.applovin.impl.adview.activity.p073a.C1487d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p100a.C1682d;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.C1872R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.adview.activity.b.g */
/* loaded from: classes.dex */
public class C1495g extends AbstractC1489a implements InterfaceC1501g {
    private final AtomicBoolean ajD;
    private long ajE;
    private long ajF;
    private final C1487d ajR;
    private double ajS;
    private double ajT;
    private final AtomicBoolean ajU;
    private final C1479a aju;
    private final C1508n ajv;
    private boolean isVideoMuted;
    private final boolean isVideoStream;
    private final ImageView muteButtonImageView;

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: bE */
    public void mo6811bE(long j2) {
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void pauseVideo() {
    }

    public C1495g(AbstractC1694e abstractC1694e, Activity activity, Map<String, Object> map, C1760n c1760n, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC1694e, activity, map, c1760n, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.ajR = new C1487d(this.aiL, this.ahM, this.sdk);
        boolean mo7120FF = this.aiL.mo7120FF();
        this.isVideoStream = mo7120FF;
        this.ajU = new AtomicBoolean();
        this.ajD = new AtomicBoolean();
        this.isVideoMuted = AbstractC1812u.m9891P(this.sdk);
        this.ajE = -2L;
        this.ajF = 0L;
        if (AbstractC1812u.m9926a(C1709b.aMb, c1760n)) {
            checkCachedAdResourcesAsync(false);
        }
        a aVar = new a();
        if (abstractC1694e.m8574Gc() >= 0) {
            C1508n c1508n = new C1508n(abstractC1694e.m8580Gj(), activity);
            this.ajv = c1508n;
            c1508n.setVisibility(8);
            c1508n.setOnClickListener(aVar);
        } else {
            this.ajv = null;
        }
        if (m6913a(this.isVideoMuted, c1760n)) {
            ImageView imageView = new ImageView(activity);
            this.muteButtonImageView = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(aVar);
            m6914av(this.isVideoMuted);
        } else {
            this.muteButtonImageView = null;
        }
        if (mo7120FF) {
            C1479a c1479a = new C1479a(activity, ((Integer) c1760n.m9165a(C1709b.aNp)).intValue(), R.attr.progressBarStyleLarge);
            this.aju = c1479a;
            c1479a.setColor(Color.parseColor("#75FFFFFF"));
            c1479a.setBackgroundColor(Color.parseColor("#00000000"));
            c1479a.setVisibility(8);
            return;
        }
        this.aju = null;
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sA */
    public void mo6818sA() {
        mo6807a((ViewGroup) null);
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: a */
    public void mo6807a(ViewGroup viewGroup) {
        this.ajR.m6786a(this.muteButtonImageView, this.ajv, this.aiR, this.aju, this.agn, this.aiQ, viewGroup);
        this.aiQ.getController().m6964a(this);
        if (!AbstractC1812u.m9926a(C1709b.aMb, this.sdk)) {
            checkCachedAdResourcesImmediately(false);
        }
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6766qN();
        }
        if (this.agn != null) {
            this.agn.m7091sg();
        }
        this.aiQ.renderAd(this.aiL);
        if (this.ajv != null) {
            this.sdk.m9106BO().m8931a(new C1724ab(this.sdk, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.adview.activity.b.g$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1495g.this.m6919te();
                }
            }), C1742q.b.MAIN, this.aiL.m8575Gd(), true);
        }
        this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, "updateMainViewOM", new Runnable() { // from class: com.applovin.impl.adview.activity.b.g$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1495g.this.m6917sX();
            }
        }), C1742q.b.MAIN, 500L);
        super.m6810au(this.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sX */
    public /* synthetic */ void m6917sX() {
        ArrayList arrayList = new ArrayList();
        if (this.aiR != null) {
            arrayList.add(new C1682d(this.aiR, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        if (this.agn != null && this.agn.m7092sh()) {
            arrayList.add(new C1682d(this.agn, FriendlyObstructionPurpose.NOT_VISIBLE, this.agn.getIdentifier()));
        }
        this.aiL.getAdEventTracker().m8434a(this.aiQ, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: te */
    public void m6919te() {
        if (this.ajD.compareAndSet(false, true)) {
            m6808a(this.ajv, this.aiL.m8574Gc(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.g$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1495g.this.m6920tn();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tn */
    public /* synthetic */ void m6920tn() {
        this.ajE = -1L;
        this.ajF = SystemClock.elapsedRealtime();
    }

    /* renamed from: th */
    public void m6929th() {
        this.ajE = SystemClock.elapsedRealtime() - this.ajF;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.ajE + "ms");
        }
        if (mo6827sJ()) {
            m6824sG();
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
            }
            this.ajh.m8690Jx();
            return;
        }
        m6918sY();
    }

    /* renamed from: sY */
    private void m6918sY() {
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
        m6928tc();
    }

    /* renamed from: tc */
    public void m6928tc() {
        if (this.ajU.compareAndSet(false, true)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Showing postitial...");
            }
            m6814bu("javascript:al_showPostitial();");
            C1508n c1508n = this.ajv;
            if (c1508n != null) {
                c1508n.setVisibility(8);
            }
            ImageView imageView = this.muteButtonImageView;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            C1479a c1479a = this.aju;
            if (c1479a != null) {
                c1479a.m6767qO();
            }
            if (this.aiR != null) {
                if (this.aiL.m8576Ge() >= 0) {
                    m6808a(this.aiR, this.aiL.m8576Ge(), new Runnable() { // from class: com.applovin.impl.adview.activity.b.g$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1495g.this.m6921ts();
                        }
                    });
                } else {
                    this.aiR.setVisibility(0);
                }
            }
            this.aiQ.getController().m6978qW();
            m6830sM();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ts */
    public /* synthetic */ void m6921ts() {
        this.aiV = SystemClock.elapsedRealtime();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sN */
    public void mo6831sN() {
        super.mo6831sN();
        m6916sT();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: rl */
    public void mo6817rl() {
        super.mo6817rl();
        m6916sT();
    }

    /* renamed from: sT */
    private void m6916sT() {
        this.ajR.mo6775a(this.aiS);
        this.aiV = SystemClock.elapsedRealtime();
        this.ajS = 100.0d;
    }

    @Override // com.applovin.impl.adview.InterfaceC1501g
    /* renamed from: a */
    public void mo6922a(double d2) {
        m6814bu("javascript:al_setVideoMuted(" + this.isVideoMuted + ");");
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6767qO();
        }
        if (this.ajv != null) {
            m6919te();
        }
        this.aiQ.getController().m6977qV();
        this.ajT = d2;
        mo6829sL();
        if (this.aiL.m8599Hc()) {
            this.ajh.m8692a(this.aiL, null);
        }
    }

    @Override // com.applovin.impl.adview.InterfaceC1501g
    /* renamed from: ru */
    public void mo6924ru() {
        m6928tc();
    }

    @Override // com.applovin.impl.adview.InterfaceC1501g
    /* renamed from: b */
    public void mo6923b(double d2) {
        this.ajS = d2;
    }

    @Override // com.applovin.impl.adview.InterfaceC1501g
    /* renamed from: rv */
    public void mo6925rv() {
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6766qN();
        }
    }

    @Override // com.applovin.impl.adview.InterfaceC1501g
    /* renamed from: rw */
    public void mo6926rw() {
        C1479a c1479a = this.aju;
        if (c1479a != null) {
            c1479a.m6767qO();
        }
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    public void dismiss() {
        mo6821sD();
        super.dismiss();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sJ */
    protected boolean mo6827sJ() {
        return m6828sK() && !mo6826sI();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sI */
    protected boolean mo6826sI() {
        return this.ajS >= ((double) this.aiL.m8551GE());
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
        m6918sY();
    }

    @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a
    /* renamed from: sD */
    protected void mo6821sD() {
        super.m6806a((int) this.ajS, this.isVideoStream, mo6826sI(), this.ajE);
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
                long millis2 = this.ajT > 0.0d ? 0 + TimeUnit.SECONDS.toMillis((long) this.ajT) : 0L;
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
                    millis2 += millis;
                }
                m8567GU = (long) (millis2 * (this.aiL.m8567GU() / 100.0d));
            }
            m6812bF(m8567GU);
        }
    }

    /* renamed from: a */
    private static boolean m6913a(boolean z, C1760n c1760n) {
        if (!((Boolean) c1760n.m9165a(C1709b.aNe)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c1760n.m9165a(C1709b.aNf)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) c1760n.m9165a(C1709b.aNh)).booleanValue();
    }

    /* renamed from: av */
    private void m6914av(boolean z) {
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
    protected void m6927tb() {
        this.isVideoMuted = !this.isVideoMuted;
        m6814bu("javascript:al_setVideoMuted(" + this.isVideoMuted + ");");
        m6914av(this.isVideoMuted);
        m6816d(this.isVideoMuted, 0L);
    }

    /* renamed from: com.applovin.impl.adview.activity.b.g$a */
    private class a implements View.OnClickListener {
        private a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view != C1495g.this.ajv) {
                if (view == C1495g.this.muteButtonImageView) {
                    C1495g.this.m6927tb();
                    return;
                }
                C1820x c1820x = C1495g.this.logger;
                if (C1820x.m10022Fn()) {
                    C1495g.this.logger.m10036i("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            C1495g.this.m6929th();
        }
    }
}
