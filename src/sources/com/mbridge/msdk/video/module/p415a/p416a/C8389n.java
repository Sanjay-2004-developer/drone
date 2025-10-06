package com.mbridge.msdk.video.module.p415a.p416a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: VideoViewJSListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.n */
/* loaded from: classes4.dex */
public final class C8389n extends C8390o {

    /* renamed from: l */
    private IJSFactory f23959l;

    /* renamed from: m */
    private int f23960m;

    /* renamed from: n */
    private boolean f23961n;

    /* renamed from: o */
    private int f23962o;

    /* renamed from: p */
    private boolean f23963p;

    public C8389n(IJSFactory iJSFactory, CampaignEx campaignEx, C8515c c8515c, C8522a c8522a, String str, String str2, int i2, int i3, InterfaceC8375a interfaceC8375a, int i4, boolean z, int i5) {
        super(campaignEx, c8515c, c8522a, str, str2, interfaceC8375a, i4, z);
        this.f23961n = false;
        this.f23963p = false;
        this.f23959l = iJSFactory;
        this.f23960m = i2;
        this.f23961n = i3 == 0;
        if (iJSFactory == null) {
            this.f23931a = false;
        }
        this.f23962o = i5;
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8390o, com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public final void mo28042a(int i2, Object obj) {
        Integer num;
        int i3;
        if (this.f23931a) {
            if (i2 == 1) {
                if (!this.f23959l.getJSContainerModule().endCardShowing()) {
                    this.f23959l.getJSNotifyProxy().mo28538a(1, obj != null ? obj.toString() : "");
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
                                                this.f23963p = true;
                                                this.f23959l.getJSNotifyProxy().mo28536a(0);
                                                break;
                                            case 11:
                                            case 12:
                                                this.f23959l.getJSVideoModule().videoOperate(3);
                                                if (this.f23932b.getVideo_end_type() != 3) {
                                                    if (this.f23932b.getAdSpaceT() != 2) {
                                                        this.f23959l.getJSVideoModule().setVisible(8);
                                                    }
                                                } else {
                                                    this.f23959l.getJSVideoModule().setVisible(0);
                                                }
                                                if (i2 == 12) {
                                                    m28477h();
                                                    i3 = 2;
                                                } else {
                                                    i3 = 1;
                                                }
                                                this.f23959l.getJSNotifyProxy().mo28536a(i3);
                                                if (this.f23959l.getJSCommon().mo28527g() == 2) {
                                                    this.f23959l.getJSVideoModule().setVisible(0);
                                                    InterfaceC8509i jSVideoModule = this.f23959l.getJSVideoModule();
                                                    this.f23959l.getJSContainerModule().showMiniCard(jSVideoModule.getBorderViewTop(), jSVideoModule.getBorderViewLeft(), jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                                                } else if (i2 == 12) {
                                                    if (this.f23962o == 1) {
                                                        if (this.f23932b.getAdSpaceT() != 2) {
                                                            this.f23959l.getJSContainerModule().showEndcard(this.f23932b.getVideo_end_type());
                                                        } else {
                                                            this.f23959l.getJSContainerModule().showVideoEndCover();
                                                        }
                                                    }
                                                } else if (this.f23932b.getAdSpaceT() != 2) {
                                                    this.f23959l.getJSContainerModule().showEndcard(this.f23932b.getVideo_end_type());
                                                } else {
                                                    this.f23959l.getJSContainerModule().showVideoEndCover();
                                                }
                                                this.f23959l.getJSVideoModule().dismissAllAlert();
                                                if (i2 == 12 && !this.f23963p && this.f23962o == 1) {
                                                    m28477h();
                                                    m28476g();
                                                    m28475f();
                                                    m28474e();
                                                    break;
                                                }
                                                break;
                                            case 13:
                                                if (!this.f23959l.getJSVideoModule().isH5Canvas()) {
                                                    this.f23959l.getJSVideoModule().closeVideoOperate(0, 2);
                                                }
                                                this.f23959l.getJSNotifyProxy().mo28536a(-1);
                                                break;
                                            case 14:
                                                if (!this.f23961n) {
                                                    this.f23959l.getJSVideoModule().closeVideoOperate(0, 1);
                                                    break;
                                                }
                                                break;
                                            case 15:
                                                if (obj != null && (obj instanceof MBridgeVideoView.C8373a)) {
                                                    this.f23961n = true;
                                                    this.f23959l.getJSNotifyProxy().mo28539a((MBridgeVideoView.C8373a) obj);
                                                    break;
                                                }
                                                break;
                                            default:
                                                switch (i2) {
                                                    case 123:
                                                    case 124:
                                                        this.f23959l.getJSNotifyProxy().mo28538a(i2 == 123 ? 7 : 6, "");
                                                        break;
                                                    case 125:
                                                        this.f23959l.getJSContainerModule().hideAlertWebview();
                                                        break;
                                                }
                                        }
                                    } else {
                                        InterfaceC8509i jSVideoModule2 = this.f23959l.getJSVideoModule();
                                        this.f23959l.getJSContainerModule().configurationChanged(jSVideoModule2.getBorderViewWidth(), jSVideoModule2.getBorderViewHeight(), jSVideoModule2.getBorderViewRadius());
                                    }
                                } else if (this.f23959l.getJSCommon().mo28527g() == 2) {
                                    InterfaceC8509i jSVideoModule3 = this.f23959l.getJSVideoModule();
                                    this.f23959l.getJSContainerModule().showMiniCard(jSVideoModule3.getBorderViewTop(), jSVideoModule3.getBorderViewLeft(), jSVideoModule3.getBorderViewWidth(), jSVideoModule3.getBorderViewHeight(), jSVideoModule3.getBorderViewRadius());
                                }
                            } else if (!this.f23959l.getJSContainerModule().showAlertWebView()) {
                                this.f23959l.getJSVideoModule().showAlertView();
                            } else {
                                this.f23959l.getJSVideoModule().alertWebViewShowed();
                            }
                        }
                    } else if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.f23959l.getJSVideoModule().soundOperate(num.intValue(), -1);
                        this.f23959l.getJSNotifyProxy().mo28538a(5, num + "");
                    }
                }
                this.f23959l.getJSVideoModule().dismissAllAlert();
                if (i2 == 2) {
                    this.f23959l.getJSNotifyProxy().mo28538a(2, "");
                }
                this.f23959l.getJSVideoModule().videoOperate(3);
                if (this.f23959l.getJSCommon().mo28527g() != 2) {
                    if (this.f23932b.getVideo_end_type() != 3) {
                        this.f23959l.getJSVideoModule().setVisible(8);
                    } else {
                        this.f23959l.getJSVideoModule().setVisible(0);
                    }
                    if (this.f23960m == 2 && !this.f23959l.getJSContainerModule().endCardShowing() && this.f23932b.getAdSpaceT() != 2) {
                        this.f23959l.getJSContainerModule().showEndcard(this.f23932b.getVideo_end_type());
                        this.f23959l.getJSNotifyProxy().mo28536a(1);
                    }
                }
                i2 = 16;
                this.f23959l.getJSNotifyProxy().mo28536a(1);
            }
        }
        super.mo28042a(i2, obj);
    }
}
