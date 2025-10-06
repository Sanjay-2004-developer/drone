package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7698n;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.foundation.tools.C7740o;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.video.dynview.moffer.C8304a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8275b;
import com.mbridge.msdk.video.dynview.p409i.C8287a;
import com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.module.p415a.p416a.C8382g;
import com.mbridge.msdk.video.module.p415a.p416a.C8384i;
import com.mbridge.msdk.video.module.p415a.p416a.C8386k;
import com.mbridge.msdk.video.module.p415a.p416a.C8387l;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.video.signal.InterfaceC8503e;
import com.mbridge.msdk.video.signal.InterfaceC8507g;
import com.mbridge.msdk.video.signal.factory.C8506b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class MBridgeContainerView extends MBridgeBaseView implements InterfaceC8503e, InterfaceC8507g {

    /* renamed from: A */
    private int f23640A;

    /* renamed from: B */
    private int f23641B;

    /* renamed from: C */
    private boolean f23642C;

    /* renamed from: D */
    private boolean f23643D;

    /* renamed from: E */
    private boolean f23644E;

    /* renamed from: F */
    private boolean f23645F;

    /* renamed from: G */
    private boolean f23646G;

    /* renamed from: H */
    private boolean f23647H;

    /* renamed from: I */
    private int f23648I;

    /* renamed from: J */
    private boolean f23649J;

    /* renamed from: K */
    private boolean f23650K;

    /* renamed from: L */
    private int f23651L;

    /* renamed from: M */
    private int f23652M;

    /* renamed from: N */
    private int f23653N;

    /* renamed from: O */
    private int f23654O;

    /* renamed from: P */
    private int f23655P;

    /* renamed from: Q */
    private String f23656Q;

    /* renamed from: R */
    private C8506b f23657R;

    /* renamed from: S */
    private boolean f23658S;

    /* renamed from: T */
    private boolean f23659T;

    /* renamed from: U */
    private List<CampaignEx> f23660U;

    /* renamed from: n */
    private MBridgePlayableView f23661n;

    /* renamed from: o */
    private MBridgeClickCTAView f23662o;

    /* renamed from: p */
    private MBridgeClickMiniCardView f23663p;

    /* renamed from: q */
    private MBridgeNativeEndCardView f23664q;

    /* renamed from: r */
    private MBridgeH5EndCardView f23665r;

    /* renamed from: s */
    private MBridgeVastEndCardView f23666s;

    /* renamed from: t */
    private MBridgeLandingPageView f23667t;

    /* renamed from: u */
    private MBridgeVideoEndCoverView f23668u;

    /* renamed from: v */
    private MBridgeAlertWebview f23669v;

    /* renamed from: w */
    private MBridgeOrderCampView f23670w;

    /* renamed from: x */
    private String f23671x;

    /* renamed from: y */
    private int f23672y;

    /* renamed from: z */
    private int f23673z;

    public void setJSFactory(C8506b c8506b) {
        this.f23657R = c8506b;
    }

    public void addOrderViewData(List<CampaignEx> list) {
        if (list == null) {
            return;
        }
        this.f23660U = list;
    }

    public int getVideoSkipTime() {
        return this.f23648I;
    }

    public void setVideoSkipTime(int i2) {
        this.f23648I = i2;
    }

    public MBridgeContainerView(Context context) {
        super(context);
        this.f23673z = 1;
        this.f23640A = 1;
        this.f23641B = 1;
        this.f23642C = false;
        this.f23643D = false;
        this.f23644E = false;
        this.f23645F = true;
        this.f23646G = false;
        this.f23647H = false;
        this.f23649J = false;
        this.f23650K = false;
        this.f23658S = false;
        this.f23659T = false;
        this.f23660U = new ArrayList();
    }

    public MBridgeContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23673z = 1;
        this.f23640A = 1;
        this.f23641B = 1;
        this.f23642C = false;
        this.f23643D = false;
        this.f23644E = false;
        this.f23645F = true;
        this.f23646G = false;
        this.f23647H = false;
        this.f23649J = false;
        this.f23650K = false;
        this.f23658S = false;
        this.f23659T = false;
        this.f23660U = new ArrayList();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        setVisibility(0);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MBridgeBaseView[] mBridgeBaseViewArr = {this.f23661n, this.f23662o, this.f23663p, this.f23664q, this.f23665r, this.f23666s, this.f23667t, this.f23668u};
        for (int i2 = 0; i2 < 8; i2++) {
            MBridgeBaseView mBridgeBaseView = mBridgeBaseViewArr[i2];
            if (mBridgeBaseView != null && (mBridgeBaseView instanceof MBridgeClickMiniCardView)) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            } else if (mBridgeBaseView != null && mBridgeBaseView.getVisibility() == 0 && mBridgeBaseView.getParent() != null && !isLast()) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            }
        }
    }

    public void preLoadData(final C8506b c8506b) {
        this.f23657R = c8506b;
        if (this.f23610b != null) {
            if (this.f23610b.getPlayable_ads_without_video() != 2) {
                m28333b(this.f23672y);
                if (this.f23610b.isDynamicView()) {
                    try {
                        m28330a(c8506b, Integer.valueOf(this.f23610b.getVideo_end_type()));
                    } catch (Throwable th) {
                        C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
                        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                                mBridgeContainerView.m28330a(c8506b, Integer.valueOf(mBridgeContainerView.f23610b.getVideo_end_type()));
                            }
                        });
                    }
                    if (!C7717af.m26303j(this.f23610b.getendcard_url())) {
                        try {
                            String m26320a = C7723al.m26320a(this.f23610b.getendcard_url(), "mof");
                            if (!TextUtils.isEmpty(m26320a) && Integer.parseInt(m26320a) == 1) {
                                C8304a.m28288a().m28292a(this.f23610b, 2);
                            }
                        } catch (Exception e2) {
                            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                        }
                    }
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                            mBridgeContainerView.m28330a(c8506b, Integer.valueOf(mBridgeContainerView.f23610b.getVideo_end_type()));
                        }
                    }, getVideoSkipTime());
                }
            } else {
                if (this.f23661n == null) {
                    this.f23661n = new MBridgePlayableView(this.f23609a);
                }
                this.f23661n.setCloseDelayShowTime(this.f23640A);
                this.f23661n.setPlayCloseBtnTm(this.f23641B);
                this.f23661n.setCampaign(this.f23610b);
                this.f23661n.setNotifyListener(new C8384i(this.f23613e) { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.4
                    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8384i, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
                    /* renamed from: a */
                    public final void mo28042a(int i2, Object obj) {
                        super.mo28042a(i2, obj);
                        if (i2 == 100) {
                            MBridgeContainerView.this.webviewshow();
                            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                            mBridgeContainerView.onConfigurationChanged(mBridgeContainerView.getResources().getConfiguration());
                            C7601n c7601n = new C7601n();
                            c7601n.m25634n(MBridgeContainerView.this.f23610b.getRequestId());
                            c7601n.m25638p(MBridgeContainerView.this.f23610b.getRequestIdNotice());
                            c7601n.m25642r(MBridgeContainerView.this.f23610b.getId());
                            c7601n.m25606b(MBridgeContainerView.this.f23610b.isMraid() ? C7601n.f20431a : C7601n.f20432b);
                            C7698n.m26102a(c7601n, MBridgeContainerView.this.f23609a, MBridgeContainerView.this.f23671x);
                        }
                    }
                });
                this.f23661n.preLoadData(c8506b);
            }
            m28336g();
        }
    }

    public void showPlayableView() {
        if (this.f23610b == null || this.f23647H) {
            return;
        }
        removeAllViews();
        setMatchParent();
        if (this.f23661n == null) {
            preLoadData(this.f23657R);
        }
        addView(this.f23661n);
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.setUnitId(this.f23671x);
            if (this.f23610b != null && this.f23610b.isMraid() && this.f23610b.getPlayable_ads_without_video() == 2) {
                this.f23661n.setCloseVisible(0);
            }
            this.f23661n.setNotchValue(this.f23656Q, this.f23651L, this.f23652M, this.f23653N, this.f23654O);
        }
        this.f23659T = true;
        bringToFront();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public boolean showAlertWebView() {
        MBridgeAlertWebview mBridgeAlertWebview = this.f23669v;
        if (mBridgeAlertWebview == null || !mBridgeAlertWebview.isLoadSuccess()) {
            return false;
        }
        setMatchParent();
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (!(viewGroup.indexOfChild(this) == viewGroup.getChildCount() - 1) && !this.f23659T) {
            removeAllViews();
            bringToFront();
            this.f23658S = true;
        }
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
        if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
            return false;
        }
        if (this.f23669v == null) {
            m28336g();
        }
        MBridgeAlertWebview mBridgeAlertWebview2 = this.f23669v;
        if (mBridgeAlertWebview2 != null && mBridgeAlertWebview2.getParent() != null) {
            removeView(this.f23669v);
        }
        addView(this.f23669v);
        setBackgroundColor(0);
        this.f23669v.webviewshow();
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showVideoClickView(int i2) {
        if (this.f23610b != null) {
            if (i2 == -1) {
                if (isLast() || endCardShowing()) {
                    return;
                }
                m28337h();
                return;
            }
            if (i2 == 1) {
                if (this.f23642C) {
                    return;
                }
                MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
                if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getParent() != null) {
                    removeView(this.f23665r);
                }
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
                if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
                    removeView(this.f23663p);
                }
                MBridgeClickCTAView mBridgeClickCTAView = this.f23662o;
                if (mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null) {
                    try {
                        if (this.f23610b != null && this.f23610b.getPlayable_ads_without_video() == 1) {
                            this.f23659T = true;
                            if (this.f23662o == null) {
                                m28333b(-1);
                            }
                            if (this.f23662o != null && (this.f23610b == null || !this.f23610b.isDynamicView())) {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                                layoutParams.addRule(12, -1);
                                addView(this.f23662o, 0, layoutParams);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (isLast()) {
                    bringToFront();
                    return;
                }
                return;
            }
            if (i2 != 2) {
                return;
            }
            MBridgeClickCTAView mBridgeClickCTAView2 = this.f23662o;
            if (mBridgeClickCTAView2 != null && mBridgeClickCTAView2.getParent() != null) {
                removeView(this.f23662o);
            }
            MBridgeAlertWebview mBridgeAlertWebview = this.f23669v;
            if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
                MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.f23663p;
                if (mBridgeClickMiniCardView2 == null || mBridgeClickMiniCardView2.getParent() == null) {
                    try {
                        if (this.f23610b != null && this.f23610b.getPlayable_ads_without_video() == 1) {
                            setMatchParent();
                            m28335f();
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                if (miniCardLoaded()) {
                    MBridgeH5EndCardView mBridgeH5EndCardView2 = this.f23665r;
                    if (mBridgeH5EndCardView2 != null && mBridgeH5EndCardView2.getParent() != null) {
                        removeView(this.f23665r);
                    }
                    this.f23613e.mo28042a(112, "");
                    if (this.f23610b != null && !this.f23610b.isHasReportAdTrackPause()) {
                        this.f23610b.setHasReportAdTrackPause(true);
                        C8392b.m28496f(this.f23609a, this.f23610b);
                    }
                    if (this.f23644E) {
                        this.f23613e.mo28042a(115, "");
                    } else {
                        this.f23659T = true;
                        bringToFront();
                        webviewshow();
                        onConfigurationChanged(getResources().getConfiguration());
                    }
                    this.f23643D = true;
                    return;
                }
                m28337h();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showEndcard(int i2) {
        if (this.f23610b != null) {
            if (i2 == 1) {
                this.f23613e.mo28042a(104, "");
            } else if (i2 == 100) {
                if (this.f23610b.getPlayable_ads_without_video() == 2) {
                    this.f23647H = true;
                }
                m28328a(this.f23661n);
                setMatchParent();
                m28334e();
            } else if (i2 == 3) {
                removeAllViews();
                setMatchParent();
                if (this.f23666s == null) {
                    m28330a(this.f23657R, 3);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13, -1);
                addView(this.f23666s, layoutParams);
                this.f23666s.notifyShowListener();
                this.f23659T = true;
                bringToFront();
            } else if (i2 == 4) {
                this.f23613e.mo28042a(113, "");
                removeAllViews();
                setMatchParent();
                if (this.f23667t == null) {
                    m28330a(this.f23657R, 4);
                }
                this.f23667t.setUnitId(this.f23671x);
                this.f23667t.preLoadData(this.f23657R);
                addView(this.f23667t);
                this.f23659T = true;
                bringToFront();
            } else if (i2 == 5) {
                this.f23613e.mo28042a(106, "");
            } else {
                removeAllViews();
                setMatchParent();
                this.f23659T = true;
                bringToFront();
                m28327a();
                this.f23613e.mo28042a(117, "");
            }
        }
        this.f23642C = true;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showVideoEndCover() {
        removeAllViews();
        setMatchParent();
        MBridgeVideoEndCoverView mBridgeVideoEndCoverView = this.f23668u;
        if (mBridgeVideoEndCoverView == null) {
            C8506b c8506b = this.f23657R;
            this.f23657R = c8506b;
            if (mBridgeVideoEndCoverView == null) {
                MBridgeVideoEndCoverView mBridgeVideoEndCoverView2 = new MBridgeVideoEndCoverView(this.f23609a);
                this.f23668u = mBridgeVideoEndCoverView2;
                mBridgeVideoEndCoverView2.setCampaign(this.f23610b);
                this.f23668u.setNotifyListener(new C8384i(this.f23613e));
                this.f23668u.preLoadData(c8506b);
            }
        }
        addView(this.f23668u);
        onConfigurationChanged(getResources().getConfiguration());
        this.f23659T = true;
        bringToFront();
    }

    public void showOrderCampView() {
        MBridgeOrderCampView mBridgeOrderCampView = new MBridgeOrderCampView(this.f23609a);
        this.f23670w = mBridgeOrderCampView;
        mBridgeOrderCampView.setCampaignExes(this.f23660U);
        if (this.f23613e != null && (this.f23613e instanceof C8386k)) {
            ((C8386k) this.f23613e).m28468a(this.f23660U);
        }
        this.f23670w.setNotifyListener(new C8384i(this.f23613e));
        this.f23670w.setRewarded(this.f23650K);
        this.f23670w.setNotchPadding(this.f23651L, this.f23652M, this.f23653N, this.f23654O);
        this.f23670w.setCampOrderViewBuildCallback(new InterfaceC8275b() { // from class: com.mbridge.msdk.video.module.MBridgeContainerView.3
            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8275b
            /* renamed from: a */
            public final void mo28181a() {
                if (MBridgeContainerView.this.f23613e != null) {
                    MBridgeContainerView.this.f23613e.mo28042a(117, "");
                }
            }

            @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8275b
            /* renamed from: b */
            public final void mo28182b() {
                if (MBridgeContainerView.this.f23610b.getAdSpaceT() == 2) {
                    MBridgeContainerView.this.showVideoEndCover();
                } else {
                    MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                    mBridgeContainerView.showEndcard(mBridgeContainerView.f23610b.getVideo_end_type());
                }
            }
        });
        this.f23670w.createView(this);
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public boolean endCardShowing() {
        return this.f23642C;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public boolean miniCardShowing() {
        return this.f23643D;
    }

    public boolean miniCardLoaded() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
        return mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.isLoadSuccess();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void toggleCloseBtn(int i2) {
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.toggleCloseBtn(i2);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.toggleCloseBtn(i2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8507g
    public void notifyCloseBtn(int i2) {
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.notifyCloseBtn(i2);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.notifyCloseBtn(i2);
        }
    }

    public void triggerCloseBtn(String str) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "2");
            C7697m.m26065a().m26099c(this.f23610b.getCurrentLRid(), "2000152", hashMap);
            C7697m.m26065a().m26083a("2000134", this.f23610b, new HashMap());
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        if (this.f23610b != null) {
            this.f23613e.mo28042a(122, "");
            this.f23613e.mo28042a(104, "");
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void readyStatus(int i2) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.readyStatus(i2);
        }
    }

    public void handlerPlayableException(String str) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.handlerPlayableException(str);
            if (!this.f23649J) {
                return;
            }
        }
        m28327a();
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void showMiniCard(int i2, int i3, int i4, int i5, int i6) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMiniCardLocation(i2, i3, i4, i5);
            this.f23663p.setRadius(i6);
            this.f23663p.setCloseVisible(8);
            this.f23663p.setClickable(false);
            removeAllViews();
            setMatchParent();
            this.f23659T = true;
            bringToFront();
            m28335f();
            if (this.f23646G) {
                return;
            }
            this.f23646G = true;
            this.f23613e.mo28042a(109, "");
            this.f23613e.mo28042a(117, "");
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void resizeMiniCard(int i2, int i3, int i4) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.resizeMiniCard(i2, i3);
            this.f23663p.setRadius(i4);
            removeAllViews();
            setMatchParent();
            this.f23659T = true;
            bringToFront();
            m28335f();
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void configurationChanged(int i2, int i3, int i4) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
        if (mBridgeClickMiniCardView == null || mBridgeClickMiniCardView.getVisibility() != 0) {
            return;
        }
        this.f23663p.resizeMiniCard(i2, i3);
    }

    public void webviewshow() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("type", "3");
            hashMap.put("update", "1");
            C7697m.m26065a().m26083a("2000133", this.f23610b, hashMap);
        } catch (Exception unused) {
        }
        m28331a(this.f23661n, this.f23663p, this.f23665r, this.f23669v);
    }

    public void install(CampaignEx campaignEx) {
        this.f23613e.mo28042a(105, campaignEx);
    }

    public void orientation(Configuration configuration) {
        MBridgeH5EndCardView[] mBridgeH5EndCardViewArr = {this.f23661n, this.f23663p, this.f23665r, this.f23669v};
        for (int i2 = 0; i2 < 4; i2++) {
            MBridgeH5EndCardView mBridgeH5EndCardView = mBridgeH5EndCardViewArr[i2];
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0) {
                mBridgeH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setNotifyListener(InterfaceC8375a interfaceC8375a) {
        super.setNotifyListener(interfaceC8375a);
        MBridgeBaseView[] mBridgeBaseViewArr = {this.f23661n, this.f23662o, this.f23663p, this.f23664q, this.f23665r, this.f23666s, this.f23667t, this.f23668u};
        for (int i2 = 0; i2 < 8; i2++) {
            MBridgeBaseView mBridgeBaseView = mBridgeBaseViewArr[i2];
            if (mBridgeBaseView != null) {
                if (mBridgeBaseView instanceof MBridgeClickMiniCardView) {
                    mBridgeBaseView.setNotifyListener(new C8382g(this.f23663p, interfaceC8375a));
                } else {
                    mBridgeBaseView.setNotifyListener(new C8384i(interfaceC8375a));
                }
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view != null) {
            m28328a(view);
            super.addView(view);
        } else {
            C7712aa.m26198d(MBridgeBaseView.TAG, "view is null");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view != null) {
            m28328a(view);
            super.addView(view, layoutParams);
        } else {
            C7712aa.m26198d(MBridgeBaseView.TAG, "view is null");
        }
    }

    public boolean canBackPress() {
        if (this.f23664q != null) {
            return false;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            return mBridgeH5EndCardView.canBackPress();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.f23667t;
        if (mBridgeLandingPageView != null) {
            return mBridgeLandingPageView.canBackPress();
        }
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null) {
            return mBridgePlayableView.canBackPress();
        }
        return false;
    }

    public boolean endcardIsPlayable() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        return mBridgeH5EndCardView != null && mBridgeH5EndCardView.isPlayable();
    }

    public void setShowingTransparent(boolean z) {
        this.f23644E = z;
    }

    public boolean getShowingTransparent() {
        return this.f23644E;
    }

    public String getUnitID() {
        return this.f23671x;
    }

    public void setUnitID(String str) {
        this.f23671x = str;
    }

    public void setVideoInteractiveType(int i2) {
        if (this.f23610b != null && this.f23610b.isDynamicView()) {
            int m28227a = C8287a.m28227a(this.f23610b);
            if (m28227a == 100) {
                this.f23672y = i2;
                return;
            } else {
                this.f23672y = m28227a;
                return;
            }
        }
        this.f23672y = i2;
    }

    public void setEndscreenType(int i2) {
        this.f23673z = i2;
    }

    public int getVideoInteractiveType() {
        return this.f23672y;
    }

    public void setCloseDelayTime(int i2) {
        this.f23640A = i2;
    }

    public void setPlayCloseBtnTm(int i2) {
        this.f23641B = i2;
    }

    /* renamed from: a */
    private void m28328a(View view) {
        if (view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            } catch (Throwable th) {
                C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    /* renamed from: a */
    private void m28327a() {
        if (this.f23610b != null) {
            boolean isDynamicView = this.f23610b.isDynamicView();
            boolean m26303j = C7717af.m26303j(this.f23610b.getendcard_url());
            if (isDynamicView && !m26303j) {
                m28334e();
                return;
            }
        }
        if (this.f23673z == 2 && !this.f23649J) {
            m28332b();
        } else {
            m28334e();
        }
    }

    /* renamed from: b */
    private void m28332b() {
        if (this.f23665r == null) {
            m28330a(this.f23657R, 2);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.isLoadSuccess()) {
            this.f23649J = true;
            addView(this.f23665r);
            webviewshow();
            onConfigurationChanged(getResources().getConfiguration());
            this.f23665r.excuteTask();
            this.f23665r.setNotchValue(this.f23656Q, this.f23651L, this.f23652M, this.f23653N, this.f23654O);
            C7601n c7601n = new C7601n();
            c7601n.m25634n(this.f23610b.getRequestId());
            c7601n.m25638p(this.f23610b.getRequestIdNotice());
            c7601n.m25642r(this.f23610b.getId());
            c7601n.m25606b(this.f23610b.isMraid() ? C7601n.f20431a : C7601n.f20432b);
            C7698n.m26102a(c7601n, this.f23609a, this.f23671x);
        } else {
            m28334e();
            MBridgeH5EndCardView mBridgeH5EndCardView2 = this.f23665r;
            if (mBridgeH5EndCardView2 != null) {
                mBridgeH5EndCardView2.reportRenderResult("timeout", 3);
                this.f23665r.setError(true);
            }
        }
        MBridgeH5EndCardView mBridgeH5EndCardView3 = this.f23665r;
        if (mBridgeH5EndCardView3 != null) {
            mBridgeH5EndCardView3.setUnitId(this.f23671x);
        }
    }

    /* renamed from: e */
    private void m28334e() {
        this.f23673z = 1;
        if (this.f23664q == null) {
            m28330a(this.f23657R, 2);
        }
        addView(this.f23664q);
        onConfigurationChanged(getResources().getConfiguration());
        this.f23664q.notifyShowListener();
        this.f23659T = true;
        bringToFront();
    }

    /* renamed from: f */
    private void m28335f() {
        if (this.f23663p == null) {
            m28333b(-2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        if (this.f23644E && this.f23645F) {
            this.f23645F = false;
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        addView(this.f23663p, layoutParams);
    }

    /* renamed from: g */
    private void m28336g() {
        if (this.f23669v == null) {
            MBridgeAlertWebview mBridgeAlertWebview = new MBridgeAlertWebview(this.f23609a);
            this.f23669v = mBridgeAlertWebview;
            mBridgeAlertWebview.setUnitId(this.f23671x);
            this.f23669v.setCampaign(this.f23610b);
        }
        this.f23669v.preLoadData(this.f23657R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28330a(C8506b c8506b, Integer num) {
        this.f23657R = c8506b;
        if (this.f23610b != null) {
            if (num == null) {
                num = Integer.valueOf(this.f23610b.getVideo_end_type());
            }
            if (!isLast()) {
                m28337h();
            }
            int intValue = num.intValue();
            if (intValue != 1) {
                if (intValue == 3) {
                    if (this.f23666s == null) {
                        this.f23666s = new MBridgeVastEndCardView(this.f23609a);
                    }
                    this.f23666s.setCampaign(this.f23610b);
                    this.f23666s.setNotifyListener(new C8387l(this.f23613e));
                    this.f23666s.preLoadData(c8506b);
                    return;
                }
                if (intValue == 4) {
                    if (this.f23667t == null) {
                        this.f23667t = new MBridgeLandingPageView(this.f23609a);
                    }
                    this.f23667t.setCampaign(this.f23610b);
                    this.f23667t.setNotifyListener(new C8384i(this.f23613e));
                    return;
                }
                if (intValue != 5) {
                    if (this.f23673z == 2) {
                        boolean isDynamicView = this.f23610b.isDynamicView();
                        boolean m26303j = C7717af.m26303j(this.f23610b.getendcard_url());
                        if ((this.f23610b == null || !isDynamicView || m26303j) && this.f23610b.getAdSpaceT() != 2) {
                            if (this.f23665r == null) {
                                this.f23665r = new MBridgeH5EndCardView(this.f23609a);
                                try {
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("type", "3");
                                    C7697m.m26065a().m26083a("2000154", this.f23610b, hashMap);
                                } catch (Throwable th) {
                                    C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
                                }
                            }
                            if (this.f23610b.getDynamicTempCode() == 5 && this.f23613e != null && (this.f23613e instanceof C8386k)) {
                                ((C8386k) this.f23613e).m28466a(this.f23610b);
                            }
                            this.f23665r.setCampaign(this.f23610b);
                            this.f23665r.setCloseDelayShowTime(this.f23640A);
                            this.f23665r.setNotifyListener(new C8384i(this.f23613e));
                            this.f23665r.setUnitId(this.f23671x);
                            this.f23665r.setNotchValue(this.f23656Q, this.f23651L, this.f23652M, this.f23653N, this.f23654O);
                            this.f23665r.preLoadData(c8506b);
                            if (this.f23644E) {
                                return;
                            }
                            addView(this.f23665r);
                            return;
                        }
                        return;
                    }
                    int m25410c = (this.f23610b == null || this.f23610b.getRewardTemplateMode() == null) ? 0 : this.f23610b.getRewardTemplateMode().m25410c();
                    if (this.f23664q == null) {
                        if (this.f23610b.isDynamicView()) {
                            m28338i();
                        } else {
                            MBridgeNativeEndCardView mBridgeNativeEndCardView = new MBridgeNativeEndCardView(this.f23609a, null, false, -1, this.f23610b.getAdSpaceT() == 2, m25410c, this.f23610b.getMof_tplid());
                            this.f23664q = mBridgeNativeEndCardView;
                            mBridgeNativeEndCardView.setCampaign(this.f23610b);
                        }
                    }
                    this.f23664q.setLayout();
                    if (this.f23610b.isDynamicView()) {
                        if (C8304a.m28288a().m28294a(this.f23610b.getRequestId() + "_" + this.f23610b.getId())) {
                            try {
                                C8304a.m28288a().m28291a(this.f23664q, this.f23610b.getRequestId() + "_" + this.f23610b.getId(), new C8384i(this.f23613e));
                            } catch (Exception e2) {
                                C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                            }
                        } else {
                            try {
                                String m26320a = C7723al.m26320a(this.f23610b.getendcard_url(), "mof");
                                if (!TextUtils.isEmpty(m26320a) && Integer.parseInt(m26320a) == 1) {
                                    C8304a.m28288a().m28293a(this.f23610b, this.f23664q, new C8384i(this.f23613e), 2);
                                }
                            } catch (Exception e3) {
                                C7712aa.m26198d(MBridgeBaseView.TAG, e3.getMessage());
                            }
                        }
                    }
                    this.f23664q.setUnitId(this.f23671x);
                    this.f23664q.setCloseBtnDelay(this.f23640A);
                    this.f23664q.setNotifyListener(new C8384i(this.f23613e));
                    this.f23664q.preLoadData(c8506b);
                    this.f23664q.setNotchPadding(this.f23651L, this.f23652M, this.f23653N, this.f23654O);
                }
            }
        }
    }

    public boolean isLast() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup != null && viewGroup.indexOfChild(this) == 0;
    }

    /* renamed from: h */
    private void m28337h() {
        this.f23643D = false;
        this.f23659T = false;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int i2 = 0;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof MBridgeContainerView) {
                    i2++;
                } else {
                    viewGroup.bringChildToFront(childAt);
                }
            }
        }
    }

    /* renamed from: b */
    private void m28333b(int i2) {
        if (i2 != -3) {
            if (i2 == -2) {
                if (this.f23610b == null || this.f23610b.getVideo_end_type() != 2) {
                    return;
                }
                if (this.f23663p == null) {
                    this.f23663p = new MBridgeClickMiniCardView(this.f23609a);
                }
                this.f23663p.setCampaign(this.f23610b);
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
                mBridgeClickMiniCardView.setNotifyListener(new C8382g(mBridgeClickMiniCardView, this.f23613e));
                this.f23663p.preLoadData(this.f23657R);
                setMatchParent();
                m28335f();
                m28337h();
                return;
            }
            if (this.f23662o == null) {
                this.f23662o = new MBridgeClickCTAView(this.f23609a);
            }
            this.f23662o.setCampaign(this.f23610b);
            this.f23662o.setUnitId(this.f23671x);
            this.f23662o.setNotifyListener(new C8384i(this.f23613e));
            this.f23662o.preLoadData(this.f23657R);
        }
    }

    /* renamed from: a */
    private void m28331a(MBridgeH5EndCardView... mBridgeH5EndCardViewArr) {
        for (MBridgeH5EndCardView mBridgeH5EndCardView : mBridgeH5EndCardViewArr) {
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0 && mBridgeH5EndCardView.getParent() != null && !isLast()) {
                mBridgeH5EndCardView.webviewshow();
            }
        }
    }

    public CampaignEx getReSetCampaign() {
        if (!this.f23610b.isDynamicView() || !TextUtils.isEmpty(this.f23610b.getendcard_url())) {
            return null;
        }
        int size = this.f23660U.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 < size) {
                if (this.f23660U.get(i3) != null && this.f23660U.get(i3).getId() == this.f23610b.getId()) {
                    i2 = i3 - 1;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 < 0 || i2 >= size || this.f23660U.get(i2) == null) {
            return null;
        }
        return this.f23660U.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m28338i() {
        /*
            r11 = this;
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r11.f23610b
            if (r0 != 0) goto L5
            return
        L5:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r11.f23610b
            java.lang.String r0 = r0.getendcard_url()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 404(0x194, float:5.66E-43)
            if (r1 != 0) goto L29
            java.lang.String r1 = "ecid"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.C7723al.m26320a(r0, r1)     // Catch: java.lang.Throwable -> L1f
            int r2 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L1f
            r7 = r2
            goto L2b
        L1f:
            r0 = move-exception
            java.lang.String r1 = "MBridgeBaseView"
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r1, r0)
        L29:
            r7 = 404(0x194, float:5.66E-43)
        L2b:
            com.mbridge.msdk.video.module.MBridgeNativeEndCardView r0 = new com.mbridge.msdk.video.module.MBridgeNativeEndCardView
            android.content.Context r4 = r11.f23609a
            r5 = 0
            r6 = 1
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f23610b
            int r1 = r1.getAdSpaceT()
            r2 = 2
            if (r1 != r2) goto L3d
            r1 = 1
            r8 = 1
            goto L3f
        L3d:
            r1 = 0
            r8 = 0
        L3f:
            int r9 = r11.f23620l
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f23610b
            int r10 = r1.getMof_tplid()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11.f23664q = r0
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r11.f23610b
            int r0 = r0.getDynamicTempCode()
            r1 = 5
            if (r0 != r1) goto L71
            com.mbridge.msdk.video.module.a.a r0 = r11.f23613e
            if (r0 == 0) goto L69
            com.mbridge.msdk.video.module.a.a r0 = r11.f23613e
            boolean r0 = r0 instanceof com.mbridge.msdk.video.module.p415a.p416a.C8386k
            if (r0 == 0) goto L69
            com.mbridge.msdk.video.module.a.a r0 = r11.f23613e
            com.mbridge.msdk.video.module.a.a.k r0 = (com.mbridge.msdk.video.module.p415a.p416a.C8386k) r0
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f23610b
            r0.m28466a(r1)
        L69:
            com.mbridge.msdk.video.module.MBridgeNativeEndCardView r0 = r11.f23664q
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f23610b
            r0.setCampaign(r1)
            goto L78
        L71:
            com.mbridge.msdk.video.module.MBridgeNativeEndCardView r0 = r11.f23664q
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.f23610b
            r0.setCampaign(r1)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeContainerView.m28338i():void");
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23663p;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMBridgeClickMiniCardViewTransparent();
            this.f23663p.setMBridgeClickMiniCardViewClickable(false);
        }
    }

    public void onPlayableBackPress() {
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.onBackPress();
        }
    }

    public void onMiniEndcardBackPress() {
        if (this.f23643D) {
            this.f23613e.mo28042a(107, "");
        }
    }

    public void onEndcardBackPress() {
        if (this.f23664q != null || this.f23666s != null) {
            this.f23613e.mo28042a(104, "");
            try {
                C8304a.m28288a().m28295b();
                return;
            } catch (Exception e2) {
                C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                return;
            }
        }
        if (this.f23667t != null) {
            this.f23613e.mo28042a(103, "");
            return;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.onBackPress();
        }
    }

    public void release() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.release();
            this.f23665r = null;
        }
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.release();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.f23667t;
        if (mBridgeLandingPageView != null) {
            mBridgeLandingPageView.release();
        }
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f23664q;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.clearMoreOfferBitmap();
            this.f23664q.release();
        }
    }

    public MBridgeH5EndCardView getH5EndCardView() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        return mBridgeH5EndCardView == null ? this.f23661n : mBridgeH5EndCardView;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void hideAlertWebview() {
        if (isLast()) {
            return;
        }
        if (this.f23658S && !this.f23659T) {
            m28337h();
            this.f23658S = false;
        }
        MBridgeAlertWebview mBridgeAlertWebview = this.f23669v;
        if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
            return;
        }
        removeView(this.f23669v);
        MBridgeClickCTAView mBridgeClickCTAView = this.f23662o;
        if (mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null) {
            return;
        }
        setWrapContent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC8503e
    public void ivRewardAdsWithoutVideo(String str) {
        this.f23613e.mo28042a(103, str);
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5, int i6) {
        C7712aa.m26198d(MBridgeBaseView.TAG, "NOTCH ContainerView " + String.format("%1s-%2s-%3s-%4s-%5s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i2)));
        this.f23655P = i2;
        this.f23651L = i3;
        this.f23652M = i4;
        this.f23653N = i5;
        this.f23654O = i6;
        this.f23656Q = C7740o.m26386a(i2, i3, i4, i5, i6);
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f23664q;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setNotchPadding(i3, i4, i5, i6);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f23665r;
        if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.f23700q != null) {
            this.f23665r.setNotchValue(this.f23656Q, i3, i4, i5, i6);
            C7883g.m27078a().m27080a((WebView) this.f23665r.f23700q, "oncutoutfetched", Base64.encodeToString(this.f23656Q.getBytes(), 0));
        }
        MBridgePlayableView mBridgePlayableView = this.f23661n;
        if (mBridgePlayableView != null && mBridgePlayableView.f23700q != null) {
            this.f23661n.setNotchValue(this.f23656Q, i3, i4, i5, i6);
            C7883g.m27078a().m27080a((WebView) this.f23661n.f23700q, "oncutoutfetched", Base64.encodeToString(this.f23656Q.getBytes(), 0));
        }
        MBridgeOrderCampView mBridgeOrderCampView = this.f23670w;
        if (mBridgeOrderCampView != null) {
            mBridgeOrderCampView.setNotchPadding(i3, i4, i5, i6);
        }
    }

    public void setOnResume() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f23664q;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnResume();
        }
    }

    public void setOnPause() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f23664q;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnPause();
        }
    }

    public void setRewardStatus(boolean z) {
        this.f23650K = z;
    }
}
