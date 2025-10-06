package com.ironsource.mediationsdk.demandOnly;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0004\u0005J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/z;", "", "", "value", "a", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.z */
/* loaded from: classes3.dex */
public interface InterfaceC7026z {

    @Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/z$a;", "Lcom/ironsource/mediationsdk/demandOnly/z;", "", "value", "a", "Ljava/lang/String;", "plumbus", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.z$a */
    public static class a implements InterfaceC7026z {

        /* renamed from: a, reason: from kotlin metadata */
        private final String plumbus;

        public a(String plumbus) {
            Intrinsics.checkNotNullParameter(plumbus, "plumbus");
            this.plumbus = plumbus;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7026z
        /* renamed from: value, reason: from getter */
        public String getPlumbus() {
            return this.plumbus;
        }
    }

    @Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/z$b;", "Lcom/ironsource/mediationsdk/demandOnly/z$a;", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.z$b */
    public static final class b extends a {
        public b() {
            super("");
        }
    }

    /* renamed from: value */
    String getPlumbus();
}
