package com.mbridge.msdk.click.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* compiled from: RetryUrlRecordData.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static int f12411a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f12412b = 1;

    /* renamed from: c, reason: collision with root package name */
    private String f12413c;

    /* renamed from: d, reason: collision with root package name */
    private int f12414d;

    /* renamed from: e, reason: collision with root package name */
    private HashSet<String> f12415e = new HashSet<>();

    /* renamed from: f, reason: collision with root package name */
    private long f12416f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    private CampaignEx f12417g;

    /* renamed from: h, reason: collision with root package name */
    private String f12418h;

    /* renamed from: i, reason: collision with root package name */
    private int f12419i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12420j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f12421k;

    /* renamed from: l, reason: collision with root package name */
    private int f12422l;

    public final boolean a() {
        return this.f12420j;
    }

    public final void a(boolean z) {
        this.f12420j = z;
    }

    public final boolean b() {
        return this.f12421k;
    }

    public final void b(boolean z) {
        this.f12421k = z;
    }

    public final int c() {
        return this.f12422l;
    }

    public final void a(int i2) {
        this.f12422l = i2;
    }

    public final int d() {
        return this.f12419i;
    }

    public final void b(int i2) {
        this.f12419i = i2;
    }

    public b(String str, String str2) {
        this.f12413c = str;
        b(str2);
    }

    public final String e() {
        return this.f12418h;
    }

    public final void a(String str) {
        this.f12418h = str;
    }

    public final CampaignEx f() {
        return this.f12417g;
    }

    public final void a(CampaignEx campaignEx) {
        this.f12417g = campaignEx;
    }

    public final String g() {
        return this.f12413c;
    }

    public final int h() {
        return this.f12414d;
    }

    public final HashSet<String> i() {
        return this.f12415e;
    }

    public final void b(String str) {
        this.f12414d++;
        this.f12415e.add(str);
    }

    public final long j() {
        return this.f12416f;
    }
}
