package com.ironsource.sdk.Events;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;

/* renamed from: com.ironsource.sdk.Events.a */
/* loaded from: classes3.dex */
public class C7172a {

    /* renamed from: a */
    private HashMap<String, Object> f17156a = new HashMap<>();

    /* renamed from: a */
    public C7172a m22876a(String str, Object obj) {
        if (obj != null) {
            this.f17156a.put(str, SDKUtils.encodeString(obj.toString()));
        }
        return this;
    }

    /* renamed from: a */
    public HashMap<String, Object> m22877a() {
        return this.f17156a;
    }
}
