package com.ironsource.environment.thread;

import android.os.Handler;
import android.os.Looper;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u0004\u0018\u00010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0015"}, m29324d2 = {"Lcom/ironsource/environment/thread/b;", "", "Ljava/lang/Runnable;", C7198a.h.f17597h, "", "delay", "", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "a", "b", "Landroid/os/Looper;", "Landroid/os/Handler;", "Landroid/os/Handler;", "uiHandler", "Lcom/ironsource/environment/thread/c;", "Lcom/ironsource/environment/thread/c;", "backgroundHandler", "d", "publisherCallbackHandler", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.environment.thread.b */
/* loaded from: classes3.dex */
public final class C6911b {

    /* renamed from: a */
    public static final C6911b f14902a = new C6911b();

    /* renamed from: b, reason: from kotlin metadata */
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: from kotlin metadata */
    private static final HandlerThreadC6912c backgroundHandler;

    /* renamed from: d, reason: from kotlin metadata */
    private static final HandlerThreadC6912c publisherCallbackHandler;

    static {
        HandlerThreadC6912c handlerThreadC6912c = new HandlerThreadC6912c("isadplayer-background");
        handlerThreadC6912c.start();
        handlerThreadC6912c.m20644a();
        backgroundHandler = handlerThreadC6912c;
        HandlerThreadC6912c handlerThreadC6912c2 = new HandlerThreadC6912c("isadplayer-publisher-callbacks");
        handlerThreadC6912c2.start();
        handlerThreadC6912c2.m20644a();
        publisherCallbackHandler = handlerThreadC6912c2;
    }

    private C6911b() {
    }

    /* renamed from: a */
    public static /* synthetic */ void m20633a(C6911b c6911b, Runnable runnable, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        c6911b.m20638a(runnable, j2);
    }

    /* renamed from: b */
    public static /* synthetic */ void m20634b(C6911b c6911b, Runnable runnable, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        c6911b.m20640b(runnable, j2);
    }

    /* renamed from: c */
    public static /* synthetic */ void m20635c(C6911b c6911b, Runnable runnable, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        c6911b.m20642c(runnable, j2);
    }

    /* renamed from: a */
    public final Looper m20636a() {
        return backgroundHandler.getLooper();
    }

    /* renamed from: a */
    public final void m20637a(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m20633a(this, action, 0L, 2, null);
    }

    /* renamed from: a */
    public final void m20638a(Runnable action, long delay) {
        Intrinsics.checkNotNullParameter(action, "action");
        backgroundHandler.m20646a(action, delay);
    }

    /* renamed from: b */
    public final void m20639b(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m20634b(this, action, 0L, 2, null);
    }

    /* renamed from: b */
    public final void m20640b(Runnable action, long delay) {
        Intrinsics.checkNotNullParameter(action, "action");
        publisherCallbackHandler.m20646a(action, delay);
    }

    /* renamed from: c */
    public final void m20641c(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m20635c(this, action, 0L, 2, null);
    }

    /* renamed from: c */
    public final void m20642c(Runnable action, long delay) {
        Intrinsics.checkNotNullParameter(action, "action");
        uiHandler.postDelayed(action, delay);
    }
}
