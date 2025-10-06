package com.ironsource.mediationsdk.demandOnly;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.mediationsdk.InterfaceC7068m0;
import com.ironsource.mediationsdk.InterfaceC7160x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006J)\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/y;", "Lcom/ironsource/mediationsdk/x;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/mediationsdk/m0;", "mapper", "a", "(Lcom/ironsource/mediationsdk/m0;)Ljava/lang/Object;", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.y */
/* loaded from: classes3.dex */
public interface InterfaceC7025y extends InterfaceC7160x<String> {

    @Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\r"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/y$a;", "Lcom/ironsource/mediationsdk/demandOnly/y;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/ironsource/mediationsdk/m0;", "", "mapper", "a", "(Lcom/ironsource/mediationsdk/m0;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "rowAdm", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.y$a */
    public static final class a implements InterfaceC7025y {

        /* renamed from: a, reason: from kotlin metadata */
        private final String rowAdm;

        public a(String rowAdm) {
            Intrinsics.checkNotNullParameter(rowAdm, "rowAdm");
            this.rowAdm = rowAdm;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7025y
        /* renamed from: a */
        public <T> T mo21387a(InterfaceC7068m0<String, T> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return mapper.mo21376a(this.rowAdm);
        }

        @Override // com.ironsource.mediationsdk.InterfaceC7160x
        /* renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
        public String mo21388a() {
            return this.rowAdm;
        }
    }

    /* renamed from: a */
    <T> T mo21387a(InterfaceC7068m0<String, T> mapper);
}
