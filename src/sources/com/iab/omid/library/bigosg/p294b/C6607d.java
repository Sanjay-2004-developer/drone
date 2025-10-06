package com.iab.omid.library.bigosg.p294b;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.iab.omid.library.bigosg.b.d */
/* loaded from: classes3.dex */
public final class C6607d {

    /* renamed from: a */
    public final C6613j f13887a;

    /* renamed from: b */
    final WebView f13888b;

    /* renamed from: c */
    public final List<C6614k> f13889c;

    /* renamed from: d */
    public final Map<String, C6614k> f13890d;

    /* renamed from: e */
    final String f13891e;

    /* renamed from: f */
    public final String f13892f;

    /* renamed from: g */
    public final String f13893g;

    /* renamed from: h */
    public final EnumC6608e f13894h;

    public C6607d(C6613j c6613j, WebView webView, String str, List<C6614k> list, String str2, EnumC6608e enumC6608e) {
        ArrayList arrayList = new ArrayList();
        this.f13889c = arrayList;
        this.f13890d = new HashMap();
        this.f13887a = c6613j;
        this.f13888b = webView;
        this.f13891e = str;
        this.f13894h = enumC6608e;
        if (list != null) {
            arrayList.addAll(list);
            for (C6614k c6614k : list) {
                this.f13890d.put(UUID.randomUUID().toString(), c6614k);
            }
        }
        this.f13893g = null;
        this.f13892f = str2;
    }
}
