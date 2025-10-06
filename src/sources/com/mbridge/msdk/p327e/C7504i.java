package com.mbridge.msdk.p327e;

import java.io.Serializable;

/* compiled from: EventTable.java */
/* renamed from: com.mbridge.msdk.e.i */
/* loaded from: classes3.dex */
public final class C7504i implements Serializable {

    /* renamed from: a */
    static String f19977a = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_count INTEGER)";

    /* renamed from: b */
    static String f19978b = "DROP TABLE IF EXISTS %s";

    /* renamed from: c */
    private final C7500e f19979c;

    /* renamed from: d */
    private int f19980d;

    /* renamed from: e */
    private int f19981e;

    /* renamed from: f */
    private final String f19982f;

    /* renamed from: g */
    private long f19983g;

    /* renamed from: h */
    private boolean f19984h = false;

    /* renamed from: i */
    private boolean f19985i = false;

    public C7504i(C7500e c7500e) {
        this.f19979c = c7500e;
        this.f19982f = c7500e.m24919e();
    }

    /* renamed from: a */
    public final void m24935a(boolean z) {
        this.f19984h = z;
    }

    /* renamed from: a */
    public final boolean m24936a() {
        return this.f19984h;
    }

    /* renamed from: b */
    public final void m24938b(boolean z) {
        this.f19985i = z;
    }

    /* renamed from: b */
    public final boolean m24939b() {
        return this.f19985i;
    }

    /* renamed from: c */
    public final C7500e m24940c() {
        return this.f19979c;
    }

    /* renamed from: d */
    public final int m24941d() {
        return this.f19980d;
    }

    /* renamed from: a */
    public final void m24933a(int i2) {
        this.f19980d = i2;
    }

    /* renamed from: e */
    public final int m24942e() {
        return this.f19981e;
    }

    /* renamed from: b */
    public final void m24937b(int i2) {
        this.f19981e = i2;
    }

    /* renamed from: f */
    public final String m24943f() {
        return this.f19982f;
    }

    /* renamed from: g */
    public final long m24944g() {
        return this.f19983g;
    }

    /* renamed from: a */
    public final void m24934a(long j2) {
        this.f19983g = j2;
    }
}
