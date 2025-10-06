package com.ironsource.mediationsdk.adunit.smash;

import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.bases.C6969b;
import com.ironsource.mediationsdk.model.C7070a;
import p431j.InterfaceC8746e;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.e */
/* loaded from: classes3.dex */
public class C6973e extends C6969b<InterfaceC8746e> implements RewardedVideoAdListener {
    public C6973e(InterfaceC6964i interfaceC6964i, C6966a c6966a, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, C7098p c7098p, InterfaceC8746e interfaceC8746e) {
        super(interfaceC6964i, c6966a, baseAdAdapter, new C7070a(c6966a.m21023g(), c6966a.m21023g().getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), c7098p, interfaceC8746e);
    }
}
