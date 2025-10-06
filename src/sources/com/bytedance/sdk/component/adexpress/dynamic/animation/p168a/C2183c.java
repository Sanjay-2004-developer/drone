package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;

/* compiled from: AnimatorFactory.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.c */
/* loaded from: classes2.dex */
public class C2183c {

    /* renamed from: a */
    private static volatile C2183c f7140a;

    private C2183c() {
    }

    /* renamed from: a */
    public static C2183c m11636a() {
        if (f7140a == null) {
            synchronized (C2183c.class) {
                if (f7140a == null) {
                    f7140a = new C2183c();
                }
            }
        }
        return f7140a;
    }

    /* renamed from: a */
    public AbstractC2184d m11637a(View view, C2199a c2199a) {
        if (c2199a == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(c2199a.m11676i())) {
            return new C2190j(view, c2199a);
        }
        if ("translate".equals(c2199a.m11676i())) {
            return new C2194n(view, c2199a);
        }
        if ("ripple".equals(c2199a.m11676i())) {
            return new C2187g(view, c2199a);
        }
        if ("marquee".equals(c2199a.m11676i())) {
            return new C2186f(view, c2199a);
        }
        if ("waggle".equals(c2199a.m11676i())) {
            return new C2195o(view, c2199a);
        }
        if ("shine".equals(c2199a.m11676i())) {
            return new C2191k(view, c2199a);
        }
        if ("swing".equals(c2199a.m11676i())) {
            return new C2193m(view, c2199a);
        }
        if ("fade".equals(c2199a.m11676i())) {
            return new C2181a(view, c2199a);
        }
        if ("rubIn".equals(c2199a.m11676i())) {
            return new C2189i(view, c2199a);
        }
        if ("rotate".equals(c2199a.m11676i())) {
            return new C2188h(view, c2199a);
        }
        if ("cutIn".equals(c2199a.m11676i())) {
            return new C2185e(view, c2199a);
        }
        if ("stretch".equals(c2199a.m11676i())) {
            return new C2192l(view, c2199a);
        }
        return null;
    }
}
