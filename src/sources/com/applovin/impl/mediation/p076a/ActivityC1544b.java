package com.applovin.impl.mediation.p076a;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.p076a.ViewOnClickListenerC1543a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;

/* renamed from: com.applovin.impl.mediation.a.b */
/* loaded from: classes.dex */
public class ActivityC1544b extends Activity implements ViewOnClickListenerC1543a.a {
    protected ViewOnClickListenerC1543a aup;
    protected C1545c auq = new C1545c(null);
    private MaxAdapterListener aur;
    protected C1760n sdk;

    /* renamed from: a */
    protected void m7303a(C1545c c1545c, C1760n c1760n, MaxAdapterListener maxAdapterListener) {
        this.sdk = c1760n;
        this.auq = c1545c;
        this.aur = maxAdapterListener;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
        viewGroup.setBackgroundColor(this.auq.m7304mN());
        C1760n c1760n = this.sdk;
        C1793b.m9619a(c1760n != null ? ((Boolean) c1760n.m9165a(C1709b.aNs)).booleanValue() : true, this);
        ViewOnClickListenerC1543a viewOnClickListenerC1543a = new ViewOnClickListenerC1543a(this.auq, this);
        this.aup = viewOnClickListenerC1543a;
        viewOnClickListenerC1543a.setListener(this);
        this.aup.setVisibility(4);
        viewGroup.addView(this.aup);
        C1813v.m9975a(this.aup, this.auq.m7309xr());
    }

    @Override // com.applovin.impl.mediation.p076a.ViewOnClickListenerC1543a.a
    /* renamed from: a */
    public void mo7300a(ViewOnClickListenerC1543a viewOnClickListenerC1543a) {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MaxAdapterListener maxAdapterListener = this.aur;
        if (maxAdapterListener != null) {
            if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
                ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdHidden();
            } else if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
                ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdHidden();
            } else {
                throw new IllegalStateException("Failed to fire hidden callback (" + this.aur + "): neither interstitial nor app open ad");
            }
        }
        super.onDestroy();
    }

    /* renamed from: a */
    protected void m7302a(View view, String str) {
        if (view == null) {
            m7301bU(str);
            return;
        }
        ((ViewGroup) findViewById(R.id.content)).addView(view);
        this.aup.bringToFront();
        MaxAdapterListener maxAdapterListener = this.aur;
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdDisplayed();
        } else {
            if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
                ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdDisplayed();
                return;
            }
            throw new IllegalStateException("Failed to fire display callback (" + this.aur + "): neither interstitial nor app open ad");
        }
    }

    /* renamed from: bU */
    private void m7301bU(String str) {
        MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Null hybrid ad view (" + str + ")");
        MaxAdapterListener maxAdapterListener = this.aur;
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdDisplayFailed(maxAdapterError);
        } else if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
            ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdDisplayFailed(maxAdapterError);
        } else {
            throw new IllegalStateException("Failed to fire display failed callback (" + this.aur + "): neither interstitial nor app open ad");
        }
        finish();
    }
}
