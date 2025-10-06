package com.applovin.mediation.hybridAds;

import android.os.Bundle;
import android.view.View;
import com.applovin.impl.mediation.p076a.ActivityC1544b;
import com.applovin.impl.mediation.p076a.C1545c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

/* loaded from: classes.dex */
public class MaxHybridMRecAdActivity extends ActivityC1544b {
    private View aYB;

    /* renamed from: a */
    public void m10063a(C1545c c1545c, View view, C1760n c1760n, MaxAdapterListener maxAdapterListener) {
        super.m7303a(c1545c, c1760n, maxAdapterListener);
        this.aYB = view;
    }

    @Override // com.applovin.impl.mediation.p076a.ActivityC1544b, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m7302a(this.aYB, "MaxHybridMRecAdActivity");
    }
}
