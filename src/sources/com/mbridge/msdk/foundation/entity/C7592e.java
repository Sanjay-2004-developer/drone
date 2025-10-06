package com.mbridge.msdk.foundation.entity;

import java.util.Map;

/* compiled from: DescExceptionData.java */
/* renamed from: com.mbridge.msdk.foundation.entity.e */
/* loaded from: classes3.dex */
public final class C7592e {

    /* renamed from: a */
    private String f20365a;

    /* renamed from: b */
    private int f20366b;

    /* renamed from: c */
    private String f20367c;

    /* renamed from: d */
    private int f20368d;

    /* renamed from: e */
    private int f20369e = -1;

    /* renamed from: f */
    private String f20370f;

    /* renamed from: g */
    private Map<String, String> f20371g;

    /* renamed from: a */
    public final int m25463a() {
        return this.f20369e;
    }

    /* renamed from: a */
    public final void m25464a(int i2) {
        this.f20369e = i2;
    }

    /* renamed from: b */
    public final String m25466b() {
        return this.f20370f;
    }

    /* renamed from: a */
    public final void m25465a(String str) {
        this.f20370f = str;
    }

    public C7592e(int i2, String str, Map<String, String> map) {
        this.f20366b = i2;
        this.f20367c = str;
        this.f20371g = map;
        m25462g();
    }

    public C7592e(int i2, String str, boolean z) {
        this.f20366b = 0;
        if (z) {
            if (i2 == 200) {
                this.f20366b = 4;
            } else if (i2 == 201) {
                this.f20366b = 7;
            } else if (i2 == 203) {
                this.f20366b = 6;
            } else if (i2 == 205) {
                this.f20366b = 5;
            }
        }
        this.f20367c = str;
        m25462g();
    }

    /* renamed from: g */
    private void m25462g() {
        try {
            switch (this.f20366b) {
                case 0:
                    this.f20365a = "v3 params invalid";
                    break;
                case 1:
                    this.f20365a = "v3 request error";
                    break;
                case 2:
                    this.f20365a = "v3 time out";
                    break;
                case 3:
                    this.f20365a = "v3 response error";
                    break;
                case 4:
                    this.f20365a = "video download error";
                    break;
                case 5:
                    this.f20365a = "big template download error";
                    break;
                case 6:
                    this.f20365a = "template download error";
                    break;
                case 7:
                    this.f20365a = "endcard template download error";
                    break;
                case 8:
                    this.f20365a = "big template render error";
                    break;
                case 9:
                    this.f20365a = "template render error";
                    break;
                case 10:
                    this.f20365a = " load time out error";
                    break;
                case 11:
                    this.f20365a = " no fill";
                    break;
                case 15:
                    this.f20365a = " isready false error";
                    break;
                case 16:
                    this.f20365a = "current unit is loading";
                    break;
                case 17:
                    this.f20365a = "adn no offer fill";
                    break;
                case 18:
                    this.f20365a = "app already install";
                    break;
                case 19:
                    this.f20365a = "ad over cap ";
                    break;
                case 20:
                    this.f20365a = "load exception";
                    break;
                case 21:
                    this.f20365a = "candidate failed";
                    break;
            }
        } catch (Exception unused) {
            this.f20365a = " unknown error";
        }
    }

    public C7592e(int i2, String str) {
        this.f20366b = i2;
        this.f20367c = str;
        m25462g();
    }

    /* renamed from: c */
    public final int m25469c() {
        return this.f20366b;
    }

    /* renamed from: b */
    public final void m25467b(int i2) {
        this.f20366b = i2;
    }

    /* renamed from: d */
    public final String m25471d() {
        return this.f20367c;
    }

    /* renamed from: b */
    public final void m25468b(String str) {
        this.f20367c = str;
    }

    /* renamed from: e */
    public final int m25472e() {
        return this.f20368d;
    }

    /* renamed from: c */
    public final void m25470c(int i2) {
        this.f20368d = i2;
    }

    /* renamed from: f */
    public final Map<String, String> m25473f() {
        return this.f20371g;
    }
}
