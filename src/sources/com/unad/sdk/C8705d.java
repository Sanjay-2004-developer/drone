package com.unad.sdk;

import android.content.Context;
import android.util.Log;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdNetwork;
import com.amazon.device.ads.DTBAdNetworkInfo;
import com.amazon.device.ads.MRAIDPolicy;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.unad.sdk.util.ClassUtils;

/* compiled from: AppLovinManagerHolder.java */
/* renamed from: com.unad.sdk.d */
/* loaded from: classes4.dex */
public class C8705d {

    /* renamed from: a */
    private static boolean f24987a = false;

    /* compiled from: AppLovinManagerHolder.java */
    /* renamed from: com.unad.sdk.d$a */
    class a implements AppLovinSdk.SdkInitializationListener {

        /* renamed from: a */
        final /* synthetic */ b f24988a;

        a(b bVar) {
            this.f24988a = bVar;
        }

        @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
        public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
            C8705d.f24987a = true;
            b bVar = this.f24988a;
            if (bVar != null) {
                bVar.mo29173a(true);
            }
        }
    }

    /* compiled from: AppLovinManagerHolder.java */
    /* renamed from: com.unad.sdk.d$b */
    public interface b {
        /* renamed from: a */
        void mo29173a(boolean z);
    }

    /* renamed from: a */
    protected static synchronized boolean m29215a(Context context, b bVar) {
        synchronized (C8705d.class) {
            if (f24987a) {
                return true;
            }
            if (context == null) {
                return false;
            }
            try {
                if (!ClassUtils.m29223a("com.applovin.sdk.AppLovinSdk")) {
                    if (bVar != null) {
                        bVar.mo29173a(false);
                    }
                    return false;
                }
                Log.i("UNAD_SDK", AppLovinMediationProvider.MAX);
                AdRegistration.setAdNetworkInfo(new DTBAdNetworkInfo(DTBAdNetwork.MAX));
                AdRegistration.setMRAIDSupportedVersions(new String[]{"1.0", "2.0", "3.0"});
                AdRegistration.setMRAIDPolicy(MRAIDPolicy.CUSTOM);
                AppLovinSdk.getInstance(context).setMediationProvider(AppLovinMediationProvider.MAX);
                AppLovinSdk.initializeSdk(context, new a(bVar));
                return true;
            } catch (Exception unused) {
                f24987a = false;
                return false;
            }
        }
    }

    /* renamed from: a */
    static boolean m29214a() {
        return f24987a;
    }
}
