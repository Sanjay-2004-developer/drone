package com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b;

import android.content.Context;
import android.os.Build;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p125e.InterfaceC1931a;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: VideoFileManager.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.a.b.c */
/* loaded from: classes.dex */
public class C1880c {

    /* renamed from: a */
    public static final ConcurrentHashMap<String, C1879b> f5856a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static synchronized void m10169a(Context context, C1927c c1927c, InterfaceC1931a.a aVar) {
        synchronized (C1880c.class) {
            if (c1927c == null) {
                C1935c.m10694b(" url、dir and hash is must property   in VideoInfoModel");
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                ConcurrentHashMap<String, C1879b> concurrentHashMap = f5856a;
                C1879b c1879b = concurrentHashMap.get(c1927c.m10606n());
                if (c1879b == null) {
                    c1879b = new C1879b(context, c1927c);
                    concurrentHashMap.put(c1927c.m10606n(), c1879b);
                    C1935c.m10697b("VideoFileManager", "preloadVideo:  cache size = ", Integer.valueOf(c1927c.m10587c()), c1927c.m10606n());
                }
                c1879b.m10167a(aVar);
            }
            C1935c.m10697b("VideoFileManager", "preloadVideo:  cache size = ", Integer.valueOf(c1927c.m10587c()), c1927c.m10606n());
        }
    }

    /* renamed from: a */
    public static synchronized void m10170a(C1927c c1927c) {
        synchronized (C1880c.class) {
            if (Build.VERSION.SDK_INT >= 23) {
                C1879b remove = f5856a.remove(c1927c.m10606n());
                if (remove != null) {
                    remove.m10168a(true);
                }
                C1935c.m10697b("VideoFileManager", "removePreload:  cache size = ", Integer.valueOf(c1927c.m10587c()), c1927c.m10606n());
            }
        }
    }
}
