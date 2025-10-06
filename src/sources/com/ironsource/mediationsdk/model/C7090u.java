package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.ironsource.mediationsdk.model.u */
/* loaded from: classes3.dex */
public class C7090u {

    /* renamed from: b */
    private static C7090u f16293b;

    /* renamed from: a */
    private ArrayList<NetworkSettings> f16294a = new ArrayList<>();

    private C7090u() {
    }

    /* renamed from: c */
    public static synchronized C7090u m22077c() {
        C7090u c7090u;
        synchronized (C7090u.class) {
            if (f16293b == null) {
                f16293b = new C7090u();
            }
            c7090u = f16293b;
        }
        return c7090u;
    }

    /* renamed from: a */
    public HashSet<String> m22078a(String str, String str2) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            Iterator<NetworkSettings> it = this.f16294a.iterator();
            while (it.hasNext()) {
                NetworkSettings next = it.next();
                if (next.getProviderTypeForReflection().equals(str)) {
                    if (next.getRewardedVideoSettings() != null && next.getRewardedVideoSettings().length() > 0 && !TextUtils.isEmpty(next.getRewardedVideoSettings().optString(str2))) {
                        hashSet.add(next.getRewardedVideoSettings().optString(str2));
                    }
                    if (next.getInterstitialSettings() != null && next.getInterstitialSettings().length() > 0 && !TextUtils.isEmpty(next.getInterstitialSettings().optString(str2))) {
                        hashSet.add(next.getInterstitialSettings().optString(str2));
                    }
                    if (next.getBannerSettings() != null && next.getBannerSettings().length() > 0 && !TextUtils.isEmpty(next.getBannerSettings().optString(str2))) {
                        hashSet.add(next.getBannerSettings().optString(str2));
                    }
                    if (next.getNativeAdSettings() != null && next.getNativeAdSettings().length() > 0 && !TextUtils.isEmpty(next.getNativeAdSettings().optString(str2))) {
                        hashSet.add(next.getNativeAdSettings().optString(str2));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return hashSet;
    }

    /* renamed from: a */
    public void m22079a() {
        Iterator<NetworkSettings> it = this.f16294a.iterator();
        while (it.hasNext()) {
            NetworkSettings next = it.next();
            if (next.isMultipleInstances() && !TextUtils.isEmpty(next.getProviderTypeForReflection())) {
                NetworkSettings m22082b = m22082b(next.getProviderDefaultInstance());
                next.setApplicationSettings(IronSourceUtils.mergeJsons(next.getApplicationSettings(), m22082b.getApplicationSettings()));
                next.setInterstitialSettings(IronSourceUtils.mergeJsons(next.getInterstitialSettings(), m22082b.getInterstitialSettings()));
                next.setRewardedVideoSettings(IronSourceUtils.mergeJsons(next.getRewardedVideoSettings(), m22082b.getRewardedVideoSettings()));
                next.setBannerSettings(IronSourceUtils.mergeJsons(next.getBannerSettings(), m22082b.getBannerSettings()));
                next.setNativeAdSettings(IronSourceUtils.mergeJsons(next.getNativeAdSettings(), m22082b.getNativeAdSettings()));
            }
        }
    }

    /* renamed from: a */
    public void m22080a(NetworkSettings networkSettings) {
        if (networkSettings != null) {
            this.f16294a.add(networkSettings);
        }
    }

    /* renamed from: a */
    public boolean m22081a(String str) {
        Iterator<NetworkSettings> it = this.f16294a.iterator();
        while (it.hasNext()) {
            if (it.next().getProviderName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public NetworkSettings m22082b(String str) {
        Iterator<NetworkSettings> it = this.f16294a.iterator();
        while (it.hasNext()) {
            NetworkSettings next = it.next();
            if (next.getProviderName().equals(str)) {
                return next;
            }
        }
        NetworkSettings networkSettings = new NetworkSettings(str);
        m22080a(networkSettings);
        return networkSettings;
    }

    /* renamed from: b */
    public ArrayList<NetworkSettings> m22083b() {
        return this.f16294a;
    }
}
