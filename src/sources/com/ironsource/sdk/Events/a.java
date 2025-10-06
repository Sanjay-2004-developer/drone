package com.ironsource.sdk.Events;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f10840a = new HashMap<>();

    public a a(String str, Object obj) {
        if (obj != null) {
            this.f10840a.put(str, SDKUtils.encodeString(obj.toString()));
        }
        return this;
    }

    public HashMap<String, Object> a() {
        return this.f10840a;
    }
}
