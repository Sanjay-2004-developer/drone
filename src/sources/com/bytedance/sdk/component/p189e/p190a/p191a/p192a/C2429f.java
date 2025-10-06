package com.bytedance.sdk.component.p189e.p190a.p191a.p192a;

import android.text.TextUtils;
import android.util.Base64;

/* compiled from: ParamEncode.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.f */
/* loaded from: classes2.dex */
public class C2429f {
    /* renamed from: a */
    public static String m12841a(String str) {
        return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(str.getBytes(), 10);
    }

    /* renamed from: b */
    public static String m12842b(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(Base64.decode(str, 10));
    }
}
