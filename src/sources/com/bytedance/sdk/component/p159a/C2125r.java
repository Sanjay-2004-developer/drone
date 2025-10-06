package com.bytedance.sdk.component.p159a;

import android.webkit.WebView;
import com.bytedance.sdk.component.p159a.AbstractC2111d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JsBridge2.java */
/* renamed from: com.bytedance.sdk.component.a.r */
/* loaded from: classes2.dex */
public class C2125r {

    /* renamed from: a */
    static C2130w f6868a;

    /* renamed from: b */
    private final AbstractC2108a f6869b;

    /* renamed from: c */
    private final WebView f6870c;

    /* renamed from: d */
    private final C2117j f6871d;

    /* renamed from: e */
    private final List<InterfaceC2121n> f6872e;

    /* renamed from: f */
    private InterfaceC2122o f6873f;

    /* renamed from: g */
    private volatile boolean f6874g;

    /* renamed from: a */
    public static C2117j m11171a(WebView webView) {
        return new C2117j(webView);
    }

    /* renamed from: a */
    public C2125r m11174a(String str, AbstractC2112e<?, ?> abstractC2112e) {
        return m11176a(str, (String) null, abstractC2112e);
    }

    /* renamed from: a */
    public C2125r m11176a(String str, String str2, AbstractC2112e<?, ?> abstractC2112e) {
        m11172b();
        this.f6869b.f6804g.m11118a(str, abstractC2112e);
        InterfaceC2122o interfaceC2122o = this.f6873f;
        if (interfaceC2122o != null) {
            interfaceC2122o.m11149a(str);
        }
        return this;
    }

    /* renamed from: a */
    public C2125r m11173a(String str, AbstractC2111d.b bVar) {
        return m11175a(str, (String) null, bVar);
    }

    /* renamed from: a */
    public C2125r m11175a(String str, String str2, AbstractC2111d.b bVar) {
        m11172b();
        this.f6869b.f6804g.m11117a(str, bVar);
        InterfaceC2122o interfaceC2122o = this.f6873f;
        if (interfaceC2122o != null) {
            interfaceC2122o.m11149a(str);
        }
        return this;
    }

    /* renamed from: a */
    public void m11177a() {
        if (this.f6874g) {
            return;
        }
        this.f6869b.mo11089b();
        this.f6874g = true;
        for (InterfaceC2121n interfaceC2121n : this.f6872e) {
            if (interfaceC2121n != null) {
                interfaceC2121n.m11148a();
            }
        }
    }

    C2125r(C2117j c2117j) {
        C2130w c2130w;
        ArrayList arrayList = new ArrayList();
        this.f6872e = arrayList;
        this.f6874g = false;
        this.f6871d = c2117j;
        C2129v m11194a = (!c2117j.f6843h || (c2130w = f6868a) == null) ? null : c2130w.m11194a(c2117j.f6846k);
        if (c2117j.f6836a != null) {
            if (c2117j.f6837b == null) {
                this.f6869b = new C2133z();
            } else {
                this.f6869b = c2117j.f6837b;
            }
        } else {
            this.f6869b = c2117j.f6837b;
        }
        this.f6869b.m11085a(c2117j, m11194a);
        this.f6870c = c2117j.f6836a;
        arrayList.add(c2117j.f6845j);
        C2116i.m11126a(c2117j.f6841f);
        C2132y.m11201a(c2117j.f6842g);
    }

    /* renamed from: b */
    private void m11172b() {
        if (this.f6874g) {
            C2116i.m11123a(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }
}
