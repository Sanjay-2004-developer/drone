package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes2.dex */
public class PAGRequest {

    /* renamed from: a */
    private String f9236a;

    /* renamed from: b */
    private Map<String, Object> f9237b;

    /* renamed from: c */
    private Bundle f9238c = null;

    public String getAdString() {
        return this.f9236a;
    }

    public void setAdString(String str) {
        this.f9236a = str;
    }

    public Map<String, Object> getExtraInfo() {
        return this.f9237b;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.f9237b = map;
    }

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.f9238c == null) {
            this.f9238c = new Bundle();
        }
        this.f9238c.putBundle(cls.getName(), bundle);
    }

    public Bundle getNetworkExtrasBundle() {
        return this.f9238c;
    }
}
