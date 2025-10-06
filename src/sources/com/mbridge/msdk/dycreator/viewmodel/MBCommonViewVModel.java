package com.mbridge.msdk.dycreator.viewmodel;

import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.p326g.C7453c;
import com.mbridge.msdk.dycreator.p326g.C7454d;
import com.mbridge.msdk.dycreator.p326g.C7456f;
import com.mbridge.msdk.dycreator.p326g.C7458h;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewBackListener;

/* loaded from: classes3.dex */
public class MBCommonViewVModel implements BaseViewModel {

    /* renamed from: a */
    private C7454d f19788a;

    /* renamed from: b */
    private C7453c f19789b;

    /* renamed from: c */
    private C7456f f19790c;

    /* renamed from: d */
    private C7458h f19791d;

    /* renamed from: e */
    private DynamicViewBackListener f19792e;

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setModelDataAndBind() {
    }

    public MBCommonViewVModel() {
        EventBus.getDefault().register(this);
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setDynamicViewBackListener(DynamicViewBackListener dynamicViewBackListener) {
        if (dynamicViewBackListener != null) {
            this.f19792e = dynamicViewBackListener;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setClickSubject(C7453c c7453c) {
        if (c7453c != null) {
            this.f19789b = c7453c;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setConcreteSubject(C7454d c7454d) {
        if (c7454d != null) {
            this.f19788a = c7454d;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setEffectSubject(C7456f c7456f) {
        if (c7456f != null) {
            this.f19790c = c7456f;
        }
    }

    @Override // com.mbridge.msdk.dycreator.viewmodel.BaseViewModel
    public void setReportSubject(C7458h c7458h) {
        if (c7458h != null) {
            this.f19791d = c7458h;
        }
    }

    public void onEventMainThread(SplashResData splashResData) {
        DynamicViewBackListener dynamicViewBackListener = this.f19792e;
        if (dynamicViewBackListener != null) {
            dynamicViewBackListener.viewClicked(splashResData);
        }
    }
}
