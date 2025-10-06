package com.mbridge.msdk.video.module.p415a.p416a;

import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.p396bt.module.p399b.C8263f;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: VideoViewDefaultListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.m */
/* loaded from: classes4.dex */
public final class C8388m extends C8390o {

    /* renamed from: l */
    private MBridgeVideoView f23948l;

    /* renamed from: m */
    private MBridgeContainerView f23949m;

    /* renamed from: n */
    private int f23950n;

    /* renamed from: o */
    private Timer f23951o;

    /* renamed from: p */
    private Handler f23952p;

    /* renamed from: q */
    private boolean f23953q;

    /* renamed from: r */
    private boolean f23954r;

    /* renamed from: s */
    private int f23955s;

    /* renamed from: t */
    private int f23956t;

    public C8388m(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, C8515c c8515c, C8522a c8522a, String str, String str2, int i2, int i3, InterfaceC8375a interfaceC8375a, int i4, boolean z, int i5) {
        super(campaignEx, c8515c, c8522a, str, str2, interfaceC8375a, i4, z);
        this.f23952p = new Handler();
        this.f23953q = false;
        this.f23954r = false;
        this.f23948l = mBridgeVideoView;
        this.f23949m = mBridgeContainerView;
        this.f23956t = i2;
        this.f23950n = i3;
        this.f23955s = i5;
        if (mBridgeVideoView != null) {
            this.f23953q = mBridgeVideoView.getVideoSkipTime() == 0;
        }
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f23931a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8390o, com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public final void mo28042a(int i2, Object obj) {
        Integer num;
        if (this.f23931a) {
            if (i2 == 1) {
                if (!this.f23949m.endCardShowing()) {
                    int videoInteractiveType = this.f23949m.getVideoInteractiveType();
                    if (videoInteractiveType != -2) {
                        if (videoInteractiveType == -1) {
                            if (this.f23949m.isLast()) {
                                this.f23949m.showVideoClickView(1);
                                this.f23948l.soundOperate(0, 1);
                                try {
                                    m28481i();
                                    this.f23951o = new Timer();
                                    this.f23951o.schedule(new TimerTask() { // from class: com.mbridge.msdk.video.module.a.a.m.1
                                        @Override // java.util.TimerTask, java.lang.Runnable
                                        public final void run() {
                                            try {
                                                C8388m.this.f23952p.post(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.m.1.1
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C8388m.this.f23949m.showVideoClickView(-1);
                                                        C8388m.this.f23948l.soundOperate(0, 2);
                                                    }
                                                });
                                            } catch (Throwable th) {
                                                if (MBridgeConstans.DEBUG) {
                                                    th.printStackTrace();
                                                }
                                            }
                                        }
                                    }, 3000L);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            } else {
                                this.f23949m.showVideoClickView(-1);
                                this.f23948l.soundOperate(0, 2);
                                m28481i();
                            }
                        }
                    } else if (this.f23949m.miniCardLoaded()) {
                        this.f23949m.showVideoClickView(2);
                    }
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 8) {
                                switch (i2) {
                                    case 10:
                                        this.f23954r = true;
                                        this.f23948l.soundOperate(0, 2);
                                        this.f23948l.progressOperate(0, 2);
                                        break;
                                    case 11:
                                        this.f23948l.videoOperate(3);
                                        this.f23948l.dismissAllAlert();
                                        if (this.f23932b.getVideo_end_type() != 3) {
                                            if (this.f23932b.getAdSpaceT() != 2) {
                                                this.f23948l.setVisibility(8);
                                            }
                                        } else {
                                            this.f23948l.setVisibility(0);
                                        }
                                        if (this.f23932b != null && this.f23932b.getDynamicTempCode() == 5 && this.f23948l.mCurrPlayNum == this.f23948l.mCampaignSize) {
                                            MBridgeContainerView mBridgeContainerView = this.f23949m;
                                            if (mBridgeContainerView != null) {
                                                mBridgeContainerView.setRewardStatus(true);
                                                this.f23949m.showOrderCampView();
                                                break;
                                            }
                                        } else if (this.f23932b.getAdSpaceT() == 2) {
                                            this.f23949m.showVideoEndCover();
                                            break;
                                        } else {
                                            this.f23949m.showEndcard(this.f23932b.getVideo_end_type());
                                            break;
                                        }
                                        break;
                                    case 12:
                                        m28477h();
                                        this.f23948l.videoOperate(3);
                                        this.f23948l.dismissAllAlert();
                                        if (this.f23932b.getVideo_end_type() != 3) {
                                            this.f23948l.setVisibility(8);
                                        } else {
                                            this.f23948l.setVisibility(0);
                                        }
                                        if (this.f23954r || this.f23955s != 0) {
                                            if (this.f23932b.isDynamicView() && this.f23932b.getDynamicTempCode() == 5 && TextUtils.isEmpty(this.f23932b.getendcard_url())) {
                                                m28482j();
                                                this.f23955s = 0;
                                            }
                                            if (!this.f23954r && this.f23955s == 1) {
                                                m28476g();
                                                m28475f();
                                                m28474e();
                                            }
                                            if (this.f23932b.getAdSpaceT() != 2) {
                                                this.f23949m.showEndcard(this.f23932b.getVideo_end_type());
                                                break;
                                            } else {
                                                this.f23949m.showVideoEndCover();
                                                break;
                                            }
                                        }
                                        break;
                                    case 13:
                                        this.f23948l.closeVideoOperate(0, 2);
                                        break;
                                    case 14:
                                        if (!this.f23953q) {
                                            this.f23948l.closeVideoOperate(0, 1);
                                            break;
                                        }
                                        break;
                                    case 15:
                                        if (obj != null && (obj instanceof MBridgeVideoView.C8373a)) {
                                            MBridgeVideoView.C8373a c8373a = (MBridgeVideoView.C8373a) obj;
                                            int videoInteractiveType2 = this.f23949m.getVideoInteractiveType();
                                            if (this.f23932b.getAdSpaceT() == 2) {
                                                this.f23949m.showVideoClickView(1);
                                            } else if (videoInteractiveType2 >= 0 && c8373a.f23899a >= videoInteractiveType2) {
                                                this.f23949m.showVideoClickView(1);
                                                this.f23948l.soundOperate(0, 1);
                                            }
                                            this.f23953q = c8373a.f23901c;
                                            if (this.f23932b.getDynamicTempCode() == 5) {
                                                int i3 = c8373a.f23899a;
                                                int i4 = c8373a.f23900b;
                                                if (!this.f23953q && this.f23948l != null && this.f23932b != null) {
                                                    int i5 = this.f23950n;
                                                    int i6 = (i5 < 0 || i3 < i5) ? 1 : 2;
                                                    if (i6 != 2 && (this.f23932b.getVideoCompleteTime() != 0 ? i3 > this.f23932b.getVideoCompleteTime() : this.f23948l.mCurrPlayNum > 1)) {
                                                        i6 = 2;
                                                    }
                                                    if (i6 != 2 && this.f23948l.mCurrPlayNum > 1 && i3 == i4) {
                                                        i6 = 2;
                                                    }
                                                    if (i6 == 2) {
                                                        this.f23948l.closeVideoOperate(0, i6);
                                                        this.f23953q = true;
                                                        break;
                                                    }
                                                }
                                            } else if (((this.f23950n >= 0 && (c8373a.f23899a >= this.f23950n || c8373a.f23899a == c8373a.f23900b)) || (this.f23932b.getVideoCompleteTime() > 0 && (c8373a.f23899a > this.f23932b.getVideoCompleteTime() || c8373a.f23899a == c8373a.f23900b))) && !this.f23953q) {
                                                this.f23948l.closeVideoOperate(0, 2);
                                                this.f23953q = true;
                                                break;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                MBridgeContainerView mBridgeContainerView2 = this.f23949m;
                                if (mBridgeContainerView2 != null) {
                                    if (!mBridgeContainerView2.showAlertWebView()) {
                                        MBridgeVideoView mBridgeVideoView = this.f23948l;
                                        if (mBridgeVideoView != null) {
                                            mBridgeVideoView.showAlertView();
                                        }
                                    } else {
                                        MBridgeVideoView mBridgeVideoView2 = this.f23948l;
                                        if (mBridgeVideoView2 != null) {
                                            mBridgeVideoView2.alertWebViewShowed();
                                        }
                                    }
                                } else {
                                    MBridgeVideoView mBridgeVideoView3 = this.f23948l;
                                    if (mBridgeVideoView3 != null) {
                                        mBridgeVideoView3.showAlertView();
                                    }
                                }
                            }
                        }
                    } else if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.f23948l.soundOperate(num.intValue(), -1);
                    }
                }
                this.f23948l.dismissAllAlert();
                this.f23948l.videoOperate(3);
                if (this.f23932b != null && this.f23932b.isDynamicView() && this.f23932b.getDynamicTempCode() == 5) {
                    if (this.f23949m != null && this.f23948l.mCurrPlayNum == this.f23948l.mCampaignSize) {
                        if (this.f23932b.getAdSpaceT() != 2) {
                            this.f23949m.setRewardStatus(true);
                            this.f23949m.showOrderCampView();
                        }
                        i2 = 16;
                    } else {
                        C8263f.m28121a(this.f23932b, this.f23937g, this.f23948l.mCurrentPlayProgressTime);
                    }
                }
                if (this.f23956t == 2 && !this.f23949m.endCardShowing() && this.f23932b.getAdSpaceT() != 2) {
                    this.f23949m.showEndcard(this.f23932b.getVideo_end_type());
                }
                i2 = 16;
            }
        }
        super.mo28042a(i2, obj);
    }

    /* renamed from: i */
    private void m28481i() {
        try {
            Timer timer = this.f23951o;
            if (timer != null) {
                timer.cancel();
                this.f23951o = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m28482j() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r4.f23932b
            if (r0 == 0) goto L72
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r4.f23932b
            int r0 = r0.getDynamicTempCode()
            r1 = 5
            if (r0 != r1) goto L72
            com.mbridge.msdk.video.module.MBridgeVideoView r0 = r4.f23948l
            if (r0 == 0) goto L5e
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r0.mCampOrderViewData
            if (r0 == 0) goto L5e
            r0 = 0
            r1 = 0
        L17:
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.f23948l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            int r2 = r2.size()
            if (r1 >= r2) goto L47
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.f23948l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L44
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.f23948l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2
            java.lang.String r2 = r2.getId()
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r4.f23932b
            java.lang.String r3 = r3.getId()
            if (r2 != r3) goto L44
            int r0 = r1 + (-1)
            goto L47
        L44:
            int r1 = r1 + 1
            goto L17
        L47:
            if (r0 < 0) goto L5e
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.f23948l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L5e
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.f23948l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r0 = r1.get(r0)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            goto L5f
        L5e:
            r0 = 0
        L5f:
            if (r0 == 0) goto L72
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.f23948l
            if (r1 == 0) goto L68
            r1.setCampaign(r0)
        L68:
            com.mbridge.msdk.video.module.MBridgeContainerView r1 = r4.f23949m
            if (r1 == 0) goto L6f
            r1.setCampaign(r0)
        L6f:
            r4.m28466a(r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.p415a.p416a.C8388m.m28482j():void");
    }
}
