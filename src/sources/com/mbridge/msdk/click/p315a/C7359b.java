package com.mbridge.msdk.click.p315a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* compiled from: RetryUrlRecordData.java */
/* renamed from: com.mbridge.msdk.click.a.b */
/* loaded from: classes3.dex */
public final class C7359b {

    /* renamed from: a */
    public static int f19168a = 0;

    /* renamed from: b */
    public static int f19169b = 1;

    /* renamed from: c */
    private String f19170c;

    /* renamed from: d */
    private int f19171d;

    /* renamed from: e */
    private HashSet<String> f19172e = new HashSet<>();

    /* renamed from: f */
    private long f19173f = System.currentTimeMillis();

    /* renamed from: g */
    private CampaignEx f19174g;

    /* renamed from: h */
    private String f19175h;

    /* renamed from: i */
    private int f19176i;

    /* renamed from: j */
    private boolean f19177j;

    /* renamed from: k */
    private boolean f19178k;

    /* renamed from: l */
    private int f19179l;

    /* renamed from: a */
    public final boolean m24510a() {
        return this.f19177j;
    }

    /* renamed from: a */
    public final void m24509a(boolean z) {
        this.f19177j = z;
    }

    /* renamed from: b */
    public final boolean m24514b() {
        return this.f19178k;
    }

    /* renamed from: b */
    public final void m24513b(boolean z) {
        this.f19178k = z;
    }

    /* renamed from: c */
    public final int m24515c() {
        return this.f19179l;
    }

    /* renamed from: a */
    public final void m24506a(int i2) {
        this.f19179l = i2;
    }

    /* renamed from: d */
    public final int m24516d() {
        return this.f19176i;
    }

    /* renamed from: b */
    public final void m24511b(int i2) {
        this.f19176i = i2;
    }

    public C7359b(String str, String str2) {
        this.f19170c = str;
        m24512b(str2);
    }

    /* renamed from: e */
    public final String m24517e() {
        return this.f19175h;
    }

    /* renamed from: a */
    public final void m24508a(String str) {
        this.f19175h = str;
    }

    /* renamed from: f */
    public final CampaignEx m24518f() {
        return this.f19174g;
    }

    /* renamed from: a */
    public final void m24507a(CampaignEx campaignEx) {
        this.f19174g = campaignEx;
    }

    /* renamed from: g */
    public final String m24519g() {
        return this.f19170c;
    }

    /* renamed from: h */
    public final int m24520h() {
        return this.f19171d;
    }

    /* renamed from: i */
    public final HashSet<String> m24521i() {
        return this.f19172e;
    }

    /* renamed from: b */
    public final void m24512b(String str) {
        this.f19171d++;
        this.f19172e.add(str);
    }

    /* renamed from: j */
    public final long m24522j() {
        return this.f19173f;
    }
}
