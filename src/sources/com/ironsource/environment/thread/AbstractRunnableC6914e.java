package com.ironsource.environment.thread;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0002H&¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/environment/thread/e;", "Ljava/lang/Runnable;", "", "run", "", ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.environment.thread.e */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC6914e implements Runnable {
    /* renamed from: a */
    public abstract void mo20648a() throws Exception;

    /* renamed from: a */
    public void m20649a(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo20648a();
        } catch (Throwable th) {
            try {
                m20649a(th);
            } catch (Throwable unused) {
            }
        }
    }
}
