package com.ironsource.sdk.utils.loaders;

import java.io.InputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, m29324d2 = {"Lcom/ironsource/sdk/utils/loaders/b;", "Lcom/ironsource/sdk/utils/loaders/a;", "", "url", "Ljava/io/InputStream;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.utils.loaders.b */
/* loaded from: classes3.dex */
public final class C7297b implements InterfaceC7296a {

    /* renamed from: a */
    public static final C7297b f18605a = new C7297b();

    private C7297b() {
    }

    @Override // com.ironsource.sdk.utils.loaders.InterfaceC7296a
    /* renamed from: a */
    public InputStream mo23872a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InputStream openStream = new URL(url).openStream();
        Intrinsics.checkNotNullExpressionValue(openStream, "URL(url).openStream()");
        return openStream;
    }
}
