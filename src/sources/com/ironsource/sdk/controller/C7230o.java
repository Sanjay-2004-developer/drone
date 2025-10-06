package com.ironsource.sdk.controller;

import android.text.TextUtils;
import com.ironsource.sdk.C7196b;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import p442q.InterfaceC8905a;

/* renamed from: com.ironsource.sdk.controller.o */
/* loaded from: classes3.dex */
public class C7230o {

    /* renamed from: a */
    private final Map<String, C7245c> f18179a = new LinkedHashMap();

    /* renamed from: b */
    private final Map<String, C7245c> f18180b = new LinkedHashMap();

    /* renamed from: c */
    private final Map<String, C7245c> f18181c = new LinkedHashMap();

    /* renamed from: a */
    private void m23416a(C7246d.e eVar, String str, C7245c c7245c) {
        Map<String, C7245c> m23417b;
        if (TextUtils.isEmpty(str) || c7245c == null || (m23417b = m23417b(eVar)) == null) {
            return;
        }
        m23417b.put(str, c7245c);
    }

    /* renamed from: b */
    private Map<String, C7245c> m23417b(C7246d.e eVar) {
        if (eVar.name().equalsIgnoreCase(C7246d.e.RewardedVideo.name())) {
            return this.f18179a;
        }
        if (eVar.name().equalsIgnoreCase(C7246d.e.Interstitial.name())) {
            return this.f18180b;
        }
        if (eVar.name().equalsIgnoreCase(C7246d.e.Banner.name())) {
            return this.f18181c;
        }
        return null;
    }

    /* renamed from: a */
    public C7245c m23418a(C7246d.e eVar, C7196b c7196b) {
        C7245c c7245c = new C7245c(c7196b);
        m23416a(eVar, c7196b.m23053d(), c7245c);
        return c7245c;
    }

    /* renamed from: a */
    public C7245c m23419a(C7246d.e eVar, String str) {
        Map<String, C7245c> m23417b;
        if (TextUtils.isEmpty(str) || (m23417b = m23417b(eVar)) == null) {
            return null;
        }
        return m23417b.get(str);
    }

    /* renamed from: a */
    public C7245c m23420a(C7246d.e eVar, String str, Map<String, String> map, InterfaceC8905a interfaceC8905a) {
        C7245c c7245c = new C7245c(str, str, map, interfaceC8905a);
        m23416a(eVar, str, c7245c);
        return c7245c;
    }

    /* renamed from: a */
    public Collection<C7245c> m23421a(C7246d.e eVar) {
        Map<String, C7245c> m23417b = m23417b(eVar);
        return m23417b != null ? m23417b.values() : new ArrayList();
    }

    /* renamed from: b */
    public void m23422b(C7246d.e eVar, String str) {
        Map<String, C7245c> m23417b;
        C7245c remove;
        if (TextUtils.isEmpty(str) || (m23417b = m23417b(eVar)) == null || (remove = m23417b.remove(str)) == null) {
            return;
        }
        remove.m23508a();
    }
}
