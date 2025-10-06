package com.mbridge.msdk.e;

import java.io.Serializable;

/* compiled from: EventTable.java */
/* loaded from: classes3.dex */
public final class i implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    static String f13168a = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_count INTEGER)";

    /* renamed from: b, reason: collision with root package name */
    static String f13169b = "DROP TABLE IF EXISTS %s";

    /* renamed from: c, reason: collision with root package name */
    private final e f13170c;

    /* renamed from: d, reason: collision with root package name */
    private int f13171d;

    /* renamed from: e, reason: collision with root package name */
    private int f13172e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13173f;

    /* renamed from: g, reason: collision with root package name */
    private long f13174g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13175h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13176i = false;

    public i(e eVar) {
        this.f13170c = eVar;
        this.f13173f = eVar.e();
    }

    public final void a(boolean z) {
        this.f13175h = z;
    }

    public final boolean a() {
        return this.f13175h;
    }

    public final void b(boolean z) {
        this.f13176i = z;
    }

    public final boolean b() {
        return this.f13176i;
    }

    public final e c() {
        return this.f13170c;
    }

    public final int d() {
        return this.f13171d;
    }

    public final void a(int i2) {
        this.f13171d = i2;
    }

    public final int e() {
        return this.f13172e;
    }

    public final void b(int i2) {
        this.f13172e = i2;
    }

    public final String f() {
        return this.f13173f;
    }

    public final long g() {
        return this.f13174g;
    }

    public final void a(long j2) {
        this.f13174g = j2;
    }
}
