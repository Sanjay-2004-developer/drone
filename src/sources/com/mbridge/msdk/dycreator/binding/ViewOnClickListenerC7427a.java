package com.mbridge.msdk.dycreator.binding;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.MBCountDownView;
import com.mbridge.msdk.dycreator.baseview.MBLinearLayout;
import com.mbridge.msdk.dycreator.baseview.MBRelativeLayout;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.p320a.C7428a;
import com.mbridge.msdk.dycreator.binding.p320a.C7429b;
import com.mbridge.msdk.dycreator.binding.p320a.C7430c;
import com.mbridge.msdk.dycreator.binding.p320a.C7431d;
import com.mbridge.msdk.dycreator.binding.p320a.C7432e;
import com.mbridge.msdk.dycreator.binding.p320a.C7433f;
import com.mbridge.msdk.dycreator.binding.p320a.C7434g;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.p323e.C7445d;
import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;

/* compiled from: BindViewClickListener.java */
/* renamed from: com.mbridge.msdk.dycreator.binding.a */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC7427a implements View.OnClickListener {

    /* renamed from: a */
    private InterfaceC7450a f19684a;

    public ViewOnClickListenerC7427a(InterfaceC7450a interfaceC7450a) {
        this.f19684a = interfaceC7450a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC7450a interfaceC7450a;
        if (view == 0 || !(view instanceof InterBase)) {
            return;
        }
        if (!(view instanceof MBCountDownView) || (interfaceC7450a = this.f19684a) == null || interfaceC7450a.getEffectData() == null || this.f19684a.getEffectData().isCanSkip()) {
            InterfaceC7450a interfaceC7450a2 = this.f19684a;
            if (interfaceC7450a2 != null && (view instanceof MBRelativeLayout) && C7445d.m24762a(view, interfaceC7450a2)) {
                InterfaceC7450a interfaceC7450a3 = this.f19684a;
                if (interfaceC7450a3 instanceof MBSplashData) {
                    MBRelativeLayout mBRelativeLayout = (MBRelativeLayout) view;
                    ((MBSplashData) interfaceC7450a3).setxInScreen(mBRelativeLayout.getxInScreen());
                    ((MBSplashData) this.f19684a).setyInScreen(mBRelativeLayout.getyInScreen());
                    ((MBSplashData) this.f19684a).setClickType(1);
                }
            }
            InterfaceC7450a interfaceC7450a4 = this.f19684a;
            if (interfaceC7450a4 != null && (view instanceof MBLinearLayout) && C7445d.m24762a(view, interfaceC7450a4)) {
                InterfaceC7450a interfaceC7450a5 = this.f19684a;
                if (interfaceC7450a5 instanceof MBSplashData) {
                    MBLinearLayout mBLinearLayout = (MBLinearLayout) view;
                    ((MBSplashData) interfaceC7450a5).setxInScreen(mBLinearLayout.getxInScreen());
                    ((MBSplashData) this.f19684a).setyInScreen(mBLinearLayout.getyInScreen());
                    ((MBSplashData) this.f19684a).setClickType(0);
                }
            }
            String strategyDes = ((InterBase) view).getStrategyDes();
            if (TextUtils.isEmpty(strategyDes)) {
                return;
            }
            C7436c.m24731a();
            BaseStrategy baseStrategy = null;
            if (!TextUtils.isEmpty(strategyDes)) {
                if (strategyDes.equals("close")) {
                    baseStrategy = new C7430c();
                } else if (strategyDes.equals("download")) {
                    baseStrategy = new C7429b();
                } else if (!strategyDes.equals("deeplink") && strategyDes.equals("activity")) {
                    baseStrategy = new C7428a();
                }
                if (strategyDes.equals("feedback")) {
                    baseStrategy = new C7431d();
                }
                if (strategyDes.equals("notice")) {
                    baseStrategy = new C7432e();
                }
                if (strategyDes.equals("permissionInfo")) {
                    baseStrategy = new C7433f();
                }
                if (strategyDes.equals("privateAddress")) {
                    baseStrategy = new C7434g();
                }
            }
            if (baseStrategy != null) {
                baseStrategy.bindClickData(view, this.f19684a);
            }
        }
    }
}
