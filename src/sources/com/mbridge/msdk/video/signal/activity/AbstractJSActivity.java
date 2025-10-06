package com.mbridge.msdk.video.signal.activity;

import android.content.res.Configuration;
import com.mbridge.msdk.activity.MBBaseActivity;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.signal.InterfaceC8394a;
import com.mbridge.msdk.video.signal.InterfaceC8409b;
import com.mbridge.msdk.video.signal.InterfaceC8410c;
import com.mbridge.msdk.video.signal.InterfaceC8503e;
import com.mbridge.msdk.video.signal.InterfaceC8504f;
import com.mbridge.msdk.video.signal.InterfaceC8508h;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.factory.C8505a;
import com.mbridge.msdk.video.signal.factory.IJSFactory;

/* loaded from: classes4.dex */
public abstract class AbstractJSActivity extends MBBaseActivity implements IJSFactory {
    protected static final String TAG = "AbstractJSActivity";
    protected IJSFactory jsFactory = new C8505a();

    public boolean canBackPress() {
        return false;
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.jsFactory = iJSFactory;
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (C7532b.f20158c) {
            return;
        }
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28500b();
        }
        getActivityProxy().mo28498a(0);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28497a();
        }
        getActivityProxy().mo28498a(1);
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28499a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (getJSCommon().mo28518b()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().mo28505g();
                return;
            }
            return;
        }
        if (canBackPress()) {
            super.onBackPressed();
        } else {
            C7712aa.m26192a(TAG, "onBackPressed can't excute");
        }
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8394a getActivityProxy() {
        return this.jsFactory.getActivityProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8410c getJSCommon() {
        return this.jsFactory.getJSCommon();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8509i getJSVideoModule() {
        return this.jsFactory.getJSVideoModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8504f getJSNotifyProxy() {
        return this.jsFactory.getJSNotifyProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8503e getJSContainerModule() {
        return this.jsFactory.getJSContainerModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8508h getIJSRewardVideoV1() {
        return this.jsFactory.getIJSRewardVideoV1();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8409b getJSBTModule() {
        return this.jsFactory.getJSBTModule();
    }
}
