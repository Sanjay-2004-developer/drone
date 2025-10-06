package com.bytedance.sdk.component.p159a;

import android.net.Uri;
import com.bytedance.sdk.component.p159a.C2129v;
import com.bytedance.sdk.component.p159a.C2130w;
import com.bytedance.sdk.component.p159a.InterfaceC2118k;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: PermissionChecker.java */
/* renamed from: com.bytedance.sdk.component.a.u */
/* loaded from: classes2.dex */
class C2128u {

    /* renamed from: a */
    private final Set<String> f6880a;

    /* renamed from: b */
    private final Set<String> f6881b;

    /* renamed from: c */
    private final C2130w f6882c = C2125r.f6868a;

    /* renamed from: d */
    private final C2129v f6883d;

    /* renamed from: e */
    private InterfaceC2118k.b f6884e;

    C2128u(C2129v c2129v, Set<String> set, Set<String> set2) {
        this.f6883d = c2129v;
        if (set == null || set.isEmpty()) {
            this.f6880a = new LinkedHashSet();
        } else {
            this.f6880a = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.f6881b = new LinkedHashSet();
        } else {
            this.f6881b = new LinkedHashSet(set2);
        }
    }

    /* renamed from: a */
    final synchronized EnumC2131x m11180a(boolean z, String str, AbstractC2109b abstractC2109b) throws C2129v.a {
        EnumC2131x m11183b;
        InterfaceC2118k.b bVar;
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        if (host == null) {
            return null;
        }
        EnumC2131x enumC2131x = this.f6881b.contains(abstractC2109b.mo11092a()) ? EnumC2131x.PUBLIC : null;
        for (String str2 : this.f6880a) {
            if (!parse.getHost().equals(str2)) {
                if (host.endsWith("." + str2)) {
                }
            }
            enumC2131x = EnumC2131x.PRIVATE;
        }
        if (enumC2131x == null && (bVar = this.f6884e) != null && bVar.m11142a(str)) {
            if (this.f6884e.m11143a(str, abstractC2109b.mo11092a())) {
                return null;
            }
            enumC2131x = EnumC2131x.PRIVATE;
        }
        if (z) {
            m11183b = m11179a(str, abstractC2109b);
        } else {
            m11183b = m11183b(str, abstractC2109b);
        }
        return m11183b != null ? m11183b : enumC2131x;
    }

    /* renamed from: a */
    final synchronized EnumC2131x m11179a(String str, AbstractC2109b abstractC2109b) throws C2129v.a {
        return m11178a(str, abstractC2109b, true);
    }

    /* renamed from: b */
    final synchronized EnumC2131x m11183b(String str, AbstractC2109b abstractC2109b) {
        return m11178a(str, abstractC2109b, false);
    }

    /* renamed from: a */
    void m11181a(InterfaceC2118k.b bVar) {
        this.f6884e = bVar;
    }

    /* renamed from: a */
    void m11182a(C2130w.a aVar) {
        C2130w c2130w = this.f6882c;
        if (c2130w != null) {
            c2130w.m11195a(aVar);
        }
    }

    /* renamed from: b */
    void m11184b(C2130w.a aVar) {
        C2130w c2130w = this.f6882c;
        if (c2130w != null) {
            c2130w.m11196b(aVar);
        }
    }

    /* renamed from: a */
    private EnumC2131x m11178a(String str, AbstractC2109b abstractC2109b, boolean z) {
        C2129v c2129v;
        if (!z || (c2129v = this.f6883d) == null) {
            return null;
        }
        C2129v.c m11191a = c2129v.m11191a(str, this.f6880a);
        if (m11191a.f6898c.contains(abstractC2109b.mo11092a())) {
            return null;
        }
        if (m11191a.f6897b.contains(abstractC2109b.mo11092a())) {
            return EnumC2131x.PRIVATE;
        }
        if (m11191a.f6896a.compareTo(abstractC2109b.m11094b()) < 0) {
            return null;
        }
        return m11191a.f6896a;
    }
}
