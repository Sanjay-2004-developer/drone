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
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f17363a = false;

    /* compiled from: AppLovinManagerHolder.java */
    class a implements AppLovinSdk.SdkInitializationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f17364a;

        a(b bVar) {
            this.f17364a = bVar;
        }

        @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
        public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
            d.f17363a = true;
            b bVar = this.f17364a;
            if (bVar != null) {
                bVar.a(true);
            }
        }
    }

    /* compiled from: AppLovinManagerHolder.java */
    public interface b {
        void a(boolean z);
    }

    protected static synchronized boolean a(Context context, b bVar) {
        synchronized (d.class) {
            if (f17363a) {
                return true;
            }
            if (context == null) {
                return false;
            }
            try {
                if (!ClassUtils.a("com.applovin.sdk.AppLovinSdk")) {
                    if (bVar != null) {
                        bVar.a(false);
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
                f17363a = false;
                return false;
            }
        }
    }

    static boolean a() {
        return f17363a;
    }
}
