package com.bytedance.sdk.component.p179d.p182c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.p179d.InterfaceC2359c;
import com.bytedance.sdk.component.p179d.InterfaceC2403j;
import com.bytedance.sdk.component.p179d.InterfaceC2406m;
import com.bytedance.sdk.component.p179d.InterfaceC2407n;
import com.bytedance.sdk.component.p179d.InterfaceC2411r;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2378c;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: ImageLoader.java */
/* renamed from: com.bytedance.sdk.component.d.c.b */
/* loaded from: classes2.dex */
public class C2373b implements InterfaceC2407n {

    /* renamed from: a */
    private volatile C2381f f8124a;

    private C2373b() {
    }

    /* renamed from: a */
    public static InterfaceC2407n m12588a(Context context, InterfaceC2406m interfaceC2406m) {
        C2373b c2373b = new C2373b();
        c2373b.m12589b(context, interfaceC2406m);
        return c2373b;
    }

    /* renamed from: b */
    private void m12589b(Context context, InterfaceC2406m interfaceC2406m) {
        if (this.f8124a != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (interfaceC2406m == null) {
            interfaceC2406m = C2380e.m12695a(context);
        }
        this.f8124a = new C2381f(context, interfaceC2406m);
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2407n
    /* renamed from: a */
    public InterfaceC2403j mo12590a(String str) {
        return new C2375c.b(this.f8124a).m12681c(str);
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2407n
    /* renamed from: a */
    public InputStream mo12591a(String str, String str2) {
        if (this.f8124a != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = C2378c.m12683a(str);
            }
            Collection<InterfaceC2411r> m12728b = this.f8124a.m12728b();
            if (m12728b != null) {
                Iterator<InterfaceC2411r> it = m12728b.iterator();
                while (it.hasNext()) {
                    byte[] a2 = it.next().mo12481a(str2);
                    if (a2 != null) {
                        return new ByteArrayInputStream(a2);
                    }
                }
            }
            Collection<InterfaceC2359c> m12730c = this.f8124a.m12730c();
            if (m12730c != null) {
                Iterator<InterfaceC2359c> it2 = m12730c.iterator();
                while (it2.hasNext()) {
                    InputStream mo12511a = it2.next().mo12511a(str2);
                    if (mo12511a != null) {
                        return mo12511a;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p179d.InterfaceC2407n
    /* renamed from: a */
    public boolean mo12592a(String str, String str2, String str3) {
        if (this.f8124a == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = C2378c.m12683a(str);
        }
        InterfaceC2359c m12724a = this.f8124a.m12724a(str3);
        if (m12724a != null) {
            return m12724a.mo12483b(str2);
        }
        return false;
    }
}
