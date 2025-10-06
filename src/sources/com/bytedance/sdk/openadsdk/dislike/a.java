package com.bytedance.sdk.openadsdk.dislike;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import java.util.List;

/* compiled from: DislikeDispatcher.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f7217a;

    /* renamed from: b, reason: collision with root package name */
    private final p<com.bytedance.sdk.openadsdk.b.a> f7218b = o.c();

    private a() {
    }

    public static a a() {
        if (f7217a == null) {
            synchronized (a.class) {
                if (f7217a == null) {
                    f7217a = new a();
                }
            }
        }
        return f7217a;
    }

    public void a(String str, List<FilterWord> list) {
        a(str, list, null, null);
    }

    public void a(String str, List<FilterWord> list, String str2, String str3) {
        this.f7218b.a(str, list, str2, str3);
    }
}
