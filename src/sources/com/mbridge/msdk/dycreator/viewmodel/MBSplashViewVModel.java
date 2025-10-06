package com.mbridge.msdk.dycreator.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.dycreator.binding.C7435b;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p326g.C7453c;
import com.mbridge.msdk.dycreator.p326g.C7454d;
import com.mbridge.msdk.dycreator.p326g.C7456f;
import com.mbridge.msdk.dycreator.p326g.C7458h;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.C7748w;

/* loaded from: classes3.dex */
public class MBSplashViewVModel implements BaseViewModel {

    /* renamed from: a */
    private C7454d f19799a;

    /* renamed from: b */
    private C7453c f19800b;

    /* renamed from: c */
    private C7456f f19801c;

    /* renamed from: d */
    private C7458h f19802d;

    /* renamed from: e */
    private DynamicViewBackListener f19803e;

    /* renamed from: f */
    private DyOption f19804f;

    public MBSplashViewVModel(DyOption dyOption) {
        this.f19804f = dyOption;
        String campaignUnitId = (dyOption == null || dyOption.getCampaignEx() == null) ? "" : dyOption.getCampaignEx().getCampaignUnitId();
        if (!TextUtils.isEmpty(campaignUnitId)) {
            EventBus.getDefault().register(campaignUnitId, this);
        } else {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setModelDataAndBind() {
        MBSplashData mBSplashData = new MBSplashData(this.f19804f);
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g != null) {
            DyOption dyOption = this.f19804f;
            if (dyOption != null) {
                CampaignEx campaignEx = dyOption.getCampaignEx();
                if (campaignEx != null) {
                    mBSplashData.setAdClickText(campaignEx.getAdCall());
                }
                mBSplashData.setCountDownText(m25238g.getResources().getString(C7745t.m26412a(m25238g, this.f19804f.isCanSkip() ? "mbridge_splash_count_time_can_skip" : "mbridge_splash_count_time_can_skip_not", "string")));
            }
            mBSplashData.setNoticeImage(C7745t.m26412a(m25238g, "mbridge_splash_notice", "drawable"));
            String m26435g = C7748w.m26435g(m25238g);
            mBSplashData.setLogoText((TextUtils.isEmpty(m26435g) || !m26435g.contains("zh")) ? "AD" : "广告");
        }
        C7454d c7454d = this.f19799a;
        if (c7454d != null) {
            c7454d.m24772a(mBSplashData);
        }
        C7453c c7453c = this.f19800b;
        if (c7453c != null) {
            c7453c.m24771a(mBSplashData);
        }
        C7456f c7456f = this.f19801c;
        if (c7456f != null) {
            c7456f.m24773a(mBSplashData);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.f19803e = dynamicViewBackListener;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setClickSubject(C7453c c7453c) {
        if (c7453c != null) {
            this.f19800b = c7453c;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setConcreteSubject(C7454d c7454d) {
        if (c7454d != null) {
            this.f19799a = c7454d;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setEffectSubject(C7456f c7456f) {
        if (c7456f != null) {
            this.f19801c = c7456f;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setReportSubject(C7458h c7458h) {
        if (c7458h != null) {
            this.f19802d = c7458h;
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel$1 */
    static /* synthetic */ class C74601 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19805a;

        static {
            int[] iArr = new int[EAction.values().length];
            f19805a = iArr;
            try {
                iArr[EAction.DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19805a[EAction.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void onEventMainThread(SplashResData splashResData) {
        if (this.f19803e == null || splashResData == null) {
            return;
        }
        int i2 = C74601.f19805a[splashResData.geteAction().ordinal()];
        if (i2 == 1 || i2 == 2) {
            try {
                String str = "";
                if (splashResData.getBaseViewData() != null && splashResData.getBaseViewData().getBindData() != null) {
                    str = splashResData.getBaseViewData().getBindData().getCampaignUnitId();
                }
                if (!TextUtils.isEmpty(str)) {
                    EventBus.getDefault().unregister(str);
                    C7435b.m24713a().m24722b();
                } else {
                    EventBus.getDefault().unregister(this);
                    C7435b.m24713a().m24722b();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                EventBus.getDefault().unregister(this);
                EventBus.getDefault().release();
                C7435b.m24713a().m24722b();
            }
        }
        this.f19803e.viewClicked(splashResData);
    }
}
