package com.mbridge.msdk.foundation.same.b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Directory.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private c f13659a;

    /* renamed from: b, reason: collision with root package name */
    private String f13660b;

    /* renamed from: c, reason: collision with root package name */
    private a f13661c;

    /* renamed from: d, reason: collision with root package name */
    private List<a> f13662d;

    public final c a() {
        return this.f13659a;
    }

    public final void a(c cVar) {
        this.f13659a = cVar;
    }

    public final String b() {
        return this.f13660b;
    }

    public final void a(String str) {
        this.f13660b = str;
    }

    public final a c() {
        return this.f13661c;
    }

    public final List<a> d() {
        return this.f13662d;
    }

    private void a(a aVar) {
        if (this.f13662d == null) {
            this.f13662d = new ArrayList();
        }
        aVar.f13661c = this;
        this.f13662d.add(aVar);
    }

    public final void a(c cVar, String str) {
        a aVar = new a();
        aVar.f13659a = cVar;
        aVar.f13660b = str;
        a(aVar);
    }

    public final void a(List<a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }
}
