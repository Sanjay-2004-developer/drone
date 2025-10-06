package com.ironsource.mediationsdk.adunit.adapter.internal.listener;

/* loaded from: classes3.dex */
public interface AdapterAdInteractionListener extends AdapterAdListener {
    void onAdClosed();

    void onAdEnded();

    void onAdShowFailed(int i2, String str);

    void onAdShowSuccess();

    void onAdStarted();

    void onAdVisible();
}
