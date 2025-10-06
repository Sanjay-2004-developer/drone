package com.mbridge.msdk.foundation.same.p340b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Directory.java */
/* renamed from: com.mbridge.msdk.foundation.same.b.a */
/* loaded from: classes3.dex */
public final class C7610a {

    /* renamed from: a */
    private EnumC7612c f20522a;

    /* renamed from: b */
    private String f20523b;

    /* renamed from: c */
    private C7610a f20524c;

    /* renamed from: d */
    private List<C7610a> f20525d;

    /* renamed from: a */
    public final EnumC7612c m25672a() {
        return this.f20522a;
    }

    /* renamed from: a */
    public final void m25673a(EnumC7612c enumC7612c) {
        this.f20522a = enumC7612c;
    }

    /* renamed from: b */
    public final String m25677b() {
        return this.f20523b;
    }

    /* renamed from: a */
    public final void m25675a(String str) {
        this.f20523b = str;
    }

    /* renamed from: c */
    public final C7610a m25678c() {
        return this.f20524c;
    }

    /* renamed from: d */
    public final List<C7610a> m25679d() {
        return this.f20525d;
    }

    /* renamed from: a */
    private void m25671a(C7610a c7610a) {
        if (this.f20525d == null) {
            this.f20525d = new ArrayList();
        }
        c7610a.f20524c = this;
        this.f20525d.add(c7610a);
    }

    /* renamed from: a */
    public final void m25674a(EnumC7612c enumC7612c, String str) {
        C7610a c7610a = new C7610a();
        c7610a.f20522a = enumC7612c;
        c7610a.f20523b = str;
        m25671a(c7610a);
    }

    /* renamed from: a */
    public final void m25676a(List<C7610a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<C7610a> it = list.iterator();
        while (it.hasNext()) {
            m25671a(it.next());
        }
    }
}
