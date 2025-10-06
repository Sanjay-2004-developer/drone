package com.mbridge.msdk.video.module.a.a;

import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: VideoViewDefaultListener.java */
/* loaded from: classes4.dex */
public final class m extends o {

    /* renamed from: l, reason: collision with root package name */
    private MBridgeVideoView f16452l;

    /* renamed from: m, reason: collision with root package name */
    private MBridgeContainerView f16453m;

    /* renamed from: n, reason: collision with root package name */
    private int f16454n;

    /* renamed from: o, reason: collision with root package name */
    private Timer f16455o;

    /* renamed from: p, reason: collision with root package name */
    private Handler f16456p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f16457q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f16458r;

    /* renamed from: s, reason: collision with root package name */
    private int f16459s;
    private int t;

    public m(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, int i2, int i3, com.mbridge.msdk.video.module.a.a aVar2, int i4, boolean z, int i5) {
        super(campaignEx, cVar, aVar, str, str2, aVar2, i4, z);
        this.f16456p = new Handler();
        this.f16457q = false;
        this.f16458r = false;
        this.f16452l = mBridgeVideoView;
        this.f16453m = mBridgeContainerView;
        this.t = i2;
        this.f16454n = i3;
        this.f16459s = i5;
        if (mBridgeVideoView != null) {
            this.f16457q = mBridgeVideoView.getVideoSkipTime() == 0;
        }
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f16435a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.a.a.o, com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i2, Object obj) {
        Integer num;
        if (this.f16435a) {
            if (i2 == 1) {
                if (!this.f16453m.endCardShowing()) {
                    int videoInteractiveType = this.f16453m.getVideoInteractiveType();
                    if (videoInteractiveType != -2) {
                        if (videoInteractiveType == -1) {
                            if (this.f16453m.isLast()) {
                                this.f16453m.showVideoClickView(1);
                                this.f16452l.soundOperate(0, 1);
                                try {
                                    i();
                                    this.f16455o = new Timer();
                                    this.f16455o.schedule(new TimerTask() { // from class: com.mbridge.msdk.video.module.a.a.m.1
                                        @Override // java.util.TimerTask, java.lang.Runnable
                                        public final void run() {
                                            try {
                                                m.this.f16456p.post(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.m.1.1
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        m.this.f16453m.showVideoClickView(-1);
                                                        m.this.f16452l.soundOperate(0, 2);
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
                                this.f16453m.showVideoClickView(-1);
                                this.f16452l.soundOperate(0, 2);
                                i();
                            }
                        }
                    } else if (this.f16453m.miniCardLoaded()) {
                        this.f16453m.showVideoClickView(2);
                    }
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 8) {
                                switch (i2) {
                                    case 10:
                                        this.f16458r = true;
                                        this.f16452l.soundOperate(0, 2);
                                        this.f16452l.progressOperate(0, 2);
                                        break;
                                    case 11:
                                        this.f16452l.videoOperate(3);
                                        this.f16452l.dismissAllAlert();
                                        if (this.f16436b.getVideo_end_type() != 3) {
                                            if (this.f16436b.getAdSpaceT() != 2) {
                                                this.f16452l.setVisibility(8);
                                            }
                                        } else {
                                            this.f16452l.setVisibility(0);
                                        }
                                        if (this.f16436b != null && this.f16436b.getDynamicTempCode() == 5 && this.f16452l.mCurrPlayNum == this.f16452l.mCampaignSize) {
                                            MBridgeContainerView mBridgeContainerView = this.f16453m;
                                            if (mBridgeContainerView != null) {
                                                mBridgeContainerView.setRewardStatus(true);
                                                this.f16453m.showOrderCampView();
                                                break;
                                            }
                                        } else if (this.f16436b.getAdSpaceT() == 2) {
                                            this.f16453m.showVideoEndCover();
                                            break;
                                        } else {
                                            this.f16453m.showEndcard(this.f16436b.getVideo_end_type());
                                            break;
                                        }
                                        break;
                                    case 12:
                                        h();
                                        this.f16452l.videoOperate(3);
                                        this.f16452l.dismissAllAlert();
                                        if (this.f16436b.getVideo_end_type() != 3) {
                                            this.f16452l.setVisibility(8);
                                        } else {
                                            this.f16452l.setVisibility(0);
                                        }
                                        if (this.f16458r || this.f16459s != 0) {
                                            if (this.f16436b.isDynamicView() && this.f16436b.getDynamicTempCode() == 5 && TextUtils.isEmpty(this.f16436b.getendcard_url())) {
                                                j();
                                                this.f16459s = 0;
                                            }
                                            if (!this.f16458r && this.f16459s == 1) {
                                                g();
                                                f();
                                                e();
                                            }
                                            if (this.f16436b.getAdSpaceT() != 2) {
                                                this.f16453m.showEndcard(this.f16436b.getVideo_end_type());
                                                break;
                                            } else {
                                                this.f16453m.showVideoEndCover();
                                                break;
                                            }
                                        }
                                        break;
                                    case 13:
                                        this.f16452l.closeVideoOperate(0, 2);
                                        break;
                                    case 14:
                                        if (!this.f16457q) {
                                            this.f16452l.closeVideoOperate(0, 1);
                                            break;
                                        }
                                        break;
                                    case 15:
                                        if (obj != null && (obj instanceof MBridgeVideoView.a)) {
                                            MBridgeVideoView.a aVar = (MBridgeVideoView.a) obj;
                                            int videoInteractiveType2 = this.f16453m.getVideoInteractiveType();
                                            if (this.f16436b.getAdSpaceT() == 2) {
                                                this.f16453m.showVideoClickView(1);
                                            } else if (videoInteractiveType2 >= 0 && aVar.f16403a >= videoInteractiveType2) {
                                                this.f16453m.showVideoClickView(1);
                                                this.f16452l.soundOperate(0, 1);
                                            }
                                            this.f16457q = aVar.f16405c;
                                            if (this.f16436b.getDynamicTempCode() == 5) {
                                                int i3 = aVar.f16403a;
                                                int i4 = aVar.f16404b;
                                                if (!this.f16457q && this.f16452l != null && this.f16436b != null) {
                                                    int i5 = this.f16454n;
                                                    int i6 = (i5 < 0 || i3 < i5) ? 1 : 2;
                                                    if (i6 != 2 && (this.f16436b.getVideoCompleteTime() != 0 ? i3 > this.f16436b.getVideoCompleteTime() : this.f16452l.mCurrPlayNum > 1)) {
                                                        i6 = 2;
                                                    }
                                                    if (i6 != 2 && this.f16452l.mCurrPlayNum > 1 && i3 == i4) {
                                                        i6 = 2;
                                                    }
                                                    if (i6 == 2) {
                                                        this.f16452l.closeVideoOperate(0, i6);
                                                        this.f16457q = true;
                                                        break;
                                                    }
                                                }
                                            } else if (((this.f16454n >= 0 && (aVar.f16403a >= this.f16454n || aVar.f16403a == aVar.f16404b)) || (this.f16436b.getVideoCompleteTime() > 0 && (aVar.f16403a > this.f16436b.getVideoCompleteTime() || aVar.f16403a == aVar.f16404b))) && !this.f16457q) {
                                                this.f16452l.closeVideoOperate(0, 2);
                                                this.f16457q = true;
                                                break;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                MBridgeContainerView mBridgeContainerView2 = this.f16453m;
                                if (mBridgeContainerView2 != null) {
                                    if (!mBridgeContainerView2.showAlertWebView()) {
                                        MBridgeVideoView mBridgeVideoView = this.f16452l;
                                        if (mBridgeVideoView != null) {
                                            mBridgeVideoView.showAlertView();
                                        }
                                    } else {
                                        MBridgeVideoView mBridgeVideoView2 = this.f16452l;
                                        if (mBridgeVideoView2 != null) {
                                            mBridgeVideoView2.alertWebViewShowed();
                                        }
                                    }
                                } else {
                                    MBridgeVideoView mBridgeVideoView3 = this.f16452l;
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
                        this.f16452l.soundOperate(num.intValue(), -1);
                    }
                }
                this.f16452l.dismissAllAlert();
                this.f16452l.videoOperate(3);
                if (this.f16436b != null && this.f16436b.isDynamicView() && this.f16436b.getDynamicTempCode() == 5) {
                    if (this.f16453m != null && this.f16452l.mCurrPlayNum == this.f16452l.mCampaignSize) {
                        if (this.f16436b.getAdSpaceT() != 2) {
                            this.f16453m.setRewardStatus(true);
                            this.f16453m.showOrderCampView();
                        }
                        i2 = 16;
                    } else {
                        com.mbridge.msdk.video.bt.module.b.f.a(this.f16436b, this.f16441g, this.f16452l.mCurrentPlayProgressTime);
                    }
                }
                if (this.t == 2 && !this.f16453m.endCardShowing() && this.f16436b.getAdSpaceT() != 2) {
                    this.f16453m.showEndcard(this.f16436b.getVideo_end_type());
                }
                i2 = 16;
            }
        }
        super.a(i2, obj);
    }

    private void i() {
        try {
            Timer timer = this.f16455o;
            if (timer != null) {
                timer.cancel();
                this.f16455o = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r4.f16436b
            if (r0 == 0) goto L72
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r4.f16436b
            int r0 = r0.getDynamicTempCode()
            r1 = 5
            if (r0 != r1) goto L72
            com.mbridge.msdk.video.module.MBridgeVideoView r0 = r4.f16452l
            if (r0 == 0) goto L5e
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r0.mCampOrderViewData
            if (r0 == 0) goto L5e
            r0 = 0
            r1 = 0
        L17:
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.f16452l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            int r2 = r2.size()
            if (r1 >= r2) goto L47
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.f16452l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L44
            com.mbridge.msdk.video.module.MBridgeVideoView r2 = r4.f16452l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2
            java.lang.String r2 = r2.getId()
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r4.f16436b
            java.lang.String r3 = r3.getId()
            if (r2 != r3) goto L44
            int r0 = r1 + (-1)
            goto L47
        L44:
            int r1 = r1 + 1
            goto L17
        L47:
            if (r0 < 0) goto L5e
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.f16452l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L5e
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.f16452l
            java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r1.mCampOrderViewData
            java.lang.Object r0 = r1.get(r0)
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            goto L5f
        L5e:
            r0 = 0
        L5f:
            if (r0 == 0) goto L72
            com.mbridge.msdk.video.module.MBridgeVideoView r1 = r4.f16452l
            if (r1 == 0) goto L68
            r1.setCampaign(r0)
        L68:
            com.mbridge.msdk.video.module.MBridgeContainerView r1 = r4.f16453m
            if (r1 == 0) goto L6f
            r1.setCampaign(r0)
        L6f:
            r4.a(r0)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.a.a.m.j():void");
    }
}
