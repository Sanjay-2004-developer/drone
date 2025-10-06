package com.mbridge.msdk.video.dynview;

import android.view.View;
import com.mbridge.msdk.video.dynview.e.g;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MBUIController.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private static volatile b f16041b;

    /* renamed from: a, reason: collision with root package name */
    public Map<String, SoftReference<View>> f16042a = new HashMap();

    private b() {
    }

    public static b a() {
        b bVar;
        if (f16041b == null) {
            synchronized (b.class) {
                if (f16041b == null) {
                    f16041b = new b();
                }
                bVar = f16041b;
            }
            return bVar;
        }
        return f16041b;
    }

    public final void a(c cVar, g gVar) {
        new com.mbridge.msdk.video.dynview.h.a(cVar, gVar, new HashMap());
    }
}
