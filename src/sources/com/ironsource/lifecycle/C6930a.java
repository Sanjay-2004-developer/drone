package com.ironsource.lifecycle;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.p312c.C7354f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/lifecycle/a;", "Lcom/ironsource/lifecycle/c;", "", C7354f.f19060a, "", "e", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "b", "a", "d", "Lcom/ironsource/lifecycle/g;", "Lcom/ironsource/lifecycle/g;", "task", "J", "sessionStartTime", "<init>", "(Lcom/ironsource/lifecycle/g;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.lifecycle.a */
/* loaded from: classes3.dex */
public final class C6930a implements InterfaceC6932c {

    /* renamed from: a, reason: from kotlin metadata */
    private final RunnableC6936g task;

    /* renamed from: b, reason: from kotlin metadata */
    private long sessionStartTime;

    public C6930a(RunnableC6936g task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
        C6933d.m20729d().m20732a(this);
        m20711f();
    }

    /* renamed from: e */
    private final long m20710e() {
        return System.currentTimeMillis() - this.sessionStartTime;
    }

    /* renamed from: f */
    private final void m20711f() {
        this.sessionStartTime = System.currentTimeMillis();
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: a */
    public void mo20712a() {
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: b */
    public void mo20713b() {
        this.task.m20745a(Long.valueOf(m20710e()));
        this.task.run();
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: c */
    public void mo20714c() {
        m20711f();
    }

    @Override // com.ironsource.lifecycle.InterfaceC6932c
    /* renamed from: d */
    public void mo20715d() {
    }
}
