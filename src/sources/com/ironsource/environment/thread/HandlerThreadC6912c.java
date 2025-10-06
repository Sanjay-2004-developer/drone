package com.ironsource.environment.thread;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/environment/thread/c;", "Landroid/os/HandlerThread;", "Ljava/lang/Runnable;", "task", "", "delay", "", "a", "b", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "", "name", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.environment.thread.c */
/* loaded from: classes3.dex */
public final class HandlerThreadC6912c extends HandlerThread {

    /* renamed from: a, reason: from kotlin metadata */
    private Handler handler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC6912c(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* renamed from: a */
    public static /* synthetic */ void m20643a(HandlerThreadC6912c handlerThreadC6912c, Runnable runnable, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        handlerThreadC6912c.m20646a(runnable, j2);
    }

    /* renamed from: a */
    public final void m20644a() {
        this.handler = new Handler(getLooper());
    }

    /* renamed from: a */
    public final void m20645a(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        m20643a(this, task, 0L, 2, null);
    }

    /* renamed from: a */
    public final void m20646a(Runnable task, long delay) {
        Intrinsics.checkNotNullParameter(task, "task");
        Handler handler = this.handler;
        if (handler != null) {
            handler.postDelayed(task, delay);
        }
    }

    /* renamed from: b */
    public final void m20647b(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(task);
        }
    }
}
