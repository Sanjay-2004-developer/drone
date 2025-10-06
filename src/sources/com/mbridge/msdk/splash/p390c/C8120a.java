package com.mbridge.msdk.splash.p390c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.listener.DyCountDownListener;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p319b.C7382a;
import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p335c.p336a.C7531a;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7736k;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.splash.p387a.C8118c;
import com.mbridge.msdk.splash.p387a.p388a.C8116a;
import com.mbridge.msdk.splash.p389b.InterfaceC8119a;
import com.mbridge.msdk.splash.p391d.InterfaceC8125a;
import com.mbridge.msdk.splash.signal.C8139b;
import com.mbridge.msdk.splash.view.MBSplashNativeView;
import com.mbridge.msdk.splash.view.MBSplashView;
import java.util.ArrayList;

/* compiled from: NativeViewRenderManager.java */
/* renamed from: com.mbridge.msdk.splash.c.a */
/* loaded from: classes3.dex */
final class C8120a {
    private C8120a() {
    }

    /* compiled from: NativeViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.a$a */
    static class a {

        /* renamed from: a */
        private static final C8120a f22747a = new C8120a();
    }

    /* renamed from: a */
    public final void m27615a(final MBSplashView mBSplashView, final C8118c c8118c, final InterfaceC8119a interfaceC8119a) {
        Context context = mBSplashView.getContext();
        if (context == null) {
            context = C7535b.m25216d().m25238g();
        }
        if (c8118c == null && interfaceC8119a != null) {
            interfaceC8119a.mo27612a("The render parameters is unavailable.");
            return;
        }
        String m26362a = (c8118c == null || c8118c.m27573c() == null) ? "" : C7736k.m26362a(c8118c.m27573c().getAdZip());
        if (!TextUtils.isEmpty(m26362a)) {
            if (c8118c == null || c8118c.m27573c() == null) {
                return;
            }
            if (!TextUtils.isEmpty(c8118c.m27573c().getAdZip())) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(m26362a);
                    C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                    final DyOption build = new DyOption.Builder().campaignEx(c8118c.m27573c()).fileDirs(arrayList).dyAdType(DyAdType.SPLASH).canSkip(c8118c.m27574d()).isScreenClick(c8118c.m27577g() == 1).isClickButtonVisible(c8118c.m27576f() == 0).isShakeVisible(c8118c.m27579i() == 1).isApkInfoVisible(c8118c.m27578h() == 0).isLogoVisible(c8118c.m27583m() == 1).shakeStrenght(c8118c.m27580j()).shakeTime(c8118c.m27581k()).orientation(c8118c.m27582l()).countDownTime(c8118c.m27575e()).adChoiceLink(C7717af.m26280c(c8118c.m27573c())).build();
                    mBSplashView.setDyCountDownListener(new DyCountDownListener() { // from class: com.mbridge.msdk.splash.c.a.1
                        @Override // com.mbridge.msdk.dycreator.listener.DyCountDownListener
                        public final void getCountDownValue(int i2) {
                            build.setDyCountDownListener(i2);
                        }
                    });
                    DynamicViewCreator.getInstance().createDynamicView(build, new DynamicViewBackListener() { // from class: com.mbridge.msdk.splash.c.a.2
                        @Override // com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
                        public final void viewCreatedSuccess(View view) {
                            InterfaceC8119a interfaceC8119a2 = interfaceC8119a;
                            if (interfaceC8119a2 != null) {
                                if (view != null) {
                                    interfaceC8119a2.mo27611a(view);
                                } else {
                                    interfaceC8119a2.mo27612a("View render error.");
                                }
                            }
                        }

                        @Override // com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
                        public final void viewCreateFail(C7382a c7382a) {
                            try {
                                if (build != null) {
                                    C7701q.m26139a(C7535b.m25216d().m25238g(), build.getDyAdType() + "", build.getTemplateType(), "create dynamic view fail " + c7382a.toString(), C7198a.f.f17483e, build.getCampaignEx());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            MBSplashView mBSplashView2 = mBSplashView;
                            if (mBSplashView2 != null) {
                                Context context2 = mBSplashView2.getContext();
                                if (context2 == null) {
                                    context2 = C7535b.m25216d().m25238g();
                                }
                                C8120a.this.m27613a(context2, mBSplashView, c8118c, interfaceC8119a);
                            }
                        }

                        @Override // com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
                        public final void viewClicked(BaseRespData baseRespData) {
                            float f2;
                            float f3;
                            C8139b splashSignalCommunicationImpl;
                            MBSplashView mBSplashView2 = mBSplashView;
                            final InterfaceC8125a m27816a = (mBSplashView2 == null || (splashSignalCommunicationImpl = mBSplashView2.getSplashSignalCommunicationImpl()) == null) ? null : splashSignalCommunicationImpl.m27816a();
                            DyOption dyOption = build;
                            CampaignEx campaignEx = dyOption != null ? dyOption.getCampaignEx() : null;
                            boolean z = baseRespData instanceof SplashResData;
                            EAction eAction = z ? ((SplashResData) baseRespData).geteAction() : null;
                            if (eAction != null) {
                                int i2 = AnonymousClass4.f22746a[eAction.ordinal()];
                                if (i2 == 1) {
                                    if (m27816a != null) {
                                        if (baseRespData == null) {
                                            m27816a.mo27715a(campaignEx);
                                            return;
                                        }
                                        if (z) {
                                            SplashResData splashResData = (SplashResData) baseRespData;
                                            if (splashResData.getBaseViewData() != null) {
                                                InterfaceC7450a baseViewData = splashResData.getBaseViewData();
                                                if (baseViewData == null || !(baseViewData instanceof MBSplashData)) {
                                                    f2 = 0.0f;
                                                    f3 = 0.0f;
                                                } else {
                                                    MBSplashData mBSplashData = (MBSplashData) baseViewData;
                                                    f2 = mBSplashData.getxInScreen();
                                                    f3 = mBSplashData.getyInScreen();
                                                    r4 = mBSplashData.getClickType();
                                                }
                                                if (m27816a != null) {
                                                    try {
                                                        m27816a.mo27715a(C8116a.m27557a(C8116a.m27558a(r4, f2, f3), campaignEx));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th.printStackTrace();
                                                        m27816a.mo27715a(campaignEx);
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (i2 == 2) {
                                    if (m27816a != null) {
                                        m27816a.mo27712a();
                                        return;
                                    }
                                    return;
                                }
                                if (i2 == 3) {
                                    if (build != null) {
                                        C7361b.m24534b(C7535b.m25216d().m25238g(), build.getAdChoiceLink());
                                        return;
                                    }
                                    return;
                                }
                                if (i2 == 4 && baseRespData != null && z) {
                                    SplashResData splashResData2 = (SplashResData) baseRespData;
                                    if (splashResData2.getBaseViewData() != null) {
                                        InterfaceC7450a baseViewData2 = splashResData2.getBaseViewData();
                                        final C8120a c8120a = C8120a.this;
                                        if (campaignEx != null) {
                                            String campaignUnitId = campaignEx.getCampaignUnitId();
                                            String requestId = campaignEx.getRequestId();
                                            r4 = baseViewData2 != null ? baseViewData2.getEffectData().getCurrentCountDown() : 0;
                                            m27816a.mo27714a(1, r4);
                                            C7531a m25165a = C7532b.m25161a().m25165a(campaignUnitId + "_" + requestId);
                                            m25165a.m25146a(campaignEx);
                                            if (m25165a != null) {
                                                C7532b.m25161a().m25172a(campaignUnitId + "_" + requestId, new InterfaceC7530a() { // from class: com.mbridge.msdk.splash.c.a.3
                                                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                                                    /* renamed from: a */
                                                    public final void mo24072a() {
                                                    }

                                                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                                                    /* renamed from: b */
                                                    public final void mo24074b() {
                                                        m27816a.mo27714a(2, r3);
                                                    }

                                                    @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                                                    /* renamed from: a */
                                                    public final void mo24073a(String str) {
                                                        m27816a.mo27714a(2, r3);
                                                    }
                                                });
                                                m25165a.m25142a();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    });
                    return;
                } catch (Exception unused) {
                }
            }
            m27613a(context, mBSplashView, c8118c, interfaceC8119a);
            return;
        }
        m27613a(context, mBSplashView, c8118c, interfaceC8119a);
    }

    /* compiled from: NativeViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.a$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f22746a;

        static {
            int[] iArr = new int[EAction.values().length];
            f22746a = iArr;
            try {
                iArr[EAction.DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22746a[EAction.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22746a[EAction.NOTICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22746a[EAction.FEEDBACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27613a(Context context, MBSplashView mBSplashView, C8118c c8118c, InterfaceC8119a interfaceC8119a) {
        try {
            MBSplashNativeView mBSplashNativeView = new MBSplashNativeView(context, mBSplashView, c8118c);
            if (interfaceC8119a != null) {
                interfaceC8119a.mo27611a(mBSplashNativeView);
            }
        } catch (Throwable unused) {
            if (interfaceC8119a != null) {
                interfaceC8119a.mo27612a("View render error.");
            }
        }
    }
}
