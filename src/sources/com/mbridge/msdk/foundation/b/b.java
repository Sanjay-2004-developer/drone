package com.mbridge.msdk.foundation.b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.u;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CandidateEntity.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private String f13290a;

    /* renamed from: b, reason: collision with root package name */
    private String f13291b;

    /* renamed from: c, reason: collision with root package name */
    private String f13292c;

    /* renamed from: d, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f13293d;

    /* renamed from: e, reason: collision with root package name */
    private long f13294e;

    /* renamed from: f, reason: collision with root package name */
    private double f13295f;

    /* renamed from: g, reason: collision with root package name */
    private int f13296g;

    /* renamed from: h, reason: collision with root package name */
    private int f13297h;

    /* renamed from: i, reason: collision with root package name */
    private long f13298i;

    public final long a() {
        return this.f13298i;
    }

    public final void a(long j2) {
        this.f13298i = j2;
    }

    public final String b() {
        return this.f13290a;
    }

    public final void a(String str) {
        this.f13290a = str;
    }

    public final String c() {
        return this.f13291b;
    }

    public final void b(String str) {
        this.f13291b = str;
    }

    public final String d() {
        return this.f13292c;
    }

    public final void c(String str) {
        this.f13292c = str;
    }

    public final CopyOnWriteArrayList<CampaignEx> e() {
        return this.f13293d;
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f13293d = copyOnWriteArrayList;
    }

    public final long f() {
        return this.f13294e;
    }

    public final void b(long j2) {
        this.f13294e = j2;
    }

    public final double g() {
        return this.f13295f;
    }

    public final void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String b2 = u.b(str);
        if (TextUtils.isEmpty(b2)) {
            return;
        }
        try {
            double parseDouble = Double.parseDouble(b2);
            if (parseDouble <= 0.0d) {
                return;
            }
            this.f13295f = parseDouble;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final int h() {
        return this.f13296g;
    }

    public final void a(int i2) {
        this.f13296g = i2;
    }

    public final int i() {
        return this.f13297h;
    }

    public final void b(int i2) {
        this.f13297h = i2;
    }
}
