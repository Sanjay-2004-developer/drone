package com.applovin.impl.adview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.applovin.impl.adview.AbstractC1504j;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.adview.m */
/* loaded from: classes.dex */
class DialogC1507m extends Dialog implements InterfaceC1506l {
    private final Activity ahM;
    private final C1498d ahN;
    private final C1690a ahO;
    private RelativeLayout ahP;
    private AbstractC1504j ahQ;
    private final C1820x logger;
    private final C1760n sdk;

    DialogC1507m(C1690a c1690a, C1498d c1498d, Activity activity, C1760n c1760n) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        if (c1690a == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (c1498d == null) {
            throw new IllegalArgumentException("No main view specified");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.ahM = activity;
        this.ahN = c1498d;
        this.ahO = c1690a;
        requestWindowFeature(1);
        setCancelable(false);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m7039rF();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        try {
            Window window = getWindow();
            if (window != null) {
                window.setFlags(this.ahM.getWindow().getAttributes().flags, this.ahM.getWindow().getAttributes().flags);
                window.addFlags(16777216);
            } else if (C1820x.m10022Fn()) {
                this.logger.m10036i("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            }
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("ExpandedAdDialog", "Setting window flags failed.", th);
            }
        }
    }

    /* renamed from: rF */
    private void m7039rF() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.ahN.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(this.ahM);
        this.ahP = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.ahP.setBackgroundColor(-1157627904);
        this.ahP.addView(this.ahN);
        if (!this.ahO.m8514FN()) {
            m7034a(this.ahO.m8515FO());
            m7041rH();
        }
        setContentView(this.ahP);
    }

    /* renamed from: rG */
    private void m7040rG() {
        this.ahN.m6999bq("javascript:al_onCloseTapped();");
        dismiss();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.ahN.m6999bq("javascript:al_onBackPressed();");
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface, com.applovin.impl.adview.InterfaceC1506l
    public void dismiss() {
        C1717d statsManagerHelper = this.ahN.getStatsManagerHelper();
        if (statsManagerHelper != null) {
            statsManagerHelper.m8759JP();
        }
        this.ahM.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.m$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DialogC1507m.this.m7043rL();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rL */
    public /* synthetic */ void m7043rL() {
        this.ahP.removeView(this.ahN);
        super.dismiss();
    }

    /* renamed from: a */
    private void m7034a(AbstractC1504j.a aVar) {
        if (this.ahQ != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("ExpandedAdDialog", "Attempting to create duplicate close button");
                return;
            }
            return;
        }
        AbstractC1504j m7021a = AbstractC1504j.m7021a(aVar, this.ahM);
        this.ahQ = m7021a;
        m7021a.setVisibility(8);
        this.ahQ.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.m$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC1507m.this.m7038j(view);
            }
        });
        this.ahQ.setClickable(false);
        int m7036ga = m7036ga(((Integer) this.sdk.m9165a(C1709b.aME)).intValue());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m7036ga, m7036ga);
        layoutParams.addRule(10);
        layoutParams.addRule(((Boolean) this.sdk.m9165a(C1709b.aMH)).booleanValue() ? 9 : 11);
        this.ahQ.mo7022fZ(m7036ga);
        int m7036ga2 = m7036ga(((Integer) this.sdk.m9165a(C1709b.aMG)).intValue());
        int m7036ga3 = m7036ga(((Integer) this.sdk.m9165a(C1709b.aMF)).intValue());
        layoutParams.setMargins(m7036ga3, m7036ga2, m7036ga3, 0);
        this.ahP.addView(this.ahQ, layoutParams);
        this.ahQ.bringToFront();
        int m7036ga4 = m7036ga(((Integer) this.sdk.m9165a(C1709b.aMI)).intValue());
        View view = new View(this.ahM);
        view.setBackgroundColor(0);
        int i2 = m7036ga + m7036ga4;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams2.addRule(10);
        layoutParams2.addRule(((Boolean) this.sdk.m9165a(C1709b.aMH)).booleanValue() ? 9 : 11);
        layoutParams2.setMargins(m7036ga3 - m7036ga(5), m7036ga2 - m7036ga(5), m7036ga3 - m7036ga(5), 0);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.adview.m$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DialogC1507m.this.m7037i(view2);
            }
        });
        this.ahP.addView(view, layoutParams2);
        view.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m7038j(View view) {
        m7040rG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m7037i(View view) {
        if (this.ahQ.isClickable()) {
            this.ahQ.performClick();
        }
    }

    /* renamed from: rH */
    private void m7041rH() {
        this.ahM.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.m$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DialogC1507m.this.m7042rK();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rK */
    public /* synthetic */ void m7042rK() {
        try {
            if (this.ahQ == null) {
                m7040rG();
            }
            this.ahQ.setVisibility(0);
            this.ahQ.bringToFront();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.applovin.impl.adview.m.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    DialogC1507m.this.ahQ.setClickable(true);
                }
            });
            this.ahQ.startAnimation(alphaAnimation);
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("ExpandedAdDialog", "Unable to fade in close button", th);
            }
            m7040rG();
        }
    }

    /* renamed from: ga */
    private int m7036ga(int i2) {
        return AppLovinSdkUtils.dpToPx(this.ahM, i2);
    }

    /* renamed from: rI */
    public C1690a m7044rI() {
        return this.ahO;
    }

    /* renamed from: rJ */
    public C1498d m7045rJ() {
        return this.ahN;
    }
}
