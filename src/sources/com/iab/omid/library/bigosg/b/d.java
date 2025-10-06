package com.iab.omid.library.bigosg.b;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final j f8195a;

    /* renamed from: b, reason: collision with root package name */
    final WebView f8196b;

    /* renamed from: c, reason: collision with root package name */
    public final List<k> f8197c;

    /* renamed from: d, reason: collision with root package name */
    public final Map<String, k> f8198d;

    /* renamed from: e, reason: collision with root package name */
    final String f8199e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8200f;

    /* renamed from: g, reason: collision with root package name */
    public final String f8201g;

    /* renamed from: h, reason: collision with root package name */
    public final e f8202h;

    public d(j jVar, WebView webView, String str, List<k> list, String str2, e eVar) {
        ArrayList arrayList = new ArrayList();
        this.f8197c = arrayList;
        this.f8198d = new HashMap();
        this.f8195a = jVar;
        this.f8196b = webView;
        this.f8199e = str;
        this.f8202h = eVar;
        if (list != null) {
            arrayList.addAll(list);
            for (k kVar : list) {
                this.f8198d.put(UUID.randomUUID().toString(), kVar);
            }
        }
        this.f8201g = null;
        this.f8200f = str2;
    }
}
