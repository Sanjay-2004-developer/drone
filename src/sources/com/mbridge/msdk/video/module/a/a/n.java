package com.mbridge.msdk.video.module.a.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.factory.IJSFactory;

/* compiled from: VideoViewJSListener.java */
/* loaded from: classes4.dex */
public final class n extends o {

    /* renamed from: l, reason: collision with root package name */
    private IJSFactory f16462l;

    /* renamed from: m, reason: collision with root package name */
    private int f16463m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f16464n;

    /* renamed from: o, reason: collision with root package name */
    private int f16465o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f16466p;

    public n(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, int i2, int i3, com.mbridge.msdk.video.module.a.a aVar2, int i4, boolean z, int i5) {
        super(campaignEx, cVar, aVar, str, str2, aVar2, i4, z);
        this.f16464n = false;
        this.f16466p = false;
        this.f16462l = iJSFactory;
        this.f16463m = i2;
        this.f16464n = i3 == 0;
        if (iJSFactory == null) {
            this.f16435a = false;
        }
        this.f16465o = i5;
    }

    @Override // com.mbridge.msdk.video.module.a.a.o, com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i2, Object obj) {
        Integer num;
        int i3;
        if (this.f16435a) {
            if (i2 == 1) {
                if (!this.f16462l.getJSContainerModule().endCardShowing()) {
                    this.f16462l.getJSNotifyProxy().a(1, obj != null ? obj.toString() : "");
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 5) {
                        if (i2 != 6) {
                            if (i2 != 8) {
                                if (i2 != 114) {
                                    if (i2 != 116) {
                                        switch (i2) {
                                            case 10:
                                                this.f16466p = true;
                                                this.f16462l.getJSNotifyProxy().a(0);
                                                break;
                                            case 11:
                                            case 12:
                                                this.f16462l.getJSVideoModule().videoOperate(3);
                                                if (this.f16436b.getVideo_end_type() != 3) {
                                                    if (this.f16436b.getAdSpaceT() != 2) {
                                                        this.f16462l.getJSVideoModule().setVisible(8);
                                                    }
                                                } else {
                                                    this.f16462l.getJSVideoModule().setVisible(0);
                                                }
                                                if (i2 == 12) {
                                                    h();
                                                    i3 = 2;
                                                } else {
                                                    i3 = 1;
                                                }
                                                this.f16462l.getJSNotifyProxy().a(i3);
                                                if (this.f16462l.getJSCommon().g() == 2) {
                                                    this.f16462l.getJSVideoModule().setVisible(0);
                                                    com.mbridge.msdk.video.signal.i jSVideoModule = this.f16462l.getJSVideoModule();
                                                    this.f16462l.getJSContainerModule().showMiniCard(jSVideoModule.getBorderViewTop(), jSVideoModule.getBorderViewLeft(), jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                                                } else if (i2 == 12) {
                                                    if (this.f16465o == 1) {
                                                        if (this.f16436b.getAdSpaceT() != 2) {
                                                            this.f16462l.getJSContainerModule().showEndcard(this.f16436b.getVideo_end_type());
                                                        } else {
                                                            this.f16462l.getJSContainerModule().showVideoEndCover();
                                                        }
                                                    }
                                                } else if (this.f16436b.getAdSpaceT() != 2) {
                                                    this.f16462l.getJSContainerModule().showEndcard(this.f16436b.getVideo_end_type());
                                                } else {
                                                    this.f16462l.getJSContainerModule().showVideoEndCover();
                                                }
                                                this.f16462l.getJSVideoModule().dismissAllAlert();
                                                if (i2 == 12 && !this.f16466p && this.f16465o == 1) {
                                                    h();
                                                    g();
                                                    f();
                                                    e();
                                                    break;
                                                }
                                                break;
                                            case 13:
                                                if (!this.f16462l.getJSVideoModule().isH5Canvas()) {
                                                    this.f16462l.getJSVideoModule().closeVideoOperate(0, 2);
                                                }
                                                this.f16462l.getJSNotifyProxy().a(-1);
                                                break;
                                            case 14:
                                                if (!this.f16464n) {
                                                    this.f16462l.getJSVideoModule().closeVideoOperate(0, 1);
                                                    break;
                                                }
                                                break;
                                            case 15:
                                                if (obj != null && (obj instanceof MBridgeVideoView.a)) {
                                                    this.f16464n = true;
                                                    this.f16462l.getJSNotifyProxy().a((MBridgeVideoView.a) obj);
                                                    break;
                                                }
                                                break;
                                            default:
                                                switch (i2) {
                                                    case 123:
                                                    case 124:
                                                        this.f16462l.getJSNotifyProxy().a(i2 == 123 ? 7 : 6, "");
                                                        break;
                                                    case 125:
                                                        this.f16462l.getJSContainerModule().hideAlertWebview();
                                                        break;
                                                }
                                        }
                                    } else {
                                        com.mbridge.msdk.video.signal.i jSVideoModule2 = this.f16462l.getJSVideoModule();
                                        this.f16462l.getJSContainerModule().configurationChanged(jSVideoModule2.getBorderViewWidth(), jSVideoModule2.getBorderViewHeight(), jSVideoModule2.getBorderViewRadius());
                                    }
                                } else if (this.f16462l.getJSCommon().g() == 2) {
                                    com.mbridge.msdk.video.signal.i jSVideoModule3 = this.f16462l.getJSVideoModule();
                                    this.f16462l.getJSContainerModule().showMiniCard(jSVideoModule3.getBorderViewTop(), jSVideoModule3.getBorderViewLeft(), jSVideoModule3.getBorderViewWidth(), jSVideoModule3.getBorderViewHeight(), jSVideoModule3.getBorderViewRadius());
                                }
                            } else if (!this.f16462l.getJSContainerModule().showAlertWebView()) {
                                this.f16462l.getJSVideoModule().showAlertView();
                            } else {
                                this.f16462l.getJSVideoModule().alertWebViewShowed();
                            }
                        }
                    } else if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.f16462l.getJSVideoModule().soundOperate(num.intValue(), -1);
                        this.f16462l.getJSNotifyProxy().a(5, num + "");
                    }
                }
                this.f16462l.getJSVideoModule().dismissAllAlert();
                if (i2 == 2) {
                    this.f16462l.getJSNotifyProxy().a(2, "");
                }
                this.f16462l.getJSVideoModule().videoOperate(3);
                if (this.f16462l.getJSCommon().g() != 2) {
                    if (this.f16436b.getVideo_end_type() != 3) {
                        this.f16462l.getJSVideoModule().setVisible(8);
                    } else {
                        this.f16462l.getJSVideoModule().setVisible(0);
                    }
                    if (this.f16463m == 2 && !this.f16462l.getJSContainerModule().endCardShowing() && this.f16436b.getAdSpaceT() != 2) {
                        this.f16462l.getJSContainerModule().showEndcard(this.f16436b.getVideo_end_type());
                        this.f16462l.getJSNotifyProxy().a(1);
                    }
                }
                i2 = 16;
                this.f16462l.getJSNotifyProxy().a(1);
            }
        }
        super.a(i2, obj);
    }
}
