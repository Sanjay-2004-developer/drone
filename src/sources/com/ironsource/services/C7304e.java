package com.ironsource.services;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.services.InterfaceC7303d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u00012\u00020\u0002:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\f"}, m29324d2 = {"Lcom/ironsource/services/e;", "Lcom/ironsource/services/c;", "Lcom/ironsource/services/b;", "Lcom/ironsource/services/d;", "b", "Lcom/ironsource/services/d$a;", "a", "Lcom/ironsource/services/f;", "Lcom/ironsource/services/f;", "sessionDepthManager", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.services.e */
/* loaded from: classes3.dex */
public final class C7304e implements InterfaceC7302c, InterfaceC7301b {

    /* renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    private static final Lazy<C7304e> f18637c = LazyKt.lazy(a.f18639a);

    /* renamed from: a, reason: from kotlin metadata */
    private final C7305f sessionDepthManager;

    @Metadata(m29323d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29324d2 = {"Lcom/ironsource/services/e;", "a", "()Lcom/ironsource/services/e;"}, m29325k = 3, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.services.e$a */
    static final class a extends Lambda implements Function0<C7304e> {

        /* renamed from: a */
        public static final a f18639a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C7304e invoke() {
            return new C7304e(null);
        }
    }

    @Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\fR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0012\u001a\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m29324d2 = {"Lcom/ironsource/services/e$b;", "", "Lcom/ironsource/services/e;", "instance$delegate", "Lkotlin/Lazy;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "()Lcom/ironsource/services/e;", C7098p.f16385o, "Lcom/ironsource/services/c;", "d", "()Lcom/ironsource/services/c;", "getProvider$annotations", "()V", IronSourceConstants.EVENTS_PROVIDER, "Lcom/ironsource/services/b;", "a", "()Lcom/ironsource/services/b;", "getEditor$annotations", "editor", "<init>", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.services.e$b, reason: from kotlin metadata */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: b */
        public static /* synthetic */ void m23955b() {
        }

        /* renamed from: c */
        private final C7304e m23956c() {
            return (C7304e) C7304e.f18637c.getValue();
        }

        @JvmStatic
        /* renamed from: e */
        public static /* synthetic */ void m23957e() {
        }

        /* renamed from: a */
        public final InterfaceC7301b m23958a() {
            return m23956c();
        }

        /* renamed from: d */
        public final InterfaceC7302c m23959d() {
            return m23956c();
        }
    }

    private C7304e() {
        this.sessionDepthManager = new C7305f();
    }

    public /* synthetic */ C7304e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: d */
    public static final InterfaceC7301b m23952d() {
        return INSTANCE.m23958a();
    }

    /* renamed from: e */
    public static final InterfaceC7302c m23953e() {
        return INSTANCE.m23959d();
    }

    @Override // com.ironsource.services.InterfaceC7301b
    /* renamed from: a */
    public InterfaceC7303d.a mo23947a() {
        return this.sessionDepthManager;
    }

    @Override // com.ironsource.services.InterfaceC7302c
    /* renamed from: b */
    public InterfaceC7303d mo23948b() {
        return this.sessionDepthManager;
    }
}
