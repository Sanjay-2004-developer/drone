package com.mbridge.msdk.foundation.p334b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7746u;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CandidateEntity.java */
/* renamed from: com.mbridge.msdk.foundation.b.b */
/* loaded from: classes3.dex */
public final class C7527b {

    /* renamed from: a */
    private String f20099a;

    /* renamed from: b */
    private String f20100b;

    /* renamed from: c */
    private String f20101c;

    /* renamed from: d */
    private CopyOnWriteArrayList<CampaignEx> f20102d;

    /* renamed from: e */
    private long f20103e;

    /* renamed from: f */
    private double f20104f;

    /* renamed from: g */
    private int f20105g;

    /* renamed from: h */
    private int f20106h;

    /* renamed from: i */
    private long f20107i;

    /* renamed from: a */
    public final long m25095a() {
        return this.f20107i;
    }

    /* renamed from: a */
    public final void m25097a(long j2) {
        this.f20107i = j2;
    }

    /* renamed from: b */
    public final String m25100b() {
        return this.f20099a;
    }

    /* renamed from: a */
    public final void m25098a(String str) {
        this.f20099a = str;
    }

    /* renamed from: c */
    public final String m25104c() {
        return this.f20100b;
    }

    /* renamed from: b */
    public final void m25103b(String str) {
        this.f20100b = str;
    }

    /* renamed from: d */
    public final String m25106d() {
        return this.f20101c;
    }

    /* renamed from: c */
    public final void m25105c(String str) {
        this.f20101c = str;
    }

    /* renamed from: e */
    public final CopyOnWriteArrayList<CampaignEx> m25108e() {
        return this.f20102d;
    }

    /* renamed from: a */
    public final void m25099a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f20102d = copyOnWriteArrayList;
    }

    /* renamed from: f */
    public final long m25109f() {
        return this.f20103e;
    }

    /* renamed from: b */
    public final void m25102b(long j2) {
        this.f20103e = j2;
    }

    /* renamed from: g */
    public final double m25110g() {
        return this.f20104f;
    }

    /* renamed from: d */
    public final void m25107d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String m26415b = C7746u.m26415b(str);
        if (TextUtils.isEmpty(m26415b)) {
            return;
        }
        try {
            double parseDouble = Double.parseDouble(m26415b);
            if (parseDouble <= 0.0d) {
                return;
            }
            this.f20104f = parseDouble;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: h */
    public final int m25111h() {
        return this.f20105g;
    }

    /* renamed from: a */
    public final void m25096a(int i2) {
        this.f20105g = i2;
    }

    /* renamed from: i */
    public final int m25112i() {
        return this.f20106h;
    }

    /* renamed from: b */
    public final void m25101b(int i2) {
        this.f20106h = i2;
    }
}
