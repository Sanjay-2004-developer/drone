package com.bytedance.sdk.component.a;

import android.net.Uri;
import com.bytedance.sdk.component.a.k;
import com.bytedance.sdk.component.a.v;
import com.bytedance.sdk.component.a.w;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: PermissionChecker.java */
/* loaded from: classes2.dex */
class u {

    /* renamed from: a, reason: collision with root package name */
    private final Set<String> f2346a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<String> f2347b;

    /* renamed from: c, reason: collision with root package name */
    private final w f2348c = r.f2334a;

    /* renamed from: d, reason: collision with root package name */
    private final v f2349d;

    /* renamed from: e, reason: collision with root package name */
    private k.b f2350e;

    u(v vVar, Set<String> set, Set<String> set2) {
        this.f2349d = vVar;
        if (set == null || set.isEmpty()) {
            this.f2346a = new LinkedHashSet();
        } else {
            this.f2346a = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.f2347b = new LinkedHashSet();
        } else {
            this.f2347b = new LinkedHashSet(set2);
        }
    }

    final synchronized x a(boolean z, String str, b bVar) throws v.a {
        x b2;
        k.b bVar2;
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        if (host == null) {
            return null;
        }
        x xVar = this.f2347b.contains(bVar.a()) ? x.PUBLIC : null;
        for (String str2 : this.f2346a) {
            if (!parse.getHost().equals(str2)) {
                if (host.endsWith("." + str2)) {
                }
            }
            xVar = x.PRIVATE;
        }
        if (xVar == null && (bVar2 = this.f2350e) != null && bVar2.a(str)) {
            if (this.f2350e.a(str, bVar.a())) {
                return null;
            }
            xVar = x.PRIVATE;
        }
        if (z) {
            b2 = a(str, bVar);
        } else {
            b2 = b(str, bVar);
        }
        return b2 != null ? b2 : xVar;
    }

    final synchronized x a(String str, b bVar) throws v.a {
        return a(str, bVar, true);
    }

    final synchronized x b(String str, b bVar) {
        return a(str, bVar, false);
    }

    void a(k.b bVar) {
        this.f2350e = bVar;
    }

    void a(w.a aVar) {
        w wVar = this.f2348c;
        if (wVar != null) {
            wVar.a(aVar);
        }
    }

    void b(w.a aVar) {
        w wVar = this.f2348c;
        if (wVar != null) {
            wVar.b(aVar);
        }
    }

    private x a(String str, b bVar, boolean z) {
        v vVar;
        if (!z || (vVar = this.f2349d) == null) {
            return null;
        }
        v.c a2 = vVar.a(str, this.f2346a);
        if (a2.f2364c.contains(bVar.a())) {
            return null;
        }
        if (a2.f2363b.contains(bVar.a())) {
            return x.PRIVATE;
        }
        if (a2.f2362a.compareTo(bVar.b()) < 0) {
            return null;
        }
        return a2.f2362a;
    }
}
