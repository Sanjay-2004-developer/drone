package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7098p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\bH&¨\u0006\u000b"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/d;", "", "", "a", "", "isEmpty", "instanceName", "Lcom/ironsource/mediationsdk/p;", "", "index", "get", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.d */
/* loaded from: classes3.dex */
public interface InterfaceC7004d {

    @Metadata(m29323d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\u0010"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/d$a;", "Lcom/ironsource/mediationsdk/demandOnly/d;", "", "a", "", "isEmpty", "instanceName", "Lcom/ironsource/mediationsdk/p;", "", "index", "get", "", "Ljava/util/List;", C7043g.f15805g, "<init>", "(Ljava/util/List;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.d$a */
    public static final class a implements InterfaceC7004d {

        /* renamed from: a, reason: from kotlin metadata */
        private final List<C7098p> waterfall;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(List<C7098p> waterfall) {
            Intrinsics.checkNotNullParameter(waterfall, "waterfall");
            this.waterfall = waterfall;
        }

        public /* synthetic */ a(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new ArrayList() : list);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7004d
        /* renamed from: a */
        public C7098p mo21276a(String instanceName) {
            Object obj;
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            Iterator<T> it = this.waterfall.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((C7098p) obj).m22208c(), instanceName)) {
                    break;
                }
            }
            return (C7098p) obj;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7004d
        /* renamed from: a */
        public String mo21277a() {
            if (this.waterfall.isEmpty()) {
                return "";
            }
            return "1" + ((C7098p) CollectionsKt.first((List) this.waterfall)).m22208c();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7004d
        public C7098p get(int index) {
            if (index < 0 || index >= this.waterfall.size()) {
                return null;
            }
            return this.waterfall.get(index);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7004d
        public boolean isEmpty() {
            return this.waterfall.isEmpty();
        }
    }

    /* renamed from: a */
    C7098p mo21276a(String instanceName);

    /* renamed from: a */
    String mo21277a();

    C7098p get(int index);

    boolean isEmpty();
}
