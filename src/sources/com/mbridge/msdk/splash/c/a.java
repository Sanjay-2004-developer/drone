package com.mbridge.msdk.splash.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.listener.DyCountDownListener;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.k;
import com.mbridge.msdk.splash.view.MBSplashNativeView;
import com.mbridge.msdk.splash.view.MBSplashView;
import java.util.ArrayList;

/* compiled from: NativeViewRenderManager.java */
/* loaded from: classes3.dex */
final class a {
    private a() {
    }

    /* compiled from: NativeViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.a$a, reason: collision with other inner class name */
    static class C0293a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f15585a = new a();
    }

    public final void a(final MBSplashView mBSplashView, final com.mbridge.msdk.splash.a.c cVar, final com.mbridge.msdk.splash.b.a aVar) {
        Context context = mBSplashView.getContext();
        if (context == null) {
            context = com.mbridge.msdk.foundation.controller.b.d().g();
        }
        if (cVar == null && aVar != null) {
            aVar.a("The render parameters is unavailable.");
            return;
        }
        String a2 = (cVar == null || cVar.c() == null) ? "" : k.a(cVar.c().getAdZip());
        if (!TextUtils.isEmpty(a2)) {
            if (cVar == null || cVar.c() == null) {
                return;
            }
            if (!TextUtils.isEmpty(cVar.c().getAdZip())) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a2);
                    f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                    final DyOption build = new DyOption.Builder().campaignEx(cVar.c()).fileDirs(arrayList).dyAdType(DyAdType.SPLASH).canSkip(cVar.d()).isScreenClick(cVar.g() == 1).isClickButtonVisible(cVar.f() == 0).isShakeVisible(cVar.i() == 1).isApkInfoVisible(cVar.h() == 0).isLogoVisible(cVar.m() == 1).shakeStrenght(cVar.j()).shakeTime(cVar.k()).orientation(cVar.l()).countDownTime(cVar.e()).adChoiceLink(af.c(cVar.c())).build();
                    mBSplashView.setDyCountDownListener(new DyCountDownListener() { // from class: com.mbridge.msdk.splash.c.a.1
                        @Override // com.mbridge.msdk.dycreator.listener.DyCountDownListener
                        public final void getCountDownValue(int i2) {
                            build.setDyCountDownListener(i2);
                        }
                    });
                    DynamicViewCreator.getInstance().createDynamicView(build, new DynamicViewBackListener() { // from class: com.mbridge.msdk.splash.c.a.2
                        @Override // com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
                        public final void viewCreatedSuccess(View view) {
                            com.mbridge.msdk.splash.b.a aVar2 = aVar;
                            if (aVar2 != null) {
                                if (view != null) {
                                    aVar2.a(view);
                                } else {
                                    aVar2.a("View render error.");
                                }
                            }
                        }

                        @Override // com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
                        public final void viewCreateFail(com.mbridge.msdk.dycreator.b.a aVar2) {
                            try {
                                if (build != null) {
                                    q.a(com.mbridge.msdk.foundation.controller.b.d().g(), build.getDyAdType() + "", build.getTemplateType(), "create dynamic view fail " + aVar2.toString(), a.f.f11133e, build.getCampaignEx());
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            MBSplashView mBSplashView2 = mBSplashView;
                            if (mBSplashView2 != null) {
                                Context context2 = mBSplashView2.getContext();
                                if (context2 == null) {
                                    context2 = com.mbridge.msdk.foundation.controller.b.d().g();
                                }
                                a.this.a(context2, mBSplashView, cVar, aVar);
                            }
                        }

                        @Override // com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener
                        public final void viewClicked(BaseRespData baseRespData) {
                            float f2;
                            float f3;
                            com.mbridge.msdk.splash.signal.b splashSignalCommunicationImpl;
                            MBSplashView mBSplashView2 = mBSplashView;
                            final com.mbridge.msdk.splash.d.a a3 = (mBSplashView2 == null || (splashSignalCommunicationImpl = mBSplashView2.getSplashSignalCommunicationImpl()) == null) ? null : splashSignalCommunicationImpl.a();
                            DyOption dyOption = build;
                            CampaignEx campaignEx = dyOption != null ? dyOption.getCampaignEx() : null;
                            boolean z = baseRespData instanceof SplashResData;
                            EAction eAction = z ? ((SplashResData) baseRespData).geteAction() : null;
                            if (eAction != null) {
                                int i2 = AnonymousClass4.f15584a[eAction.ordinal()];
                                if (i2 == 1) {
                                    if (a3 != null) {
                                        if (baseRespData == null) {
                                            a3.a(campaignEx);
                                            return;
                                        }
                                        if (z) {
                                            SplashResData splashResData = (SplashResData) baseRespData;
                                            if (splashResData.getBaseViewData() != null) {
                                                com.mbridge.msdk.dycreator.f.a.a baseViewData = splashResData.getBaseViewData();
                                                if (baseViewData == null || !(baseViewData instanceof MBSplashData)) {
                                                    f2 = 0.0f;
                                                    f3 = 0.0f;
                                                } else {
                                                    MBSplashData mBSplashData = (MBSplashData) baseViewData;
                                                    f2 = mBSplashData.getxInScreen();
                                                    f3 = mBSplashData.getyInScreen();
                                                    r4 = mBSplashData.getClickType();
                                                }
                                                if (a3 != null) {
                                                    try {
                                                        a3.a(com.mbridge.msdk.splash.a.a.a.a(com.mbridge.msdk.splash.a.a.a.a(r4, f2, f3), campaignEx));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th.printStackTrace();
                                                        a3.a(campaignEx);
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
                                    if (a3 != null) {
                                        a3.a();
                                        return;
                                    }
                                    return;
                                }
                                if (i2 == 3) {
                                    if (build != null) {
                                        com.mbridge.msdk.click.b.b(com.mbridge.msdk.foundation.controller.b.d().g(), build.getAdChoiceLink());
                                        return;
                                    }
                                    return;
                                }
                                if (i2 == 4 && baseRespData != null && z) {
                                    SplashResData splashResData2 = (SplashResData) baseRespData;
                                    if (splashResData2.getBaseViewData() != null) {
                                        com.mbridge.msdk.dycreator.f.a.a baseViewData2 = splashResData2.getBaseViewData();
                                        final a aVar2 = a.this;
                                        if (campaignEx != null) {
                                            String campaignUnitId = campaignEx.getCampaignUnitId();
                                            String requestId = campaignEx.getRequestId();
                                            r4 = baseViewData2 != null ? baseViewData2.getEffectData().getCurrentCountDown() : 0;
                                            a3.a(1, r4);
                                            com.mbridge.msdk.foundation.c.a.a a4 = com.mbridge.msdk.foundation.c.b.a().a(campaignUnitId + "_" + requestId);
                                            a4.a(campaignEx);
                                            if (a4 != null) {
                                                com.mbridge.msdk.foundation.c.b.a().a(campaignUnitId + "_" + requestId, new com.mbridge.msdk.foundation.c.a() { // from class: com.mbridge.msdk.splash.c.a.3
                                                    @Override // com.mbridge.msdk.foundation.c.a
                                                    public final void a() {
                                                    }

                                                    @Override // com.mbridge.msdk.foundation.c.a
                                                    public final void b() {
                                                        a3.a(2, r3);
                                                    }

                                                    @Override // com.mbridge.msdk.foundation.c.a
                                                    public final void a(String str) {
                                                        a3.a(2, r3);
                                                    }
                                                });
                                                a4.a();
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
            a(context, mBSplashView, cVar, aVar);
            return;
        }
        a(context, mBSplashView, cVar, aVar);
    }

    /* compiled from: NativeViewRenderManager.java */
    /* renamed from: com.mbridge.msdk.splash.c.a$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15584a;

        static {
            int[] iArr = new int[EAction.values().length];
            f15584a = iArr;
            try {
                iArr[EAction.DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15584a[EAction.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15584a[EAction.NOTICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15584a[EAction.FEEDBACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, MBSplashView mBSplashView, com.mbridge.msdk.splash.a.c cVar, com.mbridge.msdk.splash.b.a aVar) {
        try {
            MBSplashNativeView mBSplashNativeView = new MBSplashNativeView(context, mBSplashView, cVar);
            if (aVar != null) {
                aVar.a(mBSplashNativeView);
            }
        } catch (Throwable unused) {
            if (aVar != null) {
                aVar.a("View render error.");
            }
        }
    }
}
