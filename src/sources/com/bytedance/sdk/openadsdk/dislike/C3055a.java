package com.bytedance.sdk.openadsdk.dislike;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import java.util.List;

/* compiled from: DislikeDispatcher.java */
/* renamed from: com.bytedance.sdk.openadsdk.dislike.a */
/* loaded from: classes2.dex */
public class C3055a {

    /* renamed from: a */
    private static volatile C3055a f12496a;

    /* renamed from: b */
    private final InterfaceC2986p<C2686a> f12497b = C2985o.m16726c();

    private C3055a() {
    }

    /* renamed from: a */
    public static C3055a m17648a() {
        if (f12496a == null) {
            synchronized (C3055a.class) {
                if (f12496a == null) {
                    f12496a = new C3055a();
                }
            }
        }
        return f12496a;
    }

    /* renamed from: a */
    public void m17649a(String str, List<FilterWord> list) {
        m17650a(str, list, null, null);
    }

    /* renamed from: a */
    public void m17650a(String str, List<FilterWord> list, String str2, String str3) {
        this.f12497b.mo16736a(str, list, str2, str3);
    }
}
