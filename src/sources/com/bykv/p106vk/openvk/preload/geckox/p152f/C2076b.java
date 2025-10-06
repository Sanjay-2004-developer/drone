package com.bykv.p106vk.openvk.preload.geckox.p152f;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: VersionedResLoader.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.f.b */
/* loaded from: classes.dex */
public final class C2076b {

    /* renamed from: a */
    public final Map<String, C2072a> f6688a = new HashMap();

    /* renamed from: b */
    public AtomicBoolean f6689b = new AtomicBoolean(false);

    /* renamed from: c */
    public String f6690c;

    /* renamed from: d */
    private String f6691d;

    public C2076b(Context context, String str, File file) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        this.f6691d = str;
        if (file == null) {
            this.f6690c = new File(context.getFilesDir(), "gecko_offline_res_x" + File.separator + str).getAbsolutePath();
            return;
        }
        this.f6690c = new File(file, str).getAbsolutePath();
    }

    /* renamed from: a */
    public final C2072a m11009a(String str) {
        C2072a c2072a;
        int indexOf = str.indexOf("/");
        if (indexOf == -1) {
            new RuntimeException("channel：".concat(String.valueOf(str)));
        }
        String substring = str.substring(0, indexOf);
        synchronized (this.f6688a) {
            c2072a = this.f6688a.get(substring);
            if (c2072a == null) {
                c2072a = new C2072a(this.f6690c, substring);
                this.f6688a.put(substring, c2072a);
            }
        }
        return c2072a;
    }

    /* renamed from: a */
    public final Map<String, Long> m11010a() {
        HashMap hashMap = new HashMap();
        synchronized (this.f6688a) {
            Collection<C2072a> values = this.f6688a.values();
            if (values == null) {
                return hashMap;
            }
            for (C2072a c2072a : values) {
                hashMap.put(c2072a.f6682b, c2072a.f6684d);
            }
            return hashMap;
        }
    }
}
