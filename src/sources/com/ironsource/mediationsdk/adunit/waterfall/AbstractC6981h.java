package com.ironsource.mediationsdk.adunit.waterfall;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b&\u0018\u0000 \u001f*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0001\tB%\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0006\u001a\u00020\bH\u0002J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000b\u001a\u00020\bJ\b\u0010\f\u001a\u00020\u0005H\u0016J\u0015\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\t\u0010\u0018¨\u0006 "}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/waterfall/h;", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "Smash", "", "smash", "", "b", "(Lcom/ironsource/mediationsdk/adunit/smash/bases/c;)Z", "", "a", "(Lcom/ironsource/mediationsdk/adunit/smash/bases/c;)I", "d", "e", "", "(Lcom/ironsource/mediationsdk/adunit/smash/bases/c;)V", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "I", "maxSmashesToLoad", "Z", C7043g.f15824p0, "", "Ljava/util/List;", C7043g.f15805g, "", "()Ljava/util/List;", "smashesToLoad", "loadedSmashes", C7354f.f19060a, "loadingInProgressSmashes", "<init>", "(IZLjava/util/List;)V", "g", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.adunit.waterfall.h */
/* loaded from: classes3.dex */
public abstract class AbstractC6981h<Smash extends AbstractC6970c<?>> {

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    private final int maxSmashesToLoad;

    /* renamed from: b, reason: from kotlin metadata */
    private final boolean showPriorityEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    private final List<Smash> waterfall;

    /* renamed from: d, reason: from kotlin metadata */
    private final List<Smash> smashesToLoad;

    /* renamed from: e, reason: from kotlin metadata */
    private final List<Smash> loadedSmashes;

    /* renamed from: f, reason: from kotlin metadata */
    private final List<Smash> loadingInProgressSmashes;

    @Metadata(m29323d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\f\b\u0001\u0010\u0003*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/adunit/waterfall/h$a;", "", "Lcom/ironsource/mediationsdk/adunit/smash/bases/c;", "Smash", "Lcom/ironsource/mediationsdk/adunit/waterfall/e;", "loadingStrategy", "", "maxSmashesToLoad", "", C7043g.f15824p0, "", C7043g.f15805g, "Lcom/ironsource/mediationsdk/adunit/waterfall/h;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.adunit.waterfall.h$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = 48)
        /* renamed from: com.ironsource.mediationsdk.adunit.waterfall.h$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C9451a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f15311a;

            static {
                int[] iArr = new int[EnumC6978e.values().length];
                try {
                    iArr[EnumC6978e.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6978e.BIDDER_SENSITIVE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15311a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final <Smash extends AbstractC6970c<?>> AbstractC6981h<Smash> m21132a(EnumC6978e loadingStrategy, int maxSmashesToLoad, boolean showPriorityEnabled, List<? extends Smash> waterfall) {
            Intrinsics.checkNotNullParameter(loadingStrategy, "loadingStrategy");
            Intrinsics.checkNotNullParameter(waterfall, "waterfall");
            int i2 = C9451a.f15311a[loadingStrategy.ordinal()];
            if (i2 == 1) {
                return new C6975b(maxSmashesToLoad, showPriorityEnabled, waterfall);
            }
            if (i2 == 2) {
                return new C6974a(maxSmashesToLoad, showPriorityEnabled, waterfall, false, 8, null);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC6981h(int i2, boolean z, List<? extends Smash> waterfall) {
        Intrinsics.checkNotNullParameter(waterfall, "waterfall");
        this.maxSmashesToLoad = i2;
        this.showPriorityEnabled = z;
        this.waterfall = waterfall;
        this.smashesToLoad = new ArrayList();
        this.loadedSmashes = new ArrayList();
        this.loadingInProgressSmashes = new ArrayList();
    }

    /* renamed from: a */
    private final int m21125a(Smash smash) {
        return smash.m21086i().m22216k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private final int m21126b() {
        Integer num;
        List<Smash> list = this.waterfall;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbstractC6970c) obj).m21098x()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(m21125a((AbstractC6970c) it.next()));
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(m21125a((AbstractC6970c) it.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: b */
    private final boolean m21127b(Smash smash) {
        return m21126b() < m21125a(smash);
    }

    /* renamed from: a */
    public final List<Smash> m21128a() {
        return this.loadingInProgressSmashes;
    }

    /* renamed from: c */
    public final List<Smash> m21129c() {
        return this.smashesToLoad;
    }

    /* renamed from: c */
    public abstract void mo21104c(Smash smash);

    /* renamed from: d */
    public final int m21130d() {
        return this.smashesToLoad.size() + this.loadedSmashes.size() + this.loadingInProgressSmashes.size();
    }

    /* renamed from: d */
    public final void m21131d(Smash smash) {
        IronLog ironLog;
        String str;
        IronLog ironLog2;
        StringBuilder sb;
        String str2;
        List<Smash> list;
        Intrinsics.checkNotNullParameter(smash, "smash");
        if (!smash.m21097w()) {
            if (smash.m21098x()) {
                IronLog.INTERNAL.verbose(smash.m21084g().name() + " - Smash " + smash.m21088k() + " is already loaded");
                list = this.loadedSmashes;
            } else {
                if (smash.m21099y()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(smash.m21084g().name());
                    sb.append(" - Smash ");
                    sb.append(smash.m21088k());
                    str2 = " still loading";
                } else if (smash.m21100z().get()) {
                    ironLog2 = IronLog.INTERNAL;
                    sb = new StringBuilder();
                    sb.append(smash.m21084g().name());
                    sb.append(" - Smash ");
                    sb.append(smash.m21088k());
                    str2 = " marked as loading candidate";
                } else {
                    if (!this.showPriorityEnabled || !m21127b(smash)) {
                        mo21104c(smash);
                        return;
                    }
                    ironLog = IronLog.INTERNAL;
                    str = smash.m21084g().name() + " - Smash " + smash.m21088k() + " is not better than already loaded smashes";
                }
                sb.append(str2);
                ironLog2.verbose(sb.toString());
                list = this.loadingInProgressSmashes;
            }
            list.add(smash);
            return;
        }
        ironLog = IronLog.INTERNAL;
        str = smash.m21084g().name() + " - smash " + smash.m21088k() + " is failed to load";
        ironLog.verbose(str);
    }

    /* renamed from: e */
    public boolean mo21105e() {
        return m21130d() >= this.maxSmashesToLoad;
    }
}
