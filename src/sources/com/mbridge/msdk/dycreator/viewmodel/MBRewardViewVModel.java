package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.p324f.C7449a;
import com.mbridge.msdk.dycreator.p326g.C7453c;
import com.mbridge.msdk.dycreator.p326g.C7454d;
import com.mbridge.msdk.dycreator.p326g.C7456f;
import com.mbridge.msdk.dycreator.p326g.C7458h;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

/* loaded from: classes3.dex */
public class MBRewardViewVModel implements BaseViewModel {

    /* renamed from: a */
    private C7454d f19793a;

    /* renamed from: b */
    private C7453c f19794b;

    /* renamed from: c */
    private C7456f f19795c;

    /* renamed from: d */
    private C7458h f19796d;

    /* renamed from: e */
    private DynamicViewBackListener f19797e;

    /* renamed from: f */
    private DyOption f19798f;

    public MBRewardViewVModel(DyOption dyOption) {
        this.f19798f = dyOption;
        EventBus.getDefault().register(this);
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setModelDataAndBind() {
        C7449a c7449a = new C7449a(this.f19798f);
        C7454d c7454d = this.f19793a;
        if (c7454d != null) {
            c7454d.m24772a(c7449a);
        }
        C7453c c7453c = this.f19794b;
        if (c7453c != null) {
            c7453c.m24771a(c7449a);
        }
        C7456f c7456f = this.f19795c;
        if (c7456f != null) {
            c7456f.m24773a(c7449a);
        }
        C7458h c7458h = this.f19796d;
        if (c7458h != null) {
            c7458h.m24774a(c7449a);
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.f19797e = dynamicViewBackListener;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setClickSubject(C7453c c7453c) {
        if (c7453c != null) {
            this.f19794b = c7453c;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setConcreteSubject(C7454d c7454d) {
        if (c7454d != null) {
            this.f19793a = c7454d;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setEffectSubject(C7456f c7456f) {
        if (c7456f != null) {
            this.f19795c = c7456f;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setReportSubject(C7458h c7458h) {
        if (c7458h != null) {
            this.f19796d = c7458h;
        }
    }

    public void onEventMainThread(SplashResData splashResData) {
        DynamicViewBackListener dynamicViewBackListener = this.f19797e;
        if (dynamicViewBackListener != null) {
            dynamicViewBackListener.viewClicked(splashResData);
        }
    }
}
