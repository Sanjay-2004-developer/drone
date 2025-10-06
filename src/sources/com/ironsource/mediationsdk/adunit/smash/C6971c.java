package com.ironsource.mediationsdk.adunit.smash;

import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6968a;
import com.ironsource.mediationsdk.model.C7070a;
import p431j.InterfaceC8743b;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.c */
/* loaded from: classes3.dex */
public class C6971c extends AbstractC6968a<InterfaceC8743b> implements InterstitialAdListener {
    public C6971c(InterfaceC6964i interfaceC6964i, C6966a c6966a, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, C7098p c7098p, InterfaceC8743b interfaceC8743b) {
        super(interfaceC6964i, c6966a, baseAdAdapter, new C7070a(c6966a.m21023g(), c6966a.m21023g().getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), c7098p, interfaceC8743b);
    }
}
