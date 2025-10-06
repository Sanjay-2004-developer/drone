package com.mbridge.msdk.dycreator.binding.p320a;

import android.view.View;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;

/* compiled from: ClickStrategy.java */
/* renamed from: com.mbridge.msdk.dycreator.binding.a.b */
/* loaded from: classes3.dex */
public final class C7429b<T extends View, K> implements BaseStrategy {
    @Override // com.mbridge.msdk.dycreator.binding.base.BaseStrategy
    public final void bindClickData(View view, InterfaceC7450a interfaceC7450a) {
        SplashResData splashResData = new SplashResData();
        splashResData.setBaseViewData(interfaceC7450a);
        splashResData.seteAction(EAction.DOWNLOAD);
        EventBus.getDefault().post(splashResData);
    }
}
