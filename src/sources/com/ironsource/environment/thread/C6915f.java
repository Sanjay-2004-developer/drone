package com.ironsource.environment.thread;

import androidx.core.app.NotificationCompat;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(m29323d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0014"}, m29324d2 = {"Lcom/ironsource/environment/thread/f;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "", NotificationCompat.CATEGORY_MESSAGE, "a", "Ljava/lang/Runnable;", "runnable", "", "throwable", "", "afterExecute", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "report", "b", "log", "", "threadCount", "<init>", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.environment.thread.f */
/* loaded from: classes3.dex */
public final class C6915f extends ScheduledThreadPoolExecutor {

    /* renamed from: a, reason: from kotlin metadata */
    private final Function1<Throwable, Unit> report;

    /* renamed from: b, reason: from kotlin metadata */
    private final Function1<String, Unit> log;

    @Metadata(m29323d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29324d2 = {"", "it", "", "a", "(Ljava/lang/Throwable;)V"}, m29325k = 3, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.environment.thread.f$a */
    static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: a */
        public static final a f14910a = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final void m20651a(Throwable th) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            m20651a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(m29323d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29324d2 = {"", "it", "", "a", "(Ljava/lang/String;)V"}, m29325k = 3, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.environment.thread.f$b */
    static final class b extends Lambda implements Function1<String, Unit> {

        /* renamed from: a */
        public static final b f14911a = new b();

        b() {
            super(1);
        }

        /* renamed from: a */
        public final void m20652a(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m20652a(str);
            return Unit.INSTANCE;
        }
    }

    public C6915f() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6915f(int i2, Function1<? super Throwable, Unit> report, Function1<? super String, Unit> log) {
        super(i2, new ThreadFactoryC6913d());
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(log, "log");
        this.report = report;
        this.log = log;
    }

    public /* synthetic */ C6915f(int i2, Function1 function1, Function1 function12, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? C6916g.f14912a : i2, (i3 & 2) != 0 ? a.f14910a : function1, (i3 & 4) != 0 ? b.f14911a : function12);
    }

    /* renamed from: a */
    private final String m20650a(String msg) {
        return C6915f.class.getName() + " RuntimeException caught: " + msg;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable throwable) {
        Function1<Throwable, Unit> function1;
        Throwable e2;
        super.afterExecute(runnable, throwable);
        if (throwable != null) {
            this.log.invoke(m20650a(throwable.toString()));
            this.report.invoke(throwable);
            return;
        }
        if ((runnable instanceof Future) && ((Future) runnable).isDone()) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException e3) {
                this.log.invoke(m20650a(e3.toString()));
                Thread.currentThread().interrupt();
            } catch (CancellationException e4) {
                e2 = e4;
                this.log.invoke(m20650a(e2.toString()));
                function1 = this.report;
                function1.invoke(e2);
            } catch (ExecutionException e5) {
                this.log.invoke(m20650a(e5.toString()));
                function1 = this.report;
                e2 = e5.getCause();
                function1.invoke(e2);
            }
        }
    }
}
